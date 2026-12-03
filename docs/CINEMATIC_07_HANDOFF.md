# CINEMATIC 07 — TRANSCENDENCE × RELIABILITY / 1.2.7 candidate

## Baseline
All 151 managed files in the 1.2.6 input ZIP produce the same Git-blob manifest fingerprint (`6666dae4`) as main at `4194e152b360b525877f60455b98354f697eb8bf`. GitHub Actions 47143984016 completed successfully, including unit tests/lint, APK build, source import and publication; release `aurora-build-102701`. This is evidence for 1.2.6 only.

## Updater changes
- `UpdateCenter.kt`: explicit download-and-install continuation when Update Center remains foreground; download-only and background auto-download are retained. The session installer is now primary on all supported API levels. The original ACTION_INSTALL_PACKAGE / ACTION_VIEW fallback includes a FileProvider content URI, ClipData and read grant. The permission screen continues the original route only after a same-activity return with permission granted; after process death or navigation away, another explicit selection is required. APK is reverified before every attempt. Progress is surfaced in 10% buckets; install-time storage checked separately. No background install, root, privilege escalation or signer changes.
- `UpdateInstallReceiver.kt`: explicit, non-exported callback validates session ID. Stores only the OS-issued confirmation Intent in process memory; foreground Update Center presents it rather than starting an activity from the receiver. If process death loses it, explicit cancel/retry remains available. Failure states clear attempt metadata, verified files retained where possible.
- `InstallRecovery.kt`: persisted attempt reconciliation; installed build is authoritative, live sessions wait, missing sessions retry, success callback gets 15-second grace period to observe installed build. Clock rollback/invalid timestamp does not extend grace. All automatic continuation requires explicit request, verified APK, foreground, no competing operation or pending attempt. Session cancellation is explicit. No APK deletion while install pending.
- `UpdateVerification.kt`: same SHA-256, byte count, package, version, monotonically increasing build and current-certificate requirements retained. Adds install storage budget and integrity-failure categorization.
- `MainActivity.kt`: dedicated status panel, primary download/install or continue action, determinate transfer progress, standard installer fallback and pending cancellation. Editorial collection tiles use theme geometry and genre palette without inventing media availability. Existing profile and playback flows unchanged.

## Validation
- 5,159 new Kotlin recovery/storage/foreground policy assertions passed. 110,094 previous SDK-independent assertions rerun successfully across 18 suites (19 including the new suite; 115,253 total). The two older Ascension QuickJS runtime smoke programs were excluded because the JNI dependency is unavailable. Initial smoke command used an incorrect main-class name for PolicySmoke; corrected package-aware invocation passed.
- 21 Node fixture checks and six UI harness fixture tests passed. 101 Kotlin/Gradle files parsed with Kotlin PSI, zero syntax errors. Four new JUnit test methods supplied for CI, not executed locally.
- Android Gradle, SDK and emulator are not available in this environment. No claim of Android type checking, rendering, actual installer callback delivery or successful Fire TV update. No live module/playback regression or performance measurement. Source only; no remote commit or publication. Signing and workflow untouched.

## Device/CI acceptance (not executed)
1. Build 1.2.7 and install over a same-signer 1.2.6 without uninstalling; verify profiles and preferences survive. If 1.2.6 updater is broken, bootstrap 1.2.7 using Downloader or ADB.
2. From 1.2.7, offer a newer same-signer build. Download & install with permission disabled, grant permission, return; confirm system prompt and installed version.
3. Cancel confirmation, retry with cached APK. Repeat through standard installer fallback. Denied permission and low storage must keep the existing app intact.
4. Leave Update Center during download or pending session; no system confirmation while browsing other pages. Return and explicitly continue; kill/restart mid-attempt and recover stale or live session. Duplicate install/cleanup is blocked while pending.
5. Test wrong signer, package, checksum, build and truncated APK; no install should start. Callback success without updated installed build must never be shown as confirmed success.
6. Run UI harness on disposable emulator and physically validate D-pad, artwork transitions, low-memory behavior and collection layout.

The next actual OTA installation validation requires a newer release than 1.2.7; installing 1.2.7 from 1.2.6 cannot exercise the new updater implementation. Full trailer playback and other TRANSCENDENCE features remain deferred in favor of reliability.
