# PROMPT-011: free variables inductive approach
- Date: 2026-12-14
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: c05007c73a3a94085ed2e4f41aab398e05e7eee6
- Setup in effect: AGENTS.md
- Requirements addressed: L1-2, F-5, F-9

## Prompt (verbatim)
```text
L1-1 покриває, по суті, визначення лямбда-терму. отже для L1-2 треба використати індуктивне визначення множини вільних змінних. тобто FV(x) = x, FV(M N) = об'єднання FV(M) та FV(N), FV(\x.M) = FV(M) - {x}. результат залежить від того, яким є лямбда-терм за визначенням. реалізувати це можна через pattern matching, тож у функцію ми отримуємо term, і залежно від його форми будемо повертати множину Set[String] рядків(??):
terms.Veriable(x) ==> Set(x)
terms.Application(t1, t2) ==> freeVars(t1) ++ freeVars(t2)
terms.Abstraction(x, t) ==> freeVars(t) - x
по ідеї, якось так?
```

## Result
Design feedback identifying an F-9 violation in direct structural recursion over terms and noting Scala 3 pattern-matching syntax and F-5 exhaustivity requirements. No files were modified directly by AI; this feedback shaped the tail-recursive implementation committed in `d0bca064b148622b0cbdd1ff5e438a8657dacb4a` (`src/main/scala/variables/FreeVariables.scala`).

Implementation/result commit: `d0bca064b148622b0cbdd1ff5e438a8657dacb4a` (free-variable implementation); integrated into main as `ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af`.

## Manual changes afterwards
Redesigned `freeVars` using an explicit worklist and `@tailrec` loop.
