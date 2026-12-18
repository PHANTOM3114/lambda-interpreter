# PROMPT-022: Choose the CLI entry point and mode selection
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: ChatGPT (Codex Desktop 26.1209.22210) / GPT-6.2 (chat)
- Starting commit: 9e9215e7cfe6e6893cac1ead982f6ebea70921e2
- Starting commit provenance: preserved on the original branch, outside main; nearest common ancestor with main: ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af (not the same starting snapshot).
- Setup in effect: AGENTS.md
- Requirements addressed: L4-1, L4-3, L4-4, L4-5

## Prompt (verbatim)
```text
Стратегії поки не додаємо, а індекси де Брейна будуть відсутні 100%
Тож лишається лише кількість кроків

Тепер давай подумаємо як це можна реалізувати. З С++ я точно знаю, що у main функції є ті самі int argc, char** argv - нам потрібен схожий аналог у Scala

І також поясни ось цей момент: "Опції мають працювати як у пакетному, так і в інтерактивному режимі."

Бо я це розумію таким чином: запускаємо sbt "run --max-steps 500", коли воно проганяється, то програма показує CLI в стилі "оберіть дію:", чи мається на увазі щось інше. Посилайся виключно на текст вимоги, не додумуючи зайвого
```

## Result

Following “Assess console work before parser integration”, proposed `@main def main(args: String*): Unit`. The pair --input and --output selects batch mode; neither selects interactive mode. Both accept --max-steps. No menu, strategy or de Bruijn options. No files or commits produced.

Implementation/result commit: `a0c2ac97e440b96e919d15af142df69a58e63593` (combined initial CLI implementation; rebased as a684017d090bb9e6430ba9b12e0ccb365b1dd266); integrated into main as `d93609eb757b7faf00b42b4bda21591687071224`.

## Manual changes afterwards

None observed.
