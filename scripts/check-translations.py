#!/usr/bin/env python3
"""
Look for faults that keep coming back in translations. It reads files only, and takes seconds.

    scripts/check-translations.py                 # a count for each language, then the findings
    scripts/check-translations.py --lang nl pl    # only these (values-* qualifiers)
    scripts/check-translations.py --check terms   # only one kind

The kinds:
    quotes   help text that quotes a label, such as *Detailed*, but not as the app now shows it
    same     one English text translated in different ways
    shared   two features with one name, where hardly any other language does that
    avoid    a word that a recorded decision rules out
    terms    an agreed term that is missing where the English uses it

What to look for, and what has been accepted, is in translations/checks.json. A finding is a
reason to look, not proof of a fault: fix the string, or accept it there and say why.
Exits with 1 if there are findings.
"""
import argparse
import json
import re
import sys
import xml.etree.ElementTree as ET
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "shared/src/commonMain/composeResources"
KINDS = ["quotes", "same", "shared", "avoid", "terms"]
# This many languages sharing a name for two features makes them synonyms and not a mistake
SYNONYM = 4


def read(folder):
    """{name: text}, with the forms of a plural joined"""
    texts = {}
    for node in ET.parse(RES / folder / "strings.xml").getroot():
        if node.tag in ("string", "plurals"):
            texts[node.get("name")] = re.sub(r"[\s\u00a0\u202f]+", " ", " | ".join(
                "".join(n.itertext()) for n in (node if node.tag == "plurals" else [node]))).strip()
    return texts


def unused_features():
    """The map features that the English comments say no current map tag produces"""
    source = (RES / "values/strings.xml").read_text()
    return set(re.findall(r'<!-- No current OpenStreetMap tag(?:(?!-->).)*-->\s*<string name="(\w+)"', source, re.S))


def find_quotes(english, languages, rules):
    labels = defaultdict(list)
    for name, text in english.items():
        if len(text) < 60 and "%" not in text:
            labels[text.lower()].append(name)
    quoted = [(name, quote, labels[quote.strip(" .,").lower()])
              for name, text in english.items()
              for quote in re.findall(r"[“‘*]([^”’*\n]{2,60})[”’*]", text)
              if quote.strip(" .,").lower() in labels]
    for lang, texts in languages.items():
        for name, quote, sources in quoted:
            shown = {texts[s] for s in sources if s in texts}
            if name in texts and shown and not any(s.lower() in texts[name].lower() for s in shown):
                yield lang, name, f"quotes “{quote}”, which the app shows as {' or '.join(sorted(shown))}"


def find_same(english, languages, rules):
    groups, unused = defaultdict(list), unused_features()
    for name, text in english.items():
        if text not in rules["different_meanings"] and name not in unused:
            groups[text].append(name)
    for lang, texts in languages.items():
        for text, names in groups.items():
            found = {n: texts[n] for n in names if n in texts}
            if len(set(found.values())) > 1:
                yield lang, names[0], f"“{text}” is " + ", ".join(f"{t} ({n})" for n, t in found.items())


def find_shared(english, languages, rules):
    pairs, unused = defaultdict(list), unused_features()
    synonyms = {tuple(sorted(pair)) for pair in rules["synonyms"]}
    for lang, texts in languages.items():
        names = defaultdict(dict)
        for name, text in texts.items():
            if name.startswith("osm_") and name in english and name not in unused and "%" not in text:
                names[text.lower()].setdefault(english[name].lower(), name)
        for text, features in names.items():
            features = sorted(features.items())
            for i, (a, name_a) in enumerate(features):
                for b, name_b in features[i + 1:]:
                    pairs[a, b].append((lang, name_a, name_b, texts[name_a]))
    for (a, b), found in pairs.items():
        if len(found) < SYNONYM and (a, b) not in synonyms:
            for lang, name_a, name_b, text in found:
                yield lang, name_a, f"{text} is both “{a}” and “{b}” ({name_b})"


def find_avoid(english, languages, rules):
    for lang, entries in rules["avoid"].items():
        for entry in entries:
            for name, text in languages.get(lang, {}).items():
                match = re.search(entry["pattern"], text, re.I)
                if match:
                    yield lang, name, f"has {match[0]}: {entry['why']}"


def find_terms(english, languages, rules):
    for lang, terms in rules["terms"].items():
        for term, pattern in terms.items():
            for name, text in english.items():
                if name.startswith("osm_"):
                    continue  # A trail marker isn't the app's Marker
                if re.search(rf"\b{term}s?\b", text, re.I) and name in languages.get(lang, {}):
                    if not re.search(pattern, languages[lang][name], re.I):
                        yield lang, name, f"“{term}” isn't {pattern}: {languages[lang][name][:90]}"


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--lang", nargs="+")
    parser.add_argument("--check", nargs="+", choices=KINDS, default=KINDS)
    args = parser.parse_args()

    rules = json.loads((ROOT / "translations/checks.json").read_text())
    english = read("values")
    languages = {p.parent.name[7:]: read(p.parent.name) for p in sorted(RES.glob("values-*/strings.xml"))}
    named = set(args.lang or []) | {l for k in ("avoid", "terms", "accepted") for l in rules[k]}
    if named - languages.keys():
        sys.exit(f"No such language: {' '.join(sorted(named - languages.keys()))}")

    findings, unused = [], {(l, k, n) for l, kinds in rules["accepted"].items() for k in kinds for n in kinds[k]}
    # Every language is read whatever --lang says, because `shared` compares them
    for kind in args.check:
        for lang, name, text in globals()[f"find_{kind}"](english, languages, rules):
            if name in rules["accepted"].get(lang, {}).get(kind, {}):
                unused.discard((lang, kind, name))
            elif not args.lang or lang in args.lang:
                findings.append((lang, kind, name, text))

    for lang in sorted({f[0] for f in findings}):
        print(f"\n{lang}: {dict(Counter(f[1] for f in findings if f[0] == lang))}")
        for _, kind, name, text in sorted(f for f in findings if f[0] == lang):
            print(f"  {kind:7}{name}: {text}")
    for lang, kind, name in sorted(unused):
        if kind in args.check:
            print(f"\naccepted in checks.json, but no longer found: {lang} {kind} {name}")
    print(f"\n{len(findings)} findings in {len({f[0] for f in findings})} of {len(args.lang or languages)} languages")
    return bool(findings)


if __name__ == "__main__":
    sys.exit(main())
