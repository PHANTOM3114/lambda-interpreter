package variables

import FreeVariables.freeVars
import scala.annotation.tailrec
import scala.util.control.TailCalls.*
import terms.expressions.*

object AlphaConversion:

  def alphaConvert(abs: Abstraction, newName: String): Option[Abstraction] =
    val oldName = abs.variable.name
    if newName == oldName then Some(abs)
    else if freeVars(abs).contains(newName) then None
    else
      val renamedBody = renameRec(abs.expression, oldName, newName).result
      Some(Abstraction(Variable(newName), renamedBody))

  def freshName(base: String, avoid: Set[String]): String =
    @tailrec
    def loop(candidate: String): String =
      if !avoid.contains(candidate) then candidate
      else loop(candidate + "'")
    loop(base + "'")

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

  private def renameRec(expr: Expression, from: String, to: String): TailRec[Expression] =
    expr match
      case Variable(name) =>
        if name == from then done(Variable(to)) else done(expr)
      case Application(left, right) =>
        for
          newLeft  <- tailcall(renameRec(left, from, to))
          newRight <- tailcall(renameRec(right, from, to))
        yield Application(newLeft, newRight)
      case abs @ Abstraction(_, _) =>
        tailcall(renameAbs(abs, from, to))

  private def renameAbs(abs: Abstraction, from: String, to: String): TailRec[Expression] =
    val param = abs.variable.name
    val body  = abs.expression
    if param == from || !freeVars(body).contains(from) then done(abs)
    else if param == to then
      val fresh = freshName(param, allVars(body) + from + to)
      for
        renamedBody <- tailcall(renameRec(body, param, fresh))
        finalBody   <- tailcall(renameRec(renamedBody, from, to))
      yield Abstraction(Variable(fresh), finalBody)
    else tailcall(renameRec(body, from, to)).map(Abstraction(abs.variable, _))
