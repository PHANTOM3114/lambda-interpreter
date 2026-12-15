package variables

import scala.annotation.tailrec
import terms.terms.*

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
        case Frame(Variable(x), Variable(y), envL, envR, _) :: rest =>
          if sameVar(x, y, envL, envR) then loop(rest)
          else false
        case Frame(Abstraction(vL, bodyL), Abstraction(vR, bodyR), envL, envR, d) :: rest =>
          val nextFrame = Frame(bodyL, bodyR, envL.updated(vL.name, d), envR.updated(vR.name, d), d + 1)
          loop(nextFrame :: rest)
        case Frame(Application(fL, aL), Application(fR, aR), envL, envR, d) :: rest =>
          val fFrame = Frame(fL, fR, envL, envR, d)
          val aFrame = Frame(aL, aR, envL, envR, d)
          loop(fFrame :: aFrame :: rest)
        case _ => false

    loop(List(Frame(left, right, Map.empty, Map.empty, 0)))

  private def sameVar(x: String, y: String, envL: Map[String, Int], envR: Map[String, Int]): Boolean =
    (envL.get(x), envR.get(y)) match
      case (Some(d1), Some(d2)) => d1 == d2
      case (None, None)         => x == y
      case _                    => false
