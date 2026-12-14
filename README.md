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

**Kira’s Level 1 responsibilities**

- L1-2 — Free variables
- L1-3 — α-conversion
- L1-4 — α-equivalence
- L1-5 — Capture-avoiding substitution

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

<!-- Optional Level 4. Remove the comment markers if claimed.
## Run

Start an interactive session. Enter one term per line and type `:quit` to exit.

```sh
sbt run
```

Process a UTF-8 file with one term per line.

```sh
sbt "run --input input.txt --output output.txt"
```
-->

## Design decisions

- **Fresh names (F-7)** — TBD. Describe the inputs, the names excluded and the deterministic selection rule.
- **Negative step limits (L1-7)** — TBD. Describe how the API rejects or rules out negative limits.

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

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L1-1 | `src/main/scala/terms/expressions.scala` → `Expression`, `Variable`, `Application`, `Abstraction` | TBD → "TBD" | @PHANTOM3114 |
| L1-2 | TBD → TBD | TBD → "TBD" | @kira-hadetska |
| L1-3 | TBD → TBD | TBD → "TBD" | @kira-hadetska |
| L1-4 | TBD → TBD | TBD → "TBD" | @kira-hadetska |
| L1-5 | TBD → TBD | TBD → "TBD" | @kira-hadetska |
| L1-6 | TBD → TBD | TBD → "TBD" | @PHANTOM3114 |
| L1-7 | TBD → TBD | TBD → "TBD" | @PHANTOM3114 |
| L1-8 | `src/main/scala/printer/printer.scala` → `termPrinter`<br>`src/main/scala/terms/expressions.scala` → `Expression.toString`, `Variable.render`, `Application.render`, `Abstraction.render` | TBD → "TBD" | @PHANTOM3114 |
| P1-1 | n/a | TBD → "P1-1 TBD" | @PHANTOM3114 |
| P1-2 | n/a | TBD → "P1-2 TBD" | @TBD |
| P1-3 | n/a | TBD → "P1-3 TBD" | @TBD |
| P1-4 | n/a | TBD → "P1-4 TBD" | @TBD |
| P1-5 | n/a | TBD → "P1-5 TBD" | @TBD |
| P1-6 | n/a | TBD → "P1-6 TBD" | @TBD |
| P1-7 | n/a | TBD → "P1-7 TBD" | @TBD |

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

<!-- Optional Level 4 (requires Level 3). Remove the comment markers if claimed.
### Level 4 — Console interface

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|-------------|--------------------------------|--------------------------|-------|
| L4-1 | TBD → TBD | TBD → "TBD" | @TBD |
| L4-2 | TBD → TBD | TBD → "TBD" | @TBD |
| L4-3 | TBD → TBD | TBD → "TBD" | @TBD |
| L4-4 | TBD → TBD | TBD → "TBD" | @TBD |
| L4-5 | TBD → TBD | TBD → "TBD" | @TBD |
| L4-6 | TBD → TBD | TBD → "TBD" | @TBD |
| P4-1 | n/a | TBD → "P4-1 TBD" | @TBD |
| P4-2 | n/a | TBD → "P4-2 TBD" | @TBD |
| P4-3 | n/a | TBD → "P4-3 TBD" | @TBD |
-->
