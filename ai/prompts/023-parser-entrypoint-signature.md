# PROMPT-023: parser entry point signature confirmation
- Date: 2026-12-17
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: c63de796e6448245a80a4f02992cf05f256a8231
- Setup in effect: AGENTS.md
- Requirements addressed: L3-4, L3-5, F-2, F-5

## Prompt (verbatim)
```text
тобто має бути щось типу: def parse(input: String): Either[ParseError, Expression] = termParser.parseAll(input).left.map(toParseError)?
```

## Result
Confirmed that `def parse(input: String): Either[ParseError, Expression] = termParser.parseAll(input).left.map(toParseError)` satisfies L3-4 (signature, full input consumption, pure error mapping) and preserves L3-5 totality when `toParseError` avoids partial operations and direct string indexing. No files were created or modified directly; served as the target contract for PROMPT-024.

## Manual changes afterwards
none
