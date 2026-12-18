# PROMPT-055: Test backslash notation

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: bb7f2a48e4ea86d55136d1dc953665af21b85e9b
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-3

## Prompt (verbatim)

```text
Дороби правильно кейс з символом лямбда, та заміною його на зворотній слеш
Лише це
```

## Result

Target: src/test/scala/parser/ParserSpecification.scala (uncommitted work on L3).
Completed only the author’s lambda replacement property. Map each lambda to a backslash, preserve other characters and compare the full parse with Right(term). Resulting commit: pending.

## Manual changes afterwards

None identified.
