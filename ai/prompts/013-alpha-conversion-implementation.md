# PROMPT-013: alpha-conversion implementation
- Date: 2026-12-14
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: d0bca064b148622b0cbdd1ff5e438a8657dacb4a
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: c05007c73a3a94085ed2e4f41aab398e05e7eee6 (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: L1-3, F-5, F-7, F-9, F-10, L1-8

## Prompt (verbatim)
```text
щодо L1-3 (alphaConvert) думки такі:
є чотири сценарії роботи:
при перейменуванні відбудеться захоплення вільної змінної
нове ім'я відповідає попередньому (без змін)
нове ім'я не заважає вільним входженням попереднього (замінити вільні входження на нове ім'я)
нове ім'я збігається з вільною змінною внутрішнього терму (перейменувати внутрішню змінну на свіже ім'я, потім замінити входження на нове ім'я)

тобто перевірка на ім'я:
якщо newName збігається з abs.variable.name, то одразу повертаємо Some(abs)
якщо freeVars(abs).contains(newName), то повертаємо None
якщо не те й не се, запускаємо трамполін renameRec і загортаємо нове тіло в Some(Abstraction(Variable(newName), newBody))

функція allVars через @tailrec збирає всі імена (вільні й зв'язані) у підтермі

функція freshName через @tailrec додає штрих ' доти, доки ім'я не вийде за межі avoid

у renameRec обробляємо Variable, Application і передаємо Abstraction у tailcall(renameAbs(..))

у renameAbs перевіряємо shadowing (param == from) або відсутність вільних входжень from, а при param == to спершу перейменовуємо внутрішній зв'язувач на fresh, а потім замінюємо from на to через for yield у TailRec

якщо все ок по логіці та вимогах, потрібна реалізація
```

## Result
Validated the four-case α-conversion design and generated an initial implementation of `variables.AlphaConversion` (`alphaConvert`, `allVars`, `freshName`, `renameRec`, `renameAbs`).
```scala
object AlphaConversion:
  def alphaConvert(abs: Abstraction, newName: String): Option[Abstraction] =
    val Abstraction(Variable(oldName), body) = abs
    if newName == oldName then Some(abs)
    else if freeVars(abs).contains(newName) then None
    else
      val newBody = renameRec(body, oldName, newName).result
      Some(Abstraction(Variable(newName), newBody))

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

  @tailrec
  private def freshName(base: String, avoid: Set[String]): String =
    if avoid.contains(base) then freshName(s"$base'", avoid)
    else base

  private def renameRec(
      expr: Expression,
      from: String,
      to: String
  ): TailRec[Expression] =
    expr match
      case Variable(name) =>
        if name == from then done(Variable(to)) else done(expr)
      case Application(left, right) =>
        for
          newLeft <- tailcall(renameRec(left, from, to))
          newRight <- tailcall(renameRec(right, from, to))
        yield Application(newLeft, newRight)
      case Abstraction(Variable(param), body) =>
        tailcall(renameAbs(param, body, from, to))

  private def renameAbs(
      param: String,
      body: Expression,
      from: String,
      to: String
  ): TailRec[Expression] =
    if param == from || !freeVars(body).contains(from) then
      done(Abstraction(Variable(param), body))
    else if param == to then
      val fresh = freshName(param, allVars(body) + from + to)
      for
        renamedBody <- tailcall(renameRec(body, param, fresh))
        finalBody <- tailcall(renameRec(renamedBody, from, to))
      yield Abstraction(Variable(fresh), finalBody)
    else
      tailcall(renameRec(body, from, to))
        .map(newBody => Abstraction(Variable(param), newBody))
```

Implementation/result commit: `4fd16824795cfd35bbe3a841936e57f22dc778df` (alpha-conversion implementation); integrated into main as `ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af`.

## Manual changes afterwards
Refactored the generated code before committing: replaced pattern-match destructuring in `alphaConvert` with `abs.variable.name` and `abs.expression`; made `freshName` public, moved recursion into an inner `@tailrec def loop`, and started candidate generation from `base + "'"` instead of `base`; passed `abs @ Abstraction(_, _)` directly to `renameAbs` to reuse `abs` and `abs.variable` without unnecessary node reconstruction.
