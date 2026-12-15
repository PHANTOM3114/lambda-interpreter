# Untyped Lambda Calculus Interpreter

Functional Programming capstone project in Scala 3. The interpreter reduces untyped λ-terms in normal order with a configurable limit on β-steps.

## Team

<!-- List every Git author name and email used by each member. Specify Lambda calculus, Scala 3 programming, or both. -->

| Name | GitHub account | Git author name and email | Directions covered |
|------|----------------|---------------------------|--------------------|
| Mykhailo | @PHANTOM3114 | `PHANTOM3114 <131905871+PHANTOM3114@users.noreply.github.com>` | L1 |
| Kira | @kira-hadetska | `Kira <206424628+kira-hadetska@users.noreply.github.com>` | L1 |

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

**Mykhailo’s Level 4 responsibilities**

- L4-1–L4-6 — Batch and interactive modes, result formatting, error handling, CLI options and separation of console I/O from the core.
- P4-1–P4-3 — Property tests for single-line and batch processing.

## Claimed levels

<!-- List exactly the levels submitted for grading. Level 1 is required. Level 4 requires Level 3. -->

- Level 1 — Core

## Build and test

Use JDK 21 and sbt 1.13.1. The build targets Scala 3.6.2.

Run these commands from the repository root.

```sh
sbt compile
sbt test
```

## Run the console (Level 4, in progress)

Both modes currently return placeholders. They accept `--max-steps N` (non-negative, default `10000`), but do not evaluate terms yet.

Start an interactive session. Enter one term per line and type `:quit` to exit.

```sh
sbt run
```

Process a UTF-8 file with one term per line. The output file is created or overwritten.

```sh
sbt "run --input input.txt --output output.txt"
```

## Design decisions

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

Nine ScalaCheck properties cover P1-1 through P1-7. The tests use `src/main/scala/betaReduction/hasRedex.scala` to detect redexes independently of `betaStep`. Reference tests REF1, REF3–REF11 and REF13 are pending.

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L1-1 | `src/main/scala/terms/expressions.scala` → `Expression`, `Variable`, `Application`, `Abstraction` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @PHANTOM3114 |
| L1-2 | `src/main/scala/variables/FreeVariables.scala` → `freeVars` | `src/test/scala/variables/VariablesProps.scala` → "P1-3: free variables after substitution follow set-theoretic law" | @kira-hadetska |
| L1-3 | `src/main/scala/variables/AlphaConversion.scala` → `alphaConvert` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @kira-hadetska |
| L1-4 | `src/main/scala/variables/AlphaEquivalence.scala` → `alphaEq` | `src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-equivalence is reflexive"<br>`src/test/scala/terms/TermsSpecification.scala` → "P1-1: alpha-conversion preserves alpha-equivalence" | @kira-hadetska |
| L1-5 | `src/main/scala/variables/Substitution.scala` → `substitute` | `src/test/scala/variables/VariablesProps.scala` → "P1-2: substitution of non-free variable preserves term up to alpha-equivalence" | @kira-hadetska |
| L1-6 | `src/main/scala/betaReduction/betaRed.scala` → `betaStep` | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: betaStep returns None exactly for normal forms"<br>`src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-5: normalization preserves normal forms in zero steps" | @PHANTOM3114 |
| L1-7 | `src/main/scala/betaReduction/normalization.scala` → `normalization` | `src/test/scala/betaReduction/betaReductionSpecification.scala` → "P1-6: normalization respects the step limit" | @PHANTOM3114 |
| L1-8 | `src/main/scala/printer/printer.scala` → `termPrinter`<br>`src/main/scala/terms/expressions.scala` → `Expression.toString`, `Variable.render`, `Application.render`, `Abstraction.render` | Pending printer tests | @PHANTOM3114 |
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

<!-- Optional Level 3. Remove the comment markers if claimed.
### Level 3 — Parser

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L3-1 | TBD → TBD | TBD → "TBD" | @TBD |
| L3-2 | TBD → TBD | TBD → "TBD" | @TBD |
| L3-3 | TBD → TBD | TBD → "TBD" | @TBD |
| L3-4 | TBD → TBD | TBD → "TBD" | @TBD |
| L3-5 | TBD → TBD | TBD → "TBD" | @TBD |
| L3-6 | TBD → TBD | TBD → "TBD" | @TBD |
| P3-1 | n/a | TBD → "P3-1 TBD" | @TBD |
| P3-2 | n/a | TBD → "P3-2 TBD" | @TBD |
| P3-3 | n/a | TBD → "P3-3 TBD" | @TBD |
| P3-4 | n/a | TBD → "P3-4 TBD" | @TBD |
-->

### Level 4 — Console interface

In progress. Level 4 requires Level 3 and is not yet claimed for grading.

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L4-1 | `src/main/scala/cliParser/Batch.scala` → `Batch.packetHandler`<br>`src/main/scala/evaluation/Processing.scala` → `Processing.batch` | TBD → "TBD" | @PHANTOM3114 |
| L4-2 | TBD — result formatting awaits parsing and normalization | TBD → "TBD" | @PHANTOM3114 |
| L4-3 | `src/main/scala/cliParser/cliParser.scala` → `parseArgs`<br>`src/main/scala/cliParser/Batch.scala` → `Batch.packetHandler`<br>`src/main/scala/Main.scala` → `main` (term errors pending) | TBD → "TBD" | @PHANTOM3114 |
| L4-4 | `src/main/scala/cliParser/Interactive.scala` → `Interactive.run`<br>`src/main/scala/Main.scala` → `run` (placeholder handler) | TBD → "TBD" | @PHANTOM3114 |
| L4-5 | `src/main/scala/cliParser/cliParser.scala` → `parseArgs`, `parseMaxSteps`, `Options` | TBD → "TBD" | @PHANTOM3114 |
| L4-6 | `src/main/scala/Main.scala` → `run`<br>`src/main/scala/evaluation/Processing.scala` → `Processing.line`, `Processing.batch` (interactive integration pending) | TBD → "TBD" | @PHANTOM3114 |
| P4-1 | n/a | TBD → "P4-1 TBD" | @PHANTOM3114 |
| P4-2 | n/a | TBD → "P4-2 TBD" | @PHANTOM3114 |
| P4-3 | n/a | TBD → "P4-3 TBD" | @PHANTOM3114 |
