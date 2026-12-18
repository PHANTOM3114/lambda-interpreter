# PROMPT-067: Verify and add reference tests

- Date: 2026-12-18
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: c8f1557ee4c6bc41a66114f0301a1bb84bada626
- Setup in effect: AGENTS.md; ai/skills/mike/scala-worker.md
- Requirements addressed: T-6, T-7, L1-1–L1-8, L3-1–L3-6, R-3

## Prompt (verbatim)

```text
Ось ref тести, можеш перевірити роботу інтепретатора на них, і якщо все проходить - додавай їх в репо, де потрібно по вимогах
```

Attachment: reference_tests.txt (the reference inputs and expected results from specification §5.8).

## Result

The working tree already contained uncommitted changes from PROMPT-066 and prompt renumbering. Verified all 32 required reference examples outside the repository before adding them to the suite. Added:

- src/test/scala/reference/ReferenceTerms.scala — independent ADT fixtures shared by the two suites.
- src/test/scala/betaReduction/CoreReferenceSpecification.scala — 11 L1 examples checking outcome, exact step count and alpha-equivalence with a limit of 10000.
- src/test/scala/parser/ParserReferenceSpecification.scala — 13 successful parses checked against the ADT fixtures and eight rejected inputs.

Updated README.md with reference test names and rubric rows. All 32 reference examples and 18 existing ScalaCheck properties passed after direct Scala 3.6.2 compilation on JDK 21. The sbt launcher could not access its boot lock in the sandbox. No production source changes. Resulting commit: pending.

## Manual changes afterwards

None identified.
