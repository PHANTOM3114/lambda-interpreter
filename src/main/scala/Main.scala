package cliParser

import evaluation.Processing

private def run(options: Options): Either[String, Unit] =
  options.mode match
    case Mode.Interactive => Interactive.run(input => Processing.line(options.maxSteps, input))
    case Mode.Batch(input, output) =>
      Batch.packetHandler(input, output, options.maxSteps).map(message => println(message))

@main def main(args: String*): Unit =
  parseArgs(args).flatMap(run) match
    case Right(_) => ()
    case Left(message) =>
      Console.err.println(message)
      sys.exit(1)
