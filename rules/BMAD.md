# BMad Technical Reference — N-Zik Desktop Compagnon

**Version:** 2.0.1 | **Last updated:** 2026-12-03

Read this file before executing a BMad skill. Repository code, security, verification and human approval rules remain mandatory, subject to higher-priority instructions.

## Workspace and installation

`{project-root}` is the nearest ancestor containing `_bmad/`, normally `N-Zik-Workspace/`, the common parent of Mobile, Desktop, Theme Store and Website. Git and Gradle commands still run from this repository or its task worktree. In a linked worktree, use the installed skill's fallback through `git rev-parse --path-format=absolute --git-common-dir`; the resolver also supports `git config bmad.workspace <absolute-workspace-path>`. Do not create a duplicate BMad installation merely because a repository is opened directly.

Before `_bmad/` exists, discover the installed `bmad/SKILL.md` in the active skill roots and run its setup flow. Installed skills alone do not prove that the workspace runtime/configuration is initialized. Do not create `_bmad/` manually.

The installed module records (`bmod.toml`) and `bmad` setup status are the authority for versions and scope. The 2026-12-03 audit found Core Tools, Creative, Founder, Method and Toolsmith 7.1.0, Test Architect 4.10.1 and Loop 0.13.2. These are independently versioned modules, not a single v6 manifest. Recheck after updates; do not require a fixed skill count, legacy YAML module config, `_config/manifest.yaml`, or old `bmm`/`cis`/`bmb` directories.

Skills are discovered from the active host and installed roots, including this workspace's `.agents/skills/`. `_bmad/` holds runtime scripts and configuration, not the canonical installed skills. `bmod-*` skills are metadata and must never be invoked.

## Setup and multiple tools

Use `bmad` for setup, status, repair, updates, modules and environment profiles; follow its current `references/setup.md`. `uv` is required. An explicit setup/update request authorizes that maintenance, but unanswered setup questions still require the user's answers. Never delete or migrate an installation without approval.

Initialize the shared workspace once. When switching to another coding tool, run `bmad setup` there to detect or refresh that tool's models and capabilities; reuse shared configuration instead of reinstalling every repository. Saved profiles are scoped by harness: `[core.models.<harness>]` and `[core.capabilities.<harness>]`. Never impose Codex model identifiers on OpenCode or Antigravity. Use real available model names; a configured tier does not make an unavailable model available.

## Configuration and customization

Use the installed `resolve_config.py` / `resolve_customization.py` through the selected skill's own commands. The resolver handles workspace inheritance, optional repository overrides and personal layers; do not replace it with a fixed four-file merge recipe.

- `_bmad/config.toml` is setup-owned; do not hand-edit it.
- `_bmad/custom/config.toml` holds shared settings; `_bmad/custom/config.user.toml` holds personal preferences.
- Per-skill overrides live in `_bmad/custom/<skill>.toml` or `<skill>.user.toml`.
- Cross-skill overrides live in `_bmad/custom/rules.toml` or `rules.user.toml`.
- Keep overrides sparse and use only fields exposed by the current skill/module. Use `bmad-customize` for customization, `bmad-toolsmith` for authoring skills.
- Never edit installed `SKILL.md`, `customize.toml` or setup-owned runtime scripts to customize behavior.
- Keep personal files out of commits. The shared workspace is outside this repository; never copy or stage it into this repo to satisfy a commit.
- Resolve communication language from current config while respecting the user's language. Follow persona/icon rules only when the loaded skill requires them.

## Skill activation

Read the complete installed `SKILL.md` and follow its activation contract. For render-based skills such as `bmad-build` and `bmad-code-review`, run exactly the command it specifies, including `--no-cache` and `--require-version 2`, once per activation without changing CWD. Follow the rendered workflow and load subsequent step files only when directed. Missing/outdated runtime: offer the `bmad` setup flow; other failures: report output and stop. Never run workflow sources directly as a fallback.

Agent skills have their own activation and dispatch. Do not impose a universal v6 activation sequence, legacy module YAML, invented hooks or a fixed step count. Execute defined checkpoints, artifact writes and completion hooks once. Preserve all repository hard gates in `rules/WORKFLOW.md`; the build skill's integrated implementation/review cannot silently approve them for the user.

## Artifacts and external services

Resolve `core.output_folder`; the proposed shared default is `{project-root}/_bmad-output`. Existing specs remain authoritative, including `specs/spec-n-zik-pc-bridge/contract/CONTRACT-v1.md`. Respect `DONTREAD/` archives; do not delete, reorganize or infer missing history from an empty current folder. New ticket trees and active initiatives follow the installed Method skills; do not migrate existing artifacts without approval.

Knowledge sources are read-in; artifact destinations are write-out. Configure only observed/confirmed tools and scopes. Local workspace output remains canonical; external publication defaults to asking. A configured connector does not authorize sending messages or publishing data.

Session-memory scripts and formats are skill-specific: use only the script and commands required by the loaded skill, never invent a `memlog.py` requirement or write its private runtime files manually.

## Desktop-specific setup inputs

Use actual project sources when proposing environment settings:

- `settings.gradle.kts` defines the single JVM `:ComposeN-Zik` module; `ComposeN-Zik/build.gradle.kts` owns JDK 21, Compose Desktop, packaging and JUnit Platform tasks. `gradle/libs.versions.toml` owns dependency versions.
- Tests use Jupiter, coroutine virtual time and Ktor MockEngine/test host; inspect `ComposeN-Zik/src/test/kotlin/` before choosing coverage. Browser automation and Pact are not substitutes for these native/JVM tests.
- UI references are Mobile's corresponding screens and this repo's `components/theme/` and `components/styling/`, under `ComposeN-Zik/src/main/kotlin/app/n_zik/compagnon/`. `assets/design/` contains packaging artwork, not a universal design specification.
- Read-in candidates are this repo's README/rules/build files, the approved phone contract, and phone UI counterparts for scoped ports. Verify shared contract paths exist before configuring them; a documented historical path alone is insufficient.
- Keep Linux/Flatpak and Windows verification distinct per `rules/BUILD.md` and `rules/LINUX-FLATPAK.md`. Never apply Android build commands to this repository.

These are setup inputs and constraints, not confirmed configuration answers. Configure shared or personal sources only after the setup flow's required confirmation.

## Recovery and references

See `rules/RECOVERY.md`. Read installed help before suggesting installation commands or modules. Documentation: <https://docs.bmad-method.org/> and <https://github.com/bmad-code-org/BMAD-METHOD>.
