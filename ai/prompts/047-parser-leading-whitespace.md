# PROMPT-047: Accept leading whitespace in applications

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: L3-2, P3-3

## Prompt (verbatim)

```text
"Залишилося виправити один виявлений недолік: загальний парсер відхиляє   x y через пробіли на початку. Перевірив це експериментально." - виправляємо і тести під це зробимо
```

## Result

Working tree: `src/main/scala/parser/parser.scala` (uncommitted on L3). Moved leading whitespace consumption before the choice of abstraction or application in termParser. The regression input is an application with leading spaces. No dedicated whitespace property remains in the current test file; P3-3 is pending. Implementation/result commit: `bb7f2a48e4ea86d55136d1dc953665af21b85e9b` (combined parser and initial parser properties); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards

None identified.
