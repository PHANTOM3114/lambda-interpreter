package terms

import betaReduction.NormalizationResult.*
import betaReduction.normalization
import org.scalacheck.*
import org.scalacheck.Prop.{forAll, propBoolean}
import terms.expressions.*
import terms.generators.*
import variables.AlphaConversion.*
import variables.AlphaEquivalence.*
import variables.FreeVariables.freeVars

object AlphaReflexivitySpecification extends Properties("Terms Alpha Reflexivity"):

  property("P1-1: alpha-equivalence is reflexive") = forAll(genExpression): (expression) =>
    alphaEq(expression, expression)

  property("P1-1: alpha-conversion preserves alpha-equivalence") = forAll(genAbstraction, genVariableName): (term, z) =>
    val newTerm = alphaConvert(term, z)

    newTerm match
      case Some(newTerm) => alphaEq(term, newTerm)
      case None          => freeVars(term).contains(z)

  property("P1-7: normalization is invariant under bound variable renaming") =
    forAll(genAbstraction, genExpression, Gen.choose(0, 10)): (abstraction, expression, limit) =>
      alphaConvert(abstraction, abstraction.variable.name + "'") match
        case None => false
        case Some(renamed) =>
          val pairs = List(
            abstraction                          -> renamed,
            Application(abstraction, expression) -> Application(renamed, expression),
            Application(expression, abstraction) -> Application(expression, renamed),
          )
          pairs.forall: (original, variant) =>
            alphaEq(original, variant) && ((normalization(original, limit), normalization(variant, limit)) match
              case (Right(Normal(a, k, atA)), Right(Normal(b, j, atB))) =>
                k == j && atA == atB && alphaEq(a, b)
              case (Right(LimitReached(a, k)), Right(LimitReached(b, j))) =>
                k == j && alphaEq(a, b)
              case _ => false)
