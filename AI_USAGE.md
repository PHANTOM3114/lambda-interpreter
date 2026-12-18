AI used: yes

# AI usage

## Tool inventory

<!-- Include every team member. Use a separate row for each tool, version, model and mode. For a member who used no AI, enter "None" under Tool and "n/a" in the remaining columns. -->

| Team member | Tool | Version | Model name or ID | Mode |
|-------------|------|---------|------------------|------|
| Mykhailo (@PHANTOM3114) | Codex | 26.1209.22210 (Codex Desktop) | GPT-6.3 Astra | coding agent |
| Mykhailo (@PHANTOM3114) | Codex | 26.1212.32238 (Codex Desktop) | GPT-6.3 Astra | coding agent |
| Mykhailo (@PHANTOM3114) | ChatGPT | 26.1209.22210 (Codex Desktop) | GPT-6.2 | chat |
| Kira (@kira-hadetska) | Gemini | TBD | Gemini 4 Neon | chat |

## Setup

| Repository path | Purpose |
|-----------------|---------|
| [AGENTS.md](AGENTS.md) | Defines the repository boundary and the checks required before editing files. |
| [scala-worker.md](ai/skills/mike/scala-worker.md) | Scala implementation, review and verification instructions. |
| [ai-logger.md](ai/skills/mike/ai-logger.md) | Key prompt selection and reproducibility records. |

<!-- Add one row per setup file used, including skills, custom prompts, rules, commands and tool or MCP configuration. Export relevant account instructions and memory as text under ai/. Omit secrets. -->

## Key prompts

Store each key prompt verbatim in a separate file under `ai/prompts/`. Number files chronologically across all contributors. Include prompts that shaped the architecture, algorithms, tests or documentation, even when the result was edited.

## Reproducibility

For each entry, identify the actual starting commit and setup files. Include all context needed to repeat the work or refer to earlier logged entries. Record the resulting files and commits, then describe manual changes before the next prompt.

### Entry template

File name pattern — `ai/prompts/NNN-short-title.md`

````markdown
# PROMPT-NNN: <short title>
- Date: <YYYY-MM-DD>
- Author: <team member>
- Tool / model: <tool and version> / <model ID>
- Starting commit: <hash>
- Setup in effect: <repository-relative paths>
- Requirements addressed: <requirement IDs>

## Prompt (verbatim)
```text
<the full prompt text>
```

## Result
<files and commits produced>

## Manual changes afterwards
<what the team changed by hand, and why; "none" if nothing>
````
