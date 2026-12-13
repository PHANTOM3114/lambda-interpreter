package terms

object expressions:

  sealed trait Expression

  case class Variable(name: String) extends Expression:
    override def toString: String = s"$name"

  case class Application(expressionLeft: Expression, expressionRight: Expression) extends Expression:
    override def toString: String = s"$expressionLeft $expressionRight"

  case class Abstraction(variable: Variable, expression: Expression) extends Expression:
    override def toString: String = s"λ$variable.$expression"
