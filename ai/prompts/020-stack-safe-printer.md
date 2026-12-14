# PROMPT-020: Implement stack-safe term rendering
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1209.22210) / GPT-6.3 Astra (coding agent)
- Starting commit: c1080640f6d773dea783b186a039fe84e2bf04a8
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8, F-9, R-3

## Prompt (verbatim)
```text
Імплементуй
```

## Result

Codex implemented the design from PROMPT-019 in `src/main/scala/terms/expressions.scala`. It added `Expression.render`, a final `Expression.toString` calling `render.result`, and the three concrete render methods. It preserved the formatting from PROMPT-016 after the binder correction. It updated the L1-8 symbols in `README.md` and left `src/main/scala/printer/printer.scala` unchanged.

Direct compilation with Scala 3.6.2 and `-release 21` succeeded. Temporary checks with `-Xss2m` matched the expected strings for 3,000 generated terms and for left-nested applications, right-nested applications and abstractions at depth 100,000 each. No permanent tests were added.

The session also used the scala-worker skill, which has not yet been exported to the repository. No resulting commit existed at logging time.

## Manual changes afterwards

Only blank-line changes were observed in `expressions.scala` after the patch. The rendering logic was unchanged.
