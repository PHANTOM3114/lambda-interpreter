package betaReduction

import betaReduction.NormalizationResult.*
import org.scalacheck.Properties
import reference.ReferenceTerms.*
import terms.expressions.*
import variables.AlphaEquivalence.alphaEq

object CoreReferenceSpecification extends Properties("Core references"):

  private def normal(input: Expression, steps: Int, expected: Expression): Boolean =
    normalization(input, 10000) match
      case Right(Normal(term, count, _)) => count == steps && alphaEq(term, expected)
      case _                             => false

  property("REF1 L1 identity") = normal(ref1, 1, y)
  property("REF3 L1 capture avoidance") = normal(ref3, 1, Abstraction(z, y))
  property("REF4 L1 capture avoidance in application") = normal(ref4, 1, Abstraction(z, Application(z, y)))
  property("REF5 L1 shadowing") = normal(ref5, 1, identityX)
  property("REF6 L1 reduction under a binder") = normal(ref6, 1, identityX)
  property("REF7 L1 argument reduction") = normal(ref7, 1, Application(x, z))

  property("REF8 L1 omega reaches the step limit") =
    normalization(ref8, 10000) match
      case Right(LimitReached(term, 10000)) => alphaEq(term, ref8)
      case _                                => false

  property("REF9 L1 normal order skips omega") = normal(ref9, 1, y)
  property("REF10 L1 S K K") = normal(ref10, 4, Abstraction(z, z))
  property("REF11 L1 Church addition") = normal(ref11, 6, church(4))
  property("REF13 L1 factorial of three") = normal(ref13, 646, church(6))
