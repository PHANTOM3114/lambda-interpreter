# PROMPT-061: P3-4 abstraction sugar property implementation
- Date: 2026-12-17
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: 81fd66992643c499daf1ebafe7cc622347789bf1
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: eaedb980ce74893fa752dece8326a6d4ffb36caa (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: P3-4, T-1, T-2, T-3, T-4, T-5

## Prompt (verbatim)
```text
окей, тоді треба додати реалізацію
```
(Attached file: `ParserSpecification.scala`, matching `src/test/scala/parser/ParserSpecification.scala`.)

## Result
Generated an initial `P3-4` property test (`genParameters` and `property("P3-4: ...")`) for `src/test/scala/parser/ParserSpecification.scala` checking sugared and desugared `λ`/`\` abstraction forms against the expected nested `Abstraction` tree.
```scala
package parser

import org.scalacheck.*
import org.scalacheck.Prop.forAll
import printer.termPrinter
import terms.expressions.*
import terms.generators.*

object ParserSpecification extends Properties("Parser"):

  property("P3-1: parsing a printed term preserves structural equality") = forAll(genExpression): (term) =>
    val printed = termPrinter(term)
    val parsed  = termParser.parseAll(printed)
    parsed == Right(term)

  property("P3-2: parsing totality") = forAll(Arbitrary.arbitrary[String]): input =>
    termParser.parseAll(input) match
      case Right(_) => true
      case Left(_)  => true

  property("P3-3: redundant parentheses preserve structural equality") = forAll(genExpression): (term) =>
    val printed = termPrinter(term)
    val variants = parenthesisPairs(printed) match
      case Nil => List(s"($printed)")
      case pairs =>
        pairs.map: (open, close) =>
          val group = printed.slice(open, close + 1)
          printed.patch(open, s"($group)", group.length)

    variants.forall(input => termParser.parseAll(input) == Right(term))

  private def parenthesisPairs(printed: String): List[(Int, Int)] =
    val (_, pairs) = printed.iterator.zipWithIndex.foldLeft((List.empty[Int], List.empty[(Int, Int)])):
      case ((openings, pairs), ('(', index)) =>
        (index :: openings, pairs)
      case ((open :: remaining, pairs), (')', close)) =>
        (remaining, (open, close) :: pairs)
      case (state, _) =>
        state
    pairs

  property("P3-3: extra whitespace preserves structural equality") = forAll(genExpression): (term) =>
    val printedTerm = termPrinter(term)
    val whitespace  = List(" ", "\t", "\n", "\r")

    whitespace.forall: space =>
      val spacedTerm = printedTerm.flatMap: symbol =>
        symbol match
          case '(' | ')' | 'λ' | '\\' | '.' => s"$space$symbol$space"
          case ' ' | '\t' | '\n' | '\r'     => s"$symbol$space"
          case _                            => symbol.toString

      termParser.parseAll(s"$space$spacedTerm$space") == Right(term)

  property("P3-3: lambda symbol replacement preserves structural equality") = forAll(genExpression): (term) =>
    val printedTerm = termPrinter(term)
    val replacedTerm = printedTerm.map:
      case 'λ'    => '\\'
      case symbol => symbol

    termParser.parseAll(replacedTerm) == Right(term)

  private val genParameters: Gen[List[String]] =
    Gen.choose(1, 6).flatMap(count => Gen.listOfN(count, genVariableName))

  property("P3-4: multi-parameter abstraction sugar parses to nested abstractions") =
    forAll(genParameters, genExpression): (params, body) =>
      val expected    = params.foldRight(body)((name, acc) => Abstraction(Variable(name), acc))
      val printedBody = termPrinter(body)
      val variants = List("λ", "\\").flatMap: symbol =>
        val sugared   = s"$symbol${params.mkString(" ")}.$printedBody"
        val desugared = s"${params.map(name => s"$symbol$name.").mkString}$printedBody"
        List(sugared, desugared)

      variants.forall(input => parse(input) == Right(expected))
```

Implementation/result commit: `90fb9317e93f29301822906fc01abaa68efcb679` (multi-parameter abstraction property); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards
Rewrote the generated `P3-4` property in `src/test/scala/parser/ParserSpecification.scala`: switched imports to `terms.generators.{*, given}` and used ScalaCheck `Arbitrary` parameters `(first: Variable, second: Variable, rest: List[Variable], body: Expression)` instead of a dedicated `genParameters` generator (guaranteeing at least two parameters). After technical audition commited changes `90fb9317e93f29301822906fc01abaa68efcb679`.