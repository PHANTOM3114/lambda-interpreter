package betaReduction

import scala.annotation.tailrec
import terms.expressions.Expression

enum NormalizationResult:
  case Normal(term: Expression, steps: Int, atLimit: Boolean)
  case LimitReached(term: Expression, limit: Int)

case object InvalidLimit

def normalization(term: Expression, maxSteps: Int): Either[InvalidLimit.type, NormalizationResult] =
  import NormalizationResult.*

  @tailrec
  def loop(current: Expression, steps: Int): NormalizationResult =
    betaStep(current) match
      case None                         => Normal(current, steps, atLimit = steps == maxSteps)
      case Some(_) if steps == maxSteps => LimitReached(current, maxSteps)
      case Some(next)                   => loop(next, steps + 1)

  if maxSteps < 0 then Left(InvalidLimit)
  else Right(loop(term, 0))
