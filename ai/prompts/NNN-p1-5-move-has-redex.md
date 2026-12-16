# PROMPT-NNN: Move hasRedex into the core

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: 7446b65212971ef52196fdb670d7868480247e81
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P1-5

## Prompt (verbatim)

```text
Винеси hasRedex в betaReduction котрий в src
```

## Result

The working tree included uncommitted tests not present in the starting commit.

Moved the helper from betaReductionSpecification.scala to src/main/scala/betaReduction/hasRedex.scala, renamed it hasRedex and updated its callers. 300 cases passed. Resulting commit: pending.

## Manual changes afterwards

None confirmed.
