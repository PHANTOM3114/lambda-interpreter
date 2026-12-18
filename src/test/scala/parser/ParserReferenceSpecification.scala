package parser

import org.scalacheck.Properties
import reference.ReferenceTerms.*

object ParserReferenceSpecification extends Properties("Parser references"):

  property("REF1 L3 identity") = parse("(λx.x) y") == Right(ref1)
  property("REF2 L3 ASCII lambda") = parse("(\\x.x) y") == Right(ref1)
  property("REF3 L3 nested binders") = parse("(λx.λy.x) y") == Right(ref3)
  property("REF4 L3 multiple parameters") = parse("(λx y.y x) y") == Right(ref4)
  property("REF5 L3 shadowing") = parse("(λx.λx.x) y") == Right(ref5)
  property("REF6 L3 abstraction body") = parse("λx.(λy.y) x") == Right(ref6)
  property("REF7 L3 grouped argument") = parse("x ((λy.y) z)") == Right(ref7)
  property("REF8 L3 omega") = parse("(λx.x x) (λx.x x)") == Right(ref8)
  property("REF9 L3 nested application") = parse("(λx.y) ((λx.x x) (λx.x x))") == Right(ref9)

  property("REF10 L3 S K K") =
    parse("(λx y z.x z (y z)) (λx y.x) (λx y.x)") == Right(ref10)

  property("REF11 L3 Church addition") =
    parse("(λm n f x.m f (n f x)) (λf x.f (f x)) (λf x.f (f x))") == Right(ref11)

  property("REF12 L3 trailing abstraction") = parse("(λf.f λx.x) λy.y") == Right(ref12)

  property("REF13 L3 factorial of three") =
    val input =
      "((λf.(λx.f (x x)) (λx.f (x x))) (λr n.(λn.n (λx.(λt f.f)) (λt f.t)) n (λf x.f x) " +
        "((λm n f.m (n f)) n (r ((λn f x.n (λg h.h (g f)) (λu.x) (λu.u)) n))))) (λf x.f (f (f x)))"
    parse(input) == Right(ref13)

  property("E1 L3 empty input") = parse("").isLeft
  property("E2 L3 missing body") = parse("λx.").isLeft
  property("E3 L3 missing parameter") = parse("λ.x").isLeft
  property("E4 L3 missing dot") = parse("λx y").isLeft
  property("E5 L3 unmatched opening parenthesis") = parse("(x").isLeft
  property("E6 L3 unmatched closing parenthesis") = parse("x )").isLeft
  property("E7 L3 uppercase initial") = parse("X").isLeft
  property("E8 L3 numeric initial") = parse("1").isLeft
