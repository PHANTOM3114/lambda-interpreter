//package cliParser
//
//private def run(options: Options): Either[String, Unit] =
//  options.mode match
//    case Mode.Interactive => Interactive.run(_ => "Not implemented yet")
//    case Mode.Batch(input, output) =>
//      Batch.packetHandler(input, output, options.maxSteps).map(message => println(message))
//
//@main def main(args: String*): Unit =
//  parseArgs(args).flatMap(run) match
//    case Right(_) => ()
//    case Left(message) =>
//      Console.err.println(message)
//      sys.exit(1)

import terms.expressions.*
import printer.*

@main def main(): Unit =

  println("--- Printer placeholder test ---")

  val term: Expression = Abstraction(Variable("x"), Application(Variable("x"), Variable("y")))
  println(termPrinter(term))
