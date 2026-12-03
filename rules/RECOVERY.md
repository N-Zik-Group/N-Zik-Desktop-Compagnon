# Error Recovery & Rollback Rules — N-Zik Desktop Compagnon

**Version:** 1.1.0 | **Last updated:** 2026-12-03

**HALT semantics (applies to every HALT in every rule file):** HALT = stop ALL autonomous work (no edits, no builds, no commits, no skills). Present the required report, then wait for an explicit user instruction before resuming. The only exception is when the HALT rule itself prescribes follow-up actions — run them, then HALT again.

## Build Failure Recovery

1. Read error messages carefully
2. Fix the first error (often cascading)
3. Rebuild
4. **HALT after 3 failed attempts** — report to user with full error log

```
BUILD FAILURE ESCALATION:
Attempt 1 → Fix obvious issue → Rebuild
Attempt 2 → Research error → Fix → Rebuild
Attempt 3 → HALT → Report to user with error log
```

## BMAD Skill Failure

If a BMAD skill fails or gets stuck:

1. **Skill not found** → Search the IDE-specific skills directory for the user's IDE (see `rules/BMAD-TOOLS.md` table — most IDEs use `{project-root}/.agents/skills/`). Resolve the workspace and linked-worktree paths per rules/BMAD.md; do not assume a fixed parent depth.
2. If still not found → HALT, report the missing skill and offer the installed `bmad` setup/module flow. Do not invent an installer command or silently switch skills.
3. **SKILL.md malformed** → HALT, report error, suggest `bmad-toolsmith` to rebuild
4. **Skill execution error** → HALT, report the error, then ask the user via question tool: (1) retry the skill, (2) switch to `bmad-build` (implementation tasks only — user's explicit choice), (3) stop. Never switch skills without the user's answer.
5. **Agent stuck in loop** → HALT after 5 iterations, ask user

## Code Changes Break Existing Features

1. Revert uncommitted changes: `git checkout -- <file>`
2. Revert uncommitted work: `git stash`
3. Identify what broke
4. Fix incrementally, testing after each change
5. If unable to fix → HALT, report to user with diagnosis

## Known Flaky Test

`BridgeSessionTest` ("1001 alone is a stop too") is a known load-sensitive flaky test (open, recorded in `assets/notes/TODO.txt`): a real-time `withTimeout(5_000)` against a real loopback WebSocket — failed 3/3 in isolation on WSL under load, passed 6/6 in a forced A/B (`cleanTest` before each run) → a timing/load flake, not a regression. A failure there on otherwise-green code → do NOT burn the 3-attempt build counter chasing it: re-run once (or run the class alone), and if it fails again → HALT and report as the known flaky case instead of treating it as a regression. (The previous known flake — `PairingListenerTest` "real listener renews the requestId…", a listener-thread/test-dispatcher race — was FIXED 2026-10-07; if it ever fails again, verify it is the old race before treating it as a regression.)

## Network / Dependency Errors

1. Check internet connection
2. Verify Maven/Gradle repositories are accessible
3. Try `gradlew.bat --refresh-dependencies`
4. If proxy issue → HALT, inform user
5. If repository down → HALT, suggest using cached dependencies

## VLC Download Failure

Symptom: `downloadVlc` fails — HTTP error from download.videolan.org, or `VLC zip SHA-256 mismatch: expected …, got …`.

1. If the download failed (network) → re-run `gradlew.bat :ComposeN-Zik:build` once the connection is back; the zip is cached in the Gradle user home, so a successful download is never repeated
2. If the **SHA-256 mismatched** → HALT immediately. Do NOT update `vlcZipSha256` to match what was downloaded, do NOT disable the check. Verify the hash against the official `vlc-3.0.24-win64.zip.sha256` (download.videolan.org); a mismatch means either the download was corrupted (delete the cached zip and re-download) or the official file changed (ask the user before touching the pin — AGENTS.md "Ask First")
3. If `extractVlc` reports "VLC runtime incomplete, missing: …" → delete `ComposeN-Zik/build/vlc-runtime` and re-run; if it persists with a known-good zip → HALT, report to user

## Gradle Wrapper Issues

If `gradlew.bat` fails or is corrupted:

1. Check `gradlew.bat` and `gradle/wrapper/gradle-wrapper.jar` exist
2. Try `gradlew.bat --version` to verify the wrapper works
3. If corrupted → HALT, suggest re-cloning or re-downloading the wrapper
4. Never modify `gradle-wrapper.properties` without explicit instruction

## Corrupted _bmad/ Directory

1. NEVER manually edit setup-owned `_bmad/` internals or installed skill files.
2. Use the installed `bmad` skill's status/repair/setup flow, preserving `_bmad/custom/` and existing artifacts. Report any command failure and stop as required by that flow.
3. Deletion or migration requires explicit user approval; back up human overrides before an approved destructive recovery. Do not delete the whole installation as the first repair action.
4. Verify using the current `bmad` setup status. A missing runtime is not proof that the installed skills are missing.

## Loop Detection

If you notice yourself repeating the same action:

1. Stop immediately
2. Count iterations — HALT at 5
3. Report to user: "I'm stuck in a loop doing [X]. Please advise."
4. Wait for user input before continuing

## General Rollback

- `git log --oneline -5` — find safe rollback point
- `git reset --soft HEAD~1` — undo last commit but keep changes staged (only if not pushed)
- **NEVER** force push without explicit user instruction
- **NEVER** delete committed history
