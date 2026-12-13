import printer.*
import terms.expressions.*

@main def main(): Unit =
  println("--- Printer placeholder test ---")
  val term: Expression = Abstraction(Variable("x"), Application(Variable("x"), Variable("y")))

  println(termPrinter(term))
