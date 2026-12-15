package variables

import scala.annotation.tailrec
import terms.expressions.*

object AlphaEquivalence:

  final private case class Frame(
    left: Expression,
    right: Expression,
    envLeft: Map[String, Int],
    envRight: Map[String, Int],
    depth: Int,
  )

  def alphaEq(left: Expression, right: Expression): Boolean =
    @tailrec
    def loop(worklist: List[Frame]): Boolean =
      worklist match
        case Nil => true
        case Frame(Variable(x), Variable(y), envLeft, envRight, _) :: rest =>
          if sameVar(x, y, envLeft, envRight) then loop(rest)
          else false
        case Frame(Abstraction(vLeft, bodyLeft), Abstraction(vRight, bodyRight), envLeft, envRight, d) :: rest =>
          val nextFrame =
            Frame(bodyLeft, bodyRight, envLeft.updated(vLeft.name, d), envRight.updated(vRight.name, d), d + 1)
          loop(nextFrame :: rest)
        case Frame(Application(fLeft, aLeft), Application(fRight, aRight), envLeft, envRight, d) :: rest =>
          val fFrame = Frame(fLeft, fRight, envLeft, envRight, d)
          val aFrame = Frame(aLeft, aRight, envLeft, envRight, d)
          loop(fFrame :: aFrame :: rest)
        case _ => false

    loop(List(Frame(left, right, Map.empty, Map.empty, 0)))

  private def sameVar(x: String, y: String, envL: Map[String, Int], envR: Map[String, Int]): Boolean =
    (envL.get(x), envR.get(y)) match
      case (Some(d1), Some(d2)) => d1 == d2
      case (None, None)         => x == y
      case _                    => false
