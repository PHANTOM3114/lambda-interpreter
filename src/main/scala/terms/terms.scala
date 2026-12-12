package terms

object terms:

  sealed trait Expression

  case class Variable(name: String)                                               extends Expression
  case class Application(expressionLeft: Expression, expressionRight: Expression) extends Expression
  case class Abstraction(variable: Variable, expression: Expression)              extends Expression
