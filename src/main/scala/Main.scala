import printer.*
import terms.terms.*

@main def main(): Unit =
  println("--- Printer placeholder test ---")
  val term: Expression = Abstraction(Variable("x"), Application(Variable("x"), Variable("y")))

  println(termPrinter(term))
