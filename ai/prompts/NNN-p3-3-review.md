# PROMPT-NNN: Check coverage of printed subterms

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: bb7f2a48e4ea86d55136d1dc953665af21b85e9b
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-3

## Prompt (verbatim)

```text
Перед тим як реалізувати цей підхід, перевір, чи цей тест дійсно перевіряє те, що треба
Потім вже реалізовуй
```

## Result

Target: src/test/scala/parser/ParserSpecification.scala (uncommitted work on L3).
Reviewed the approach from NNN-p3-3-design.md against the printer. Application operands and abstraction bodies are grouped; the binder is not a subterm. Compare each modified parse to Right(term). No edits at this step. Resulting commit: pending.

## Manual changes afterwards

None identified.
