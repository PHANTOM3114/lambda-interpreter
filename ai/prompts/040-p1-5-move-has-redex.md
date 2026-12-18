# PROMPT-040: Move hasRedex into the core

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: 7446b65212971ef52196fdb670d7868480247e81
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: 4c47aa8f16443a41e6b62729b5b37ae892e6c04e (not the same starting snapshot).
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P1-5

## Prompt (verbatim)

```text
Винеси hasRedex в betaReduction котрий в src
```

## Result

The working tree included uncommitted tests not present in the starting commit.

Moved the helper from betaReductionSpecification.scala to src/main/scala/betaReduction/hasRedex.scala, renamed it hasRedex and updated its callers. 300 cases passed. Implementation/result commit: `479cd3d8c5362fb1aec7396e11ea2a41616b2e52` (combined reduction and normalization properties); integrated into main as `eaedb980ce74893fa752dece8326a6d4ffb36caa`.

## Manual changes afterwards

None confirmed.
