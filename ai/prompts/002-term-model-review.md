# PROMPT-002: Review of the first term model
- Date: 2026-12-12
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: ef9f83356c0028f7fa24937f7ab586f3719273d6
- Setup in effect: AGENTS.md
- Requirements addressed: L1-1

## Prompt (verbatim)
```text
Подивись terms.scala і оціни чи виконана вимога, чи продовжити далі
```

## Result

The assistant reviewed the following uncommitted draft of `src/main/scala/terms/terms.scala` after [PROMPT-001](001-term-adt-hierarchy.md). The starting commit did not contain this file.

```scala
package terms

object terms:

  sealed trait Expression:
    def evaluate: Expression
    def substitute(variable: Variable, expression: Expression): Expression

    case class Variable (name: String) extends Expression:
      val evaluate: Expression = this

      def substitute(variable: Variable, expression: Expression): Expression =
        if this == variable then expression
        else this

    case class Application (term: String):

    //case class Abstraction (term: String):
```

The review identified three issues. The nested classes depended on an enclosing `Expression` instance, the application stored a string instead of two terms, and the abstraction was commented out. The assistant also pointed out that evaluation and substitution fall outside L1-1. The review produced no files or commits.

Mykhailo committed the revised model in `src/main/scala/terms/terms.scala` in [`8d74893aa90c2cfe9ad0eba8fa9ba21bdb5895bd`](https://github.com/PHANTOM3114/lambda-interpreter/commit/8d74893aa90c2cfe9ad0eba8fa9ba21bdb5895bd) (`L1-1 completed`).

The scala-worker skill was active in addition to `AGENTS.md`. Its configuration has not yet been exported to the repository.

## Manual changes afterwards

Mykhailo revised `src/main/scala/terms/terms.scala` by hand. He removed the operation definitions to keep the model focused on data, moved the case classes to the same scope as `Expression`, and removed the trailing colon from the empty trait. He changed `Application` to hold two `Expression` values and added `Abstraction` with the same field types.

After a follow-up review, Mykhailo narrowed the first parameter of `Abstraction` from `Expression` to `Variable`. The body remains an `Expression`. This ensures that an abstraction binds exactly one variable while allowing any λ-term as its body.

The updated model satisfies L1-1. The sealed trait `Expression` has exactly three immutable case classes — `Variable`, `Application` and `Abstraction`. Both main source files compiled with Scala 3.6.2 on JDK 23 using `-release 21`.
