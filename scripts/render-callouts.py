#!/usr/bin/env python3
"""
Show what Soundscape says in each language on a fixed set of recorded journeys.

Translations are written and reviewed one string at a time, but heard joined together, with
street names, distances and directions in them. This shows the finished callouts, so that a case
ending, an article, the word order or a comma that only goes wrong in place can be seen.

    scripts/render-callouts.py --run                # replay the journeys, about a minute
    scripts/render-callouts.py --run --lang de fr   # only some languages
    scripts/render-callouts.py --lang de            # German callouts beside the English
    scripts/render-callouts.py --string DirectionsTowardsSettlement
                                                    # one string, heard in every language
    scripts/render-callouts.py --string osm_steps
    scripts/render-callouts.py --problems           # faults a program can see, every language
    scripts/render-callouts.py --unheard            # callout strings that no journey reaches

--run is needed first, and again after changing a string. It runs CalloutTranslationReport, which
uses the app's own code to write app/build/test-output/callouts/<qualifier>.json, and needs the
same map extracts as the unit tests.

Languages are named as in values-<qualifier>, such as pt-rBR.

Each callout is followed by the strings it was made from: a StringKey from LocalizedStrings.kt, or
the osm_* string for a type of place. Callouts that are only a name from the map are left out, and
each combination of strings is shown at most three times (--all shows everything).
"""
import argparse
import json
import re
import subprocess
import sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "app/build/test-output/callouts"
KEYS = ROOT / "shared/src/commonMain/kotlin/org/scottishtecharmy/soundscape/i18n/LocalizedStrings.kt"

PROBLEMS = {
    "placeholder left in": re.compile(r"%\d?\$?[sd]|[{}]"),
    "null": re.compile(r"\bnull\b"),
    "OSM Feature": re.compile(r"OSM Feature"),
    "double space": re.compile(r"\s{2,}"),
    "space at an end": re.compile(r"^\s|\s$"),
    "space before a comma or full stop": re.compile(r"\s[,.،。、](\s|$)"),
    # Not a full stop then a comma, which is right after an abbreviation such as "km."
    "doubled punctuation": re.compile(r"[,،、;:]\s*[,.،。、;:]|[.。]\s*[.。;:]"),
}


def load(qualifier):
    path = OUT / f"{qualifier}.json"
    if not path.exists():
        sys.exit(f"No callouts for {qualifier}: run scripts/render-callouts.py --run --lang {qualifier}")
    return {line["id"]: line for line in json.loads(path.read_text())}


def same_places(lines, english):
    """The callouts that English has too. A few differ, where the map has a name for a place in one
    language but not in another, and that changes which of two places is called out first."""
    return {id: line for id, line in lines.items() if id in english and line.get("at") == english[id].get("at")}


def rendered():
    return sorted(p.stem for p in OUT.glob("*.json") if p.stem != "en")


def run(languages):
    wanted = "all" if not languages else ",".join(dict.fromkeys(["en", *languages]))
    before = {p: p.stat().st_mtime_ns for p in OUT.glob("*.json")}
    subprocess.run(
        ["./gradlew", ":app:testDebugUnitTest", "--tests", "*CalloutTranslationReport*",
         f"-PcalloutReport={wanted}", "-PtestForks=8", "--console=plain", "-q",
         *(["-PcalloutNames=local"] if OUT.name == "callouts-local" else [])],
        cwd=ROOT, check=True)
    written = [p.stem for p in OUT.glob("*.json") if before.get(p) != p.stat().st_mtime_ns]
    missing = set(languages) - set(written)
    if missing or not written:
        sys.exit(f"Nothing was written for {', '.join(sorted(missing)) or 'any language'}")
    print(f"Wrote {len(written)} languages to {OUT.relative_to(ROOT)}")


def show_language(qualifier, english, everything):
    lines = same_places(load(qualifier), english)
    print(f"\n# {qualifier}")
    shown, seen = Counter(), set()
    for id, en in english.items():
        if id not in lines:
            continue
        line = lines[id]
        strings = tuple(sorted(set(en["strings"]) | set(line["strings"])))
        if not everything:
            pair = (en["text"], line["text"])
            if (not strings and en["text"] == line["text"]) or pair in seen or shown[strings] >= 3:
                continue
            seen.add(pair)
            shown[strings] += 1
        print(f"\n{id}  [{', '.join(strings)}]\n  {en['text']}\n  {line['text']}")


def show_string(name, english, languages):
    ids, seen = [], set()
    for id, en in english.items():
        if name in en["strings"] and en["text"] not in seen:
            seen.add(en["text"])
            ids.append(id)
    if not ids:
        sys.exit(f"No journey uses {name}")
    texts = {qualifier: same_places(load(qualifier), english) for qualifier in languages}
    for id in ids[:3]:
        print(f"\n{id}\n  {'en':8}{english[id]['text']}")
        for qualifier, lines in texts.items():
            print(f"  {qualifier:8}{lines[id]['text'] if id in lines else '(another place was called out)'}")


def show_problems(english, languages):
    found = 0
    for qualifier in languages:
        seen = set()
        for id, line in same_places(load(qualifier), english).items():
            for problem, pattern in PROBLEMS.items():
                if not pattern.search(line["text"]) or pattern.search(english[id]["text"]):
                    continue
                key = (problem, tuple(line["strings"]))
                if key not in seen:
                    seen.add(key)
                    found += 1
                    print(f"{qualifier}  {problem}: {line['text']!r}  "
                          f"(English {english[id]['text']!r})  [{', '.join(line['strings'])}]")
    print(f"{found} problems in {len(languages)} languages")


def show_unheard(english):
    body = KEYS.read_text().split("enum class StringKey", 1)[1].split("\n}", 1)[0]
    heard = {name for line in english.values() for name in line["strings"]}
    for key in re.findall(r"^    ([A-Z]\w+),?", body, re.M):
        if key not in heard:
            print(key)


def main():
    parser = argparse.ArgumentParser(
        description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--run", action="store_true", help="replay the journeys first")
    parser.add_argument("--local-names", action="store_true",
                        help="with each language's own names in place of some of the Scottish ones "
                             "(translations/callout-names.json); kept apart, in callouts-local")
    parser.add_argument("--lang", nargs="+", default=[], metavar="QUALIFIER")
    parser.add_argument("--string", metavar="NAME", help="one string in every language")
    parser.add_argument("--problems", action="store_true")
    parser.add_argument("--unheard", action="store_true")
    parser.add_argument("--all", action="store_true", help="with --lang, leave nothing out")
    args = parser.parse_args()
    if args.local_names:
        global OUT
        OUT = OUT.with_name("callouts-local")
        OUT.mkdir(parents=True, exist_ok=True)

    if args.run:
        run(args.lang)
    if not (args.string or args.problems or args.unheard or (args.lang and not args.run)):
        if not args.run:
            parser.print_help()
        return
    english = load("en")
    languages = args.lang or rendered()
    if args.unheard:
        show_unheard(english)
    elif args.problems:
        show_problems(english, languages)
    elif args.string:
        show_string(args.string, english, languages)
    else:
        for qualifier in languages:
            show_language(qualifier, english, args.all)


if __name__ == "__main__":
    main()
