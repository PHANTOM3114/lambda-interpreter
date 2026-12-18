
# PROMPT-058: ParseError and parse entry point implementation
- Date: 2026-12-17
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: c63de796e6448245a80a4f02992cf05f256a8231
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: eaedb980ce74893fa752dece8326a6d4ffb36caa (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: L3-4, L3-5, F-1, F-2, F-5, F-9, F-10

## Prompt (verbatim)
```text
добре, тоді накинь реалізацію final case class ParseError для цього
```

## Result
Generated `ParseError(offset: Int, message: String)`, `escapeString`, `formatExpectation`, `toParseError`, and `parse(input: String): Either[ParseError, Expression]` for `src/main/scala/parser/parser.scala` on top of the existing `termParser`. Followed by PROMPT-059 to simplify error formatting before final commit `55c1f11887e8e660c962c3ed1b273ecdf19c90ea`.
```scala
package parser

import cats.parse.Parser
import cats.parse.Parser0
import scala.annotation.tailrec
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

private def escapeString(value: String): String =
  value
    .replace("\\", "\\\\")
    .replace("\n", "\\n")
    .replace("\r", "\\r")
    .replace("\t", "\\t")

@tailrec
private def formatExpectation(expectation: Parser.Expectation): String =
  expectation match
    case Parser.Expectation.InRange(_, lower, upper) =>
      if lower == upper then s"'${escapeString(lower.toString)}'"
      else s"'${escapeString(lower.toString)}'..'${escapeString(upper.toString)}'"
    case Parser.Expectation.OneOfStr(_, strings) =>
      strings.map(str => s"'${escapeString(str)}'").mkString(", ")
    case Parser.Expectation.EndOfString(_, _) =>
      "end of input"
    case Parser.Expectation.StartOfString(_) =>
      "start of input"
    case Parser.Expectation.FailWith(_, message) =>
      escapeString(message)
    case Parser.Expectation.WithContext(_, inner) =>
      formatExpectation(inner)
    case other =>
      escapeString(other.toString)

private def toParseError(error: Parser.Error): ParseError =
  val expected = error.expected.toList.map(formatExpectation).distinct.mkString(", ")
  ParseError(
    offset = error.failedAtOffset,
    message = s"Expected $expected"
  )

def parse(input: String): Either[ParseError, Expression] =
  termParser.parseAll(input).left.map(toParseError)
```

Implementation/result commit: `55c1f11887e8e660c962c3ed1b273ecdf19c90ea` (parser entry point and error reporting); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards
none