# PROMPT-003: Review of term formatting
- Date: 2026-12-12
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 901c664b148c8c716bfc33723e6fd69ab8795a5a
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8

## Prompt (verbatim)
```text
Я сподіваюсь те що я перевантажив в terms.scala це саме так має бути
```

## Result

Mykhailo had already chosen to override `toString` in the three case classes in `src/main/scala/terms/terms.scala`. The uncommitted overrides rendered a variable as `(x)`, an application as `(left right)` and an abstraction as `(λvariable.body)`. The untracked `src/main/scala/printer/printer.scala` also formatted each case in a separate pattern match.

The review identified the extra parentheses around the binder in `(λ(x).((x) (y)))` and the duplicated formatting logic in the printer. The assistant changed no files and created no commit.

Mykhailo later committed the revised `toString` overrides in `src/main/scala/terms/terms.scala` in [`6c6553ef6da36d284122e2a9b062394def00eac4`](https://github.com/PHANTOM3114/lambda-interpreter/commit/6c6553ef6da36d284122e2a9b062394def00eac4) (`L1-8 completed`).

The session also used the scala-worker skill, which has not yet been exported to the repository.

## Manual changes afterwards

Mykhailo removed the parentheses around variable names and moved the abstraction's parentheses to its body. He tried to delegate formatting from the printer by calling `print` in each branch. He also wrapped the example call in `Main.scala` in `println` to display the returned string. [PROMPT-004](004-printer-return-type.md) records that draft.
