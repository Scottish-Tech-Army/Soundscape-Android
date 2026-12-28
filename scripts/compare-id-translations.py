#!/usr/bin/env python3
"""
Compare our osm_* translations with the ones volunteers wrote for iD, OpenStreetMap's editor.

iD's names come from people, not from a language model, so a string that disagrees with them is
worth a second look. A difference isn't an error: iD names a feature for mappers, in its own
style, and some of its translations are wrong. Use the output as a shortlist for a review, never
as text to copy in unchecked.

    scripts/compare-id-translations.py                      # counts for every language
    scripts/compare-id-translations.py --lang de fr         # the shortlist for some languages
    scripts/compare-id-translations.py --lang de --all      # and the mild differences
    scripts/compare-id-translations.py --out-dir DIR        # <code>-id.json for every language
    scripts/compare-id-translations.py --by-key             # the strings most languages differ on

A string that differs in most languages points to the English: a label or comment that says the
wrong thing sends every translation the same way.

Strings are matched by the tag at the start of their English comment in values/strings.xml, such
as "OpenStreetMap shop=gas." or "OpenStreetMap leisure=pitch + sport=tennis.", so a comment must
name the right tag. A string whose comment names no tag is left out.

Each string is one of:
    agrees   our text is iD's name or one of its search terms
    similar  the two share a word, or most of one
    differs  they have nothing in common: the shortlist

The data is the npm package @openstreetmap/id-tagging-schema (ISC licence). It is downloaded to
the system's temporary directory once per version, and read without being unpacked.
"""
import argparse
import json
import re
import sys
import tarfile
import tempfile
import unicodedata
import urllib.request
from collections import Counter
from pathlib import Path
from typing import Any, Optional

RES = Path(__file__).resolve().parent.parent / "shared/src/commonMain/composeResources"
DEFAULT_VERSION = "7.4.0"
PACKAGE_URL = ("https://registry.npmjs.org/@openstreetmap/id-tagging-schema/-/"
               "id-tagging-schema-{version}.tgz")

# Our language code -> values-* suffix, where they differ (as in strings_sync.py)
VALUES_DIR = {"en_GB": "en-rGB", "fr_CA": "fr-rCA", "pt_BR": "pt-rBR",
              "zh_Hans": "zh-rCN", "nb_NO": "nb", "id": "in"}
CODE_FOR_DIR = {v: k for k, v in VALUES_DIR.items()}
# Our language code -> iD's codes, best first, where they differ
ID_CODES = {"en_GB": ["en-GB"], "fr_CA": ["fr"], "pt_BR": ["pt-BR"], "zh_Hans": ["zh-CN", "zh"],
            "nb_NO": ["nb", "no"], "fa": ["fa", "fa-IR"], "ar": ["ar", "ar-AA"],
            "nl": ["nl", "nl-NL"]}

STRING_RE = re.compile(r'<string name="(osm_[^"]+)"[^>]*>(.*?)</string>', re.S)
COMMENT_RE = re.compile(
    r'<!--\s*OpenStreetMap ((?:[\w:]+=[^\s+]+?)(?: \+ [\w:]+=[^\s+]+?)*)\.\s(?:(?!-->).)*-->\s*'
    r'<string name="(osm_[^"]+)"', re.S)
GRAMMAR_MARKER_RE = re.compile(r"\{\w+:([^}]*)\}")


def load_package(version: str) -> tarfile.TarFile:
    path = Path(tempfile.gettempdir()) / f"id-tagging-schema-{version}.tgz"
    if not path.exists():
        partial = path.with_suffix(".part")
        with urllib.request.urlopen(PACKAGE_URL.format(version=version), timeout=60) as response:
            partial.write_bytes(response.read())
        partial.rename(path)
    return tarfile.open(path)


def read_json(package: tarfile.TarFile, name: str) -> Any:
    try:
        member = package.extractfile(f"package/dist/{name}")
    except KeyError:
        return {}
    return json.load(member) if member else {}


def strings(suffix: str) -> dict[str, str]:
    text = (RES / f"values{suffix}" / "strings.xml").read_text()
    return {k: v.replace("&amp;", "&") for k, v in STRING_RE.findall(text)}


def string_tags() -> dict[str, dict[str, str]]:
    text = (RES / "values/strings.xml").read_text()
    found = {key: dict(t.split("=", 1) for t in tags.split(" + "))
             for tags, key in COMMENT_RE.findall(text)}
    # shop=* and the like are our catch-alls. iD's preset for the bare key means something else.
    return {key: tags for key, tags in found.items() if "*" not in tags.values()}


def presets_by_tags(presets: dict[str, Any]) -> dict[frozenset, str]:
    """The preset for each exact set of tags. The shortest id wins: it is the general one."""
    found: dict[frozenset, str] = {}
    for preset_id in sorted(presets, key=len):
        if "locationSet" in presets[preset_id] and presets[preset_id].get("searchable") is False:
            continue
        found.setdefault(frozenset(presets[preset_id].get("tags", {}).items()), preset_id)
    return found


def normalise(text: str) -> str:
    text = GRAMMAR_MARKER_RE.sub(r"\1", text)
    text = unicodedata.normalize("NFKC", text).casefold()
    return re.sub(r"\s+", " ", re.sub(r"[^\w\s]", " ", text)).strip()


def is_unspaced(text: str) -> bool:
    """Chinese, Japanese and Thai don't put spaces between words."""
    return bool(re.search(r"[\u0e00-\u0e7f\u3040-\u30ff\u4e00-\u9fff]", text))


def share_a_word(ours: str, theirs: str) -> bool:
    if is_unspaced(ours) or is_unspaced(theirs):
        a, b = ours.replace(" ", ""), theirs.replace(" ", "")
        pairs = {a[i:i + 2] for i in range(len(a) - 1)}
        return a in b or b in a or any(p in b for p in pairs)
    for a in ours.split():
        for b in theirs.split():
            if min(len(a), len(b)) < 3:
                continue
            # The same beginning allows for inflection. One inside the other allows for compounds.
            common = next((i for i, (x, y) in enumerate(zip(a, b)) if x != y), min(len(a), len(b)))
            if common >= max(3, 0.6 * min(len(a), len(b))):
                return True
            if min(len(a), len(b)) >= 4 and (a in b or b in a):
                return True
    return False


def classify(ours: str, name: str, terms: list[str]) -> str:
    mine = normalise(ours)
    if mine in {normalise(t) for t in [name, *terms]}:
        return "agrees"
    return "similar" if any(share_a_word(mine, normalise(t)) for t in [name, *terms]) else "differs"


def id_names(package: tarfile.TarFile, code: str) -> dict[str, dict[str, Any]]:
    merged: dict[str, dict[str, Any]] = {}
    for id_code in reversed(ID_CODES.get(code, [code])):
        data = read_json(package, f"translations/{id_code}.json").get(id_code, {})
        for preset_id, entry in data.get("presets", {}).get("presets", {}).items():
            if entry.get("name"):
                merged[preset_id] = entry
    return merged


def terms_of(entry: dict[str, Any]) -> list[str]:
    result: list[str] = []
    for field in ("terms", "aliases"):
        value = entry.get(field) or []
        result += re.split(r"[,\n]", value) if isinstance(value, str) else value
    return [t.strip() for t in result if t.strip()]


def compare(package: tarfile.TarFile, code: str, tags: dict[str, dict[str, str]],
            by_tags: dict[frozenset, str], english: dict[str, str],
            english_names: dict[str, dict[str, Any]]) -> list[dict[str, Any]]:
    ours = strings("-" + VALUES_DIR.get(code, code))
    names = id_names(package, code)
    rows = []
    for key, wanted in tags.items():
        preset_id: Optional[str] = by_tags.get(frozenset(wanted.items()))
        entry = names.get(preset_id) if preset_id else None
        if key not in ours or not entry:
            continue
        english_name = english_names.get(preset_id, {}).get("name", "")
        # A name left in English is an untranslated one, not a translator's choice
        if code != "en_GB" and entry["name"] == english_name:
            continue
        terms = terms_of(entry)
        rows.append({
            "context": key, "tags": " + ".join(f"{k}={v}" for k, v in wanted.items()),
            "source": english[key], "current": ours[key],
            "id_name": entry["name"], "id_terms": terms, "id_english": english_name,
            "result": classify(ours[key], entry["name"], terms),
        })
    return rows


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__,
                                     formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--lang", nargs="+", help="language codes, as in translations/guidance")
    parser.add_argument("--all", action="store_true", help="list 'similar' strings as well")
    parser.add_argument("--out-dir", type=Path, help="write <code>-id.json with every comparison")
    parser.add_argument("--by-key", action="store_true",
                        help="list the strings that differ in at least a third of the languages")
    parser.add_argument("--version", default=DEFAULT_VERSION, help="version of the iD schema")
    args = parser.parse_args()

    known = sorted(CODE_FOR_DIR.get(p.name[7:], p.name[7:]) for p in RES.glob("values-*"))
    codes = args.lang or known
    unknown = set(codes) - set(known)
    if unknown:
        sys.exit(f"Unknown language: {', '.join(sorted(unknown))}")

    package = load_package(args.version)
    english, english_names, tags = strings(""), id_names(package, "en"), string_tags()
    by_tags = presets_by_tags(read_json(package, "presets.json"))
    matched = sum(frozenset(t.items()) in by_tags for t in tags.values())
    print(f"{len(tags)} strings name a tag, {matched} of them have an iD preset")
    if args.out_dir:
        args.out_dir.mkdir(parents=True, exist_ok=True)

    differs: Counter[str] = Counter()
    compared: Counter[str] = Counter()
    for code in codes:
        rows = compare(package, code, tags, by_tags, english, english_names)
        count = {r: sum(row["result"] == r for row in rows)
                 for r in ("agrees", "similar", "differs")}
        print(f"{code:8} compared={len(rows):4}  agrees={count['agrees']:4}  "
              f"similar={count['similar']:4}  differs={count['differs']:4}")
        compared.update(row["context"] for row in rows)
        differs.update(row["context"] for row in rows if row["result"] == "differs")
        if args.out_dir:
            (args.out_dir / f"{code}-id.json").write_text(
                json.dumps(rows, ensure_ascii=False, indent=1) + "\n")
        if args.lang:
            for row in rows:
                if row["result"] == "differs" or (args.all and row["result"] == "similar"):
                    print(f"  {row['context']} [{row['tags']}] {row['source']!r}: "
                          f"ours {row['current']!r}, iD {row['id_name']!r}")

    if args.by_key:
        print("\nStrings that differ in at least a third of the languages compared:")
        for key, n in sorted(differs.items(), key=lambda kv: -kv[1] / compared[kv[0]]):
            if compared[key] >= 5 and n * 3 >= compared[key]:
                preset_id = by_tags[frozenset(tags[key].items())]
                print(f"  {n:2}/{compared[key]:2}  {key} "
                      f"[{' + '.join(f'{k}={v}' for k, v in tags[key].items())}] "
                      f"{english[key]!r}, iD {english_names[preset_id]['name']!r}")


if __name__ == "__main__":
    main()
