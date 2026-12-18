# PROMPT-059: simplification of ParseError formatting
- Date: 2026-12-17
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: c63de796e6448245a80a4f02992cf05f256a8231
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: eaedb980ce74893fa752dece8326a6d4ffb36caa (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: L3-4, L3-5, F-1, F-2, F-5, F-9, F-10

## Prompt (verbatim)
```text
так, зачекай. я так розумію, що formatExpectation переводить конструктори з cats-parse на просто текст? escapeString керувальні комбінації переводить просто в текстовий їхній варіант? toParseError відформатовані помилки з error.failedAtOffset кладе в ParseError? нам по вимогах потрібно стільки зайвих рухів, чи можемо зменшити к-ть дій?
```

## Result
Clarified the role of `formatExpectation`, `escapeString`, and `toParseError`, confirmed that custom formatting of `Parser.Expectation` is not required by L3-4 or L3-5, and provided a minimal single-function `toParseError` mapping `error.expected` to a single-line message with `error.failedAtOffset`. Applied to `src/main/scala/parser/parser.scala` in commit `55c1f11887e8e660c962c3ed1b273ecdf19c90ea`.
```scala
private def toParseError(error: Parser.Error): ParseError =
  val expected = error.expected.toList.map(_.toString).distinct.mkString(", ")
  val message  = s"Expected $expected".replace("\r", "\\r").replace("\n", "\\n")
  ParseError(error.failedAtOffset, message)
```

Implementation/result commit: `55c1f11887e8e660c962c3ed1b273ecdf19c90ea` (parser entry point and error reporting); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards
Commited changes `55c1f11887e8e660c962c3ed1b273ecdf19c90ea`.