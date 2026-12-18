# PROMPT-029: tail-recursive alpha-equivalence implementation
- Date: 2026-12-15
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af
- Setup in effect: AGENTS.md
- Requirements addressed: L1-4, F-1, F-2, F-3, F-4, F-5, F-6, F-9, F-10

## Prompt (verbatim)
```text
такс, давай тоді поглянемо на реалізацію через @tailrec
```

## Result
Generated the `@tailrec` implementation of `variables.AlphaEquivalence` (`alphaEq`, `Frame`, `sameVar`) based on the design validated in PROMPT-028, using an explicit immutable `List[Frame]` worklist and binder-depth `Map[String, Int]` environments.
```scala
object AlphaEquivalence:
  private final case class Frame(
    left: Expression,
    right: Expression,
    envL: Map[String, Int],
    envR: Map[String, Int],
    depth: Int
  )

  def alphaEq(t1: Expression, t2: Expression): Boolean =
    loop(List(Frame(t1, t2, Map.empty, Map.empty, 0)))

  @tailrec
  private def loop(stack: List[Frame]): Boolean =
    stack match
      case Nil => true
      case Frame(left, right, envL, envR, depth) :: rest =>
        (left, right) match
          case (Variable(x), Variable(y)) =>
            if sameVar(x, y, envL, envR) then loop(rest) else false
          case (Abstraction(x, b1), Abstraction(y, b2)) =>
            val next = Frame(b1, b2, envL.updated(x, depth), envR.updated(y, depth), depth + 1)
            loop(next :: rest)
          case (Application(f1, a1), Application(f2, a2)) =>
            val fnFrame = Frame(f1, f2, envL, envR, depth)
            val argFrame = Frame(a1, a2, envL, envR, depth)
            loop(fnFrame :: argFrame :: rest)
          case _ => false

  private def sameVar(x: String, y: String, envL: Map[String, Int], envR: Map[String, Int]): Boolean =
    (envL.get(x), envR.get(y)) match
      case (Some(d1), Some(d2)) => d1 == d2
      case (None, None)         => x == y
      case _                    => false
```

Verified implementation commit: `d2605dd71cf829494fec034fbc44066bd6ede2bc` (verified alpha-equivalence implementation).

## Manual changes afterwards
Fixed a type mismatch with the `Abstraction` ADT constructor (`variable: Variable` rather than `String`) by passing `vL.name` and `vR.name` to `envL.updated` and `envR.updated`.
Flattened the nested `match` expressions (`stack match` and `(left, right) match`) into a single `worklist match` using nested `Frame` patterns to fix an F-10 violation (reducing maximum branching depth from 3 to 2).
Moved `@tailrec def loop` inside `alphaEq` instead of keeping it as a separate object-level private method.
Renamed `Frame` fields (`envL`/`envR` -> `envLeft`/`envRight`), `alphaEq` parameters (`t1`/`t2` -> `left`/`right`), and local identifiers in `loop` (`stack` -> `worklist`, `b1`/`b2` -> `bodyL`/`bodyR`, `f1`/`a1`/`f2`/`a2` -> `fL`/`aL`/`fR`/`aR`) for readability.
The original log reported `50cda4844a385869c693fdd7471e10aa35a2343b`, which is not available in this repository. The corresponding alpha-equivalence implementation was verified in `d2605dd71cf829494fec034fbc44066bd6ede2bc`.
