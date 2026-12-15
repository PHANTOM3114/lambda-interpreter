# PROMPT-NNN: Check reflexivity directly
- Date: 2026-12-15
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1209.22210) / GPT-6.3 Astra (coding agent)
- Starting commit: 49a9f13ecbd5f67059c48514c8dbc7ec032a42c2
- Setup in effect: AGENTS.md; scala-worker (not yet exported to the repository)
- Requirements addressed: P1-1, L1-4, T-5, T-3

## Prompt (verbatim)
```text
Зараз йому що не так
```

## Result

The draft compared alphaEq(expression) with itself. Codex pointed out the missing second argument and suggested alphaEq(expression, expression) so that a false result fails the property.

The test was being edited locally in `src/test/scala/terms/TermsSpecification.scala`. No resulting commit existed at logging time.

## Manual changes afterwards

Mykhailo used the single two-argument call as the property body.
