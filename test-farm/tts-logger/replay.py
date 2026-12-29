#!/usr/bin/env python3
"""Replays a GPX recording on a phone as mock location, at the speed it was recorded.

    replay.py SERIAL TRACK.gpx OUTPUT_DIR [--hold SECONDS] [--dry-run]

Each point is sent at its own timestamp with its recorded speed, bearing and accuracy,
through the farm's mock location helper, which must be installed and hold the mock
location app-op (see ../mock-location). The first point is held for --hold seconds first.

Writes OUTPUT_DIR/fixes.tsv: the phone's time for each fix, then lat, lon, speed and
bearing, to match the TTS logger's lines to places. As the walk starts, logs already on
the phone are moved to Download/tts-log/earlier, so each app begins a new file, and at the
end the new ones are copied to OUTPUT_DIR/tts-log. Ctrl-C stops it; either way the mock
providers are removed at the end, and the phone goes back to its real location.
"""
import argparse
import collections
import datetime as dt
import os
import subprocess
import time
import xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor

HELPER = "org.scottishtecharmy.farmlocation"
URI = f"content://{HELPER}"
LOGS = "/sdcard/Download/tts-log"


def load(path):
    """[(seconds from the first point, {lat, lon, speed, bearing, accuracy})]"""
    points = []
    for p in ET.parse(path).getroot().iter():
        if p.tag.split("}")[-1] != "trkpt":
            continue
        values = {c.tag.split("}")[-1]: c.text for c in p.iter()}
        t = dt.datetime.fromisoformat(values["time"].replace("Z", "+00:00")).timestamp()
        fix = {"lat": p.get("lat"), "lon": p.get("lon")}
        fix.update({k: values[k] for k in ("speed", "bearing", "accuracy") if values.get(k)})
        points.append((t, fix))
    return [(t - points[0][0], fix) for t, fix in points]


def shell(serial, command):
    out = subprocess.run(["adb", "-s", serial, "shell", command],
                         capture_output=True, text=True, timeout=15)
    return (out.stdout + out.stderr).strip()


def send(serial, fix):
    extras = " ".join(f"--extra {k}:s:{v}" for k, v in fix.items())
    # The time is taken after the call, which is when the fix has landed.
    answer = shell(serial, f"content call --uri {URI} --method fix {extras}; "
                           f"date +%Y-%m-%dT%H:%M:%S.%3N%:z")
    return answer.splitlines()[-1], "result=ok" in answer, answer


def set_logs_aside(serial):
    """The logger starts a new file for an app when its last one is gone."""
    left = shell(serial, f"cd {LOGS} 2>/dev/null || exit 0; mkdir -p earlier; "
                         f"for f in *.txt; do [ -f \"$f\" ] && mv -n \"$f\" earlier/; done; "
                         f"ls | grep '[.]txt$'")
    if left:
        raise SystemExit("couldn't set the earlier logs aside:\n" + left)


def main():
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("serial")
    ap.add_argument("gpx")
    ap.add_argument("output")
    ap.add_argument("--hold", type=float, default=0)
    ap.add_argument("--dry-run", action="store_true", help="only describe the track")
    args = ap.parse_args()

    points = load(args.gpx)
    gaps = [b[0] - a[0] for a, b in zip(points, points[1:])]
    print(f"{len(points)} points, {points[-1][0] / 60:.1f} min, longest gap {max(gaps):.1f} s")
    if min(gaps) < 0:
        raise SystemExit("the track's timestamps go backwards")
    if args.dry_run:
        return

    os.makedirs(args.output, exist_ok=True)
    _, ok, answer = send(args.serial, {**points[0][1], "speed": "0"})
    if not ok:
        raise SystemExit("the phone refused a mock fix; is the helper installed and allowed?\n"
                         + answer)
    failed = sent = 0
    try:
        with open(os.path.join(args.output, "fixes.tsv"), "w", buffering=1) as log:
            hold_until = time.monotonic() + args.hold
            while time.monotonic() < hold_until:
                send(args.serial, {**points[0][1], "speed": "0"})
                time.sleep(1)
            set_logs_aside(args.serial)
            # A call takes over a second, so they overlap: each fix lands about that
            # much late, but none is skipped.
            start = time.monotonic()
            with ThreadPoolExecutor(4) as pool:
                results = collections.deque()
                for i, (t, fix) in enumerate(points):
                    time.sleep(max(0, start + t - time.monotonic()))
                    results.append((i, fix, pool.submit(send, args.serial, fix)))
                    while results and (results[0][2].done() or i == len(points) - 1):
                        n, done_fix, future = results.popleft()
                        try:
                            stamp, ok, answer = future.result()
                        except subprocess.TimeoutExpired:
                            stamp, ok, answer = "", False, "adb timed out"
                        if not ok:
                            failed += 1
                            print(f"fix {n} failed: {answer}", flush=True)
                            continue
                        sent += 1
                        log.write("\t".join([stamp, done_fix["lat"], done_fix["lon"],
                                             done_fix.get("speed", ""),
                                             done_fix.get("bearing", "")]) + "\n")
                    if i % 60 == 0:
                        print(f"{t / 60:.1f} min", flush=True)
    finally:
        shell(args.serial, f"content call --uri {URI} --method stop")
        logs = os.path.join(args.output, "tts-log")
        os.makedirs(logs, exist_ok=True)
        for name in shell(args.serial, f"cd {LOGS} && ls | grep '[.]txt$'").splitlines():
            subprocess.run(["adb", "-s", args.serial, "pull", f"{LOGS}/{name}", logs],
                           capture_output=True, timeout=60)
        print(f"sent {sent} of {len(points)} fixes, {failed} failed; mock location off")


if __name__ == "__main__":
    main()
