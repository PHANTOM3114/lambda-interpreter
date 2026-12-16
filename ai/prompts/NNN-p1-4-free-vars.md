# PROMPT-NNN: Restore the free-variable check

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: 7446b65212971ef52196fdb670d7868480247e81
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P1-4

## Prompt (verbatim)

```text
Я не згоден. Краще прибери, і поверни мій варіант виправивши помилку з неспівпадінням типів
```

## Result

The working tree included uncommitted tests not present in the starting commit.

Restored the three local values in betaReductionSpecification.scala. getOrElse(expression) keeps the original term when no step exists. newFv.forall(fv.contains) checks that no new free variable appears. 100 cases passed. Resulting commit: pending.

## Manual changes afterwards

None confirmed.
