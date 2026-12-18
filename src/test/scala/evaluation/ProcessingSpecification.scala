package evaluation

import betaReduction.NormalizationResult.*
import betaReduction.normalization
import org.scalacheck.*
import org.scalacheck.Prop.forAll
import parser.parse
import printer.termPrinter
import terms.expressions.Application
import terms.generators.*
import variables.AlphaEquivalence.alphaEq

object ProcessingSpecification extends Properties("Processing"):

  private val genInputLine = Arbitrary.arbitrary[String].map(_.filterNot(c => c == '\r' || c == '\n'))
  private val genMaxSteps  = Gen.choose(0, Int.MaxValue)

  property("P4-1: processing returns one line with a valid status") = forAll(genInputLine, genMaxSteps):
    (input, maxSteps) =>
      val result         = Processing.line(maxSteps, input)
      val hasLineBreak   = result.exists(c => c == '\r' || c == '\n')
      val hasValidStatus = List("NORMAL ", "LIMIT ", "ERROR ").exists(result.startsWith(_))

      !hasLineBreak && hasValidStatus

  private val genRedex = for
    function <- genAbstraction
    argument <- genExpression
  yield Application(function, argument)

  private val genTerm  = Gen.resize(8, Gen.oneOf(genExpression, genRedex))
  private val genLimit = Gen.oneOf(Gen.const(0), Gen.const(1), Gen.choose(2, 20))

  property("P4-2: line status, step count and term match normalization") = forAll(genTerm, genLimit):
    (term, limit) =>
      val result = Processing.line(limit, termPrinter(term))
      result.split(" ", 3) match
        case Array(status, count, printed) =>
          normalization(term, limit) match
            case Right(Normal(expected, steps, _)) =>
              status == "NORMAL" && count == steps.toString && parse(printed).exists(alphaEq(_, expected))
            case Right(LimitReached(expected, steps)) =>
              status == "LIMIT" && count == steps.toString && parse(printed).exists(alphaEq(_, expected))
            case Left(_) => false
        case _ => false

  private val genLine = Gen.oneOf(genInputLine, genTerm.map(termPrinter), Gen.const(""))

  property("P4-3: batch preserves line results and order for LF and CRLF") = forAll(Gen.listOf(genLine), genLimit):
    (lines, limit) =>
      val expected = lines.map(line => Processing.line(limit, line) + "\n").mkString
      List("\n", "\r\n").forall: separator =>
        val joined = lines.mkString(separator)
        val terminated = if lines.isEmpty then "" else joined + separator
        // An empty final line needs its own terminator to be distinguishable from EOF.
        val withoutTerminator = lines.lastOption.contains("") || Processing.batch(limit, joined) == expected
        withoutTerminator && Processing.batch(limit, terminated) == expected
