# PROMPT-036: Implement normalization with a step limit

- Date: 2026-12-15
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: 4c47aa8f16443a41e6b62729b5b37ae892e6c04e
- Setup in effect: AGENTS.md; scala-worker (not yet exported to the repository)
- Requirements addressed: L1-7, F-8, F-9

## Prompt (verbatim)

```text
Зроби реалізацію нормалізації, розрізнити треба три випадки

1. Терм, кроки - успішна нормалізація
2. Терм, ліміт - успішна нормалізація, останній крок
3. Терм, ліміт - ліміт кроків вичерпано, але не нормований терм
```

## Result

The starting commit does not include the working tree's betaStep implementation (including reduction under abstractions) or the normalization stub. Both files were uncommitted.

The agent added the betaReduction package declaration to `src/main/scala/betaReduction/betaRed.scala` and implemented a tail-recursive normalization loop in `src/main/scala/betaReduction/normalization.scala`. Negative limits return Left(InvalidLimit). For nonnegative limits, Right contains Normal(term, steps, atLimit) or LimitReached(term, limit). The agent chose atLimit = (steps == maxSteps) to distinguish the two successful cases, including an already normal term at limit zero. At the limit, the loop calls betaStep to check reducibility but discards any next term.

Direct Scala 3.6.2 compilation and eight temporary checks passed, including zero and negative limits and 100,000 steps on Ω. No tests were committed. Implementation/result commit: `7446b65212971ef52196fdb670d7868480247e81` (normal-order reduction and normalization); integrated into main as `eaedb980ce74893fa752dece8326a6d4ffb36caa`.

## Manual changes afterwards

None as of logging.
