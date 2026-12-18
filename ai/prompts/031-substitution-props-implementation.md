# PROMPT-031: property-based tests for P1-2 and P1-3
- Date: 2026-12-15
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: 1fd623589bdbef5965fbf20e30655046a7737778
- Starting commit provenance: preserved on the original branch, outside main; nearest common ancestor with main: bdc6f89428a3b64f9b6ae82ff5b55f7a117d424e (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: P1-2, P1-3, T-1, T-2, T-3, T-4, T-5

## Prompt (verbatim)
```text
так, зупинимося на p1-2 та p1-3. для -2 логіка приблизно така:
нехай маємо t, x та s, то тоді для !freeVars(t).contains(x) виконується підстановка substitute(t, x, s) і вона має бути а-еквівалентною  t, типу alphaEq(*підстановка*, t)

щодо -3:
якщо маємо множину вільних змінник терма t (freeVars(t)), і вона містить x, то всі ці входження вилучаються з freeVars(t), і freeVars(t) об'єднується з freeVars(s). тобто до freeVars(t) додаються всі вільні змінні s. в іншому ж випадку s не підставляються до freeVars(t)

чи все ок по логіці? якщо так, то оформити через property("P1- ...") =
```

## Result
Validated the logic of P1-2 and P1-3 and generated an initial ScalaCheck `Properties` template (`SubstitutionProps`) with placeholders for the team's term generator. Adapted and committed as `src/test/scala/variables/VariablesProps.scala` in commit `9e240b6cd2196493b9c48b81fd8d2e03253e76c3`.
```scala
package variables

import org.scalacheck.Prop.forAll
import org.scalacheck.{Gen, Properties}
import terms.terms.Expression
import variables.AlphaEquivalence.alphaEq
import variables.FreeVariables.freeVars
import variables.FreshNames.freshName
import variables.Substitution.substitute
// Import the team's size-bounded expression generator and variable pool (T-2)

object SubstitutionProps extends Properties("SubstitutionProps"):

  // Replace placeholders with the team's generator and variable pool (<= 5 valid identifiers, T-2)
  private val varPool: Seq[String]     = ???
  private val genVarName: Gen[String]  = Gen.oneOf(varPool)
  private val genExpr: Gen[Expression] = ???

  private val genExprAndNonFreeVar: Gen[(Expression, String)] =
    for
      t <- genExpr
      fv         = freeVars(t)
      candidates = varPool.filterNot(fv.contains)
      x <-
        if candidates.nonEmpty then Gen.oneOf(candidates)
        else Gen.const(freshName(varPool.headOption.getOrElse("x"), fv))
    yield (t, x)

  property("P1-2 substitution of non-free variable preserves alpha-equivalence") =
    forAll(genExprAndNonFreeVar, genExpr) { case ((t, x), s) =>
      alphaEq(substitute(t, x, s), t)
    }

  property("P1-3 free variables after substitution") =
    forAll(genExpr, genVarName, genExpr) { (t, x, s) =>
      val fvT = freeVars(t)
      val expected =
        if fvT.contains(x) then (fvT - x) ++ freeVars(s)
        else fvT
      freeVars(substitute(t, x, s)) == expected
    }
```

Implementation/result commit: `9e240b6cd2196493b9c48b81fd8d2e03253e76c3` (substitution properties); integrated into main as `4c47aa8f16443a41e6b62729b5b37ae892e6c04e`.

## Manual changes afterwards
Renamed the test file and suite to `src/test/scala/variables/VariablesProps.scala` (`VariablesProps`); connected the team's actual generators (`genExpression`, `genVariableName`) from `terms.generators.*`; replaced the constructive `genExprAndNonFreeVar` generator in P1-2 with ScalaCheck implication filtering `(!freeVars(t).contains(x)) ==>` over `forAll(genExpression, genVariableName, genExpression)`; adjusted property names.
