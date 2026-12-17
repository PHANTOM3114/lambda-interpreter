package parser

import cats.parse.Parser
import cats.parse.Parser0
import terms.expressions.*

final case class ParseError(offset: Int, message: String)

val lambdaParser: Parser[Unit]     = Parser.charIn('λ', '\\').void
val dotParser: Parser[Unit]        = Parser.char('.')
val openParenParser: Parser[Unit]  = Parser.char('(')
val closeParenParser: Parser[Unit] = Parser.char(')')

val whitespaceParser: Parser0[Unit] =
  Parser.charIn(' ', '\t', '\n', '\r').rep0.void

private def isNameChar(c: Char, atStart: Boolean): Boolean =
  c match
    case letter if ('a' to 'z').contains(letter) || ('A' to 'Z').contains(letter) =>
      !atStart || letter.isLower
    case '_'                                   => !atStart
    case digit if digit >= '0' && digit <= '9' => !atStart
    case '\''                                  => false
    case _                                     => false

private val firstLetter = Parser.charWhere(c => isNameChar(c, atStart = true))
private val nameChar    = Parser.charWhere(c => isNameChar(c, atStart = false))
private val apostrophe  = Parser.char('\'')

val variableParse: Parser[String] =
  (firstLetter ~ nameChar.rep0 ~ apostrophe.rep0).string

val variableTermParser: Parser[Variable] =
  variableParse.map(Variable.apply)

private val parameterParser = variableTermParser <* whitespaceParser

private val abstractionHeader =
  lambdaParser *> whitespaceParser *> parameterParser.rep <* dotParser <* whitespaceParser

private val abstractionParse: Parser[(Variable, Expression)] =
  val header = whitespaceParser.with1 *> abstractionHeader
  (header ~ Parser.defer(termParser)).map:
    case (parameters, body) =>
      val nestedBody = parameters.tail.reverse.foldLeft(body): (term, parameter) =>
        Abstraction(parameter, term)
      (parameters.head, nestedBody)

val abstractionTermParser: Parser[Abstraction] =
  abstractionParse.map(Abstraction.apply)

private[parser] lazy val termParser: Parser[Expression] =
  val grouped =
    openParenParser *> whitespaceParser *>
      Parser.defer(termParser) <*
      closeParenParser <* whitespaceParser

  val atom: Parser[Expression] = parameterParser | grouped

  val application = (atom.rep ~ abstractionTermParser.?).map:
    case (atoms, lastArgument) =>
      val left = atoms.tail.foldLeft(atoms.head)(Application.apply)
      lastArgument.fold(left)(argument => Application(left, argument))

  whitespaceParser.with1 *> (abstractionTermParser | application)

private def toParseError(error: Parser.Error): ParseError =
  val expected = error.expected.toList.map(_.toString).distinct.mkString(", ")
  val message  = s"Expected $expected".replace("\r", "\\r").replace("\n", "\\n")
  ParseError(error.failedAtOffset, message)

def parse(input: String): Either[ParseError, Expression] =
  termParser.parseAll(input).left.map(toParseError)
