package variables

import scala.annotation.tailrec
import terms.expressions.*

object AllVars:

  def allVars(expr: Expression): Set[String] =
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
