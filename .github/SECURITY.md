# Security Policy

## Reporting a vulnerability

Use [GitHub's private vulnerability report form](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/security/advisories/new)
to contact the **N-Zik Desktop Compagnon** maintainers. Keep details out of
public issues, pull requests, discussions and Discord.

Include the affected release or commit, operating system, steps to reproduce
and potential impact. For pairing or Bridge issues, include the phone app
version if known. Remove personal data and replace any tokens, passwords,
cookies or API keys with placeholders before submitting the report.

The maintainers will review your report and follow up privately on GitHub.

## How the companion handles sensitive data

- **Pairing token.** The companion uses Windows Credential Manager or the
  Linux Secret Service. On Linux without a usable keyring, it can keep the
  token in memory for the session.
- **Pairing and settings files.** The token is stored separately. Keep
  `pairing.json` and `settings.json` private because they can identify
  your devices and local network.
- **Audio cache.** The companion can keep streamed audio on the computer
  for offline playback. You can adjust the cache size in settings.

## Supported versions

Only the **latest stable release** is supported for security updates.
Beta (pre-release) builds may receive fixes at the maintainer's discretion.
Older releases are not supported.

## Out of scope

- For the N-Zik phone app itself, [report privately to the mobile maintainers](https://github.com/N-Zik-Group/N-Zik/security/advisories/new).
- Upstream components used by the companion (VLC/libvlc, vlcj, Ktor, JNA,
  Kotlin/Compose) → report to the respective upstream project.
- YouTube, Google, or any other third-party service behavior - the companion
  streams audio from the phone and does not talk to those services itself.
