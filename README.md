<div align="center">
  <img alt="project's banner" src="./assets/design/ic_banner2.png" width="1080" />

  <h3>🌐 <a href="https://n-zik.vercel.app/">Official Website</a></h3>

  <p>
    <b>N-Zik Desktop Compagnon</b> is the desktop companion for
    <a href="https://github.com/N-Zik-Group/N-Zik">N-Zik</a> (Windows and Linux):
    control your phone's library and playback from a large screen, and listen on your computer.
  </p>

  <p>
    The <strong>phone stays the single source of truth</strong>. It runs a local server on your Wi-Fi network,
    and this app only talks to it: no business logic and no streaming stack live on the PC.
    Pair once (QR code or manual code), then browse your library, manage the queue and play tracks streamed from your phone.
  </p>

  <p>
    <strong>Transitional product.</strong> This companion bridges the gap until a standalone N-Zik desktop app exists.
    It will be replaced by it.
  </p>

  <p>
    <strong>N-Zik</strong> is a side project I originally built for myself and friends, not chasing glory.
    It's grown a bit since then, which is cool.
  </p>

  <p>
    I use generative AI to assist with code, structured with the
    <a href="https://github.com/bmad-code-org/BMAD-METHOD">BMAD Method</a>,
    but everything gets reviewed and tested before it's pushed. I'm not shipping blind.
  </p>

  <p>
    If AI-assisted development isn't your thing, no hard feelings,
    there are plenty of great alternatives.
  </p>
</div>

<div align="center">
  <img src="assets/stats/download-card.svg" alt="N-Zik Compagnon Stats" /><br>
  <img src="assets/stats/download-growth.svg?v=2" alt="Download Growth" /><br>
  <img src="assets/stats/star-growth.svg?v=2" alt="Star Growth" />

  <br><br>

[![Launched on DevGlobe](https://devglobe.app/badges/launched-on-devglobe-dark.svg)](https://devglobe.app/projects/n-zik-desktop-compagnon?utm_source=badge&utm_medium=embed)

  <p align="center">
    <a href=".github/requirements.json"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/desktop-platforms.svg" alt="Supported Windows and Linux systems for Desktop Compagnon" /></a>
    <a href="#-requirements"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/desktop-phone.svg" alt="Desktop Compagnon phone pairing requirements" /></a>
    <a href="#-requirements"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/desktop-audio.svg" alt="Linux audio playback requirements" /></a>
    <a href="ComposeN-Zik/build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/desktop-jdk.svg" alt="JDK required to build Desktop Compagnon" /></a>
    <a href="ComposeN-Zik/build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/desktop-stack.svg" alt="Desktop Compagnon development stack" /></a>
  </p>

  [![License: GPL v3](https://img.shields.io/github/license/N-Zik-Group/N-Zik-Desktop-Compagnon?style=flat&color=blue)](https://www.gnu.org/licenses/gpl-3.0)
  [![CodeFactor](https://img.shields.io/codefactor/grade/github/N-Zik-Group/N-Zik-Desktop-Compagnon?style=flat&label=CodeFactor)](https://www.codefactor.io/repository/github/n-zik-group/n-zik-desktop-compagnon)
</div>

# 📲 Installation

[![GitHub](https://github.com/N-Zik-Group/N-Zik/blob/main/assets/get-it-on/GitHub.png?raw=true)](https://github.com/N-Zik-Group/n-zik-desktop-compagnon/releases/latest)
[![BetaVersions](https://github.com/N-Zik-Group/N-Zik/blob/main/assets/get-it-on/GitHubBeta.png?raw=true)](https://github.com/N-Zik-Group/n-zik-desktop-compagnon/releases?q=&type=prerelease)

## 📦 Available Builds

- **Windows Installer** (`.exe`): an NSIS install with a scope-choice page (per-user by default, no prompt; the global scope asks for a visible UAC elevation), a "Create shortcuts" page (Start menu + desktop shortcuts, ON by default; unchecking on an upgrade also removes the old shortcuts) and a finish page offering "Launch N-Zik Desktop Compagnon" (ON by default, no checkbox on the in-app `/UPDATE` flow, where the app relaunches itself after the install), plus the uninstall entry; a newer version of the same channel upgrades it in place.
- **Windows Portable** (`.zip`): the app folder, no install needed - unzip it and run the launcher at the top of the unzipped folder (no sub-directory); the same app content as the installer, the embedded VLC runtime included. **Self-contained:** its data (pairing, settings, audio cache) lives in the app folder itself (the `data/` sub-folder) - the device token still lives in the OS secret store, so moving the folder to another PC means a re-pair, like today.
- **Debian package** (`.deb`): Debian / Ubuntu / Mint - `apt install ./<file>.deb`.
- **RPM package** (`.rpm`): Fedora / openSUSE / Rocky - `dnf` or `zypper` `install ./<file>.rpm`.
- **Arch package** (`.pkg.tar.zst`): Arch / Manjaro / CachyOS - a prebuilt pacman binary package, `sudo pacman -U ./<file>.pkg.tar.zst`.
- **Linux Portable** (`.tar.gz`): the app-image, extract the tarball and run (the launcher sits in `bin/`) - the same bundle the AUR release entry consumes. **Self-contained:** its data (pairing, settings, audio cache) lives in the app folder itself (the `data/` sub-folder) - the device token still lives in the OS secret store, so moving the folder to another PC means a re-pair, like today.
- **Linux Flatpak** (`.flatpak`, x86_64): The sandboxed install for Flatpak-based systems - app + JRE + the official VLC runtime, so it plays without any system VLC; the keyring client (libsecret) is built into the bundle from its pinned GNOME source; a manual build (no Flathub submission), installed with `flatpak install`.
- **AUR** (the manual / source route for Arch-based distros): `n-zik-desktop-compagnon` (the latest release) and `n-zik-desktop-compagnon-git` (always the latest of `main` - uses the Gradle JDK toolchain).

> ℹ️ The builds are published as **GitHub release files only** - no self-hosted repository. On Linux, VLC is a **declared system dependency** of the packages (never bundled): the package manager pulls it in automatically and the app plays through the system libvlc - the **Flatpak is the exception**, it embeds the official VLC runtime so it needs no system VLC. Every install ships an application-menu entry (`.desktop` + icon) and uninstalls cleanly, leaving your data (pairing, settings, audio cache) alone.

### 🔄 Channels and auto-update

The app is released on **channels** (the phone's discipline, adapted): **stable** (the plain releases), **beta** (pre-releases, tagged `v{base}-beta`) and **dev** (dated pre-releases, tagged `v{base}-dev-YYYYMMDD`). The channel is fixed at build time (`-Pchannel` - never a runtime toggle) and only the **same channel** is ever offered as an update. Each channel is built and published by its own **GitHub Actions workflow** (`.github/workflows/build-{stable,beta,dev}.yml`): **stable** on Sundays (UTC) and on demand, **beta** on demand, **dev** daily and on maintainer demand.

- **Channel workflows:** each channel's workflow builds the channel's full set of artifacts and publishes the release - the tag, the 7 assets + `SHA256SUMS.txt` (a SHA-256 table and the download links live in the release body, alongside the raw changelog link the updater reads), and a Discord notification. The version bump and the changelog file (`Updater/changelogs/{code}.txt`) stay manual - the CI never bumps the version, writes the changelog or signs the artifacts (see the unsigned notes above) - and the manual build + upload (`build.sh` / `packageInstaller` / `packageWindowsPortable`) remains the fallback.
- **In-app updater:** on the stable/beta/dev channels the app checks the [GitHub releases](https://github.com/N-Zik-Group/n-zik-desktop-compagnon/releases) at startup and on demand (settings → About → the update card → the update page - the startup check is a three-state choice: **on** (automatic check), **ask** (an info dialog first, the phone's own), or **off** (never)), shows the release's changelog, downloads the artifact for your install with progression, and offers the native install gesture per install mode:
  - **Windows (installed):** in-place reinstall - the app quits, then the installer runs interactively with the `/UPDATE` flag: the scope defaults to the current install's scope (per-user, or global with a visible UAC prompt), an "already installed - reinstall anyway?" confirmation shows first when the installed version is the same or older, it is cancellable - and the app relaunches itself on success.
  - **Windows (portable):** quit the app and unzip the download into a new, empty folder next to the current app folder. If the old folder contains `data/`, copy it into the new app folder before launching. Keep the old folder until you verify your settings and pairing in the new version.
  - **Flatpak:** the exact `flatpak install <file>` command.
  - **`.deb` / `.rpm`** (installed from a package manager): the exact `apt` / `dnf` install command, shown but never auto-run (no privilege escalation).
  - **Arch** (installed from the prebuilt release package): the exact `sudo pacman -U <file>` command, shown but never auto-run.
  - **AUR** (pacman, no release marker): the in-app updater is blocked - the AUR entry owns the update.
  - **Portable (Linux):** quit the app and extract the `.tar.gz` into a new, empty folder next to the current app folder. If the old folder contains `data/`, copy it into the new app folder before launching. Keep the old folder until you verify your settings and pairing in the new version.
  - **Download behavior:** the download cleans up its own file on cancel, and a failed download (a body shorter than its `Content-Length` is rejected by the HTTP client while receiving it) shows a clean error and can be re-run.
- **Channel badge:** the app header shows a small badge for non-stable builds - **BETA**, **DEV**, **GIT** (source builds from `main`, the AUR `-git` entry) or **DEBUG** (a plain run/compile); the stable build shows none.
- **Per-channel product identity (AD-8):** the product name is per channel - `N-Zik Desktop Compagnon BETA` / `N-Zik Desktop Compagnon DEV` for beta / dev (the window title, the badges, the local installer's base name - the INSTALL identity). The STORAGE names (the app data dir and the secret-store entry) are separate: **stable and beta SHARE the base name** (the beta tests against the stable user's real data), while dev / debug / git each carry their own isolated `… DEV` / `… DEBUG` / `… GIT` name (the legacy beta `… BETA` dir from the earlier channel separation is merged back into the base once - the base files win, the `… BETA` dir survives).
  - **Windows:** every channel is its own installation (its own registry identity - no frozen upgrade identifier anymore), so a beta or dev install lives beside the stable one.
  - **Linux:** the **beta and dev channels replace the stable one in place** (shared package base `n-zik-desktop-compagnon` - the channel marker is the version suffix only; the beta shares the Flatpak app-id too, the dev Flatpak keeps its own app-id, so the Flatpak dev still coexists).
  - The updater of each channel only ever offers its own channel.
- **Source builds:** a run from source or the AUR `-git` entry never checks for updates (anti-downgrade: a `main` build must not offer a release as an "update") - the settings entry is disabled with an explanation there.

---

<div align="center">

## 📚 Wiki

[![Ask DeepWiki](https://img.shields.io/badge/Ask-DeepWiki-8d5cff?style=flat)](https://deepwiki.com/N-Zik-Group/N-Zik-Desktop-Compagnon)

<br>

## 🌍 Community

Join the N-Zik Discord:

<a href="https://discord.gg/bneHC7QRje">
  <img src="https://discord.com/api/guilds/1345079801324634193/widget.png?style=banner2" alt="Discord Server">
</a>

<br>

</div>

# 🎧 Features

- 🔗 **QR or Manual Pairing**: Pair once with the QR code shown by the app (or the phone's IP, port and code by hand); the pairing is remembered across restarts, and the device token lives in the system secret store - the Windows Credential Manager, or the Linux keyring (in memory only, for the session, on a Linux machine without a keyring daemon).
- 📚 **The Phone's Library**: Songs (search, filters, sorts), Artists, Albums and Playlists, switched from the floating bar at the bottom, with live refresh of the phone's lists.
- ⏯️ **Unified Player**: A mini player above the navigation bar opens the full player: rotating cover animation, colours that follow the current cover, seek, speed, repeat and shuffle.
- 📋 **Queue**: Opens from the player or the mini player: jump to a track, move it, remove it, clear the queue.
- 🎮 **Remote Control**: Everything plays on the phone: play / pause / previous / next, seek, speed, repeat, shuffle, and per-track menus (a right click is the phone's long press).
- 🖥️ **Sound on the PC**: Stream the audio to your PC instead of the phone: pick the output device (this PC or the phone) and the PC follows the phone's playback; when this PC's session ends, the phone takes the sound back.
- 💾 **Local Audio Cache**: Tracks already played in full are kept in a local cache and replayed without asking the phone again, with a configurable size (2 GB by default).
- 🔊 **Local playback** uses the bundled VLC runtime on Windows and Flatpak. Other Linux builds use the system VLC installation.
- 🎨 **The Phone's Look**: The UI is ported from N-Zik: same screens, same theme, dynamic palette from the current cover.
- 🔁 **Auto-Reconnect**: The app reconnects by itself after a network loss; when the phone's server is stopped, or when you disconnect this PC from the phone, use "Reconnect".

# 🔒 Pairing, Windows Firewall and manual mode

For QR pairing, the phone connects back to a temporary listener opened by this app on your local network. Windows may ask whether to allow N-Zik Desktop Compagnon (Java) through the firewall: allow it on **private** networks. If your Wi-Fi is set to **Public**, Windows blocks the phone; switch the network to Private, or use manual pairing.

If the phone has not reached the PC within 60 seconds, or if no local network address is found, the app switches to manual pairing: enter the IP address, port and 6-character code shown on the phone's "Manage server" screen. The QR code stays available.

The device token is stored in the platform secret store: the Windows Credential Manager (a generic credential named after the app, per channel: `N-Zik Desktop Compagnon` for stable AND beta, `N-Zik Desktop Compagnon DEV` / `… DEBUG` / `… GIT` for the dev / debug / -git channels, since the 2026-10-16 storage regrouping) on Windows, and the keyring on Linux (GNOME Secret Service: `libsecret` + a keyring daemon such as `gnome-keyring`; the entry is per channel too, same names). On a Linux machine without a keyring daemon, the token is kept in memory for the session only, with a visible note on the paired screen - pair again after a restart. The other pairing details live in `pairing.json`, in the app's PER-CHANNEL data dir (`%APPDATA%\N-Zik Desktop Compagnon\` for stable AND beta, the shared base name, `%APPDATA%\N-Zik Desktop Compagnon DEV\` / `… DEBUG\` / `… GIT\` for the dev / debug / -git channels; `~/.config/<same name>\` on Linux, the XDG config dir; the pre-2026-10-12 `~/N-Zik Desktop Compagnon/` is moved there automatically on the first launch of a stable / beta build only (the isolated dev / debug / -git channels never move it into their own dir. They pick the data up through the one-time base → channel copy once the base has it), and the pre-channel shared dir is COPIED into the channel dir once on the first launch of a dev / debug / -git build - the shared dir survives, it stays the live dir of the base-named channels; a beta built from the legacy `… BETA` dir of the earlier channel separation merges its missing files back into the base dir once - the base files win, the `… BETA` dir is never deleted). "Forget this phone", or revoking this PC from the phone, removes both (for that channel).

# 🔊 Sound on the PC

The mini player's "audio output" button opens the audio devices: choose **This PC** to hear the music on your computer, or your phone to hear it there. Both keep controlling the same playback; only one of them sounds. While the PC plays, the phone keeps playing silently, and the PC follows it (pause, seek, speed, next track). If this PC's session ends (app closed, disconnected from the phone, Wi-Fi lost), the phone pauses and takes the sound back. The button needs the `audio.output` contract feature; any N-Zik whose contract version is not identical to the PC's is blocked at pairing or connection with the incompatible-version screen, so in practice it only shows for a matching N-Zik.

### 🎬 Embedded VLC

On Windows and Flatpak, [vlcj](https://github.com/caprica/vlcj) plays audio through the bundled [VLC](https://www.videolan.org/) runtime. Other Linux builds use the system libvlc.

- **What the build fetches:** the official VideoLAN zip (`vlc-<version>-win64.zip`) for the Windows build, and the pinned Linux tarball (`vlc-<version>-linux-x64.tar.gz`, produced by `scripts/build-vlc-linux-tarball.sh` from the official VideoLAN source and published as a release asset) for the Flatpak - both checked against their pinned SHA-256s and kept in the Gradle user home, so `clean` does not download them again.
- **What it embeds:** only the audio part (libvlc, libvlccore, about 30 plugins, the license file - about 10-12 MB) under `ComposeN-Zik/build/vlc-runtime`. No VLC binary is stored in this repository.
- **The Linux tarball is self-contained:** it carries that audio part AND the three runtime libs (libmatroska, libebml, libfaad) the 24.08 Flatpak runtime does not ship, so webm/opus and AAC play in the sandbox with no system package.
- **VLC bumps:** produced by the `vlc-tarball-builder.yml` pipeline - bump the committed script on `main` and it builds the tarball, publishes the prerelease staging release `vlc-<v>-tarball`, and opens a catalog-only PR; reviewing and merging that PR activates the new pin (the bot never merges). If the `vlc-<version>-tarball` prerelease asset is missing, any pipeline run self-heals it (rebuild + republish the prerelease in place + re-open the pin PR - the same review-and-merge gate applies), and a manual upload stays the fallback.
- **Licensing:** VLC is © the VideoLAN team and contributors; libvlc is licensed under the LGPL 2.1 or later and some plugins under the GPL 2 or later (see `COPYING.txt` next to the runtime). vlcj is licensed under the GPL 3.0.

If the embedded VLC cannot be loaded, the app still works: "This PC" is disabled with a message.

# 📷 Screenshots & Videos

# 🌐 Translations

## Overall

[![Overall](https://crowdin-stats.rewake.org/embed/29f72ed2-fc01-4570-8c8f-3e6e9acbaf0c/overall.svg?unit=strings&theme=dark&bg=transparent&text=f4efff&muted=b8a9ca&accent=8d5cff&border=transparent)](https://crowdin.com/project/N-Zik)

## Translation Progress

[![Translation Progress](https://crowdin-stats.rewake.org/embed/29f72ed2-fc01-4570-8c8f-3e6e9acbaf0c/table.svg?theme=dark&bg=transparent&text=f4efff&muted=b8a9ca&accent=8d5cff&border=transparent)](https://crowdin.com/project/N-Zik)

## Contributors

<!-- crowdin-contributors:start -->
<p align="center">
<a href="https://crowdin.com/profile/babapro123agent"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17628336/medium/652a4ba8122a453346351b024913fd24_default.png" width="54" height="54" alt="babapro123agent" title="babapro123agent" /></a>
<a href="https://crowdin.com/profile/ebisadeghi81362647"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17301554/medium/890d19d37674fddaf0e70d7e15f9145f.jpeg" width="54" height="54" alt="Ebi Sadeghi (Behnam)" title="Ebi Sadeghi (Behnam)" /></a>
<a href="https://crowdin.com/profile/floot727"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17413824/medium/eefda7cd518f1f4e9f292cef645ca112.jpeg" width="54" height="54" alt="Floot" title="Floot" /></a>
<a href="https://crowdin.com/profile/LeonDayi"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17519450/medium/0a7d52edd7725d4d9d3366b86401d46e.jpg" width="54" height="54" alt="Leon Dayı" title="Leon Dayı" /></a>
<a href="https://crowdin.com/profile/IMPOX"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16624895/medium/1e3e8befa9bf605e6d417f51a3ee889f.jpeg" width="54" height="54" alt="Lorenzo" title="Lorenzo" /></a>
<a href="https://crowdin.com/profile/manuel09"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17179874/medium/74fa7d43eb181ca8f68d611f7f379e44.png" width="54" height="54" alt="manuel09" title="manuel09" /></a>
<a href="https://crowdin.com/profile/Mickael81"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16589059/medium/3fdc3e38f404a03db338badfeb0bb6b0.jpeg" width="54" height="54" alt="Mickael81" title="Mickael81" /></a>
<a href="https://crowdin.com/profile/Nick806"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17910183/medium/234b8a1b1b91ba19e30891e033975024.jpeg" width="54" height="54" alt="Nicola Zamprogno" title="Nicola Zamprogno" /></a>
<a href="https://crowdin.com/profile/NEVARLeVrai"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16131012/medium/847885a012bc64ae85091c750fe095b0.jpg" width="54" height="54" alt="NΞVΛR" title="NΞVΛR" /></a>
<a href="https://crowdin.com/profile/OrangeZXZ"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16130898/medium/63a28f52887ba3835eb7cc7ef828ec5b.png" width="54" height="54" alt="OrangeZXZ" title="OrangeZXZ" /></a>
<a href="https://crowdin.com/profile/siggi1984"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/15963157/medium/af6f94fe7cea3595b77a2a8b41433d03.png" width="54" height="54" alt="siggi1984" title="siggi1984" /></a>
<a href="https://crowdin.com/profile/Usia"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16236470/medium/315b1ebbd38e0f7e41d44bee752afa33.jpg" width="54" height="54" alt="Usia" title="Usia" /></a>
<a href="https://crowdin.com/profile/Leofrrp"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/17972217/medium/cb65c6508d2f2637b6d943bc76bc702b.jpeg" width="54" height="54" alt="Witrack." title="Witrack." /></a>
<a href="https://crowdin.com/profile/yrrad8"><img src="https://crowdin-static.cf-downloads.crowdin.com/avatar/16884921/medium/26b03f3f453a0e021552026b04acfd3c_default.png" width="54" height="54" alt="yrrad8" title="yrrad8" /></a>
</p>
<!-- crowdin-contributors:end -->

## 🌍 Help Translate

Want to:

- Translate into a new language?
- Improve an existing translation?
- Fix typos or inconsistencies?

Join us on Crowdin!

Compose UI sources are in [the thematic catalogs](ComposeN-Zik/src/main/localization/source/). Windows installer sources are in [the NSIS catalog](ComposeN-Zik/packaging/windows/localization/source/). Submit translations through Crowdin.

> ❓ Don't see your language?

[![Translated with Crowdin](https://badges.crowdin.net/badge/light/crowdin-on-dark.png)](https://crowdin.com/project/N-Zik)


# 🛠️ Requirements & Building

## 📋 Requirements

- A [supported Windows or Linux system](.github/requirements.json).
- For local playback on Linux, use the Flatpak build or install VLC on your system.
- The [JDK selected by Gradle](ComposeN-Zik/build.gradle.kts) for source builds.
- N-Zik on a paired Android phone connected to the same Wi-Fi network.

## 🏃 Build and run

Compile and run the tests. On Windows: `gradlew.bat`. On Linux: the `build.sh` script.

```bat
gradlew.bat build
```

```bash
./build.sh
```

The first build on a **Windows host** downloads the pinned VLC runtime from download.videolan.org (about 83 MB, once); on a **Linux host** the download is skipped and the app uses the **system libvlc** instead.

Launch the app on Windows:

```bat
gradlew.bat :ComposeN-Zik:run
```

A plain run (or a plain compile) builds the **debug channel** - the DEBUG badge in the header, no auto-update (source-build discipline). A release artifact is never built without an explicit channel: `-Pchannel=stable|beta|dev` on the packaging tasks (`stable` is the only one whose five Linux artifact names stay byte-identical to the original convention; the published `.exe` moved to the channel's Linux base name).

The app also runs on Linux: `./gradlew :ComposeN-Zik:run`. Pairing works there too (keyring, or session-only without a keyring daemon); "Sound on the PC" uses the **system libvlc** - install VLC (e.g. `sudo apt install vlc`) and local playback works; when it is missing, the app shows the install command for your distribution.

## 🪟 Windows installer

The app ships as an NSIS Windows installer (a scope-choice page: per-user by default, or global with a visible UAC prompt; a "Create shortcuts" page for the Start menu + desktop shortcuts; a finish page that offers to launch the app), alongside the portable distributions built from the same app-image (the Windows portable `.zip` here, and the Linux portable `.tar.gz` - see the Linux packages section below):

```bat
gradlew.bat :ComposeN-Zik:packageInstaller -Pchannel=stable
gradlew.bat :ComposeN-Zik:packageWindowsPortable -Pchannel=stable
```

- **Channel + naming (AD-8):** the channel is required (`stable`, `beta` or `dev` - see "Channels and auto-update" above): the installers are named on the channel's package base, with the channel suffix right after the version - the same base the channel's Linux artifacts share - all channels share ONE base (`n-zik-desktop-compagnon`, the channel marker is the version suffix only): `n-zik-desktop-compagnon-<version>-beta.exe` for beta, `n-zik-desktop-compagnon-<version>-dev-YYYYMMDD.exe` for dev, plain `n-zik-desktop-compagnon-<version>.exe` for stable. The build writes the installer under that exact name (the in-app updater downloads by it - `ArtifactNames.exe`), so the published GitHub release uploads it as-is, with no CI rename step.
- **The portable zip:** `packageWindowsPortable` zips the same app-image the installer packages (the embedded VLC runtime included) into `ComposeN-Zik\build\compose\binaries\n-zik-desktop-compagnon-<version>-windows-portable.zip` - unzip it and run the launcher at the top of the unzipped folder (no sub-directory); Windows host only. The zip carries the `portable.txt` marker at the app root, so the app is SELF-CONTAINED: its data (pairing, settings, audio cache) lives in the `data/` sub-folder of the unzipped folder, not in `%APPDATA%` - the device token still lives in the OS secret store, so moving the folder to another PC means a re-pair.
- **Source:** the installer (`.exe`, written under `ComposeN-Zik\build\compose\binaries\`) is built from `ComposeN-Zik\packaging\windows\installer.nsi` (the header there is the full contract - the NSIS installer replaced the jpackage self-extracting exe). It registers the uninstall entry under the same per-channel product name, and offers two user options: a **"Create shortcuts" page** (Start menu + desktop shortcuts behind ONE checkbox, ON by default - unchecking on an upgrade also deletes the existing shortcuts; the silent `/S` install keeps them ON) and a **finish page with a "Launch N-Zik Desktop Compagnon" checkbox** (ON by default; on the in-app `/UPDATE` flow there is no launch checkbox - the updater helper relaunches the app itself after a successful install).
- **Scope-choice page:** **per-user by default** (no administrator prompt, installs to `%LOCALAPPDATA%\` under the per-channel INSTALL identity - `N-Zik Desktop Compagnon` for stable / debug / -git, `N-Zik Desktop Compagnon BETA` / `N-Zik Desktop Compagnon DEV` for beta / dev - the storage names follow a different rule, see "Channels and auto-update") or **global** (a visible UAC elevation, installs to `%PROGRAMFILES%\` under the same name).
- **Building it needs NSIS 3.x:** in CI the official NSIS zip is embedded in the repo (`tools/nsis/`, SHA-256-verified at build time - the `nsis-updater.yml` pipeline checks the official SourceForge project and opens an update bot PR when a newer NSIS 3.x is released); on a dev machine use the official portable zip per-user or the `NSIS_DIR` environment variable (the build resolves `makensis.exe` at execution time and does not download the toolchain).
- **In-place upgrade:** installing a newer version on top of an existing one (same channel) **upgrades it in place** - the installation's identity is its registry key (`Software\N-Zik\DesktopCompagnon\{channel}` - HKCU for per-user, HKLM for global), recorded by the installer itself; no frozen upgrade identifier anymore. The user data in the app's per-channel data dir (`%APPDATA%\N-Zik Desktop Compagnon\` for stable AND beta, `… DEV\` / `… DEBUG\` / `… GIT\` for the dev / debug / -git channels - pairing, settings, audio cache) is left untouched by an upgrade or an uninstall, and the portable build is produced separately and is not affected.

> The installer is **not code-signed yet** (signing is deferred, pending a code-signing certificate - see the release cadence): Windows SmartScreen shows its usual "publisher not verified" notice on the first run of each new version (the installer, and the launcher of the Windows portable zip - both are unsigned). Every GitHub release therefore publishes the installer's **SHA-256 checksum** so you can verify your download (PowerShell: `Get-FileHash -Algorithm SHA256 "n-zik-desktop-compagnon-x.y.z.exe"`; all the other release assets - the Windows portable zip, `.deb`, `.rpm`, Arch package, Linux portable tarball and Flatpak - are published with their **SHA-256 checksums** as well), and the source stays public, so any build can be rebuilt and compared against this one (builds are not byte-reproducible, but a rebuild ships the same files and behavior).

## 🐧 Linux packages

On Linux the app ships as a `.deb` (Debian/Ubuntu/Mint), a `.rpm` (Fedora/openSUSE/Rocky), an **Arch binary package** (`.pkg.tar.zst` - Arch / Manjaro / CachyOS: the default route there, since an install from it keeps the in-app updater active), a **Flatpak** (any Flatpak-based distro), a **portable tarball** (`.tar.gz` - the self-contained app-image, no install) and through the [AUR](https://aur.archlinux.org/) for Arch-based distros (Arch, Manjaro, CachyOS - the manual / source route, whose installs carry no release marker, so the in-app updater is blocked and the AUR entry owns the update). Grab the asset from a [GitHub release](https://github.com/N-Zik-Group/n-zik-desktop-compagnon/releases/latest) and install it (the exact filenames are the release assets):

```bash
# Debian / Ubuntu / Mint
apt install ./n-zik-desktop-compagnon_<version>-1_amd64.deb

# Fedora / openSUSE / Rocky
dnf install ./n-zik-desktop-compagnon-<version>-1.x86_64.rpm      # Fedora / Rocky
zypper install ./n-zik-desktop-compagnon-<version>-1.x86_64.rpm   # openSUSE

# Arch-based (prebuilt package - the default for Arch / Manjaro / CachyOS)
sudo pacman -U ./n-zik-desktop-compagnon-<version>-1-x86_64.pkg.tar.zst

# Arch-based (AUR - the manual / source route)
yay -S n-zik-desktop-compagnon        # the latest release
yay -S n-zik-desktop-compagnon-git    # always the latest of main (uses the Gradle JDK toolchain)
```

`yay` is an [AUR helper](https://aur.archlinux.org/packages/yay/) (itself an AUR package): without one, build the entry from its PKGBUILD with `makepkg -si`.

- **Switching between the two Arch routes:** the prebuilt release package and the AUR release entry both install the same pacman package (`n-zik-desktop-compagnon`) - pacman sees them as one package, but their versions advance independently: the release package always tracks the latest GitHub release, while the AUR entry's `pkgver` is maintained by a one-shot manual chore per release (bump `pkgver` + recompute the checksums). So installing one route while the other is installed with a newer version can run into pacman's same-package version rules (a downgrade is refused) - switch deliberately (uninstall the installed route first, or force the transaction). The `-git` entry is a separate package (`n-zik-desktop-compagnon-git`) and installs alongside the others.

- **Flatpak (any Flatpak-based distro, x86_64):** grab the `.flatpak` release asset and install it with `flatpak install` (Flatpak must be on the machine, e.g. `sudo apt install flatpak`, and a flatpak remote must be configured for the base runtime - Flathub, once: `flatpak remote-add --user flathub https://dl.flathub.org/repo/flathub.flatpakrepo`; several distros do not add one automatically):

  ```bash
  flatpak install ./n-zik-desktop-compagnon-<version>-x86_64.flatpak
  ```

  The first install downloads the base runtime (`org.freedesktop.Platform`) once from the Flathub CDN (through the configured remote); the bundle itself is self-contained - app + JRE + the official VLC runtime, so no system VLC is needed. It is built manually on a Linux host (no Flathub submission - no app page, no CI, no review). Your data - pairing, settings and audio cache in the app's per-channel data dir (`~/.config/N-Zik Desktop Compagnon/`, shared by stable AND beta, `… DEV/` / `… DEBUG/` / `… GIT/` for the dev / debug / -git channels, under the app's own per-app config dir inside the sandbox), plus the per-channel keyring token (GNOME Secret Service) - is left alone by an upgrade or an uninstall (the pre-2026-10-12 `~/N-Zik Desktop Compagnon/` is moved into the config dir automatically on the first launch of a stable / beta build only (the isolated channels pick it up through the one-time base → channel copy once the base has it), and a beta built from the legacy `… BETA` dir merges its missing files back into the base dir once - never deleted). The Flatpak is unsigned by design, like the other assets: its **SHA-256** is published with the release.

- **Portable tarball** (`.tar.gz`): the self-contained app-image - grab the `…-linux-portable.tar.gz` release asset, extract it (it opens into a NEW app folder - never over an existing one) and run the launcher in `bin/`. Its data (pairing, settings, audio cache) lives in the `data/` sub-folder of the extracted folder itself, not in `~/.config` - the `portable.txt` marker at the app root is what makes the app self-contained; the device token STILL lives in the OS secret store, so moving the folder to another PC means a re-pair. Built on a Linux host with `./gradlew :ComposeN-Zik:packageLinuxPortable -Pchannel=stable` (the task re-reads the tarball and fails the build if the launcher entry is missing or not executable); the AUR release entry consumes the same tarball.
- **No VLC to install with the packages:** the packages declare `vlc` as a dependency, so the package manager pulls it in automatically, and the app plays through the system libvlc. Installing puts the app in `/opt/n-zik-desktop-compagnon/`, adds a `.desktop` entry to the application menu (with the N-Zik icon) and a clean uninstall through the package manager. Your data - pairing, settings and audio cache in the app's per-channel data dir (`~/.config/N-Zik Desktop Compagnon/`, shared by stable AND beta, `… DEV/` / `… DEBUG/` / `… GIT/` for the dev / debug / -git channels; the pre-2026-10-12 `~/N-Zik Desktop Compagnon/` is moved there automatically on the first launch of a stable / beta build only (the isolated channels pick it up through the one-time base → channel copy once the base has it), and a beta built from the legacy `… BETA` dir merges its missing files back into the base dir once - never deleted), plus the per-channel keyring token - is left alone by an upgrade or an uninstall.

> **Minimal Arch installs:** the app needs X11 client libraries and a font to launch - a bare Arch system does not ship them, so a first launch may need a few extra packages (the full list is in `rules/BUILD.md`, "Live-install matrix").

> The Linux packages are **not code-signed yet** (signing is deferred, pending a self-hosted repository - see the release cadence): `apt install ./x.deb` shows the usual "unauthenticated" warning for a package installed from a file. The source is public, so any build can be rebuilt and compared against this one - the packages are not byte-reproducible (the `.deb` embeds build timestamps), but a rebuild ships the same files and behavior.

---

# 🤝 Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for setup, verification and pull requests.

### 🎵 Based on / Permission:

This project may reuse code from [Cubic Music Desktop](https://github.com/cybruGhost/DESKTOP-CUBIC-MUSIC) by cybruGhost, under the GPL-3.0. Its author granted explicit permission, as recorded in the Cubic Music Desktop notice:

> Copyright © 2026 cybruGhost and contributors.
>
> Cubic Music Desktop is open source under the GNU GPL v3.0. This notice records the author's explicit acknowledgement that N-Zik Group / N-Zik and NEVARLeVrai may reuse, modify and redistribute Cubic Music code under GPL-3.0, while preserving the applicable copyright, license and third-party notices.

Any file derived from Cubic Music Desktop keeps its original copyright and license notices.

# 👀 Status

[![Refresh contributor grids](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/readme-contributors.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/readme-contributors.yml)

## 🛠️ Build & Deployment

[![Automatic Cache Builder](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/cache-builder.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/cache-builder.yaml)  
[![Build Beta](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-beta.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-beta.yml)  
[![Build Dev](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-dev.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-dev.yml)  
[![Build Stable](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-stable.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-stable.yml)  
[![Build Test (stable dry run)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-test.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/build-test.yaml)

## 🔄 Automation & Maintenance

[![Fetch, create, and update repo's contributors](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/weekly-update-contributors.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/weekly-update-contributors.yaml)  
[![Automatic Dependency Submission](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/dependency-graph/auto-submission/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/dependency-graph/auto-submission)  
[![Dependabot Updates](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/dependabot/dependabot-updates/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/dependabot/dependabot-updates)  
[![Chores](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/house-keeper.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/house-keeper.yaml)  
[![Close stale tickets weekly](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/close-stale-tickets.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/close-stale-tickets.yaml)  
[![Comment or close on label](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/comment-on-label.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/comment-on-label.yaml)  
[![N-Zik Roadmap](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/mobile-roadmap.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/mobile-roadmap.yml) [N-Zik roadmap](https://github.com/orgs/N-Zik-Group/projects/1)  

[![Roadmap Reconciliation](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/roadmap-reconcile.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/roadmap-reconcile.yml)
[![Manual issue assignment scans](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/auto-assign-issues.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/auto-assign-issues.yml)  
[![Update Project Stats and Chart](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/metrics.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/metrics.yml)  
[![Add labels](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/add-labels.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/add-labels.yaml)  
[![NSIS Update Checker](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/nsis-updater.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/nsis-updater.yml)  
[![VLC Linux Tarball Builder](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/vlc-tarball-builder.yml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/vlc-tarball-builder.yml)  
[![Fetch, create, and update repo's translators](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/weekly-update-translators.yaml/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/weekly-update-translators.yaml)  
[![Code Coverage Agent](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/code-coverage-agent/code-coverage-agent/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/code-coverage-agent/code-coverage-agent)  
[![CodeQL](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/github-code-scanning/codeql/badge.svg)](https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/actions/workflows/github-code-scanning/codeql)

# 👥 Contributors

<!-- project-contributors:start -->
<p align="center">
<a href="https://github.com/NEVARLeVrai"><img src="https://avatars.githubusercontent.com/u/63956787?v=4" width="54" height="54" alt="NEVARLeVrai" title="NEVARLeVrai" /></a>
<a href="https://github.com/OrangeZXZ"><img src="https://avatars.githubusercontent.com/u/104271365?v=4" width="54" height="54" alt="OrangeZXZ" title="OrangeZXZ" /></a>
</p>
<!-- project-contributors:end -->

# 🎖️ Credits

See the [N-Zik credits](https://github.com/N-Zik-Group/N-Zik/blob/main/ComposeN-Zik/src/androidMain/res/raw/credits.md) for desktop libraries, fonts and upstream projects.

Made with ❤️ by the N-Zik Group community · Project license: GPLv3 - see [LICENSE](LICENSE)

> [!WARNING]
> ## Legal disclaimer
>
> N-Zik Desktop Compagnon connects to [N-Zik on Android](https://github.com/N-Zik-Group/N-Zik#readme). See the Android README for the YouTube Music terms and regional availability notice.
>
> N-Zik Desktop Compagnon is an independent project with no affiliation with, funding from, authorization from, or endorsement by YouTube, Google LLC, or their affiliates and subsidiaries.
>
> All trademarks, service marks, trade names, and other intellectual property referenced in this project belong to their respective owners.
