# Untyped Lambda Calculus Interpreter

Functional Programming capstone project in Scala 3. The interpreter reduces untyped λ-terms in normal order with a configurable limit on β-steps.

## Team

<!-- List every Git author name and email used by each member. Specify Lambda calculus, Scala 3 programming, or both. -->

| Name | GitHub account | Git author name and email | Directions covered |
|------|----------------|---------------------------|--------------------|
| Mykhailo | @PHANTOM3114 | `PHANTOM3114 <131905871+PHANTOM3114@users.noreply.github.com>` <br>`uMike <131905871+PHANTOM3114@users.noreply.github.com>` | L1–L3, L4 |
| Kira | @kira-hadetska | `Kira <206424628+kira-hadetska@users.noreply.github.com>` <br>`Kira Hadetska \| Кіра Гадецька <206424628+kira-hadetska@users.noreply.github.com>` | L1–L3 |

**Mykhailo’s Level 1 responsibilities**

- L1-1 — λ-term model (ADT)
- L1-6 — One β-reduction step in normal order
- L1-7 — Normalization with a step limit
- L1-8 — Printer
- P1-1, P1-4 through P1-7 — α-equivalence, β-reduction and normalization properties

**Kira’s Level 1 responsibilities**

- L1-2 — Free variables
- L1-3 — α-conversion
- L1-4 — α-equivalence
- L1-5 — Capture-avoiding substitution
- P1-2, P1-3 — Substitution properties

**Level 3 responsibilities**

- Mykhailo — parser combinators, grammar, ADT construction, printer round-trip and P3-1–P3-3.
- Kira — parser entry point, error reporting, totality and P3-4.

**Mykhailo’s Level 4 responsibilities**

- L4-1–L4-6 — Batch and interactive modes, result formatting, error handling, CLI options and separation of console I/O from the core.
- P4-1–P4-3 — Property tests for single-line and batch processing.

## Claimed levels

<!-- List exactly the levels submitted for grading. Level 1 is required. Level 4 requires Level 3. -->

- Level 1 — Core
- Level 3 — Parser
- Level 4 — Console interface

## Build and test

Use JDK 21 and sbt 1.13.1. The build targets Scala 3.6.2.

Run these commands from the repository root.

```sh
sbt compile
sbt test
```

## Run the console (Level 4)

Use `sbt run` for interactive input. Enter one term per line. End the session with `:quit` or EOF.
Both modes accept `--max-steps N` (non-negative, default `10000`). To try a one-step limit:

```sh
sbt "run --max-steps 1"
```

| Input | Output |
|-------|--------|
| `x` | `NORMAL 0 x` |
| `(λx.x) y` | `NORMAL 1 y` |
| `(λx.x) ((λy.y) z)` | `LIMIT 1 (((λy.(y))) (z))` |

A term that reaches normal form on the last allowed step still produces `NORMAL`.
An invalid term produces `ERROR <message>` without stopping subsequent lines.

For batch mode, provide two different paths. The output file is created or overwritten.

```sh
sbt "run --input input.txt --output output.txt"
```

Input is UTF-8 with LF or CRLF separators. Each result ends with LF. A final separator does not add a line.
An empty file produces empty output; a blank line produces an error. Invalid options and file errors go to stderr with a nonzero exit code.

## Design decisions

- **Parser (L3)** — `cats-parse` consumes the whole input. Both `λ` and `\` denote abstraction. Applications associate to the left; `λx y.x` expands to `λx.λy.x`.
- **Console (L4)** — `cliParser` handles I/O. The pure functions `Processing.line` and `Processing.batch` return text and do not read or write files.

- **Fresh names (F-7)** — `freshName(base, avoid)` starts with one apostrophe after `base` and appends another while the candidate belongs to `avoid`.
- **Negative step limits (L1-7)** — A negative limit returns `Left(InvalidLimit)`. At the limit, including zero, a normal term yields `Right(Normal(term, steps, true))`; a remaining redex yields `Right(LimitReached(term, maxSteps))`. Earlier success sets `atLimit` to false.

<!-- Optional Level 5.
- **Free variables (L5-1)** — TBD. Describe their representation and how open expressions are compared.
-->

<!-- Optional Level 6.
- **Pipeline (L6-2)** — TBD. Specify the result type and what it represents.
- **Equality (L6-3)** — TBD. State whether Eq[Term] uses structural equality or α-equivalence.
- **Further abstraction (L6-5)** — TBD. Identify the abstraction, where it is used and why.
-->

<!-- Optional Level 7.
- **Normalizing generator (L7-6)** — TBD. Justify normalization and tag accuracy, name the theorems used and give B1 for P7-1.
- **Diverging generator (L7-6)** — TBD. Justify divergence and tag accuracy, name the theorems used and give B2 for P7-2 (at least 1000).
-->

<!-- If a clarification affects a requirement, quote the lecturer's exact text here with its date and the requirement ID. -->

## Traceability table

<!-- Use repository-relative paths, exact symbols and test names, and one GitHub account per row. Include the reference tests required by §5.8. -->

### Level 1 — Core

Nine ScalaCheck properties cover P1-1 through P1-7. The tests use `src/main/scala/betaReduction/hasRedex.scala` to detect redexes independently of `betaStep`. The 11 reference tests build inputs directly from the ADT in `src/test/scala/reference/ReferenceTerms.scala` and check status, exact step count and α-equivalence with a limit of 10000.

Reference tests in `src/test/scala/betaReduction/CoreReferenceSpecification.scala`:

| Rubric row | Test names |
|---|---|
| 1B | `REF3 L1 capture avoidance`<br>`REF4 L1 capture avoidance in application`<br>`REF5 L1 shadowing` |
| 1C | `REF1 L1 identity`<br>`REF6 L1 reduction under a binder`<br>`REF7 L1 argument reduction`<br>`REF8 L1 omega reaches the step limit`<br>`REF9 L1 normal order skips omega`<br>`REF10 L1 S K K`<br>`REF11 L1 Church addition`<br>`REF13 L1 factorial of three` |

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L1-1 | `src/main/scala/terms/expressions.scala` → `Expression`, `Variable`, `Application`, `Abstraction` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @PHANTOM3114 |
| L1-2 | `src/main/scala/variables/FreeVariables.scala` → `freeVars` | `src/test/scala/variables/VariablesProps.scala` → "P1-3: free variables after substitution follow set-theoretic law" | @kira-hadetska |
| L1-3 | `src/main/scala/variables/AlphaConversion.scala` → `alphaConvert` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @kira-hadetska |
| L1-4 | `src/main/scala/variables/AlphaEquivalence.scala` → `alphaEq` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @kira-hadetska |
| L1-5 | `src/main/scala/variables/Substitution.scala` → `substitute` | `src/test/scala/variables/VariablesProps.scala` → "P1-2: substitution of non-free variable preserves term up to alpha-equivalence" | @kira-hadetska |
| L1-6 | `src/main/scala/betaReduction/betaRed.scala` → `betaStep` | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: betaStep returns None exactly for normal forms"<br>`src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: normalization preserves normal forms in zero steps" | @PHANTOM3114 |
| L1-7 | `src/main/scala/betaReduction/normalization.scala` → `normalization` | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-6: normalization respects the step limit" | @PHANTOM3114 |
| L1-8 | `src/main/scala/printer/printer.scala` → `termPrinter`<br>`src/main/scala/terms/expressions.scala` → `Expression.toString`, `Variable.render`, `Application.render`, `Abstraction.render` | `src/test/scala/parser/ParserSpecification.scala` → "P3-1: parsing a printed term preserves structural equality" | @PHANTOM3114 |
| P1-1 | n/a | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @PHANTOM3114 |
| P1-2 | n/a | `src/test/scala/variables/VariablesProps.scala` → "P1-2: substitution of non-free variable preserves term up to alpha-equivalence" | @kira-hadetska |
| P1-3 | n/a | `src/test/scala/variables/VariablesProps.scala` → "P1-3: free variables after substitution follow set-theoretic law" | @kira-hadetska |
| P1-4 | n/a | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-4: Beta reduction preserves yielding new FV" | @PHANTOM3114 |
| P1-5 | n/a | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: betaStep returns None exactly for normal forms"<br>`src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: normalization preserves normal forms in zero steps" | @PHANTOM3114 |
| P1-6 | n/a | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-6: normalization respects the step limit" | @PHANTOM3114 |
| P1-7 | n/a | `src/test/scala/terms/TermsSpecification.scala` → "P1-7: normalization is invariant under bound variable renaming" | @PHANTOM3114 |

<!-- Optional Level 2. Remove the comment markers if claimed.
### Level 2 — Evaluation strategy picker

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L2-1 | TBD → TBD | TBD → "TBD" | @TBD |
| L2-2 | TBD → TBD | TBD → "TBD" | @TBD |
| L2-3 | TBD → TBD | TBD → "TBD" | @TBD |
| L2-4 | TBD → TBD | TBD → "TBD" | @TBD |
| L2-5 | TBD → TBD | TBD → "TBD" | @TBD |
| P2-1 | n/a | TBD → "P2-1 TBD" | @TBD |
| P2-2 | n/a | TBD → "P2-2 TBD" | @TBD |
| P2-3 | n/a | TBD → "P2-3 TBD" | @TBD |
| P2-4 | n/a | TBD → "P2-4 TBD" | @TBD |
| P2-5 | n/a | TBD → "P2-5 TBD" | @TBD |
-->

### Level 3 — Parser

Six ScalaCheck properties cover P3-1–P3-4. The 13 valid inputs must parse to the exact trees in `src/test/scala/reference/ReferenceTerms.scala`. All eight invalid inputs must return `Left`.

Reference tests in `src/test/scala/parser/ParserReferenceSpecification.scala`:

| Rubric row | Test names |
|---|---|
| 3A | `REF1 L3 identity`<br>`REF2 L3 ASCII lambda`<br>`REF3 L3 nested binders`<br>`REF4 L3 multiple parameters`<br>`REF5 L3 shadowing`<br>`REF6 L3 abstraction body`<br>`REF7 L3 grouped argument`<br>`REF8 L3 omega`<br>`REF9 L3 nested application`<br>`REF10 L3 S K K`<br>`REF11 L3 Church addition`<br>`REF12 L3 trailing abstraction`<br>`REF13 L3 factorial of three` |
| 3B | `E1 L3 empty input`<br>`E2 L3 missing body`<br>`E3 L3 missing parameter`<br>`E4 L3 missing dot`<br>`E5 L3 unmatched opening parenthesis`<br>`E6 L3 unmatched closing parenthesis`<br>`E7 L3 uppercase initial`<br>`E8 L3 numeric initial` |

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L3-1 | `src/main/scala/parser/parser.scala` → `termParser` | `src/test/scala/parser/ParserSpecification.scala` → "P3-1: parsing a printed term preserves structural equality" | @PHANTOM3114 |
| L3-2 | `src/main/scala/parser/parser.scala` → `variableParse`, `whitespaceParser`, `abstractionTermParser`, `termParser` | `src/test/scala/parser/ParserSpecification.scala` → "P3-3: redundant parentheses preserve structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-3: extra whitespace preserves structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-3: lambda symbol replacement preserves structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-4: multi-parameter abstraction sugar desugars to nested abstractions" | @PHANTOM3114 |
| L3-3 | `src/main/scala/parser/parser.scala` → `abstractionParse`, `termParser` | `src/test/scala/parser/ParserSpecification.scala` → "P3-1: parsing a printed term preserves structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-4: multi-parameter abstraction sugar desugars to nested abstractions" | @PHANTOM3114 |
| L3-4 | `src/main/scala/parser/parser.scala` → `parse`, `ParseError`, `toParseError` | `src/test/scala/parser/ParserSpecification.scala` → "P3-2: parsing totality" | @kira-hadetska |
| L3-5 | `src/main/scala/parser/parser.scala` → `parse` | `src/test/scala/parser/ParserSpecification.scala` → "P3-2: parsing totality" | @kira-hadetska |
| L3-6 | `src/main/scala/parser/parser.scala` → `parse`<br>`src/main/scala/printer/printer.scala` → `termPrinter` | `src/test/scala/parser/ParserSpecification.scala` → "P3-1: parsing a printed term preserves structural equality" | @PHANTOM3114 |
| P3-1 | n/a | `src/test/scala/parser/ParserSpecification.scala` → "P3-1: parsing a printed term preserves structural equality" | @PHANTOM3114 |
| P3-2 | n/a | `src/test/scala/parser/ParserSpecification.scala` → "P3-2: parsing totality" | @PHANTOM3114 |
| P3-3 | n/a | `src/test/scala/parser/ParserSpecification.scala` → "P3-3: redundant parentheses preserve structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-3: extra whitespace preserves structural equality"<br>`src/test/scala/parser/ParserSpecification.scala` → "P3-3: lambda symbol replacement preserves structural equality" | @PHANTOM3114 |
| P3-4 | n/a | `src/test/scala/parser/ParserSpecification.scala` → "P3-4: multi-parameter abstraction sugar desugars to nested abstractions" | @kira-hadetska |

### Level 4 — Console interface

Three ScalaCheck properties test the pure processing functions, not terminal or file I/O.

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L4-1 | `src/main/scala/cliParser/Batch.scala` → `Batch.packetHandler`<br>`src/main/scala/evaluation/Processing.scala` → `Processing.batch` | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-3: batch preserves line results and order for LF and CRLF" | @PHANTOM3114 |
| L4-2 | `src/main/scala/evaluation/Processing.scala` → `ProcessingResult`, `Processing.evaluate`, `Processing.format` | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-1: processing returns one line with a valid status"<br>`src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-2: line status, step count and term match normalization" | @PHANTOM3114 |
| L4-3 | `src/main/scala/Main.scala` → `main`, `run`<br>`src/main/scala/cliParser/cliParser.scala` → `parseArgs`, `parseMaxSteps`, `Options`<br>`src/main/scala/cliParser/Batch.scala` → `Batch.packetHandler`<br>`src/main/scala/evaluation/Processing.scala` → `Processing.evaluate` | Term errors only: `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-1: processing returns one line with a valid status"<br>`src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-3: batch preserves line results and order for LF and CRLF" | @PHANTOM3114 |
| L4-4 | `src/main/scala/cliParser/Interactive.scala` → `Interactive.run`<br>`src/main/scala/Main.scala` → `main`, `run` | Manual: interactive input, :quit and EOF | @PHANTOM3114 |
| L4-5 | `src/main/scala/cliParser/cliParser.scala` → `parseArgs`, `parseMaxSteps`, `Options` | Manual: CLI options; step limits in the core: `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-2: line status, step count and term match normalization" | @PHANTOM3114 |
| L4-6 | `src/main/scala/Main.scala` → `main`, `run`<br>`src/main/scala/evaluation/Processing.scala` → `Processing.line`, `Processing.batch` | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-1: processing returns one line with a valid status"<br>`src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-2: line status, step count and term match normalization"<br>`src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-3: batch preserves line results and order for LF and CRLF" | @PHANTOM3114 |
| P4-1 | n/a | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-1: processing returns one line with a valid status" | @PHANTOM3114 |
| P4-2 | n/a | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-2: line status, step count and term match normalization" | @PHANTOM3114 |
| P4-3 | n/a | `src/test/scala/evaluation/ProcessingSpecification.scala` → "P4-3: batch preserves line results and order for LF and CRLF" | @PHANTOM3114 |
