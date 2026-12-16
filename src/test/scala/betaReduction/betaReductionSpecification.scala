package betaReduction

import betaReduction.NormalizationResult.*
import org.scalacheck.*
import org.scalacheck.Prop.forAll
import terms.expressions.Application
import terms.generators.*
import variables.*

object betaReductionSpecification extends Properties("Beta reduction"):

  property("P1-4: Beta reduction preserves yielding new FV") = forAll(genExpression): (expression) =>
    val fv            = FreeVariables.freeVars(expression)
    val newExpression = betaStep(expression).getOrElse(expression)
    val newFv         = FreeVariables.freeVars(newExpression)
    newFv.forall(fv.contains)

  property("P1-5: betaStep returns None exactly for normal forms") = forAll(genExpression): term =>
    betaStep(term).isEmpty == !hasRedex(term)

  property("P1-5: normalization preserves normal forms in zero steps") =
    forAll(genExpression.suchThat(term => !hasRedex(term)), Gen.choose(0, 10000)): (term, limit) =>
      normalization(term, limit) == Right(NormalizationResult.Normal(term, 0, atLimit = limit == 0))

  property("P1-6: normalization respects the step limit") =
    forAll(genExpression, genAbstraction, Gen.frequency(1 -> Gen.const(0), 3 -> Gen.choose(1, 20))):
      (term, abstraction, n) =>
        List(term, Application(abstraction, term)).forall: input =>
          normalization(input, n) match
            case Right(Normal(result, k, atLimit)) =>
              k >= 0 && k <= n && atLimit == (k == n) && !hasRedex(result)
            case Right(LimitReached(result, k)) =>
              k == n && hasRedex(result) && (n != 0 || result == input)
            case Left(_) => false
