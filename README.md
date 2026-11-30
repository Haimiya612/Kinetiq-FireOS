# Kinetiq-FireOS · AURORA ASCENSION II

Kotlin-native Fire TV source candidate. Version 0.5.1; package `com.kinetiq.player.fireos`. Primary target: Fire TV Stick 3rd Gen (AFTSSS), Fire OS 7, API 28, 32-bit device. Netflix-inspired, original Kinetiq branding, no AI, Manga or offline video downloads.

## Update from GitHub

1. Keep the existing `.github/workflows/aurora-import-build.yml` V3 workflow in your Kinetiq-FireOS repository. Upload the complete `Kinetiq-FireOS-update.zip` to the root and commit to main. Do not extract it or use the iOS importer.
2. The workflow imports, tests, lints, builds and verifies the APK using Java 17, Android SDK 35, Gradle 8.9 and Android Gradle Plugin 8.7.3. No local wrapper is included; for local development use Gradle 8.9 / JDK 17 / SDK 35 and `gradle :app:assembleDebug`.
3. Open the successful run's summary for the direct APK link, or use the matching GitHub Release. On permanently signed installations, use Settings → Update Center to check, download and install; Downloader remains a fallback. Stable URL: `https://github.com/Haimiya612/Kinetiq-FireOS/releases/latest/download/Kinetiq.apk` only after a stable signed release exists. Test builds have distinct release links.
4. Install with the same signing identity as your previous build. If you have a temporary debug build, a differently signed APK may require uninstalling the old app and losing local profile data. Set persistent signing before relying on profile data.
5. Create/select a profile and open Settings → Kinetiq Modules. The default repository is fetched automatically. Verify the package checksum and manifest, explicitly approve that exact version, then use Search (module search is now the default; direct catalogues remain available separately). The first broker supports only same-origin public HTTPS read-only requests and explicit direct media. Modules that require modern async syntax, cross-origin CDNs, cookies, headers or browser capabilities may remain incompatible. A direct authorized catalogue remains available.

## Persistent signing (recommended)

Create and securely back up a dedicated key locally: `keytool -genkeypair -v -keystore aurora.jks -alias aurora -keyalg RSA -keysize 2048 -validity 10000`. Set GitHub Actions repository secrets `AURORA_KEYSTORE_B64` (base64 of keystore), `AURORA_KEYSTORE_PASSWORD`, `AURORA_KEY_ALIAS`, `AURORA_KEY_PASSWORD`. Never commit the keystore or passwords. With these secrets, CI produces `Kinetiq.apk` and retains signing identity across builds; versionCode is allocated monotonically by the existing workflow. Temporary debug APKs across separate runs can use different keys; changing signing key requires uninstall/reinstall and may delete app data. For existing installs never change keys. The V3 workflow publishes a distinct test prerelease without a persistent key and a stable release with the configured permanent key. CI validation does not imply device certification. Private repos' release links may require authentication; ADB is simplest initially.

## Catalogue schema (AURORA JSON v1)

HTTPS only. Root `contractVersion: 1`, `contentType: video`, `items: [...]`. Each title needs stable `id`, `title`, optional `kind` (`movie`, `series`, `anime`, `live`), `description`, `poster`. Either `streams` (single title) or `episodes` with stable `id`, `title`, `streams`. Each stream needs direct authorized HTTPS `url`, optional `label`, `type` (`mp4`, `hls`, `dash` or declared MIME), optional `subtitles` (`url`, `language`, `format`). Relative paths resolve against catalogue URL. No script execution, embed, DRM circumvention, arbitrary request headers or provider cookies in this adapter. No local HTTP servers in this adapter; use HTTPS. Bounded response sizes and artwork cache; content is not downloaded for offline use. The example is a schema template, not a playable catalogue.

## Status / limitations

The source is not an APK and has not been built with the Android SDK here. Portable policy smoke tests ran; full compile, lint, playback, focus, subtitle support and Fire TV acceptance remain open. Limited experimental module execution and optional AniList display metadata are included in 0.5.0; no provider-certified legacy module playback, actual Netflix content/service, TMDB episode metadata, EPG, AI, cloud sync, fully redesigned theme layouts or universal automatic source switching yet. Navigation and profile-language support are initial; some labels remain English. Local profiles are convenience partitions, not security boundaries. Resolution is a track-selection preference, not transcoding. Kinetiq-owned dialogs now replace AlertDialogs; Custom Signature transport controls now replace stock Media3 controls; OS keyboard/install prompts remain. Full visual parity remains pending. Build/test before relying on it. See docs/ROADMAP.md, docs/FIREOS_REQUIREMENTS.csv and docs/DEVICE_ACCEPTANCE.md.

### 0.2.0 migration update
The default Kinetiq Modules repository is automatically loaded from `https://raw.githubusercontent.com/Haimiya612/Kinetiq-Modules/main/repository.json`. Open **Settings → Kinetiq Modules** or the empty Home screen's Modules button. Refresh/filter and review a specific package; the app validates SHA-256 and the local V3 manifest against the index, and keeps a bounded private package cache. This is a package-review foundation, not a JavaScript playback engine. Existing direct JSON catalogues still work independently.

Upload the complete `Kinetiq-FireOS-update.zip` to the root of your existing repository. Keep the separately installed `.github/workflows/aurora-import-build.yml` V3 workflow; it imports, builds and distributes the direct APK. Do not reinstall an existing test build over a differently signed APK without considering loss of app data. See `docs/ROADMAP.md` for the pending runtime work.

## 0.3.0 / MEGA 02 checkpoint

Settings → Appearance selects one of the 14 iOS theme palettes for the active profile. Keep Signature branding across themes preserves the original cyan wordmark. These are palette-level implementations, not the complete unique layouts. The demo has been removed. Settings → Update Center checks the public stable GitHub release, downloads the APK privately and verifies version, digest, package identity and signer before opening the Fire OS installer. Use the existing V3 workflow and the same four persistent AURORA signing secrets. Test prereleases are intentionally not installed by the updater. No AI, manga or offline video downloads. See `docs/MEGA_02_CHECKPOINT.md`.

### 0.4.0 ASCENSION
See `docs/ASCENSION_HANDOFF.md` for exact device acceptance. Local isolated JS capability probe, not production module playback. Theme-dependent proportions, RGB Studio, reduced motion, custom Signature transport, subtitle style, opt-in same-episode recovery and local Nexus identity foundation. Existing updater and direct APK workflow unchanged. No cloud sync deployed; no iOS update included.


### ASCENSION 0.4.1 — Update Center recovery
Discover both stable and test GitHub releases (bounded recent list plus stable fallback). Prefer a compatible stable update; allow an explicitly requested test download only when the installed signing certificate matches. Report newer releases with incompatible certificates, connection failures and invalid release metadata distinctly. Never bypass signature, digest, package or version checks. Permanent signing must be configured by the owner; a previously debug-signed APK may need one final clean installation, with loss of unexported local data. Full Android CI and Fire TV acceptance remain pending.
