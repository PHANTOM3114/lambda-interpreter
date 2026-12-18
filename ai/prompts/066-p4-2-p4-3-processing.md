# PROMPT-066: Check normalization and batch consistency and update documentation

- Date: 2026-12-18
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: c8f1557ee4c6bc41a66114f0301a1bb84bada626
- Starting commit provenance: preserved on the original branch, outside main; nearest common ancestor with main: 41144b6eba3a99a5445d9cc9e24a520ff23ad3cc (not the same starting snapshot).
- Setup in effect: AGENTS.md; ai/skills/mike/scala-worker.md; ai/skills/mike/ai-logger.md
- Requirements addressed: P4-2, P4-3, A-3, A-4, A-5, R-2, R-3, R-5

## Prompt (verbatim)

```text
Тоді послідовність дій твоїх така:

1. Згенеруй залишкові тести
2. Залогуй ключові промпти
3. Онови README відповідно до поточного стану проєкту
```

## Result

Extended the uncommitted P4-1 file src/test/scala/evaluation/ProcessingSpecification.scala. Compare status, count and reparsed term with normalization; compare LF/CRLF batches against individual results with and without a final terminator where representable. All 18 ScalaCheck properties passed 100 cases each. Updated ai/prompts/, AI_USAGE.md and README.md. Implementation/result commit: `50e80769e5542ddf21bbad0d3e532babb58074e3` (L4 properties, reference tests and documentation); integrated into main as `d93609eb757b7faf00b42b4bda21591687071224`.

## Manual changes afterwards

None identified.
