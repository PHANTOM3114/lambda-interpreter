# PROMPT-041: Check step limits and invariance under renaming

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: 7446b65212971ef52196fdb670d7868480247e81
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: 4c47aa8f16443a41e6b62729b5b37ae892e6c04e (not the same starting snapshot).
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P1-6, P1-7

## Prompt (verbatim)

```text
Зроби 1-6 реалізацію в пакеті betaReduction
А 1-7 в termsSpecifications

Додаткові функції за потреби винось в пакети в src
```

## Result

The working tree included uncommitted tests not present in the starting commit.

In betaReductionSpecification.scala checked step counts, status and remaining redexes for arbitrary terms and guaranteed redexes at limits 0–20. In TermsSpecification.scala compared normalization before and after binder renaming in isolation and on either side of an application at identical limits 0–10. Compared outcomes, step counts, atLimit where applicable and α-equivalence. Direct Scala 3.6.2 run: nine properties passed 100 cases each. Implementation/result commit: `479cd3d8c5362fb1aec7396e11ea2a41616b2e52` (combined reduction and normalization properties); integrated into main as `eaedb980ce74893fa752dece8326a6d4ffb36caa`.

## Manual changes afterwards

Local names abs and arg were later changed to abstraction and expression. No subsequent test run verified here.
