package variables

import AllVars.allVars
import FreeVariables.freeVars
import FreshNames.freshName
import scala.util.control.TailCalls.*
import terms.expressions.*

object Substitution:

  def substitute(expr: Expression, target: String, replacement: Expression): Expression =
    val replacementFV = freeVars(replacement)
    substRec(expr, target, replacement, replacementFV).result

  private def substRec(
    expr: Expression,
    target: String,
    replacement: Expression,
    replacementFV: Set[String],
  ): TailRec[Expression] =
    expr match
      case Variable(name) =>
        if name == target then done(replacement) else done(expr)
      case Application(left, right) =>
        for
          newLeft  <- tailcall(substRec(left, target, replacement, replacementFV))
          newRight <- tailcall(substRec(right, target, replacement, replacementFV))
        yield Application(newLeft, newRight)
      case abs @ Abstraction(_, _) =>
        tailcall(substAbs(abs, target, replacement, replacementFV))

  private def substAbs(
    abs: Abstraction,
    target: String,
    replacement: Expression,
    replacementFV: Set[String],
  ): TailRec[Expression] =
    val param = abs.variable.name
    val body  = abs.expression
    if param == target || !freeVars(body).contains(target) then done(abs)
    else if replacementFV.contains(param) then
      val fresh = freshName(param, allVars(body) ++ replacementFV + target + param)
      for
        renamedBody <- tailcall(substRec(body, param, Variable(fresh), Set(fresh)))
        finalBody   <- tailcall(substRec(renamedBody, target, replacement, replacementFV))
      yield Abstraction(Variable(fresh), finalBody)
    else tailcall(substRec(body, target, replacement, replacementFV)).map(Abstraction(abs.variable, _))
