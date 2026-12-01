# AURORA OMEGA OTA — 1.0.1 candidate

## Baseline and scope
Cumulative OMEGA 1.0.0 source archive. GitHub latest checked: PARITY IV 0.9.5 build 101701; compact update feed matches published stable APK and certificate. The user reports that the updater still fails. Earlier uploaded reports confirmed metadata checks, but did not identify download/verification/install failure. No confirmed device root cause.

## Changes
- API 28 defaults to a foreground `ACTION_INSTALL_PACKAGE` handoff with user confirmation and `EXTRA_RETURN_RESULT`, and `ACTION_VIEW` fallback when the install activity is unavailable. PackageInstaller session remains separately selectable. Both paths recheck byte size, SHA-256, package, version, build and the exact installed signer before handoff. No silent or privileged installation.
- Per-app installation permission action and explicit Fire TV Developer options guidance; permission for Downloader is not permission for Kinetiq. Return from settings updates permission status.
- Private files directory and matching narrow FileProvider path preserve a verified stable APK across activity or process restart. Cached stable metadata is revalidated and the archive rehashed before use. APK discarded when the installed build reaches the recorded target; clear action still available. Temporary debug offers are not restored offline.
- Download progress at 10% increments, stage-specific local error messages and persistent allowlisted diagnostic categories compatible with the existing Cloudflare Support Worker. No tokens or raw URLs in exported reports. Standard installer result only counts as successful when the installed build actually reaches the target. Missing session confirmation is handled without leaving a stale session.
- On API 28 only, if modern package signer metadata is absent, obtain the platform legacy signer metadata; exact single-certificate match is still mandatory. Android installer remains the final authority.

## Validation and release
24 pure Kotlin OTA verification checks, 9 pre-existing release selection checks, Kotlin syntax parsing and ZIP/XML integrity checks. New Android JUnit tests included but not run here. Full Android compilation, native integration and Fire OS 7 installation unverified; no promise that this fixes every OEM behavior. No workflow, key, report server, profile storage, module runtime or other OMEGA feature changes.

Import this ZIP instead of 1.0.0 if not already imported. After successful CI, use the existing direct stable APK URL if the old updater fails. Do not uninstall a permanently signed copy. A newer stable build after installing 1.0.1 is needed to exercise its own updater. If failure persists, send a reviewed Developer Report after reproducing it. No new Cloudflare deployment required.
