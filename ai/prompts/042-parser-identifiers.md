# PROMPT-042: Recognize identifier characters

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: L3-2

## Prompt (verbatim)

```text
Тобто потрібні 4 випадки



Зроби їхню реалізацію в файлі parser

1. case - діапазон від a до z і це початок терму - пропускати
2. case - діапазон від A до Z і це початок терму - не пропускати
3. case "'" і це середина ідентифікатора - не пропускати
4. case \_ і це початок терму- не пропускати
```

## Result

Working tree: `src/main/scala/parser/parser.scala` (uncommitted on L3). Started identifier recognition in the existing package stub. The initial lowercase-letter restriction applies to each identifier, not just to the start of the input. Apostrophes are accepted only as a suffix. Resulting commit: pending.

## Manual changes afterwards

None identified.
