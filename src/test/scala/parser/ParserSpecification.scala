package parser

import org.scalacheck.*
import org.scalacheck.Prop.forAll
import printer.termPrinter
import terms.expressions.*
import terms.generators.{*, given}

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

  property("P3-4: multi-parameter abstraction sugar desugars to nested abstractions") = forAll:
    (first: Variable, second: Variable, rest: List[Variable], body: Expression) =>
      val params      = first :: second :: rest
      val printedBody = termPrinter(body)
      val expected    = Right(params.foldRight(body)(Abstraction(_, _)))
      val desugared   = params.foldRight(printedBody)((v, acc) => s"λ${v.name}. $acc")
      val sugared     = s"${params.map(_.name).mkString(" ")}. $printedBody"

      List(s"λ$sugared", s"\\$sugared", desugared).forall(parse(_) == expected)
