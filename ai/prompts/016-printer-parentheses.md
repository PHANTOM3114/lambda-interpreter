# PROMPT-016: Check the parenthesized printer
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: c1080640f6d773dea783b186a039fe84e2bf04a8
- Starting commit provenance: preserved on the original branch, outside main; nearest common ancestor with main: ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8, F-9

## Prompt (verbatim)
```text
2. Протестуй ще раз, я зробив надлишкові дужки
```

## Result

The assistant tested the draft from PROMPT-015. The two previously ambiguous terms printed differently. The variable override also put parentheses around the binder, producing `(λ(x).((x)))`, which violates §5.3.1. Printing 100,000 nested applications still raised `StackOverflowError`. No project files changed during the check.

The session also used the scala-worker skill, which has not yet been exported to the repository. No resulting commit existed at logging time.

Implementation/result commit: `9e9215e7cfe6e6893cac1ead982f6ebea70921e2` (printer rendering and README updates); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards

Mykhailo restored the bare variable name in `Variable.toString` and kept the parentheses around applications and abstraction bodies.
