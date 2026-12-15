package terms

import org.scalacheck.*
import org.scalacheck.Gen.lzy
import terms.expressions.*

object generators:
  val genVariableName: Gen[String] = Gen.oneOf("x", "y", "z", "p", "q")

  val genVariable: Gen[Variable] =
    for name <- genVariableName
    yield Variable(name)

  val genApplication: Gen[Application] =
    Gen.sized(size =>
      for
        left  <- Gen.resize(size - 1, genExpression)
        right <- Gen.resize(size - 1, genExpression)
      yield Application(left, right)
    )

  val genAbstraction: Gen[Abstraction] =
    Gen.sized(size =>
      for
        variable   <- genVariable
        expression <- Gen.resize(size - 1, genExpression)
      yield Abstraction(variable, expression)
    )

  lazy val genExpression: Gen[Expression] =
    Gen.sized(size =>
      if size <= 0 then genVariable
      else Gen.frequency((2, lzy(genVariable)), (1, lzy(genApplication)), (1, lzy(genAbstraction)))
    )

  given Arbitrary[Variable]    = Arbitrary(genVariable)
  given Arbitrary[Application] = Arbitrary(genApplication)
  given Arbitrary[Abstraction] = Arbitrary(genAbstraction)
  given Arbitrary[Expression]  = Arbitrary(genExpression)
