# PROMPT-012: tail-recursive free variables design
- Date: 2026-12-14
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: c05007c73a3a94085ed2e4f41aab398e05e7eee6
- Setup in effect: AGENTS.md
- Requirements addressed: L1-2, F-5, F-9, F-10

## Prompt (verbatim)
```text
якщо реалізовувати через хвостову рекурсію, то нехай у нас виступає умовний loop, у який ми передаємо список (??) підтермів із їхніми множинами тих змінних, що були зв'язані вище за деревом (bound), та акумулятор вільних змінних, що було знайдено на попередніх кроках. має так само повернутися множина. перевіряємо список через pattern matching. якщо в нас Nill то повертаємо акумулятор. для першого випадку з визначення вільних змінних треба перевірити, чи змінна не входить до bound, якщо ні, то до акумулятора додаємо змінну, викликаємо loop із залишком та наступним акумулятором. для випадку абстракції(var(name), body) викликаємо loop ((body, bound + name)), а для аплікації(left, right) викликаємо loop((left, bound), (right, bound)). тільки треба це тепер до ладу довести адекватного. та спочатку чи робоча логіка?
```

## Result
Verification of the worklist-based `@tailrec` algorithm and identification of missing `rest`/`acc` propagation in recursive calls and F-10 branching-depth limits. No files were modified directly by AI; the validated design was implemented by hand in `src/main/scala/variables/FreeVariables.scala` (commit `d0bca064b148622b0cbdd1ff5e438a8657dacb4a`).

Implementation/result commit: `d0bca064b148622b0cbdd1ff5e438a8657dacb4a` (free-variable implementation); integrated into main as `ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af`.

## Manual changes afterwards
Manually implemented `FreeVariables.scala`, including preserving `rest`/`acc` and flattening pattern matches to satisfy F-10.
