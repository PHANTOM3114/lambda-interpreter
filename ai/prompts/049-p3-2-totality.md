# PROMPT-049: Exercise parser totality with arbitrary input

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: eaedb980ce74893fa752dece8326a6d4ffb36caa
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-2, L3-5

## Prompt (verbatim)

```text
Подивись реалізацію, та доповни її **за потреби**
```

## Result

Working tree: `src/test/scala/parser/ParserSpecification.scala` (uncommitted on L3). Reviewed the existing round trip and changed the totality check from printed valid terms to arbitrary strings. The initial revision used Try(...).isSuccess to accept both Left and Right. No separate commit of this intermediate version; the revised property was committed in `bb7f2a48e4ea86d55136d1dc953665af21b85e9b` and integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards

The subsequent revision kept arbitrary strings and replaced Try with the exhaustive match described in 050-p3-2-either.md.
