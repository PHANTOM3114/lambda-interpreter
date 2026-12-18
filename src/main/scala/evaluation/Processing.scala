package evaluation

import betaReduction.InvalidLimit
import betaReduction.NormalizationResult
import betaReduction.normalization
import parser.parse
import printer.termPrinter
import terms.expressions.Expression

private enum ProcessingResult:
  case Normal(term: Expression, steps: Int)
  case LimitReached(term: Expression, steps: Int)
  case Error(message: String)

object Processing:

  def line(maxSteps: Int, input: String): String =
    format(evaluate(maxSteps, input))

  def batch(maxSteps: Int, input: String): String =
    if input.isEmpty then ""
    else
      val parts = input.split("\r?\n", -1)
      val lines = if input.endsWith("\n") then parts.iterator.take(parts.length - 1) else parts.iterator
      lines.map(text => line(maxSteps, text) + "\n").mkString

  private def evaluate(maxSteps: Int, input: String): ProcessingResult =
    parse(input) match
      case Left(error) =>
        ProcessingResult.Error(s"At offset ${error.offset}: ${error.message}")
      case Right(expression) =>
        normalization(expression, maxSteps) match
          case Right(NormalizationResult.Normal(term, steps, _)) =>
            ProcessingResult.Normal(term, steps)
          case Right(NormalizationResult.LimitReached(term, limit)) =>
            ProcessingResult.LimitReached(term, limit)
          case Left(InvalidLimit) =>
            ProcessingResult.Error("Step limit must be non-negative")

  private def format(result: ProcessingResult): String =
    result match
      case ProcessingResult.Normal(term, steps)       => s"NORMAL $steps ${termPrinter(term)}"
      case ProcessingResult.LimitReached(term, steps) => s"LIMIT $steps ${termPrinter(term)}"
      case ProcessingResult.Error(message)            => s"ERROR $message"
