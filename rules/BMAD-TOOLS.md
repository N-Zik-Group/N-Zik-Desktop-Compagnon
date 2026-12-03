# BMad Tools and Model Profiles

**Version:** 2.0.0 | **Last updated:** 2026-12-03

## Discover the active tool

Use the active host's exposed skills and installed `SKILL.md` paths as the source of truth. This workspace has shared skills under `.agents/skills/`; the installer report names Antigravity, OpenCode and Codex. The report does not prove that every host currently exposes the same tools. Inspect rather than requiring a fixed number of IDEs, skills or global directories.

| Tool | Discovery |
| --- | --- |
| Codex | Active skill catalog; workspace `.agents/skills/` when exposed |
| OpenCode | Its active skill catalog and workspace `.agents/skills/`; inspect `opencode.json` for configured paths |
| Antigravity | Its active skill catalog and actual installed directories; do not assume `.agent/skills/` exists |
| Another tool | Inspect its configured/exposed skill roots; ask only when the active host or path is unknown |

An IDE need not appear in this short table to be supported. Do not invent `@skills` aliases or command-pointer files; use a documented native command only when actually available, otherwise read the full installed `SKILL.md`.

## Shared setup, separate environment profiles

Initialize BMad once in the common workspace. Run `bmad setup` when first using another tool or refreshing its environment, models or capabilities. It reuses shared project settings and configures the active tool; it does not require reinstalling each sibling repository.

- Models: `[core.models.<harness>]`, tiers `quick`, `standard`, `deep`, optional `router`.
- Capabilities: `[core.capabilities.<harness>]`; detect actual subagents, browser/computer interaction, visuals and available tools.
- Personal settings: `_bmad/custom/config.user.toml`, kept private. Shared settings: `_bmad/custom/config.toml`.
- Keep model names and capabilities scoped to their tool; never assume a Codex model is accessible from another IDE.
- Reuse the current host and the user's previous decisions. If unknown, ask one tool at a time; the historical preferred order is OpenCode, GitHub Copilot, Antigravity, then alternatives.

Use the `bmad` skill's current setup flow for discovery and confirmation. A missing runtime or host binding is a setup/repair issue, not permission to hand-write installed files.
