package betaReduction

import terms.expressions.*
import scala.annotation.tailrec

def hasRedex(term: Expression): Boolean =
  @tailrec
  def search(pending: List[Expression]): Boolean =
    pending match
      case Nil                                        => false
      case Application(Abstraction(_, _), _) :: _     => true
      case Application(left, right) :: rest           => search(left :: right :: rest)
      case Abstraction(_, body) :: rest               => search(body :: rest)
      case Variable(_) :: rest                        => search(rest)

  search(List(term))
