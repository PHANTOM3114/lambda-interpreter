# PROMPT-024: Parse the maximum step count
- Date: 2026-12-14
- Author: Mykhailo (@PHANTOM3114)
- Tool / model: Codex (Codex Desktop 26.1209.22210) / GPT-6.3 Astra (coding agent)
- Starting commit: ef9401fb5d15cbffb9c4b6d51f6d10fe4997f9af
- Setup in effect: AGENTS.md
- Requirements addressed: L4-3, L4-5

## Prompt (verbatim)
```text
Тепер давай розподілимо рівні. 
Я створив пакет cliParser, реалізацію намагатимемось тримати там

Для початку реалізуй простий парсер --max-steps, котрий при неправильному введенні буде викидувати помилку (я схиляюсь до повернення either), при успішному - видаватиме рядок з надписом placholder
```

## Result

Started from the local CLI draft described in “Stage console handling and term evaluation separately”. Changed src/main/scala/cliParser/cliParser.scala and src/main/scala/Main.scala. parseMaxSteps returned Either[String, Int], defaulting to 10000 and rejecting invalid limits and unexpected arguments. Main printed “placholder” on success or an error on stderr with exit code 1. Direct Scala 3.6.2 compilation and nine JVM checks passed; sbt could not acquire its boot lock. Resulting commit: pending.

## Manual changes afterwards

None observed.
