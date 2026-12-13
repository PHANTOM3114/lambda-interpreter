# PROMPT-001: Lambda term ADT hierarchy
- Date: 2026-12-12
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: ef9f83356c0028f7fa24937f7ab586f3719273d6
- Setup in effect: AGENTS.md
- Requirements addressed: L1-1

## Prompt (verbatim)
```text
Добре, наступне питання



Треба представлення змінної, і в мене є для цього варіанта

1. "package terms\
   \
   object terms:\
   \
   &#x20; sealed trait Variable:\
   &#x20;   case class Variable (*name*: String):\
   "
2. "package terms\
   \
   object terms:\
   \
   &#x20; sealed trait term:\
   &#x20;   case class Variable (*name*: String):"



Тобто чи робити 3 трейти, чи робити 1 трейт і 3 case classʼи



В чому тут буде різниця і як краще зробити?
```

## Result

The assistant recommended one sealed trait with three case classes. A common type lets either operand of an application be any λ-term. The assistant also explained that a nested class needs explicit inheritance to be a subtype of its enclosing trait. The consultation produced no files or commits.

Mykhailo later committed the shared `Expression` hierarchy in `src/main/scala/terms/terms.scala` in [`8d74893aa90c2cfe9ad0eba8fa9ba21bdb5895bd`](https://github.com/PHANTOM3114/lambda-interpreter/commit/8d74893aa90c2cfe9ad0eba8fa9ba21bdb5895bd) (`L1-1 completed`).

The scala-worker skill was active in addition to `AGENTS.md`. Its configuration has not yet been exported to the repository.

## Manual changes afterwards

Mykhailo used `Expression` as the common type in `src/main/scala/terms/terms.scala`. The first draft reviewed in [PROMPT-002](002-term-model-review.md) still nested the classes inside the trait. After that review, Mykhailo moved the three case classes alongside the trait in `object terms` and made each one extend `Expression`.

An intermediate draft on branch `L1-1` represented a variable by its name and an application by two terms. It still allowed any expression in the binder position. Before committing, Mykhailo narrowed the binder type to `Variable`, as described in PROMPT-002.
