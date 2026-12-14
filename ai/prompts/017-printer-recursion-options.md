# PROMPT-017: Compare stack-safe printer designs
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: c1080640f6d773dea783b186a039fe84e2bf04a8
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8, F-9

## Prompt (verbatim)
```text
Які є варіанти виправити помилку з рекурсією, котрі відповідатимуть поточній архітектурі проєкту?
```

## Result

For the overflow in PROMPT-016, the assistant compared an explicit immutable worklist with `scala.util.control.TailCalls`, both already used in the project. It recommended TailCalls to preserve per-class formatting and the existing `termPrinter` API. It noted the cost of repeatedly concatenating strings. No files changed.

The session also used the scala-worker skill, which has not yet been exported to the repository. No resulting commit existed at logging time.

## Manual changes afterwards

None observed. Mykhailo asked for more detail about the TailCalls option.
