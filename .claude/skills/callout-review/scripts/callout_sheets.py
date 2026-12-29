#!/usr/bin/env python3
"""
Sheets, answer keys and checks for the callout-review skill.

    callout_sheets.py make  --out DIR pl cs ...    # from the output of scripts/render-callouts.py
    callout_sheets.py check --out DIR pl cs ...    # validate findings, and summarise them

Languages are values-* qualifiers, such as pt-rBR. `make` writes, for each language:

    sheets/<q>.txt    numbered callouts in that language only, for the blind reader
    keys/<q>.json     the same numbers with the English, and the strings each was made from
    strings/<q>.json  for each of those strings: the English, its comment, the current text, and
                      who wrote it, if that was somebody other than the maintainer

All the languages of one run get the same numbers, so that they can be compared.
"""
import argparse
import json
import re
import subprocess
import sys
import xml.etree.ElementTree as ET
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[4]
RES = ROOT / "shared/src/commonMain/composeResources"
CALLOUTS = ROOT / "app/build/test-output/callouts"
MAPPING = ROOT / "shared/src/commonMain/kotlin/org/scottishtecharmy/soundscape/i18n/ComposeLocalizedStrings.kt"

# Commits under these names are uploads and bulk edits, so they don't show who chose the wording
NOT_A_TRANSLATOR = {"Dave Craig", "David Craig", "Hosted Weblate", "Weblate", "Anonymous"}
ASKED = [  # in the order to try them: "beacon-more-info" before "beacon"
    ("my-location", "You asked where you are"),
    ("around-me", "You asked what is around you"),
    ("ahead-of-me", "You asked what is ahead of you"),
    ("nearby-markers", "You asked which of your saved places are near"),
    ("beacon-more-info", "You asked for details of the place you are heading for"),
    ("beacon", "You asked about the place you are heading for"),
]
RIDING = {"bristol-bus": "bus", "motorway": "car", "train": "train", "tram": "tram"}
# These vary freely from one callout to the next, so they don't make a new kind of callout
VARIES = re.compile(r"Distance(?!.*Beacon)|DirectionsCardinal(?!\w+Bound)|RelativeClockHour|NumberDecimal")
PLACEHOLDER = re.compile(r"%(?:\d+\$)?[sd]")


def folder(qualifier):
    # Android's older code for Indonesian
    return RES / ("values" if qualifier == "en" else f"values-{'in' if qualifier == 'id' else qualifier}")


def read_strings(qualifier):
    """{name: text}, with a plural's forms joined, and {name: comment}"""
    texts, comments, comment = {}, {}, ""
    parser = ET.XMLParser(target=ET.TreeBuilder(insert_comments=True))
    for node in ET.parse(folder(qualifier) / "strings.xml", parser).getroot():
        if node.tag is ET.Comment:
            comment = (node.text or "").strip()
            continue
        if node.tag == "plurals":
            text = " | ".join(f"{i.get('quantity')}: {''.join(i.itertext()).strip()}" for i in node)
        else:
            text = "".join(node.itertext()).strip()
        texts[node.get("name")] = text
        comments[node.get("name")] = comment
        comment = ""
    return texts, comments


def positional(text):
    """'%s' and '%1$s' alike, as older translations used the first"""
    count = iter(range(1, 20))
    return re.sub(r"%([sd])", lambda m: f"%{next(count)}$s", text).replace("\\'", "'").strip()


# Commits in a translator's name that hold AI wording. Lithuanian (lt) was drafted whole by AI; the
# person whose name is on it read it, and may not have checked every string.
AI_DRAFTS = ("a289d0abb",)


def written_by_people(qualifier):
    """{(name, text): author} for every line that a named translator added"""
    log = subprocess.run(
        ["git", "log", "--reverse", "-p", "-U0", "--format=@@author %h %an", "--", f"*{folder(qualifier).name}/strings.xml"],
        cwd=ROOT, capture_output=True, text=True, check=True).stdout
    author, found = "", {}
    for line in log.splitlines():
        if line.startswith("@@author "):
            commit, author = line[9:].split(" ", 1)
            if commit.startswith(AI_DRAFTS):
                author = ""
        elif line.startswith("+") and author and author not in NOT_A_TRANSLATOR:
            match = re.match(r'\+\s*<string name="(\w+)"[^>]*>(.*)</string>', line)
            if match:
                found.setdefault((match[1], positional(match[2])), author)
    return found


# The app never makes these in a vehicle, so a ride's recording has them from the walk to or from it
ON_FOOT = re.compile(r"DirectionsAheadRoad|DirectionsName(Goes|Continues)|IntersectionApproaching")


def situation(callout, strings):
    clip, moment, *_ = callout.split("/")
    for name, text in ASKED:
        if name in moment:
            return text
    if clip == "templates":
        return "Spoken by the app; no other context"
    if clip not in RIDING or any(ON_FOOT.match(s) for s in strings):
        return "Automatic, walking"
    return f"Automatic, travelling by {RIDING[clip]}"


def make(out, qualifiers):
    lines = {}
    for qualifier in ["en", *qualifiers]:
        path = CALLOUTS / f"{qualifier}.json"
        if not path.exists() or path.stat().st_mtime < (folder(qualifier) / "strings.xml").stat().st_mtime:
            sys.exit(f"{qualifier}: run scripts/render-callouts.py --run --lang {' '.join(qualifiers)}")
        lines[qualifier] = {line["id"]: line for line in json.loads(path.read_text())}
    # A name on the map in one language only can change which of two places is called out first, so
    # only use what every language says about the same place
    shared = [id for id, line in lines["en"].items()
              if all(id in l and l[id].get("at") == line.get("at") for l in lines.values())]

    resource = dict(re.findall(r"(?:String|Plural)Key\.(\w+)\s*->\s*Res\.\w+\.(\w+)", MAPPING.read_text()))
    chosen, seen = [], Counter()
    for id in shared:
        strings = {s for l in lines.values() for s in l[id]["strings"]}
        kind = tuple(sorted(s for s in strings if not VARIES.match(s))) or tuple(sorted(strings))
        if strings and seen[kind] < (1 if len(kind) == 1 else 2):
            seen[kind] += 1
            chosen.append(id)

    english, comments = read_strings("en")
    for name in ("sheets", "keys", "strings", "readings", "findings"):
        (out / name).mkdir(parents=True, exist_ok=True)
    for qualifier in qualifiers:
        current, _ = read_strings(qualifier)
        people = written_by_people(qualifier)
        sheet, key, used, last = [], [], {}, None
        for n, id in enumerate(chosen, 1):
            when = situation(id, lines["en"][id]["strings"])
            if when != last:
                sheet.append(f"\n[{when}]")
                last = when
            line = lines[qualifier][id]
            names = [resource.get(s, s) for s in line["strings"]]
            sheet.append(f"{n}. {line['text']}")
            key.append({"n": n, "situation": when, "english": lines["en"][id]["text"],
                        "translation": line["text"], "strings": names})
            for name in names:
                used[name] = {"english": english.get(name), "comment": comments.get(name),
                              "current": current.get(name)}
                author = people.get((name, positional(current.get(name) or "")))
                if author:
                    used[name]["written_by"] = author
        (out / f"sheets/{qualifier}.txt").write_text("\n".join(sheet).strip() + "\n")
        (out / f"keys/{qualifier}.json").write_text(json.dumps(key, ensure_ascii=False, indent=1))
        (out / f"strings/{qualifier}.json").write_text(json.dumps(used, ensure_ascii=False, indent=1))
        print(f"{qualifier}: {len(chosen)} callouts, {len(used)} strings, "
              f"{sum('written_by' in s for s in used.values())} written by a named translator")


def check(out, qualifiers):
    by_string = defaultdict(set)
    for qualifier in qualifiers:
        problems = []
        try:
            readings = json.loads((out / f"readings/{qualifier}.json").read_text())
            findings = json.loads((out / f"findings/{qualifier}.json").read_text())
        except (OSError, ValueError) as error:
            print(f"\n{qualifier}: not reviewed: {error}")
            continue
        size = len(json.loads((out / f"keys/{qualifier}.json").read_text()))
        if [r["n"] for r in readings] != list(range(1, size + 1)):
            problems.append(f"the reading doesn't cover 1-{size} in order")
        current, _ = read_strings(qualifier)
        people = written_by_people(qualifier)
        rows = []
        for finding in findings:
            authors = set()
            for change in finding["changes"]:
                name, new = change["string"], change["proposed"]
                by_string[name].add(qualifier)
                if name not in current:
                    problems.append(f"{name}: no such string")
                    continue
                author = people.get((name, positional(current[name])))
                if author:
                    authors.add(author)
                if change["current"] != current[name]:
                    problems.append(f"{name}: quoted as {change['current']!r}, is {current[name]!r}")
                # A plural's proposal is one text for all its forms, so only plain strings are compared
                if new and not re.match(r"\w+: ", current[name]) and \
                        sorted(PLACEHOLDER.findall(new)) != sorted(PLACEHOLDER.findall(current[name])):
                    problems.append(f"{name}: placeholders differ in {new!r}")
                if new and '"' in new:
                    problems.append(f'{name}: ASCII " in {new!r}')
            rows.append((finding, authors))
        marks = Counter(r["natural"] for r in readings)
        levels = Counter(f["confidence"] for f in findings)
        print(f"\n{qualifier}: {dict(marks)}; findings {dict(levels)}")
        for finding, authors in rows:
            changes = finding["changes"]
            first = changes[0] if changes else {"string": "-", "current": "", "proposed": None}
            more = f" +{len(changes) - 1}" if len(changes) > 1 else ""
            ask = f"  [ASK: written by {', '.join(sorted(authors))}]" if authors else ""
            print(f"  {finding['confidence']:6} {finding['kind']:14} {first['string']}{more}: "
                  f"{first['current']} -> {first['proposed']}{ask}\n         {finding['heard_as']}")
        for problem in problems:
            print(f"  CHECK {problem}")
    print("\nStrings faulted in several languages, which points to the English, its comment or the code:")
    for name, where in sorted(by_string.items(), key=lambda i: -len(i[1])):
        if len(where) > max(1, len(qualifiers) // 3):
            print(f"  {name}: {' '.join(sorted(where))}")


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("command", choices=["make", "check"])
    parser.add_argument("--out", type=Path, required=True)
    parser.add_argument("languages", nargs="+")
    args = parser.parse_args()
    {"make": make, "check": check}[args.command](args.out, args.languages)


if __name__ == "__main__":
    main()
