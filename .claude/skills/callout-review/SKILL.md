---
name: callout-review
description: Review how Soundscape's spoken callouts sound in one or more languages, blind - one fresh agent reads only the translated callouts and says what a listener would understand, a second compares that with the English, and with what a phone's voice was heard to say if scripts/callout-audio.py has recorded it. Finds meaning faults that a side-by-side review reads past. Review only; it never edits translations. Use when the user asks for a blind review, a callout review, or how the callouts sound to a listener. For checking every string against the English, including screens and help, that's [[translation-review]].
---

# Callout review

[[translation-review]] reads each string beside its English, and knowing what
a string is meant to say makes it easy to read past what it does say. Here
the first reader never sees the English. Whole callouts are reviewed, as
`scripts/render-callouts.py` makes them, because many faults only appear when
strings are joined.

It covers about 225 of the app's strings: the ones that are spoken. It says
nothing about screens, settings or help.

**Read-only.** Nothing in the repository changes. Fixes are a separate step
that the user asks for, language by language.

## Args

One or more `values-*` qualifiers (`pl`, `pt-rBR`). Starting agents is part of
this skill, but it is expensive: about 230,000 tokens and five minutes per
language. If the user hasn't said which languages, say what it would cost and
ask. Don't default to all of them.

## Procedure

### 1. Make the sheets

Use a new directory `<out>` in the session's scratchpad. All the languages go
in one command each, so that they get the same callouts:
```
scripts/render-callouts.py --run --lang <qualifiers>
python3 .claude/skills/callout-review/scripts/callout_sheets.py make --out <out> <qualifiers>
```

### 1b. Audio, if it has been recorded

`scripts/callout-audio.py` has a phone's speech engine say each callout to a
file, and a speech recogniser write down what it hears. It uses no AI and
takes about 20 minutes a language, so the user runs it beforehand, usually
overnight:
```
scripts/callout-audio.py run --serial <phone> --proxy [--lang <qualifiers>]
```
Never start it as part of a review without being asked: it needs a phone, and
`--proxy` puts that phone online. If its results are there, add them:
```
scripts/callout-audio.py sheet --out <out> <qualifiers>
```
This writes `<out>/audio/<q>.json` for the callouts whose text hasn't changed
since they were recorded, and says how many that is. For a language with none,
carry on without, and say in the report that it had no audio. A language the
phone's engine has no voice for (Persian, on Google's) never has any.

### 2. Blind readers

One fresh `general-purpose` agent per language, never `fork`: a fork has seen
the English. At most 8 agents at a time, counting step 3. Prompt:

> You are a blind native <language> speaker walking or riding through a city
> with a phone app that speaks short announcements about your surroundings.
> Judge only what you hear.
>
> Read exactly one file: <out>/sheets/<q>.txt. It has numbered announcements
> in <language>, under headings in square brackets that say when you heard
> them. Street and place names are mostly British and are correct as they
> are: never comment on them being English or undeclined.
>
> This is a blind test, so its value depends on you NOT seeing the source
> text. Do not open, list or search any other file, do not look in the
> project repository, do not use the web, and do not start other agents.
> Don't try to reconstruct what an English original "must have said": report
> what the <language> actually says, even when that seems odd or unlikely to
> be intended.
>
> For every number write one JSON object with:
> - "n": the number
> - "understood": in plain English, literally what a listener would take it to
>   mean, including any wrong or second meaning they'd get by ear. Write this
>   before judging it. Don't tidy it up: if it says "from the path to X",
>   write that. Say who or what is moving, and whether it is a description or
>   an instruction, when the wording leaves that open.
> - "natural": "ok", "odd" (understandable, but no native would say it) or
>   "wrong" (grammar error, or misleading or unintelligible)
> - "problem": only when natural isn't "ok": what is wrong, in one or two
>   sentences, naming the exact words
> - "better": only when natural isn't "ok": what a native would expect to hear
>
> Telegram style is normal for this kind of app, so don't mark brevity as
> odd. Do mark a wrong case or agreement on <language> words, a word with the
> wrong sense for a street, a verb that doesn't fit how you are travelling,
> an instruction where a description was plausible, or ambiguity by ear.
> Names and distances are filled in by software. If a fault repeats, mark
> every occurrence, but you may write "as n" as the problem.
>
> Write one JSON array covering every number, in order, to
> <out>/readings/<q>.json. Only write that file. Check that it parses and
> has all the numbers. A small Python script may write it, but the judgements
> must be your own reading of each line, not generated by pattern.
>
> Reply with only: counts of ok/odd/wrong, and the five most serious problems
> in one line each.

### 3. Comparers

As each reading arrives, start a second fresh agent for that language:

> You are checking the <language> translation of a navigation app for blind
> people. Its callouts are spoken aloud. A first reviewer, who never saw the
> English, wrote down what a listener would understand from each callout.
> Compare that with the English and decide which differences are real faults.
>
> Read all of these:
> - <out>/readings/<q>.json: the blind reading
> - <out>/keys/<q>.json: for each n, the situation, the English, the
>   translation, and the names of the strings it was made from
> - <out>/strings/<q>.json: for each of those strings, the English, the
>   comment written for translators, the current text and, if a person other
>   than the maintainer chose that text, "written_by"
> - <out>/audio/<q>.json, if it exists: for some of the numbers, what a
>   phone's speech engine said ("heard", as a speech recogniser wrote it
>   down), how like the text that is (0 to 1), and the pauses in it
>   ([start, length] in seconds)
> - <repo>/translations/guidance/<code>.md and _common.md: recorded
>   decisions. An entry marked confirmed, agreed or fixed, or listed under
>   Rejected, is settled: don't raise it as new, but do say if the blind
>   reading suggests a settled choice is misunderstood.
>
> 1. Go through every number and compare "understood" with the English,
>    INCLUDING those marked ok. A natural sentence with a different meaning is
>    the most serious fault, and the blind reviewer cannot know about it.
>    Some differences are intended by the comment or a recorded decision.
> 2. Treat the blind reviewer as fallible. Reject complaints that are wrong,
>    a matter of taste, or true of the English as well.
> 3. Group what is left by cause: one finding per string or per joining
>    problem, not per callout. The strings are templates used with any place
>    name, so check that your wording works with other values and doesn't
>    break the string's other uses. Prefer wording that needs no case ending
>    on a filled-in word. When a template changes, look at its siblings
>    ("..._via", the eight directions, on foot and in a vehicle) and include
>    those with the same fault.
> 4. Wording with "written_by" was chosen by a person, usually a native
>    speaker. You may still report it, but say what a speaker should be asked.
> 5. If there is audio, read "heard" beside the text for every number that
>    has it. The recogniser makes mistakes of its own, above all with the
>    British names, and writes numbers as digits or as words as it pleases:
>    one odd line is not a finding. Report what repeats and has a cause in
>    the text: a number, decimal mark, unit or symbol that is never heard or
>    is heard as something else; a letter or abbreviation read by its name;
>    an ending written apart that is heard as a separate word; two parts run
>    together with no pause where the text needs one, or a pause that splits
>    a phrase. Use kind "spoken" for these, quote what was heard, and name
>    the engine. Where the text and the audio agree, say nothing.
>
> Write a JSON array to <out>/findings/<q>.json, most serious first, each with:
> - "kind": "meaning", "grammar", "unnatural", "joining", "spoken" or
>   "english-source"
> - "confidence": "high", "medium" or "low"
> - "changes": an array of {"string", "current", "proposed"}, one for each
>   string, with resource names and the exact current text; "proposed" is null
>   if it needs code or a speaker
> - "numbers", "example_english", "example_translation"
> - "heard_as": what a listener understands, in a few words of English
> - "fault": why, and why the new wording is better
> - "guidance": the id and status of any recorded entry it touches, or null
>
> Every proposal keeps the same placeholders and has no ASCII double quote.
> Don't edit the project, run Gradle, use the web or start other agents. Only
> write that one file, and check that it parses.
>
> Reply with: the number of findings by kind and confidence; the
> high-confidence findings in one line each; how many blind-reviewer
> complaints you rejected and why; and any callout marked ok whose meaning
> turned out to differ.

### 4. Check and report

```
python3 .claude/skills/callout-review/scripts/callout_sheets.py check --out <out> <qualifiers>
```
It checks each finding against the strings files, marks the ones about a
translator's own wording with `ASK`, and lists strings that several languages
get wrong. Read the high-confidence findings yourself before passing them on.

Report, shortest first:
1. Faults shared by several languages. They usually belong to the English, its
   comment or the code, and are fixed once. Confirm them in the code first.
2. For each language, the high-confidence findings: the English, how it is
   heard and the suggested wording.
3. Findings marked `ASK`, separately. Those become questions on the
   language's sheet ([[translation-questionnaire]]), not edits.
4. That the reviewers are the same kind of model that wrote many of the
   translations, so shared blind spots are likely.
5. Which languages had audio, from which engine, and that a "spoken" finding
   rests on one engine and a recogniser, not on a listener.

Copy nothing into the repository. `<out>` lasts as long as the session.

## Applying fixes

Only when the user asks. Then, for each language:
- Don't replace a string marked `ASK` unless the user has been told whose
  wording it is.
- Apply with `strings_sync.py validate --revise`, then `apply --revise`.
- Render again, and read each changed string in place
  (`render-callouts.py --string NAME --lang ...`) before committing.
- For a "spoken" finding, hear the new text before committing, if the user
  agrees to the phone being used:
  `scripts/callout-audio.py run --serial <phone> --proxy --lang <q>` speaks
  and transcribes only the callouts that changed.
- Record the changes in `translations/guidance/<code>.md`, update any question
  on the language's sheet that quotes the old wording, and run
  `translation-questionnaire/scripts/check_questionnaires.py`.
