# PROMPT-048: Compare parsed and generated terms structurally

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-1, L3-6

## Prompt (verbatim)

```text
І як їх порівнювати то? Оператор == не перевантажений в нас, хешкодами може все ж таки... Хоча ті для обʼєктів...
Коли ми перетворюємо терм на рядок - там хешкод теж змінюється?
```

## Result

Working tree: `src/test/scala/parser/ParserSpecification.scala` (uncommitted on L3). Explained structural comparison of the parsed result with Right(term) rather than comparing hash codes. Implementation/result commit: `bb7f2a48e4ea86d55136d1dc953665af21b85e9b` (combined parser and initial parser properties); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards

The author implemented the round trip using genExpression, termPrinter, parseAll and structural equality.
