#!/usr/bin/env python3
"""
What the farm's phones have said that nobody has read yet.

The farm writes what the app says in each of speech_languages to speech/<language>.jsonl, one
line for each new thing said (see Worker.collect_speech in farm.py). This writes the lines
added since the last time, as a sheet for each language with nothing but the text, for a
speaker or a fresh AI reader who hasn't seen the English:

    test-farm/speech_new.py OUT_DIR             # writes OUT_DIR/<language>.txt, and says how many
    test-farm/speech_new.py OUT_DIR --mark      # counts what the last sheets held as read

English is left out: it is what the phones speak between rounds.
"""
import argparse
import json
import os

SPEECH_DIR = os.path.join(os.path.dirname(os.path.abspath(__file__)), "speech")


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("out")
    parser.add_argument("--speech", default=SPEECH_DIR, help="the farm's speech folder")
    parser.add_argument("--mark", action="store_true", help="count what is written as read")
    args = parser.parse_args()
    os.makedirs(args.out, exist_ok=True)
    for name in sorted(os.listdir(args.speech)) if os.path.isdir(args.speech) else []:
        language, ext = os.path.splitext(name)
        if ext != ".jsonl" or language == "en":
            continue
        with open(os.path.join(args.speech, name), encoding="utf-8") as f:
            texts = [json.loads(line)["text"] for line in f if line.strip()]
        read_path = os.path.join(args.speech, f"{language}.read")
        sheet_path = os.path.join(args.speech, f"{language}.sheet")
        if args.mark:
            # Only what the last sheet held: the farm may have added lines since
            if os.path.exists(sheet_path):
                os.replace(sheet_path, read_path)
            continue
        read = int(open(read_path).read() or 0) if os.path.exists(read_path) else 0
        new = texts[read:]
        sheet = os.path.join(args.out, f"{language}.txt")
        if new:
            with open(sheet, "w", encoding="utf-8") as f:
                f.write("\n".join(new) + "\n")
            with open(sheet_path, "w") as f:
                f.write(str(len(texts)))
            print(f"{language}: {len(new)} new of {len(texts)}")
        elif os.path.exists(sheet):
            os.remove(sheet)

if __name__ == "__main__":
    main()
