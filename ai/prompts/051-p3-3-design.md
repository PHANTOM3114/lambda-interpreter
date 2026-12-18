# PROMPT-051: Choose a non-recursive subterm selection method

- Date: 2026-12-16
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1212.32238) / GPT-6.3 Astra (coding agent)
- Starting commit: bb7f2a48e4ea86d55136d1dc953665af21b85e9b
- Starting commit provenance: retained in a local Git object; not reachable from a named branch; nearest common ancestor with main: eaedb980ce74893fa752dece8326a6d4ffb36caa (not the same starting snapshot).
- Setup in effect: AGENTS.md; scala-worker
- Requirements addressed: P3-3

## Prompt (verbatim)

```text
А якщо я не хочу робити рекурсивний виклик
```

## Result

Target: src/test/scala/parser/ParserSpecification.scala (uncommitted work on L3).
Use the printer’s existing parentheses to locate subterms by character offsets rather than recursively traversing the ADT. A standalone variable has no parentheses. Design only. Implementation/result commit: `43606fd5f318109bb40efa17676ed9399b43936d` (redundant syntax properties); integrated into main as `41144b6eba3a99a5445d9cc9e24a520ff23ad3cc`.

## Manual changes afterwards

None identified.
