package terms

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
