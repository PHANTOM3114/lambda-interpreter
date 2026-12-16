package parser

import org.scalacheck.*
import org.scalacheck.Prop.forAll

import printer.termPrinter
import terms.generators.*

object ParserSpecification extends Properties("Parser"):

  property("P3-1: parsing a printed term preserves structural equality") = forAll(genExpression): (term) =>
    val printed = termPrinter(term)
    val parsed = termParser.parseAll(printed)
    parsed == Right(term)

  property("P3-2: parsing totality") =
    forAll(Arbitrary.arbitrary[String]): input =>
      termParser.parseAll(input) match
        case Right(_) => true
        case Left(_)  => true

