# PROMPT-005: Delegate term printing to toString
- Date: 2026-12-12
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1209.22210) / GPT-6.3 Astra (coding agent)
- Starting commit: 901c664b148c8c716bfc33723e6fd69ab8795a5a
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8

## Prompt (verbatim)
```text
Тоді зроби реалізацію, щоб принтер просто викликав потрібні toString з термів
```

## Result

The starting commit predates the local L1-8 work. The working tree contained the printer draft in [PROMPT-004](004-printer-return-type.md), plus uncommitted changes to `src/main/scala/terms/terms.scala` and `src/main/scala/Main.scala`. The three overrides used `s"$name"`, `s"($expressionLeft $expressionRight)"` and `s"λ$variable.($expression)"`, respectively. The main method printed `termPrinter(term)` for `Abstraction(Variable("x"), Application(Variable("x"), Variable("y")))`.

Codex changed only `src/main/scala/printer/printer.scala`. It narrowed the import to `terms.terms.Expression` and replaced the match with `expressionToPrint.toString`, preserving the function signature. The printer remained untracked. No commit was created.

The sbt launcher could not write its boot lock. Compiling all three sources directly with Scala 3.6.2 on JDK 23 using `-release 21` succeeded. Running the example printed `λx.((x y))`. No test suite ran.

The session also used the scala-worker skill, which has not yet been exported to the repository.

## Manual changes afterwards

The subsequent working copy of `terms.scala` removed the parentheses around applications and abstraction bodies. This eliminated the double parentheses in the example. The exact reason for removing both pairs was not recorded. The printer and main method were unchanged. A fresh direct compilation and run produced `λx.x y`. The L1-8 changes were still uncommitted at logging time.
