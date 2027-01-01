# Workflow Rules - N-Zik Desktop Compagnon

**Version:** 2.0.2 | **Last updated:** 2027-01-01

## Session Startup Sequence

1. Read AGENTS.md entirely
2. Read all @referenced rules files (BMAD.md, CODE.md, BUILD.md, WORKFLOW.md, SECURITY.md, RECOVERY.md, LINUX-FLATPAK.md, BMAD-TOOLS.md)
3. Match user's language (from question tool prompt or BMAD `config.user.toml`)
4. Announce critical rules (simplified list below)
5. Ask user using question tool: "Bug, feature, or something else?"
6. Wait for user input
7. For bugs/features, reuse the active IDE/tool and any explicit user choice; ask one tool at a time only when unknown. Confirm the selected skill before activation.

> **"question tool"** = the IDE's interactive ask mechanism. If your IDE has no such tool, ask in chat and WAIT for the reply before proceeding - the blocking semantics are identical for every gate.

## Question Tool - Choices vs. Open Answers

The `question` tool always appends a free-form **"Type your own answer"** field automatically. Use it so the user is never trapped in a loop:

- **Closed set → real choices.** Offer options ONLY when there is a genuine, short set of mutually distinct choices (e.g. Bug / feature / other; which IDE; commit mode 1/2). Every option must be a real, actionable choice.
- **Specific value → open question, NOT a choice.** When you are waiting for the user to TELL you something specific (a path, an issue link, a new version name, a description, or any value that is not a closed set), ask an **open** question. Do NOT frame it as a multiple-choice and do NOT invent a placeholder option such as "répondre", "personnalisé" or "type your answer" - that option just re-triggers the same prompt (infinite loop). Let the tool's built-in free-form field capture the typed answer.
- **Never fabricate a loop option.** If the only option you could add is "answer / respond / custom", it is meaningless - omit it. A prompt with no genuine closed-set options is simply an open question (ask in plain text if that is cleaner).
- One question per decision - unrelated decisions are NEVER bundled into a single multi-choice; related questions MAY be grouped in a single question tool call (see Step 1).

## Announcement Template

Use this format every session - keep it SHORT:

```
📋 Rules loaded:

[CRITICAL]
1. Code → app.n_zik.compagnon.* only (single :ComposeN-Zik module, no legacy namespace)
2. java.util.logging.Logger (class tag) ONLY (no println/printStackTrace); NEVER log the device token
3. Build: gradlew.bat build (Windows, repo root)
4. Version catalog refs only (gradle/libs.versions.toml)
5. NEVER commit without human approval
6. NEVER skip BMAD workflow - complete planning and Step 4 approval before coding (exception: trivial doc-only edits, see "Doc-Only Exception")
7. User suggestions ≠ shortcut (still complete workflow)
8. Reuse the active IDE; ask ONE at a time only when unknown (discover actual skill paths)
9. The phone is the single source of truth - no business logic / streaming on the PC; no contract route → inert button with the phone's title
10. Device token → platform secret store ONLY (Windows Credential Manager / Linux keyring / in-memory session store - never pairing.json, logs, Done.txt, code)
11. UI strings → the matching English catalog under src/main/localization/source/ - `localization/translations/` is Crowdin-managed, never by hand; use Compose's indexed arguments for plurals and use `formatMessage` or `formatText` for unindexed or escaped printf patterns (see CODE.md)
12. NEVER skip ahead to later steps - follow Step 1→2→3... in order
13. After any interruption, re-announce current step before continuing
14. If you lost context, re-read the current step file
15. After BMAD workflow COMPLETE: if user gives logs/bug/errors, START NEW bmad-build or bmad-code-review workflow - don't improvise
16. User input (logs, screenshots, errors) = new workflow trigger, NOT freeform response
17. Steps 4 (plan validation), 8b (code review) and 8d (commit mode) are HARD GATES - ask via question tool, wait for the answer, NEVER skip them or force file edits
18. Step 6 code hygiene gate: unused imports / dead code / comments / indentation checked AND shown (evidence) before the build

See rules/*.md for full details.
```

## Step-by-Step Workflow

**This workflow has 8 steps and EVERY step is mandatory. NEVER stop before Step 8. Steps 4, 8b and 8d are HARD GATES.**
**`rules/CODE.md` applies to EVERY line of code at EVERY step - no step is exempt from code quality.**

### Doc-Only Exception (Scope Gate)

Before triggering the full BMAD workflow, check if the request is **doc-only and trivial**:

- Applies ONLY to: typo fixes, `Done.txt`/`TODO.txt`/changelog wording, README/markdown prose - **zero changes to `.kt`, `.xml`, `.toml`, `.gradle.kts`, or any build file** (a comment change inside a code file is NOT doc-only - run the full workflow)
- If it qualifies → SKIP the BMAD workflow, make the edit directly, show the diff, ask for approval before committing (commit approval rule from AGENTS.md still applies)
- If there is ANY doubt whether a change is "trivial" (e.g. it touches a string resource key, not just prose) → treat it as a normal change and run the full workflow
- This exception does NOT apply to code, dependency, or config changes, however small
- Announce when using this exception: `[Doc-only exception - BMAD workflow skipped]` + the exact list of files that will be modified
- The exception is INVALIDATED automatically if the final diff touches any file other than `.md`/`.txt` prose - in that case HALT and run the full workflow
- If the exception is borderline (the user might reasonably disagree it is "trivial") → ASK the user first, don't self-judge

### Step 1: Understand

- Read request carefully
- Ask clarifying questions: one clear question per decision - unrelated decisions are NEVER bundled into one question; related questions MAY be grouped in a single question tool call
- Identify scope (packages, files, resources affected)
- For Bridge changes, check both phone and Desktop implementations and follow `rules/BMAD.md` to locate the shared specification. Report any missing specification and distinguish observed behavior from verified contract requirements.

### Step 2: Explore

- Delegate broad exploration and independent investigations under AGENTS.md "Sub-agents & Context". Prefer fresh agents with compact briefs for new scopes; reuse only while relevant context remains light. Capture concise evidence and cite the key paths instead of reloading the entire investigation. Context control takes priority over reuse.
- Search existing implementations
- Read neighboring files for conventions
- Check imports and dependencies
- Ported UI? Check the phone app's counterpart file (workspace `N-Zik/` repo, READ-ONLY reference - same file names under `app/n_zik/android/`) and match its constants/behaviour
- Consult reference projects in `{project-root}/docs/` (workspace root) if needed
- Show evidence: list the key files found/read (paths) that shaped the approach - never "explore" invisibly

### Step 3: Execute BMAD Skill (MANDATORY)

Activate the selected skill before producing its implementation plan. Complete planning and obtain Step 4 approval before writing code.

**Loading a skill ≠ Completing the workflow.** You MUST complete ALL sub-steps below.

#### 3a: Select IDE and Skill

- Identify the active IDE/tool from the host or the user's explicit answer. Ask only if unknown, ONE tool at a time (historical preference: OpenCode, GitHub Copilot, Antigravity, then alternatives). Discover the real skill path; see rules/BMAD-TOOLS.md.
- **ASK FIRST:** Which skill to use (propose recommended, let user choose)
- Identify appropriate skill (analyze skills directory first)
- For bugs: `bmad-build`, then `bmad-code-review`
- For additions: `bmad-build` (follow its current planning step and approval checkpoint)
- Locate skills on disk (`{project-root}/.agents/skills/` for most IDEs)

#### 3b: Activate the installed skill

- Resolve `{project-root}` and `{skill-root}` per `rules/BMAD.md`; read the complete installed `SKILL.md`.
- Follow its current activation contract. For render-based skills, run the exact render command once, including `--no-cache` and `--require-version 2`, without changing CWD. Follow the printed workflow; never execute its source directly as a fallback.
- Missing/outdated runtime: offer `bmad` setup. Other failures: HALT, report the exact output and ask the user how to proceed. No silent skill substitution.
- Agent skills resolve their own customization, config and dispatch; never force legacy module YAML or a universal v6 activation sequence.

#### 3c: Follow the workflow and preserve repository gates

- List the actual route, steps, artifacts and human checkpoints required by the loaded workflow. Do not infer a fixed step count or fabricate checkpoint options.
- Read each step file fully when directed. Do not pre-load later step files or skip checkpoints. Rendered workflow instructions and the repository rules apply together.
- Write required artifacts incrementally at the configured path and report their absolute paths. Verify required output exists before finalization. Use the actual skill template; do not force old `SPEC` layouts or CIS checkpoint menus onto new skills.
- Execute configured activation/completion hooks, energy checkpoints, document standards and reviewers exactly when the loaded workflow requires them, once. Never invent absent hooks or external publication authorization.
- `bmad-build` performs planning, implementation, review and verification in one workflow. Before its first implementation action, satisfy Step 4 below. Count integrated checks once when they satisfy the repository requirements; do not run a second implementation pass after the skill finishes.
- Step 6 hygiene/build/test requirements, Step 8b review approval, Step 8c verdict and Step 8d commit controls remain mandatory. A skill's automatic review or completion does not supply human approval. Pause at the corresponding gate even when reached inside the skill.
- Announce the wrapper step as `[Step X/8: <name>]`, the skill's current step as `[BMAD Step X/N: <name>]` when numbered, and Step 8 substeps as `[Step 8x: <name>]`. After interruption, re-announce the current step. If context is lost, reread the owning instructions before acting.

User suggestions are workflow input, not a shortcut. Before coding, verify that planning is complete and Step 4 approval is recorded; do not require completion of an end-to-end implementation skill before its own implementation begins.

**If the user declines the BMad skill:** HALT and explain that it is required by AGENTS.md. An explicit user waiver covers Step 3 only; present a plan and obtain Step 4 approval, then retain Steps 1, 2, 5, 6, 7 and all applicable Step 8 gates. Never infer a waiver from silence.

**If the skill is missing:** search active skill roots and installed module records. If still missing, HALT and offer the `bmad` setup/module flow. Use `bmad-toolsmith` for malformed/custom skill authoring; never invent an installer command or silently substitute another skill.

### Step 4: Validate Plan (MANDATORY - HARD GATE)

- This step is a hard gate: after the plan/spec is produced, HALT and wait for the user's answer before editing ANY file, running ANY build, or starting ANY implementation - no step 5, no code, no "it's obvious, proceeding anyway".
- Before implementing, **MUST ask user using question tool** - process:
  - Read the loaded workflow (the full `SKILL.md` for inline skills; the rendered `workflow.md` + the current `step-NN-*.md` file for bootstrap/step-file skills) to see what actions/checkpoints are available after the plan
  - Present them verbatim (the actual checkpoint/options of the installed workflow)
  - Wait for user to choose before proceeding
- If the session was interrupted before the question was answered → on resume, re-announce Step 4 and ask the question again (never assume a previous answer)

**NEVER implement without user approval.**

### Step 5: Implement

- Write clean code following ALL of `rules/CODE.md` (naming, imports, comments, dead code, java.util.logging-only, null-safety, Compose anti-patterns, file placement, wire-contract gating) - apply them WHILE coding, never defer cleanup to the end
- Follow existing patterns
- Handle errors appropriately
- Remove dead code and unused imports as you go

### Step 6: Verify

- **Code hygiene gate (MANDATORY - BEFORE the build):** run a cleanup pass over every file in the diff and verify each item (per `rules/CODE.md`):
  - Unused imports removed; no wildcard imports (single sanctioned exception: the generated-resources wildcard `import app.n_zik.compagnon.generated.resources.*` - per CODE.md "Imports"); imports sorted LEXICOGRAPHICALLY within the block (per CODE.md "Imports" - do NOT regroup by stdlib/third-party/project)
  - No dead code: no commented-out code blocks, no unused functions/classes/variables/parameters (if intentionally kept: `// TODO(author): reason`)
  - Comment hygiene: no comments that restate the code, KDoc on public APIs, TODOs as `// TODO(author): description`
  - Indentation & formatting: consistent with the surrounding code, no trailing whitespace, newline at end of file
  - `java.util.logging.Logger` with the class tag ONLY (no `println`/`System.out`/`printStackTrace`), no token in any log, no `!!` without a justification comment, no `GlobalScope`, no `runBlocking` WITHOUT a justification comment (per rules/CODE.md), no NEW raw `Dispatchers.*` in app code (use `NzikDispatchers` - there are no grandfathered usages left, see rules/CODE.md), no bare `Job()`
- Show evidence for the hygiene gate: list the files cleaned + what was removed (or explicitly state "no issues found") - never just claim "clean"
- Build: `gradlew.bat build`
- Run tests (new feature/bug fix → at least one new test, per AGENTS.md: list the test file(s) added)
- Review changes for quality
- **Guard check (MANDATORY):** run `git diff --name-only HEAD` (staged + unstaged) AND `git status --porcelain` (includes untracked new files) from the repo root `N-Zik-Desktop-Compagnon/`, and verify that:
  - no file under `build/` or any VLC binary appears as tracked/untracked (the VLC runtime is downloaded at build time, never committed)
  - no diff touches the pinned VLC config in `ComposeN-Zik/build.gradle.kts` (`vlcVersion`/`vlcZipUrl`/`vlcZipSha256`/`vlcRuntimeFiles`) without the user's prior approval (AGENTS.md "Ask First")
  - no token material appears anywhere in the diff (scan changed files for the device token / Credential Manager strings)
  - no diff touches `ComposeN-Zik/src/main/localization/translations/<locale>/` - the Crowdin-managed locale files (only the English thematic catalogs may normally change; AGENTS.md Never Do / rules/CODE.md Translations) - EXCEPTION: removal of a deleted source key or an explicitly scoped structural migration (no translation-value edits; AGENTS.md "Always Do")
  - all new `.kt` files live under `app.n_zik.compagnon.*`
  If any of these appears, HALT, revert it and report to the user
- Show evidence: paste the build output tail + test results - never just claim "done"

### Step 7: Report

- Summarize what was done and why
- Note files modified or created
- Do NOT commit unless explicitly asked. An explicit commit request BEFORE Step 8 is recorded but only executed AFTER the 8b/8d gates (8b is a HARD GATE; the 8d mode choice always applies) - announce: "commit requested, will run after the 8b/8d gates"

### Step 8: Post-BMAD Actions (MANDATORY)

After the BMAD workflow completes, **MUST follow this exact flow** - NEVER skip any step:

**Step 8a: Build and Test**

- Run `gradlew.bat build` (compiles + runs all tests)
- Show evidence: paste the tail of the build output (`BUILD SUCCESSFUL` / failing tests + counts) - never claim "build passed" without output
- If FAILS → fix and rebuild with the SAME 3-attempt limit as rules/BUILD.md/rules/RECOVERY.md: **HALT after 3 failed attempts** → report to user with the full error log (NEVER loop "until it passes" indefinitely)

**Step 8b: Code Review Proposal (HARD GATE - NEVER SKIP)**

- This step is a hard gate: after Step 8a, HALT and wait for the user's answer before doing ANYTHING else - no 8c/8d/8e, no commit-related file edits, no "workflow complete" announcement, no reporting the task as done.
- **MUST ask user using question tool, translated into `{communication_language}`:**
  ```
  Code is functional. Proceed to code review ?
  1. Yes → launch bmad-code-review
  2. No → structured self-check pass + fixes
  ```
- If user says "No" → do a structured self-check pass (null-safety, structured concurrency/lifecycle, logger usage + token absence in logs, error handling, test coverage), LIST the findings (or explicitly state "none found"), fix them, rebuild, then ask the Step 8b question again (the user may change their mind) - ask this question at most ONE more time; if the user says "No" again, record it as an explicit decision to skip the review (announce it: "8b review declined by user - 8c not applicable, no review performed") and proceed to Step 8d. No further self-check loops.
- If user says "Yes" → load and execute `bmad-code-review` skill
- If the `bmad-code-review` skill fails to load or execute (render/uv error, skill HALT) → HALT, report the error verbatim, and ask the user via question tool: (1) retry the skill, (2) proceed to the structured self-check pass of the "No" branch - explicitly announced as NOT fulfilling the 8b review gate. Cap retries at 2 - on the third failure, HALT and re-ask with only the self-check option (announced as NOT fulfilling the 8b gate) and "stop"
- If the session was interrupted before the question was answered → on resume, re-announce Step 8b and ask the question again (never assume a previous answer)

**Step 8c: Post-Review Actions**

- First, present the review findings VERBATIM to the user (every issue, with severity and file refs). The verdict below is the USER's call - the agent NEVER decides on its own that the review is "good enough" or "functional".
- After code review completes, **MUST ask user using question tool, translated into `{communication_language}`:**
  ```
  Code review complete. What next ?
  1. Functional → proceed to commit
  2. Not functional → fix the findings (then re-review)
  3. Other → ask user
  ```
- If "Not functional" → fix the findings, rebuild + re-run tests, then RE-RUN `bmad-code-review` on the fixed scope before asking 8c again (fixes to review findings require a fresh review - never present self-judged fixes as review-passed). After **3** fix/re-review cycles without a "Functional" verdict → HALT and report the recurring findings to the user instead of looping again
- If the session was interrupted before the question was answered → on resume, re-announce Step 8c and ask the question again (never assume a previous answer)

**Step 8d: Commit (only if user says "Functional") - ASK MODE FIRST, THEN EDIT**

This repo has **no version-bump machinery** (no `fastlane/`, no automation: `nzikVersionName`/`nzikVersionCode` in the catalog and `Updater/changelogs/` exist, but they are bumped/written ONLY in the manual release chore - rules/BUILD.md "Release chore - channels" - releases are per-channel GitHub releases, see `assets/notes/TODO.txt` story 13). The commit modes are therefore TWO, not three (the phone repo's Bump+commit mode does not apply here):

- **MUST ask user using question tool BEFORE editing ANY file** (NEVER create or modify `assets/notes/Done.txt` before the user has chosen a mode), **translated into `{communication_language}`:**
  ```
  Code is functional. How do you want to commit ?
  1. Done + commit → assets/notes/Done.txt only
  2. Wait → nothing
  ```
- Wait for the user's answer before touching any file, then apply ONLY the chosen mode:
  - **1. Done + commit:**
    - Append the new work to `assets/notes/Done.txt` using its own template (`Changelog_Template.txt` in the same folder) - format: `<keyword>(<scope>): <short summary> (issue ref)` + technical sub-bullets, include full issue link or commit hash reference - NO other file is touched by the commit mode itself
  - **2. Wait:**
    - Do NOT edit any file, do NOT commit - announce that the task is paused and how to resume (re-ask the Step 8d commit-mode question in a new conversation - do NOT re-ask Step 8b, which is already resolved)
- If the session was interrupted before the question was answered → on resume, re-announce Step 8d and ask the question again (never assume a previous answer)
- After the chosen edits, show the diff AND the proposed commit message (conventional format `type(scope): …` per rules/BUILD.md), then **MUST ask user for commit approval** (NEVER commit without approval) - ONE prompt, not separately, **translated into `{communication_language}`:**
  ```
  Do you approve this commit ? (Your approval also confirms the human testing required by AGENTS.md)
  Message: <type(scope): short description>
  1. Commit + push
  2. Commit only (no push)
  3. Cancel
  ```

> **Rule:** every user-facing prompt template in this file is written in English as a reference - agents MUST present it translated into `{communication_language}` (resolved from BMAD config), never mix languages within the same session.
- If "commit + push" → `git commit` + `git push`
- If "commit only" → `git commit` only, no push
- If "cancel" → leave the working tree as-is (edited files stay uncommitted), report what is pending

**Step 8e: Finish Workflow (always runs)**

- Run a defined completion hook only when required by the loaded workflow and not already executed. Never invent an absent hook or execute it twice.
- Announce: "Workflow complete."
- **Start a new conversation** - the next task should begin with fresh context. Instruct the user (in `{communication_language}`) to open a new conversation for the next task.

**NEVER skip any of these steps. The BMAD workflow is NOT complete until code is verified, reviewed, and committed (if approved).**

## Change Scope

This repo is a **single Gradle module** (`:ComposeN-Zik`) - there are no submodules and no feature subprojects. A change can still span layers, and the Step 6 guard check covers them all:

1. `ComposeN-Zik/src/main/kotlin/` - code
2. `ComposeN-Zik/src/test/kotlin/` - tests (mirror the package)
3. `ComposeN-Zik/src/main/composeResources/` for drawables and fonts, and `src/main/localization/source/strings_*.xml` for English strings (a new string key or a changed one belongs in the same commit as the code that uses it)
4. `ComposeN-Zik/build.gradle.kts` / `gradle/libs.versions.toml` - build/config (Ask First applies)

When a change also requires the **phone side** to evolve (a new contract route or feature), HALT before Step 6 and say so explicitly: the phone work happens in the `N-Zik/` repo (its own AGENTS.md + rules), and the approved shared specification (see `rules/BMAD.md`) must be updated before either side is finished.

## Announce Steps

Before ANY file edit, command, or tool call, output a short plan:

- Detailed plan when starting new task or deviating
- Between actions inside a step, the same tags apply (no other formats)
- At every transition between the 8 workflow steps (1→2→…→8), announce `[Step X/8: <name>]` - the user must always be able to see which step is running
- NEVER skip this rule, even for "obvious" fixes

## BMAD Dual Enforcement

Follow BOTH AGENTS.md AND BMAD rules IN PARALLEL - at EVERY step of the workflow.

- AGENTS.md wins on: code quality, security, commits, logging, persistence, build
- BMAD wins on: workflow ordering, templates, checkpoints
- **AGENTS.md rules apply DURING the BMAD workflow, not just after**

**Conflict resolution example:**

```
CONFLICT:
AGENTS.md says: "Never commit without human approval"
BMAD workflow says: "Mark story complete and commit"
RESOLUTION: AGENTS.md wins - HALT, ask user for commit approval
```

**NEVER use "I'm following BMAD" as an excuse to skip AGENTS.md rules.**
