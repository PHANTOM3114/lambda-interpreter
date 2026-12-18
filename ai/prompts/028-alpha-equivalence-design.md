# PROMPT-028: alpha-equivalence DFS design
- Date: 2026-12-15
- Author: Kira (@kira-hadetska)
- Tool / model: Gemini TBD / Gemini 4 Neon
- Starting commit: ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af
- Setup in effect: AGENTS.md
- Requirements addressed: L1-4, F-5, F-9, F-10

## Prompt (verbatim)
```text
для перевірки на альфа-еквівалентність треба врахувати shadowing. оскільки терм у нас є деревом, то можна використати обхід углиб (dfs), де за рівень відповідають зв'язувачі (\х.). тоді, якщо перевіряємо дві змінні, то є такі варіанти:
обидві було знайдено раніше, то їхні глибини мають збігатися
обох немає (себто вони вільні), то мають збігатися їхні імена
одна зв'язана, а інша вільна -- терми не еквівалентні

для абстракції треба порівнювати тіла, оновлюючи поточну глибину й урахувати її збільшення.

для аплікації (a1 b1) та (a2 b2) обидві пари підтермів (a1, a2) та (b1, b2) мають бути альфа-еквівалентними.

ну якщо терми різні за своєю формою (аплікація та абстракці, наприклад), то вони вже не є а-еквівалентними.

поки якось так
```

## Result
Validated the binder-depth DFS approach for L1-4 (confirming compliance with shadowing rules and the prohibition on building de Bruijn terms) and identified F-9 stack-safety (explicit worklist or trampoline) and F-10 branching-depth constraints. No files were created or modified directly; this design formed the basis for PROMPT-029.

Verified implementation commit: `d2605dd71cf829494fec034fbc44066bd6ede2bc` (verified alpha-equivalence implementation).

## Manual changes afterwards
none
