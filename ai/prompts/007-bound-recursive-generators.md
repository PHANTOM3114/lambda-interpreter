# PROMPT-007: Place the size check in the expression generator
- Date: 2026-12-13
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 6c6553ef6da36d284122e2a9b062394def00eac4
- Setup in effect: AGENTS.md
- Requirements addressed: T-2, P1-1

## Prompt (verbatim)
```text
У мене проблема з адаптацією виникла, then гілку я описав, а от else я не розумію що передавати йому туди, і куди правильно yield вставити
```

## Result

In the draft following [PROMPT-006](006-adapt-expression-generators.md), `genApplication: Gen[Application]` built an application at size zero and used `Gen.choose(0, size)` in the other branch. The latter returned `Gen[Int]`. The assistant explained why these branches were incompatible and confirmed the position of `yield`.

The assistant recommended keeping the choice of term form in `genExpression` and reducing the size of recursive calls in the specialized generators. The consultation produced no files or commits.

The same scala-worker setup as in [PROMPT-006](006-adapt-expression-generators.md) applied.

Implementation/result commit: `520f0cb1267f657bc1b78dbb933498870d1a8f88` (size-bounded generators; design/manual implementation); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards

Mykhailo wrapped the application and abstraction generators in `Gen.sized`. In `src/test/scala/terms/generators.scala` he used `Gen.resize(size - 1, genExpression)` for the left and right operands and the abstraction body. The next draft selected the three generators with weights 2, 1 and 1. An intermediate attempt to return `genVariable` from `genApplication` still had a type mismatch.
