# PROMPT-016: Check the parenthesized printer
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: c1080640f6d773dea783b186a039fe84e2bf04a8
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8, F-9

## Prompt (verbatim)
```text
2. Протестуй ще раз, я зробив надлишкові дужки
```

## Result

The assistant tested the draft from PROMPT-015. The two previously ambiguous terms printed differently. The variable override also put parentheses around the binder, producing `(λ(x).((x)))`, which violates §5.3.1. Printing 100,000 nested applications still raised `StackOverflowError`. No project files changed during the check.

The session also used the scala-worker skill, which has not yet been exported to the repository. No resulting commit existed at logging time.

## Manual changes afterwards

Mykhailo restored the bare variable name in `Variable.toString` and kept the parentheses around applications and abstraction bodies.
