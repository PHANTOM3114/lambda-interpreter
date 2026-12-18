# PROMPT-008: Access the size parameter in genExpression
- Date: 2026-12-13
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 6c6553ef6da36d284122e2a9b062394def00eac4
- Setup in effect: AGENTS.md
- Requirements addressed: T-2, P1-1

## Prompt (verbatim)
```text
Як передати той size як параметр в genExpression
```

## Result

The draft in [PROMPT-007](007-bound-recursive-generators.md) declared `genExpression` as a lazy value of type `Gen[Expression]`. The assistant showed a `Gen.sized { size => ... }` wrapper around its body and explained how nested calls to `Gen.resize` supply the parameter. The example left the conditional body to Mykhailo. No repository files or commits were produced.

The same scala-worker setup as in [PROMPT-006](006-adapt-expression-generators.md) applied.

Implementation/result commit: `520f0cb1267f657bc1b78dbb933498870d1a8f88` (size-bounded generators; design/manual implementation); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards

Mykhailo implemented the conditional in `src/test/scala/terms/generators.scala`. At `size == 0` it selected `genVariable`. Otherwise it used the weighted choice of the three generators. He also registered `Arbitrary` instances for `Application` and `Abstraction` alongside those for `Variable` and `Expression`.
