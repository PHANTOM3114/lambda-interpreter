package terms

import scala.util.control.TailCalls.*

object expressions:

  sealed trait Expression:
    def render: TailRec[String]
    final override def toString: String = render.result

  case class Variable(name: String) extends Expression:
    override def render: TailRec[String] = done(name)

  case class Application(expressionLeft: Expression, expressionRight: Expression) extends Expression:

    override def render: TailRec[String] =
      for
        left  <- tailcall(expressionLeft.render)
        right <- tailcall(expressionRight.render)
      yield s"(($left) ($right))"

  case class Abstraction(variable: Variable, expression: Expression) extends Expression:

    override def render: TailRec[String] =
      for body <- tailcall(expression.render)
      yield s"(λ${variable.name}.($body))"
