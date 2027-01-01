#!/usr/bin/env python3
"""Hear how a phone says Soundscape's callouts, and write down what was heard.

A callout that reads well can still be spoken badly: a decimal mark the voice drops, a letter
it names, two sentences run together. This has a phone's own speech engine say each callout
to a file, then a speech recogniser (Whisper) on this PC write down what it hears. Comparing
that with the text shows what a listener gets. Nothing is played aloud.

It needs no AI and can be left to run overnight. It carries on where it stopped.

    scripts/render-callouts.py --run                    # the callouts, if they are out of date
    scripts/callout-audio.py engines --serial SERIAL    # the phone's engines
    scripts/callout-audio.py run --serial SERIAL        # speak and hear every language
    scripts/callout-audio.py run --serial SERIAL --lang ar fa --proxy
    scripts/callout-audio.py report --lang ar           # the callouts heard least like their text

    speak    only make the recordings (needs the phone)
    hear     only transcribe recordings that have none yet (needs no phone)
    sheet    for the callout-review skill: what was heard for each numbered callout

A quick test, a few minutes for all languages: the dozen callouts that voices are known to
get wrong (decimal distances, units, clock and degree directions, road numbers, brackets, "&"
and "/"). Each decimal is also spoken with its mark taken out and with a space in its place:
a voice that says one of those exactly as it says the callout is not speaking the mark.

    scripts/callout-audio.py run --serial SERIAL --proxy --targeted
    scripts/callout-audio.py targeted

Languages are named as in values-<qualifier>, such as pt-rBR. Results are kept in
app/build/test-output/callout-audio/<engine>/<qualifier>/: one WAV per callout, spoken.jsonl
and heard.jsonl. A callout whose text has not changed is not spoken or transcribed again.

The phone: any Android phone on adb. The helper in test-farm/tts-probe is built, installed
and removed again. --engine names a speech engine (default: the phone's own default). Most of
Google's voices are not on the phone and are spoken over the network: with --proxy the phone
reaches it through this PC over USB, for as long as the script runs, and the phone's proxy
setting is put back afterwards.

The recogniser: faster-whisper and ffmpeg. Set it up once with

    python3 -m venv ~/.cache/soundscape-asr
    ~/.cache/soundscape-asr/bin/pip install faster-whisper

and this script finds it there. The first run downloads the model (1.5 GB for "medium").
A language has about 490 different callouts and takes about 20 minutes, nearly all of it
transcribing, so all 47 take about 15 hours. For one night, name some with --lang, or give
--per-kind 2 to leave out callouts that differ only in a name or a number (about a quarter
fewer). More --workers than 4 did not make it faster on a 32-core PC.

The recogniser makes mistakes of its own, most of all with street names, so one odd line
means little. Look for what repeats: a number or a symbol that is never heard, a word
always heard as another.
"""
import argparse
import base64
import difflib
import hashlib
import json
import os
import re
import signal
import socket
import subprocess
import sys
import time
import unicodedata
from concurrent.futures import ProcessPoolExecutor, ThreadPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
CALLOUTS = ROOT / "app/build/test-output" / (
    "callouts-local" if os.environ.get("CALLOUT_LOCAL_NAMES") else "callouts")
OUT = ROOT / "app/build/test-output/callout-audio"
PROBE_DIR = ROOT / "test-farm/tts-probe"
PROBE = "org.scottishtecharmy.ttsprobe"
URI = f"content://{PROBE}"
ASR_PYTHON = Path.home() / ".cache/soundscape-asr/bin/python"
PROXY_PORT = 8118
BATCH = 20  # callouts spoken for each command sent to the phone

# Where the qualifier alone would let the engine choose a country
LOCALES = {"en": "en-US", "pt": "pt-PT", "es": "es-ES", "fr": "fr-FR", "id": "id-ID", "nb": "nb-NO"}
WHISPER = {"nb": "no", "id": "id"}


def locale(q):
    return LOCALES.get(q) or q.replace("-r", "-")


def whisper_language(q):
    base = q.split("-")[0]
    return WHISPER.get(base, base)


def languages(args):
    found = sorted(p.stem for p in CALLOUTS.glob("*.json"))
    if not found:
        sys.exit("No callouts: run scripts/render-callouts.py --run first")
    if not args.lang:
        return found
    missing = [q for q in args.lang if q not in found]
    if missing:
        sys.exit(f"No callouts for {', '.join(missing)}: run scripts/render-callouts.py --run --lang ...")
    return args.lang


def callouts(q, per_kind=0):
    """
    The texts to speak, each once, in the order of the journeys. Bare map names are left out.
    With per_kind, at most that many for each combination of strings: the rest differ only in
    the names and numbers filled in.
    """
    seen, texts, kinds = set(), [], {}
    for line in json.loads((CALLOUTS / f"{q}.json").read_text(encoding="utf-8")):
        text = line["text"].strip()
        if not line["strings"] or not text or text in seen:
            continue
        kind = tuple(sorted(line["strings"]))
        kinds[kind] = kinds.get(kind, 0) + 1
        if per_kind and kinds[kind] > per_kind:
            continue
        seen.add(text)
        texts.append(text)
    return texts


# A quick test of the text that voices are known to get wrong, as (what it tests, the id of a
# callout in the replay). The same callouts are used in every language.
TARGETS = [
    ("decimal km", "milngavie-precinct/100-nearby-markers/0"),
    ("decimal km, beacon", "milngavie-precinct/100-beacon-metric/0"),
    ("decimal miles", "milngavie-precinct/100-beacon-imperial/0"),
    ("decimal after a join", "motorway/98/0"),
    ("slash and decimal", "train/200-around-me-Compass/0"),
    ("metres", "milngavie-precinct/7/0"),
    ("clock", "milngavie-precinct/100-around-me-ClockFace/0"),
    ("degrees", "milngavie-precinct/100-around-me-Degrees/0"),
    ("road ref", "motorway/6/0"),
    ("ref and brackets", "train/276/0"),
    ("junction number", "motorway/29/0"),
    ("bound stop", "moor-road/360/0"),
    ("ampersand", "milngavie-precinct/69/2"),
    # What a screen reader is given for a distance or a size on screen: the mark as a word
    ("screen reader km", "screen-reader/km"),
    ("screen reader miles", "screen-reader/miles"),
    ("screen reader size", "screen-reader/size"),
]
DECIMAL = re.compile(r"(?<=\d)[.,٫](?=\d)")


def targets(q):
    """[(what it tests, text)] for this language"""
    by_id = {line["id"]: line["text"].strip()
             for line in json.loads((CALLOUTS / f"{q}.json").read_text(encoding="utf-8"))}
    return [(label, by_id[i]) for label, i in TARGETS if by_id.get(i)]


def controls(text):
    """
    The same text with its decimal mark taken out and with a space in its place. A voice that
    says either of these exactly as it says the text is not speaking the mark.
    """
    if not DECIMAL.search(text):
        return {}
    return {"mark removed": DECIMAL.sub("", text), "space for the mark": DECIMAL.sub(" ", text)}


def targeted_texts(q):
    texts = []
    for _, text in targets(q):
        for t in [text, *controls(text).values()]:
            if t not in texts:
                texts.append(t)
    return texts


def key(text):
    return hashlib.sha1(text.encode("utf-8")).hexdigest()[:16]


def read_jsonl(path):
    rows = {}
    if path.exists():
        for line in path.read_text(encoding="utf-8").splitlines():
            if line.strip():
                row = json.loads(line)
                rows[row["key"]] = row
    return rows


def append_jsonl(path, row):
    with path.open("a", encoding="utf-8") as f:
        f.write(json.dumps(row, ensure_ascii=False) + "\n")


def engine_dirs(args):
    """The engines that have results, or the one that was asked for."""
    if getattr(args, "engine", None):
        return [OUT / args.engine]
    return sorted(p for p in OUT.glob("*") if p.is_dir())


# ---------------------------------------------------------------------------------------------
# The phone

class Phone:
    def __init__(self, serial):
        self.serial = serial
        self.installed_here = False
        self.old_proxy = None
        self.proxy_set = False

    def adb(self, *args, timeout=120, binary=False, stdin=None):
        out = subprocess.run(["adb", "-s", self.serial, *args], capture_output=True,
                             timeout=timeout, input=stdin)
        return out.stdout if binary else (out.stdout + out.stderr).decode("utf-8", "replace").strip()

    def shell(self, command, **kw):
        return self.adb("shell", command, **kw)

    def call(self, method, timeout=120, **extras):
        words = " ".join(f"--extra {k}:s:{v}" for k, v in extras.items() if v)
        answer = self.shell(f"content call --uri {URI} --method {method} {words}", timeout=timeout)
        found = re.search(r"result=(.*)\}\]\s*$", answer, re.S)
        return found.group(1) if found else f"failed: {answer[:200]}"

    def install(self):
        apk = PROBE_DIR / "build/tts-probe.apk"
        sources = [p for p in PROBE_DIR.rglob("*") if p.is_file() and "build" not in p.parts]
        if not apk.exists() or apk.stat().st_mtime < max(p.stat().st_mtime for p in sources):
            subprocess.run([str(PROBE_DIR / "build.sh")], check=True)
        self.installed_here = PROBE not in self.shell(f"pm list packages {PROBE}")
        answer = self.adb("install", "-r", str(apk))
        if "Success" not in answer:
            sys.exit(f"Couldn't install the TTS probe: {answer}")

    def start_proxy(self):
        """Network for the phone through this PC, as the test farm does for map downloads."""
        with socket.socket() as s:
            listening = s.connect_ex(("127.0.0.1", PROXY_PORT)) == 0
        if not listening:
            sys.path.insert(0, str(ROOT / "test-farm"))
            import usb_proxy
            usb_proxy.start(PROXY_PORT)
        self.old_proxy = self.shell("settings get global http_proxy")
        self.adb("reverse", f"tcp:{PROXY_PORT}", f"tcp:{PROXY_PORT}")
        self.shell(f"settings put global http_proxy 127.0.0.1:{PROXY_PORT}")
        self.proxy_set = True
        time.sleep(2)

    def tidy(self):
        if self.proxy_set:
            old = self.old_proxy if self.old_proxy and self.old_proxy != "null" else ":0"
            self.shell(f"settings put global http_proxy {old}")
            self.adb("reverse", "--remove", f"tcp:{PROXY_PORT}")
            self.proxy_set = False
        if self.installed_here:
            self.adb("uninstall", PROBE)
            self.installed_here = False


def default_engine(phone):
    answer = phone.call("engines")
    found = re.match(r"default=(\S+)", answer)
    if not found:
        sys.exit(f"Couldn't ask the phone for its speech engines: {answer}")
    return found.group(1), [e.strip() for e in answer.split("|")[1:]]


def speak(args, phone, engine, q):
    folder = OUT / engine / q
    folder.mkdir(parents=True, exist_ok=True)
    done = read_jsonl(folder / "spoken.jsonl")
    todo = [t for t in (args.text or (targeted_texts(q) if args.targeted else callouts(q, args.per_kind)))
            if key(t) not in done or not (folder / f"{key(t)}.wav").exists()]
    if args.limit:
        todo = todo[:args.limit]
    if not todo:
        print(f"{q}: nothing new to speak", flush=True)
        return
    available = phone.call("voices", engine=engine, lang=locale(q))
    if not available.startswith("available=") or available.split()[0].split("=")[1].startswith("-"):
        print(f"{q}: {engine} has no voice for {locale(q)} ({available[:60]})", flush=True)
        return
    print(f"{q}: speaking {len(todo)} callouts", flush=True)
    # Many at a time: each command to the phone takes over a second before any speech
    failures = 0
    for start in range(0, len(todo), BATCH):
        batch = {key(t): t for t in todo[start:start + BATCH]}
        # Now and then the phone says that it spoke them all and hands back nothing, so what
        # has no answer is asked for again before it counts as a failure
        for attempt in range(3):
            lines = "".join(f"{k}\t{base64.b64encode(t.encode('utf-8')).decode('ascii')}\n"
                            for k, t in batch.items())
            phone.adb("shell", f"content write --uri {URI}/batch.in", stdin=lines.encode("ascii"))
            answer = phone.call("batch", timeout=90 * len(batch), engine=engine, lang=locale(q),
                                **{"in": "batch.in", "out": "batch.out"})
            voice = re.search(r"voice=(\S+)", answer)
            data = phone.adb("shell", f"content read --uri {URI}/batch.out", binary=True) \
                if answer.startswith("spoken=") else b""
            at = 0
            while at < len(data):
                end = data.find(b"\n", at)
                if end < 0:
                    break
                try:
                    k, size, outcome = data[at:end].decode("ascii").split(" ")
                    at = end + 1 + int(size)
                except ValueError:  # not an answer: the rest can't be read
                    break
                if k not in batch or at > len(data):  # left from an earlier command, or cut short
                    continue
                if int(size) > 44:
                    (folder / f"{k}.wav").write_bytes(data[end + 1:at])
                    append_jsonl(folder / "spoken.jsonl",
                                 {"key": k, "text": batch[k], "voice": voice.group(1) if voice else None})
                    failures = 0
                    batch.pop(k)
                else:
                    failures += 1
                    print(f"{q}: not spoken ({outcome}): {batch.pop(k)[:60]}", flush=True)
            if not batch:
                break
            print(f"{q}: no answer for {len(batch)} callouts, asking again ({answer[:80]})", flush=True)
            time.sleep(3)
        if batch:  # the phone gave no answer for these
            failures += len(batch)
            print(f"{q}: no answer for {len(batch)} callouts ({answer[:80]})", flush=True)
        if failures >= 5:
            print(f"{q}: five in a row failed, leaving this language. "
                  f"A voice that isn't on the phone needs the network: try --proxy.", flush=True)
            return
        print(f"{q}: {min(start + BATCH, len(todo))} of {len(todo)}", flush=True)


# ---------------------------------------------------------------------------------------------
# The recogniser

def ensure_recogniser():
    try:
        import faster_whisper  # noqa: F401
        import numpy  # noqa: F401
    except ImportError:
        if ASR_PYTHON.exists() and Path(sys.executable) != ASR_PYTHON:
            os.execv(str(ASR_PYTHON), [str(ASR_PYTHON), *sys.argv])
        sys.exit("The recogniser isn't installed. Set it up once with:\n"
                 "    python3 -m venv ~/.cache/soundscape-asr\n"
                 "    ~/.cache/soundscape-asr/bin/pip install faster-whisper")


def pcm(wav):
    import numpy
    raw = subprocess.run(["ffmpeg", "-v", "error", "-i", str(wav), "-f", "s16le", "-ac", "1",
                          "-ar", "16000", "-"], capture_output=True).stdout
    return numpy.frombuffer(raw, numpy.int16).astype(numpy.float32) / 32768


def pauses(samples):
    """[start, length] in seconds of each silence of 0.15 s or more inside the speech"""
    import numpy
    step = 160  # 10 ms
    frames = len(samples) // step
    if not frames:
        return []
    level = numpy.abs(samples[:frames * step]).reshape(frames, step).max(axis=1)
    quiet = level < 0.01
    found, start = [], None
    for i, q in enumerate(quiet):
        if q and start is None:
            start = i
        elif not q and start is not None:
            if start > 0 and i - start >= 15:
                found.append([round(start / 100, 2), round((i - start) / 100, 2)])
            start = None
    return found


_model = None


def cuda_libraries():
    """The CUDA libraries that pip put beside the recogniser (nvidia-cublas-cu12 and
    nvidia-cudnn-cu12), loaded by hand because they aren't on the library path"""
    import ctypes
    import site
    found = []
    for packages in site.getsitepackages():
        for library in sorted(Path(packages).glob("nvidia/*/lib/*.so*")):
            try:
                ctypes.CDLL(str(library), mode=ctypes.RTLD_GLOBAL)
                found.append(library.name)
            except OSError:
                pass
    return found


def graphics_card():
    """Whether there is an NVIDIA card that the recogniser can use"""
    try:
        cuda_libraries()
        import ctranslate2
        return ctranslate2.get_cuda_device_count() > 0
    except Exception:
        return False


def transcribe(job):
    """Run in a worker process: one language's recordings"""
    global _model, _no_digits
    folder, language, keys, model, threads, device = job
    from faster_whisper import WhisperModel
    if _model is None:
        if device == "cuda":
            cuda_libraries()
            _model = WhisperModel(model, device="cuda", compute_type="float16")
        else:
            _model = WhisperModel(model, device="cpu", compute_type="int8", cpu_threads=threads)
        # Without the tokens that have a digit in them, the recogniser has to write a number
        # as the words it heard, which shows the language it was said in and whether it was
        # "one" or "first"
        tokens = _model.hf_tokenizer
        _no_digits = [-1] + [i for i in range(tokens.token_to_id("<|endoftext|>"))
                             if any(c.isdigit() for c in tokens.decode([i]))]
    folder = Path(folder)
    q = folder.name
    spoken, before = read_jsonl(folder / "spoken.jsonl"), read_jsonl(folder / "heard.jsonl")

    def listen(samples, **more):
        segments, _ = _model.transcribe(samples, language=language, beam_size=5,
                                        condition_on_previous_text=False, **more)
        return " ".join(s.text.strip() for s in segments)

    for k in keys:
        samples = pcm(folder / f"{k}.wav")
        row = before.get(k)
        if not row or row.get("model") != model or row.get("numbers") != "words":
            row = {"key": k, "heard": listen(samples, suppress_tokens=_no_digits),
                   "seconds": round(len(samples) / 16000, 2), "pauses": pauses(samples),
                   "model": model, "numbers": "words"}
        text = spoken.get(k, {}).get("text", "")
        if lost_script(text, row):
            # After an English name the recogniser sometimes writes the rest in Latin letters
            # too ("Bami Jai"). Shown some of the language first, it keeps to its script.
            again = listen(samples, suppress_tokens=_no_digits, initial_prompt=script_prompt(q))
            row["prompted"] = True
            if likeness(text, again, q) > likeness(text, row["heard"], q):
                row["latin"], row["heard"] = row["heard"], again
        if wants_digits(text, row, q):
            # Kept from writing digits, the recogniser sometimes gives up at a number and
            # writes "ca. ca." or nothing more. It is heard again with digits allowed.
            row["digits"] = listen(samples)
        append_jsonl(folder / "heard.jsonl", row)
    return len(keys)


def other_letters(text):
    """How many letters are not Latin ones"""
    import unicodedata
    return sum(c.isalpha() and "LATIN" not in unicodedata.name(c, "") for c in text)


def lost_script(text, row):
    """Whether text in another script was written down in Latin letters alone"""
    return other_letters(text) >= 4 and not other_letters(row["heard"]) and not row.get("prompted")


_prompts = {}


def script_prompt(q):
    """A few callouts of the language with no Latin letters or digits, to show its script"""
    if q not in _prompts:
        _prompts[q] = " ".join([t for t in callouts(q)
                                if len(t) > 15 and other_letters(t) == sum(c.isalpha() for c in t)
                                and not any(c.isdigit() for c in t)][:3])
    return _prompts[q]


def wants_digits(text, row, q):
    """Whether a callout with a number was heard so badly that it should be heard with digits"""
    return bool(NUMBER.search(text)) and "digits" not in row and likeness(text, row["heard"], q) < 0.8


def hear(args, engine, q):
    folder = OUT / engine / q
    spoken = read_jsonl(folder / "spoken.jsonl")
    heard = read_jsonl(folder / "heard.jsonl")
    wanted = {key(t) for _, t in targets(q)} if args.targeted else set(spoken)
    todo = [k for k in spoken if k in wanted and (k not in heard or heard[k]["model"] != args.model
                                               or heard[k].get("numbers") != "words"
                                               or lost_script(spoken[k]["text"], heard[k])
                                               or wants_digits(spoken[k]["text"], heard[k], q))
            and (folder / f"{k}.wav").exists()]
    if not todo:
        return
    print(f"{q}: transcribing {len(todo)} recordings", flush=True)
    device = args.device
    if device == "auto":
        device = "cuda" if graphics_card() else "cpu"
    # A graphics card takes the recordings one after another, faster than the processor's
    # cores take them side by side
    workers = 1 if device == "cuda" else max(1, min(args.workers, len(todo)))
    threads = max(1, (os.cpu_count() or 4) // workers)
    jobs = [(str(folder), whisper_language(q), todo[i::workers], args.model, threads, device)
            for i in range(workers)]
    started = time.time()
    import multiprocessing
    with ProcessPoolExecutor(workers, mp_context=multiprocessing.get_context("spawn")) as pool:
        list(pool.map(transcribe, jobs))
    print(f"{q}: heard {len(todo)} in {time.time() - started:.0f} s ({device})", flush=True)


# ---------------------------------------------------------------------------------------------
# Comparing

def plain(text):
    """Letters and digits only, lower case, for comparing by eye-independent content"""
    text = unicodedata.normalize("NFKC", text).casefold()
    return " ".join("".join(c if unicodedata.category(c)[0] in "LNM" else " " for c in text).split())


NUMBER = re.compile(r"\d+(?:[.,٫]\d+)*")
NUM2WORDS = {"en-rGB": "en", "fr-rCA": "fr", "pt-rBR": "pt_BR", "nb": "no"}
_mark_words = {}


def mark_word(q):
    """The language's word for the decimal mark, "point", from its strings"""
    if q not in _mark_words:
        word = None
        for folder in (f"values-{q}", "values"):
            strings = ROOT / "shared/src/commonMain/composeResources" / folder / "strings.xml"
            found = strings.exists() and re.search(
                r'name="number_decimal_separator_a11y">([^<]*)<', strings.read_text(encoding="utf-8"))
            if found:
                word = found.group(1).strip()
                break
        _mark_words[q] = word or "point"
    return _mark_words[q]


# The other forms a number is said in, as what num2words takes for each language. A voice
# rightly says "kahdensadan viidenkymmenen asteen" for "250 asteen", and that is no fault.
NUMBER_FORMS = {
    "fi": [{"case": case} for case in ("genitive", "partitive", "inessive", "elative", "illative",
                                       "adessive", "ablative", "allative", "essive", "translative")],
    "ru": [{"case": case, "gender": gender} for case in "ngdaip" for gender in "mfn"],
    "uk": [{"case": case, "gender": gender} for case in "ngdaip" for gender in "mfn"],
    "sr": [{"feminine": True}],
}


def spelled(text, q, heard=""):
    """
    The text with its numbers written as words, "1.2" as "one point two", or None if num2words
    isn't installed or doesn't know the language. The recogniser is kept from writing digits,
    so this is what a number should be heard as. Where a language declines its numbers, the
    form that was heard is the one written.
    """
    try:
        from num2words import num2words
    except ImportError:
        return None
    lang = NUM2WORDS.get(q, q)

    was_heard = plain(heard).replace(" ", "")

    def number(value):
        said = num2words(value, lang=lang)
        found = ""
        for form in NUMBER_FORMS.get(q, []) if was_heard else []:
            try:
                other = num2words(value, lang=lang, **form)
            except Exception:
                continue
            if len(other) > len(found) and plain(other).replace(" ", "") in was_heard:
                found = other
        return said if not found or plain(said).replace(" ", "") in was_heard else found

    def words(match):
        whole, *fraction = re.split(r"[.,٫]", match.group(0))
        said = [number(int(whole))]
        for digits in fraction:
            said += [mark_word(q), *(num2words(int(d), lang=lang) for d in digits)]
        return " " + " ".join(said) + " "
    try:
        return NUMBER.sub(words, text)
    except Exception:  # NotImplementedError for a language it lacks, and what its converters raise
        return None


NAME_REFERENCES = ("en", "fi", "tr", "ja")
_names = {}


def names_in(q):
    """
    {callout text: the words in it that are names from the map}. The journeys are the same in
    every language, so a word that is in the same callout in two unrelated languages was not
    translated: "Thornliebank" is a name, "Road" in the German callout is part of one.
    """
    if q not in _names:
        def by_id(lang):
            path = CALLOUTS / f"{lang}.json"
            if not path.exists():
                return {}
            return {line["id"]: set(plain(line["text"]).split())
                    for line in json.loads(path.read_text(encoding="utf-8"))}
        references = [by_id(lang) for lang in NAME_REFERENCES if lang != q]
        found = {}
        path = CALLOUTS / f"{q}.json"
        for line in json.loads(path.read_text(encoding="utf-8")) if path.exists() else []:
            words = set(plain(line["text"]).split())
            names = {w for w in words if not any(c.isdigit() for c in w)  # "M80" stays
                     and sum(w in r.get(line["id"], ()) for r in references) >= 2}
            found.setdefault(line["text"].strip(), set()).update(names)
        _names[q] = found
    return _names[q]


def likeness(text, heard, q=None, digits=None):
    """
    How alike the text and what was heard are, from 0 to 1, without regard to spaces.

    A number is compared as the words it should be heard as, so one that is dropped or misread
    counts; where those can't be had, the numbers are left out. Names from the map are left
    out too, because the recogniser is listening for the language and makes nonsense of a
    Scottish street name. What is heard in place of something left out is not counted against
    the text, up to an allowance for its length.
    """
    if digits:  # heard a second time with digits allowed: the better of the two counts
        return max(likeness(text, heard, q), _likeness(text, digits, q, False))
    return _likeness(text, heard, q, True)


def _likeness(text, heard, q, numbers_as_words):
    b = plain(heard).replace(" ", "")
    allowance = 0
    names = names_in(q).get(text.strip(), set()) if q else set()
    if names:
        allowance += sum(2 * len(w) + 2 for w in plain(text).split() if w in names)
        text = " ".join("" if plain(w) in names or (plain(w).split() and all(p in names for p in plain(w).split()))
                        else w for w in text.split())
    if not numbers_as_words:
        as_words = text
    else:
        as_words = spelled(text, q, heard) if q and NUMBER.search(text) else None
    if as_words is None:
        allowance += 14 * sum(c.isdigit() for c in text)
        as_words = NUMBER.sub(" ", text)
    a = plain(as_words).replace(" ", "")
    if not a:  # nothing but a name: all there is to check is that something was said
        return 1.0 if b else 0.0
    def score(a, b):
        same = sum(block.size for block in difflib.SequenceMatcher(None, a, b).get_matching_blocks())
        extra = min(len(b) - same, allowance)
        return round(2 * same / max(1, len(a) + len(b) - extra), 2)

    # The recogniser may write a name in Latin letters that the text has in the language's
    # own ("Πανεπιστήμιο του Bristol" for "του Μπρίστολ"), which is the same thing said. So
    # the two are compared in Latin letters as well, and the better likeness counts.
    best = max(score(a, b), score(latin(a), latin(b)))
    if any(0x0900 <= ord(c) < 0x0D80 for c in a):
        # The recogniser spells the languages of India as they sound, without the marks
        # that double a consonant or make a vowel nasal or long
        best = max(best, score(loose(a), loose(b)))
    return best


GREEK_PAIRS = (("μπ", "b"), ("ντ", "d"), ("γκ", "g"), ("ου", "u"), ("αι", "e"), ("ει", "i"), ("οι", "i"))


# In each of the scripts of India, which Unicode lays out alike: the marks that a recogniser
# leaves out, and the long vowels that it writes short
INDIC_MARKS = {0x01, 0x02, 0x03, 0x3C, 0x4D, 0x70, 0x71}
INDIC_SHORT = {0x08: 0x07, 0x0A: 0x09, 0x40: 0x3F, 0x42: 0x41}


def loose(text):
    """Text in a script of India in Latin letters, without its marks for nasal vowels, doubled
    consonants and the nukta, with long vowels short and no letter twice in a row"""
    kept = []
    for c in text:
        block, place = divmod(ord(c) - 0x0900, 0x80)
        if 0 <= block < 9:
            if place in INDIC_MARKS:
                continue
            c = chr(0x0900 + block * 0x80 + INDIC_SHORT.get(place, place))
        kept.append(c)
    return re.sub(r"(.)\1+", r"\1", latin("".join(kept)))


def latin(text):
    """The text in Latin letters, roughly as it sounds, or as it is without unidecode"""
    try:
        from unidecode import unidecode
    except ImportError:
        return text
    for pair, sound in GREEK_PAIRS:
        text = text.replace(pair, sound)
    return plain(unidecode(text)).replace(" ", "")


def results(engine_dir, q):
    """[{text, heard, likeness, seconds, pauses, voice}] for the callouts as they are now"""
    folder = engine_dir / q
    spoken, heard = read_jsonl(folder / "spoken.jsonl"), read_jsonl(folder / "heard.jsonl")
    rows = []
    for text in callouts(q):
        k = key(text)
        if k in spoken and k in heard:
            h = heard[k]
            rows.append({"text": text, "heard": h["heard"], "likeness": likeness(text, h["heard"], q, h.get("digits")),
                         "digits": h.get("digits"),
                         "seconds": h["seconds"], "pauses": h["pauses"],
                         "voice": spoken[k].get("voice"), "engine": engine_dir.name})
    return rows


def report(args):
    for engine_dir in engine_dirs(args):
        for q in languages(args):
            rows = results(engine_dir, q)
            total = len(callouts(q))
            if not rows:
                continue
            rows.sort(key=lambda r: r["likeness"])
            mean = sum(r["likeness"] for r in rows) / len(rows)
            print(f"\n{q}  {engine_dir.name}  {len(rows)} of {total} callouts heard, "
                  f"likeness {mean:.2f} on average")
            for r in rows[:args.worst]:
                print(f"  {r['likeness']:.2f}  {r['text']}\n        {r['heard']}")


def targeted(args):
    """What was heard for each of TARGETS, and whether the decimal mark is spoken"""
    faults = []
    for q in languages(args):
        printed = False
        for engine_dir in engine_dirs(args):
            folder = engine_dir / q
            spoken, heard = read_jsonl(folder / "spoken.jsonl"), read_jsonl(folder / "heard.jsonl")

            def audio(text):
                wav = folder / f"{key(text)}.wav"
                return hashlib.sha1(wav.read_bytes()).hexdigest() if wav.exists() else None

            rows = [(label, text) for label, text in targets(q) if key(text) in spoken]
            if not rows:
                continue
            printed = True
            print(f"\n{q}  {engine_dir.name}")
            for label, text in rows:
                h = heard.get(key(text), {})
                verdict = ""
                same = [name for name, t in controls(text).items() if audio(t) and audio(t) == audio(text)]
                if same:
                    verdict = f"   <-- DECIMAL MARK NOT SPOKEN: same audio as with the {same[0]}"
                    faults.append((q, engine_dir.name, text))
                elif controls(text):
                    verdict = "   (mark is spoken)" if all(audio(t) for t in controls(text).values()) \
                        else "   (no control recording)"
                print(f"  {label}{verdict}\n      {text}\n      {h.get('heard', '(not transcribed)')}")
        if not printed:
            print(f"\n{q}  no recordings")
    print(f"\n{len(faults)} callouts whose decimal mark is not spoken"
          + "".join(f"\n  {q}  {e}  {t}" for q, e, t in faults))


def sheet(args):
    """For the callout-review skill: <out>/audio/<q>.json, numbered as keys/<q>.json is"""
    out = Path(args.out)
    (out / "audio").mkdir(parents=True, exist_ok=True)
    for q in args.lang:
        keys_file = out / "keys" / f"{q}.json"
        if not keys_file.exists():
            sys.exit(f"{keys_file} not found: make the sheets first")
        by_text = {}
        for engine_dir in engine_dirs(args):
            for r in results(engine_dir, q):
                by_text.setdefault(r["text"], []).append(
                    {k: r[k] for k in ("engine", "voice", "heard", "likeness", "pauses")})
        rows = [{"n": k["n"], "text": k["translation"], "spoken": by_text[k["translation"].strip()]}
                for k in json.loads(keys_file.read_text(encoding="utf-8"))
                if k["translation"].strip() in by_text]
        (out / "audio" / f"{q}.json").write_text(
            json.dumps(rows, ensure_ascii=False, indent=1), encoding="utf-8")
        engines = sorted({s["engine"] for r in rows for s in r["spoken"]})
        print(f"{q}: {len(rows)} callouts with audio" + (f" ({', '.join(engines)})" if rows else
              ": run scripts/callout-audio.py run first"))


# ---------------------------------------------------------------------------------------------

def main():
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--local-names", action="store_true",
                    help="the callouts with each language's own names in place of some of the "
                         "Scottish ones, as scripts/render-callouts.py --run --local-names wrote them")
    sub = ap.add_subparsers(dest="command", required=True)

    def phone_args(p):
        p.add_argument("--serial", required=True, help="the phone, as adb devices lists it")
        p.add_argument("--engine", help="speech engine package (default: the phone's default)")
        p.add_argument("--proxy", action="store_true",
                       help="give the phone network through this PC while the script runs")
        p.add_argument("--limit", type=int, help="at most this many new callouts per language")
        p.add_argument("--targeted", action="store_true",
                       help="only the short list of callouts that voices are known to get wrong")
        p.add_argument("--text", nargs="+", metavar="TEXT",
                       help="speak these instead of the callouts, to try a wording (with one --lang)")
        p.add_argument("--per-kind", type=int, default=0, metavar="N",
                       help="at most N callouts for each combination of strings (default: all)")

    def hear_args(p):
        p.add_argument("--model", default="medium", help="Whisper model (default: medium)")
        p.add_argument("--workers", type=int, default=4, help="transcribing processes (default: 4)")
        p.add_argument("--device", choices=["auto", "cuda", "cpu"], default="auto",
                       help="cuda for an NVIDIA graphics card, which auto uses if there is one "
                            "(pip install nvidia-cublas-cu12 nvidia-cudnn-cu12 beside the recogniser)")

    def lang_args(p):
        p.add_argument("--lang", nargs="+", metavar="QUALIFIER", help="default: every language")

    p = sub.add_parser("engines", help="list the phone's speech engines")
    p.add_argument("--serial", required=True)
    for name in ("speak", "run"):
        p = sub.add_parser(name)
        phone_args(p)
        lang_args(p)
        if name == "run":
            hear_args(p)
    p = sub.add_parser("hear")
    p.add_argument("--engine", help="default: every engine that has recordings")
    p.add_argument("--targeted", action="store_true")
    lang_args(p)
    hear_args(p)
    p = sub.add_parser("targeted", help="the results of run --targeted")
    p.add_argument("--engine")
    lang_args(p)
    p = sub.add_parser("report")
    p.add_argument("--engine")
    p.add_argument("--worst", type=int, default=15, help="how many callouts to show per language")
    lang_args(p)
    p = sub.add_parser("sheet")
    p.add_argument("--out", required=True, help="the callout-review skill's directory")
    p.add_argument("--engine")
    p.add_argument("lang", nargs="+", metavar="QUALIFIER")
    args = ap.parse_args()
    if args.local_names:
        os.environ["CALLOUT_LOCAL_NAMES"] = "1"  # for the processes that transcribe, too
        global CALLOUTS
        CALLOUTS = CALLOUTS.with_name("callouts-local")

    if args.command == "report":
        return report(args)
    if args.command == "sheet":
        return sheet(args)
    if args.command == "targeted":
        return targeted(args)
    if args.command in ("hear", "run"):
        ensure_recogniser()
    if args.command == "hear":
        for engine_dir in engine_dirs(args):
            for q in languages(args):
                hear(args, engine_dir.name, q)
        return

    phone = Phone(args.serial)
    signal.signal(signal.SIGTERM, lambda *_: sys.exit(1))
    try:
        phone.install()
        engine, installed = default_engine(phone)
        if args.command == "engines":
            print(f"default: {engine}")
            for e in installed:
                print(f"  {e}")
            return
        engine = args.engine or engine
        if engine not in installed:
            sys.exit(f"{engine} isn't on the phone. It has: {', '.join(installed)}")
        if args.proxy:
            phone.start_proxy()
        # One language is transcribed while the next is spoken
        hearing = ThreadPoolExecutor(1)
        try:
            for q in languages(args):
                speak(args, phone, engine, q)
                if args.command == "run":
                    hearing.submit(hear, args, engine, q)
        except (KeyboardInterrupt, SystemExit):
            # Stopped: what is waiting to be transcribed is left for the next run
            print("Stopping", flush=True)
            hearing.shutdown(wait=False, cancel_futures=True)
            phone.tidy()
            import multiprocessing
            for child in multiprocessing.active_children():
                child.terminate()
            os._exit(1)
        # The phone is finished with, however long the transcribing goes on
        phone.tidy()
        hearing.shutdown(wait=True)
    finally:
        phone.tidy()


if __name__ == "__main__":
    main()
