package variables

import scala.annotation.tailrec
import terms.expressions.*

object FreeVariables:

  def freeVars(expr: Expression): Set[String] =
    @tailrec
    def loop(worklist: List[(Expression, Set[String])], acc: Set[String]): Set[String] =
      worklist match
        case Nil => acc
        case (Variable(name), bound) :: rest =>
          val nextAcc = if bound.contains(name) then acc else acc + name
          loop(rest, nextAcc)
        case (Abstraction(Variable(name), body), bound) :: rest =>
          loop((body, bound + name) :: rest, acc)
        case (Application(left, right), bound) :: rest =>
          loop((left, bound) :: (right, bound) :: rest, acc)

    loop(List((expr, Set.empty)), Set.empty)
