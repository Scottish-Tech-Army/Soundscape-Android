#!/usr/bin/env python3
"""Review only the strings whose English or comment has changed, in many languages.

    changed_strings.py list --since REF                  # what changed, and nothing else
    changed_strings.py make --since REF --out DIR [--lang de fr] [--keys osm_barn ...]
    changed_strings.py collect --out DIR

`make` writes DIR/<code>/part*.txt for one reviewer per language, with the evidence a reviewer
needs beside each string:

    PERSON:   a named translator wrote the current text
    DECIDED:  a section of translations/guidance/<code>.md that names the string and records a
              decision, so what it says comes before the reviewer's opinion
    iD:       the name in OpenStreetMap's editor, if DIR/id/<code>-id.json exists (written by
              scripts/compare-id-translations.py --out-dir DIR/id)

Strings that are stale or untranslated are left out: they are the translate skill's job.

`collect` reads DIR/<code>/findings.json, checks each one, and writes DIR/<code>-findings.json in
the shape translation-review's apply step reads, plus severity, person and decided. It then lists
the strings found wrong in many languages first, since the fault is probably in the English.
"""
import argparse
import importlib.util
import json
import re
import subprocess
import sys
import tempfile
from collections import Counter, defaultdict
from concurrent.futures import ProcessPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parents[4]
ENGLISH = "shared/src/commonMain/composeResources/values/strings.xml"
PART_BYTES = 45_000  # a part has to fit in one read
MANY = 8  # languages with the same string wrong, for it to look like a fault in the English
SEVERITIES = ("high", "medium", "low")


def load(name, path):
    spec = importlib.util.spec_from_file_location(name, ROOT / path)
    module = importlib.util.module_from_spec(spec)
    sys.modules[name] = module
    spec.loader.exec_module(module)
    return module


sync = load("strings_sync", ".claude/skills/translate/scripts/strings_sync.py")
sheets = load("callout_sheets", ".claude/skills/callout-review/scripts/callout_sheets.py")


def one_line(text):
    return " ".join(str(text).split())


def changed(since):
    """{key: 'new' | 'text' | 'comment'} for the English now, against `since`"""
    shown = subprocess.run(["git", "show", f"{since}:{ENGLISH}"], cwd=ROOT, capture_output=True, text=True)
    if shown.returncode:
        sys.exit(f"Can't read the English at {since}: {shown.stderr.strip()}")
    with tempfile.NamedTemporaryFile("w", suffix=".xml") as file:
        file.write(shown.stdout)
        file.flush()
        before = sync.parse(Path(file.name))
    result = {}
    for key, now in sync.parse(ROOT / ENGLISH).items():
        if key not in before:
            result[key] = "new"
        elif now["value"] != before[key]["value"]:
            result[key] = "text"
        elif one_line(now["note"]) != one_line(before[key]["note"]):
            result[key] = "comment"
    return result


def decisions(code):
    """[(heading, text)] for the parts of a guidance file that record a decision

    A part starts at a heading or at a paragraph that opens with a bold date.
    """
    path = ROOT / f"translations/guidance/{code}.md"
    if not path.exists():
        return []
    parts = re.split(r"\n(?=#{1,4} |\*\*20\d\d-)", path.read_text())
    return [(one_line(p.split("\n", 1)[0])[:160], p) for p in parts
            if re.search(r"`(?:confirmed|agreed)`|Dave's decision", p)
            and not re.match(r"#+ Open questions", p)]


def decided(key, parts):
    return [heading for heading, text in parts if re.search(rf"\b{key}\b", text)]


def make_language(job):
    code, keys, out = job
    waiting = sync.pending([code])[code]  # about 2 s a language, so it is done here, in parallel
    skipped = set(waiting["stale"]) | set(waiting["untranslated"])
    english = sync.parse(ROOT / ENGLISH)
    path = sync.values_path(code)
    current = sync.parse(path)
    people = sheets.written_by_people(path.parent.name.removeprefix("values-"))
    parts = decisions(code)
    id_file = out / "id" / f"{code}-id.json"
    id_rows = {r["context"]: r for r in json.loads(id_file.read_text())} if id_file.exists() else {}
    folder = out / code
    folder.mkdir(parents=True, exist_ok=True)
    for old in folder.glob("part*.txt"):
        old.unlink()

    blocks, units = [], {}
    for key in keys:
        if key not in current or key in skipped:
            continue
        value, source = current[key]["value"], english[key]["value"]
        person = isinstance(value, str) and people.get((key, sheets.positional(value)))
        headings = decided(key, parts)
        units[key] = {"source": source, "current": value, "person": bool(person), "decided": headings}
        note = one_line(english[key]["note"]).removeprefix("OpenStreetMap ")
        lines = [f"{key} | {one_line(source)} | {note}", f"   NOW: {one_line(value)}"]
        row = id_rows.get(key)
        if row and row.get("id_name") and row["id_name"] != value:
            lines.append(f"   iD: {row['id_name']} ({row['id_english']})")
        if person:
            lines.append("   PERSON: a named translator wrote this")
        lines += [f"   DECIDED: {heading}" for heading in headings]
        blocks.append("\n".join(lines))

    files, size = [[]], 0
    for block in blocks:
        length = len(block.encode())
        if files[-1] and size + length > PART_BYTES:
            files.append([])
            size = 0
        files[-1].append(block)
        size += length
    for number, file in enumerate(files, 1):
        (folder / f"part{number}.txt").write_text("\n".join(file) + "\n")
    (folder / "other-names.txt").write_text("".join(
        f"{k} | {one_line(english[k]['value'])} | {one_line(v['value'])}\n"
        for k, v in current.items() if k.startswith("osm_") and k in english and k not in units))
    (folder / "units.json").write_text(json.dumps(units, ensure_ascii=False, indent=1))
    return code, len(units), len(files), sum(u["person"] for u in units.values()), \
        sum(bool(u["decided"]) for u in units.values())


def make(args):
    keys = changed(args.since)
    if args.keys:
        unknown = set(args.keys) - set(sync.parse(ROOT / ENGLISH))
        if unknown:
            sys.exit(f"No such string: {', '.join(sorted(unknown))}")
        keys = {k: keys.get(k, "asked for") for k in args.keys}
    codes = args.lang or sync.all_codes()
    unknown = set(codes) - set(sync.all_codes())
    if unknown:
        sys.exit(f"Unknown language: {', '.join(sorted(unknown))}")
    if not keys:
        sys.exit(f"No English text or comment has changed since {args.since}")
    out = args.out.resolve()
    jobs = [(c, list(keys), out) for c in codes]
    print(f"{len(keys)} strings")
    with ProcessPoolExecutor(8) as pool:
        for code, strings, parts, person, decision in pool.map(make_language, jobs):
            left = len(keys) - strings
            print(f"{code:8} strings={strings:4} parts={parts} person={person:3} decided={decision:3}"
                  + (f"  left out={left} (stale or untranslated)" if left else ""))


def problems_in(code, units, findings):
    """What would go wrong if the suggestions were applied"""
    current = {k: v["value"] for k, v in sync.parse(sync.values_path(code)).items()}
    after = {k: v for k, v in current.items() if k.startswith("osm_") and isinstance(v, str)}
    moved = {f["context"]: f["suggested"] for f in findings
             if f["suggested"] != f["current"] and f["context"] in after}
    after.update(moved)
    owners = defaultdict(list)
    for key, value in after.items():
        owners[value.lower()].append(key)
    for f in findings:
        key, now, new = f["context"], f["current"], f["suggested"]
        if current.get(key) != now:
            yield key, "the string has changed since the sheet was made"
        if isinstance(new, str) and '"' in new:
            yield key, "has a straight double quote"
        if isinstance(now, str) and isinstance(new, str) and \
                Counter(re.findall(r"%\d+\$[a-z]", now)) != Counter(re.findall(r"%\d+\$[a-z]", new)):
            yield key, "placeholders differ"
        if key in moved:
            same = [k for k in owners[new.lower()] if k != key]
            if same:
                yield key, f"«{new}» is also the name of {', '.join(same)}"


def collect(args):
    out = args.out.resolve()
    by_key, total, asked = defaultdict(list), Counter(), []
    for folder in sorted(p.parent for p in out.glob("*/units.json")):
        code = folder.name
        file = folder / "findings.json"
        if not file.exists():
            print(f"{code}: NO FINDINGS FILE, so it was not reviewed")
            continue
        units, findings, bad = json.loads((folder / "units.json").read_text()), [], []
        for raw in json.loads(file.read_text()):
            key = raw.get("context")
            if key not in units or raw.get("severity") not in SEVERITIES or not raw.get("suggested"):
                bad.append(f"{key}: not one of the strings, or severity or suggested is missing")
                continue
            finding = {"context": key, **units[key],
                       **{k: raw.get(k, "") for k in ("suggested", "severity", "category", "reason")}}
            findings.append(finding)
            by_key[key].append((code, finding))
        (out / f"{code}-findings.json").write_text(json.dumps(findings, ensure_ascii=False, indent=2) + "\n")
        count = Counter(f["severity"] for f in findings)
        total.update(count)
        print(f"{code:8} " + " ".join(f"{s}={count[s]:3}" for s in SEVERITIES)
              + f"  person={sum(f['person'] for f in findings)} decided={sum(bool(f['decided']) for f in findings)}")
        for problem in bad + [f"{k}: {p}" for k, p in problems_in(code, units, findings)]:
            print(f"    CHECK {problem}")
        asked += [(code, f) for f in findings if f["person"] or f["decided"]]
    print("total    " + " ".join(f"{s}={total[s]}" for s in SEVERITIES))

    many = sorted((k for k in by_key if len(by_key[k]) >= args.many), key=lambda k: -len(by_key[k]))
    print(f"\nWrong in {args.many} or more languages: look at the English and its comment first")
    for key in many:
        found = by_key[key]
        high = sum(f["severity"] == "high" for _, f in found)
        print(f"  {len(found):2} languages, {high} high  {key} {one_line(found[0][1]['source'])!r}: {found[0][1]['reason'][:120]}")
    print("\nWritten by a named translator, or covered by a recorded decision: ask, don't apply")
    for code, f in asked:
        why = "; ".join(f["decided"]) or "named translator"
        print(f"  {code} {f['context']}: «{one_line(f['current'])}» > «{one_line(f['suggested'])}» [{why}]")


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    commands = parser.add_subparsers(dest="command", required=True)
    for name in ("list", "make"):
        command = commands.add_parser(name)
        command.add_argument("--since", required=True, help="a commit, tag or branch to compare the English with")
    command.add_argument("--out", type=Path, required=True)
    command.add_argument("--lang", nargs="+", help="codes as in translations/guidance; all of them if left out")
    command.add_argument("--keys", nargs="+", help="these strings, whether or not they changed")
    command = commands.add_parser("collect")
    command.add_argument("--out", type=Path, required=True)
    command.add_argument("--many", type=int, default=MANY)
    args = parser.parse_args()
    if args.command == "list":
        keys = changed(args.since)
        english = sync.parse(ROOT / ENGLISH)
        for key, kind in keys.items():
            print(f"{kind:8} {key} | {one_line(english[key]['value'])}")
        print(f"{len(keys)} strings: " + ", ".join(f"{n} {k}" for k, n in Counter(keys.values()).items()))
    else:
        {"make": make, "collect": collect}[args.command](args)


if __name__ == "__main__":
    main()
