# PROMPT-018: Separate deferred rendering from toString
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: c1080640f6d773dea783b186a039fe84e2bf04a8
- Setup in effect: AGENTS.md
- Requirements addressed: L1-8, F-9

## Prompt (verbatim)
```text
Поясни перший варіант, а то не зрозуміло нічого
```

## Result

For the TailCalls option from PROMPT-017, the assistant proposed a polymorphic `render: TailRec[String]` method on `Expression`. Child computations would be deferred with `tailcall`. The outer `toString` would evaluate the result once. No files changed.

The session also used the scala-worker skill, which has not yet been exported to the repository. No resulting commit existed at logging time.

## Manual changes afterwards

None observed. Before implementation, diagnostic runs on the same draft reproduced the overflow at 10,000 nested applications with a 2 MiB JVM stack and succeeded at that depth with a 4 MiB stack.
