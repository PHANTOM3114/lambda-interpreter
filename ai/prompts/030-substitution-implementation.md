# PROMPT-030: capture-avoiding substitution implementation
- Date: 2026-12-15
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: d2605dd71cf829494fec034fbc44066bd6ede2bc
- Setup in effect: AGENTS.md
- Requirements addressed: L1-5, L1-3, F-5, F-7, F-9, F-10, L1-8

## Prompt (verbatim)
```text
для підстановок має використовуватися функція свіжого імені, що була в а-конверсії. її виносимо окремо, і підключаємо до обох файлів, аби не дублювати код. далі накинь варіант імплементації l1-5
```
(Attached file: `FreshNames.scala`, matching `src/main/scala/variables/FreshNames.scala`.)

## Result
Verified `variables.FreshNames` (`src/main/scala/variables/FreshNames.scala`), updated `src/main/scala/variables/AlphaConversion.scala` to import `FreshNames.freshName`, and generated a trampoline-based (`TailRec`) implementation of `variables.Substitution.substitute`.
```scala
object Substitution:

  def substitute(expr: Expression, target: String, replacement: Expression): Expression =
    val replacementFV = freeVars(replacement)
    substRec(expr, target, replacement, replacementFV).result

  private def allVars(expr: Expression): Set[String] =
    @tailrec
    def loop(worklist: List[Expression], acc: Set[String]): Set[String] =
      worklist match
        case Nil => acc
        case Variable(name) :: rest =>
          loop(rest, acc + name)
        case Abstraction(Variable(name), body) :: rest =>
          loop(body :: rest, acc + name)
        case Application(left, right) :: rest =>
          loop(left :: right :: rest, acc)
    loop(List(expr), Set.empty)

  private def substRec(
      expr: Expression,
      target: String,
      replacement: Expression,
      replacementFV: Set[String]
  ): TailRec[Expression] =
    expr match
      case Variable(name) =>
        if name == target then done(replacement) else done(expr)
      case Application(left, right) =>
        for
          newLeft <- tailcall(substRec(left, target, replacement, replacementFV))
          newRight <- tailcall(substRec(right, target, replacement, replacementFV))
        yield Application(newLeft, newRight)
      case abs @ Abstraction(_, _) =>
        tailcall(substAbs(abs, target, replacement, replacementFV))

  private def substAbs(
      abs: Abstraction,
      target: String,
      replacement: Expression,
      replacementFV: Set[String]
  ): TailRec[Expression] =
    val param = abs.variable.name
    val body = abs.expression
    if param == target || !freeVars(body).contains(target) then done(abs)
    else if replacementFV.contains(param) then
      val fresh = freshName(param, allVars(body) ++ replacementFV + target + param)
      for
        renamedBody <- tailcall(substRec(body, param, Variable(fresh), Set(fresh)))
        finalBody <- tailcall(substRec(renamedBody, target, replacement, replacementFV))
      yield Abstraction(Variable(fresh), finalBody)
    else
      tailcall(substRec(body, target, replacement, replacementFV))
        .map(Abstraction(abs.variable, _))
```

Implementation/result commit: `b1dab33d4358d361c007e8519b09aed3f712487f` (capture-avoiding substitution); integrated into main as `bdc6f89428a3b64f9b6ae82ff5b55f7a117d424e`.

## Manual changes afterwards
Extracted the duplicated `allVars` helper into a separate module `src/main/scala/variables/AllVars.scala`, updated `src/main/scala/variables/AlphaConversion.scala` and `src/main/scala/variables/Substitution.scala` to import `AllVars.allVars`, and applied formatting adjustments.
Commited changes `b1dab33d4358d361c007e8519b09aed3f712487f`