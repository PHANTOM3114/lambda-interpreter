# PROMPT-NNN: Match identifier characters by case

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: L3-2

## Prompt (verbatim)

```text
Це нечитабельно занадто, перепиши на caseʼи як я і вимагав
Хіба що ось випадок з великими та малими літерами обʼєднай в один випадок
```

## Result

Working tree: `src/main/scala/parser/parser.scala` (uncommitted on L3). Reworked the identifier check into isNameChar with one ASCII letter case, separate digit and underscore cases and an atStart flag. firstLetter and nameChar pass different flag values. Resulting commit: pending.

## Manual changes afterwards

None identified.
