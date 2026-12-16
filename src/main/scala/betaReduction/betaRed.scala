package betaReduction

import scala.util.control.TailCalls.*
import terms.expressions.*
import variables.Substitution.*

def betaStep(term: Expression): Option[Expression] =
  betaStepRec(term).result

private def betaStepRec(term: Expression): TailRec[Option[Expression]] =
  term match
    case Application(Abstraction(Variable(name), body), right) =>
      done(Some(substitute(body, name, right)))
    case Application(left, right) =>
      tailcall(betaStepRec(left)).flatMap:
        case Some(newLeft) => done(Some(Application(newLeft, right)))
        case None =>
          tailcall(betaStepRec(right)).map: result =>
            result.map(newRight => Application(left, newRight))
    case Variable(_) => done(None)
    case Abstraction(Variable(name), body) =>
      tailcall(betaStepRec(body)).map:
        case Some(newBody) => Some(Abstraction(Variable(name), newBody))
        case None          => None
