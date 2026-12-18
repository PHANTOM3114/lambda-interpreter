# PROMPT-050: Check both parser outcomes without Try

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-2, L3-5

## Prompt (verbatim)

```text
А ну стій, я не згоден. Винятки він фізично кинути не може, як по-твоєму ти уявляєш, що воно поверне інший тип відмінний від заданого?
І то, винятки класичні через try це зовсім не функціональний підхід, якщо їх кидати - то через either, але ж наче їх ніде і не кидає парсер
```

## Result

Working tree: `src/test/scala/parser/ParserSpecification.scala` (uncommitted on L3). Explained that ScalaCheck reports exceptions during property evaluation and suggested matching both Either outcomes without a wildcard. No parser change was needed. Implementation/result commit: `bb7f2a48e4ea86d55136d1dc953665af21b85e9b` (combined parser and initial parser properties); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards

The working tree now matches Right and Left directly. The unused scala.util.Try import remains.
