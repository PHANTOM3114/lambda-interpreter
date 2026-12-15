package variables

import org.scalacheck.Prop.*
import org.scalacheck.Properties
import terms.generators.*
import variables.AlphaEquivalence.alphaEq
import variables.FreeVariables.freeVars
import variables.Substitution.substitute

object VariablesProps extends Properties("VariablesProps"):

  property("P1-2: substitution of non-free variable preserves term up to alpha-equivalence") =
    forAll(genExpression, genVariableName, genExpression) { (t, x, s) =>
      (!freeVars(t).contains(x)) ==> {
        val substituted = substitute(t, x, s)
        alphaEq(substituted, t)
      }
    }

  property("P1-3: free variables after substitution follow set-theoretic law") =
    forAll(genExpression, genVariableName, genExpression) { (t, x, s) =>
      val fvT = freeVars(t)
      val expected =
        if fvT.contains(x) then (fvT - x) ++ freeVars(s)
        else fvT
      val actual = freeVars(substitute(t, x, s))
      actual == expected
    }
