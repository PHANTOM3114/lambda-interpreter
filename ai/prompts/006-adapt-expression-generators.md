# PROMPT-006: Adapt the course generators to lambda terms
- Date: 2026-12-13
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 6c6553ef6da36d284122e2a9b062394def00eac4
- Setup in effect: AGENTS.md
- Requirements addressed: T-2, P1-1

## Prompt (verbatim)
```text
Тепер мені потрібна допомога. Я взяв приклад з unit 3 нашого курсу, де була множина по модулю 3, і адаптував його частково до свого прикладу
Генератори наче зміг прописати, але окрім genExpression

Поясни як його адаптувати можна до мого прикладу
```

## Result

The starting commit predates the local work on branch `P1-1`. Mykhailo had added ScalaCheck 1.18.1 in the Test configuration of `build.sbt`. The assistant had only adjusted the formatting of that dependency. In the untracked `src/test/scala/terms/generators.scala`, Mykhailo had written generators for variables, applications and abstractions. The draft used nonempty alphabetic strings for names and still selected among `genNat3`, `genVariable`, `genAddition` and `genMultiplication` from the course example.

The assistant suggested using `Gen.oneOf` for the limited name pool, choosing among the three term forms with `Gen.frequency` and using `Gen.sized` and `Gen.resize` to bound recursion. It illustrated relative weights of 2, 1 and 1. The consultation produced no files or commits.

The session also used the scala-worker skill, which has not yet been exported to the repository.

Implementation/result commit: `520f0cb1267f657bc1b78dbb933498870d1a8f88` (size-bounded generators; design/manual implementation); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards

Mykhailo selected the names `x`, `y`, `z`, `p` and `q` and started adapting the size logic. By the next recorded review, the model file had moved from `src/main/scala/terms/terms.scala` to `src/main/scala/terms/expressions.scala`, the enclosing object was named `expressions`, and the generator imported `terms.expressions.*`.
