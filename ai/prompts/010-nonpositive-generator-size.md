# PROMPT-010: Handle nonpositive expression sizes
- Date: 2026-12-13
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 6c6553ef6da36d284122e2a9b062394def00eac4
- Setup in effect: AGENTS.md
- Requirements addressed: T-2, P1-1

## Prompt (verbatim)
```text
Тут взагалі би кидати виняток, але я чув про таку річ як Either, гадаю її краще зробити з текстом "Невалідний розмір
```

## Result

For the boundary issue in [PROMPT-009](009-generator-boundary-review.md), the assistant proposed treating `size <= 0` as the base case of `genExpression`. This keeps the result type `Gen[Expression]` and stops recursive expansion even when a specialized generator supplies a negative size. The consultation produced no files or commits.

The same scala-worker setup as in [PROMPT-006](006-adapt-expression-generators.md) applied.

Implementation/result commit: `520f0cb1267f657bc1b78dbb933498870d1a8f88` (size-bounded generators; design/manual implementation); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards

Mykhailo changed the guard from `size == 0` to `size <= 0` in `src/test/scala/terms/generators.scala`. Direct calls to the specialized generators at zero still pass -1 to their children, which now generate only variables. A subsequent check of 1,000 samples per generator at size zero found maximum depths of 0 for expressions and 1 for both applications and abstractions. These checks exercised the generators only. The P1-1 properties were still absent and the generator file was uncommitted at logging time.
