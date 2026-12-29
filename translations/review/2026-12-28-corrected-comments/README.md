# Review against the corrected English comments, 2026-12-28

A review of the 853 strings, mostly map feature names, whose English or comment had
been corrected on the `translations-process` branch. It covers 44 languages: every
translation except French, Polish and Dutch. AI only, no speaker involved.

Each `<code>-findings.json` is a list of
`{context, source, current, suggested, severity, category, reason, status}`.
`suggested` equal to `current` means the reviewer had no confident replacement.

`status` was worked out on 2026-12-29 by comparing `current` with the repo:

- `changed`: the string has been changed since the review. Don't apply the finding.
  The new wording isn't always the one suggested here.
- `open`: the string still has the wording that was reviewed.

| Severity | Open | Changed |
|---|---|---|
| high | 0 | 586 |
| medium | 52 | 1416 |
| low | 266 | 55 |

What was changed, and why, is in each `translations/guidance/<code>.md` under
2026-12-29. `source` is the English at review time: 49 names were changed afterwards.

The 52 medium findings still open were judged a second time on 2026-12-29. They were either
rejected or left as questions for a speaker, so don't apply them without new evidence.

Before applying an open finding:

- Check that `current` still matches the file, and that the guidance hasn't settled it.
- Check that no other feature in that language already has the suggested name. That was
  so for 43 of the open findings on 2026-12-29.
- Medium and low findings are opinions about smaller faults. They are most useful as
  questions for a native speaker, or when working on that language anyway.
