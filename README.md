# Kinetiq-FireOS · AURORA ASCENSION III — QUANTUM

Kotlin-native Fire TV source candidate. Version 0.6.0; package `com.kinetiq.player.fireos`. Primary target: Fire TV Stick 3rd Gen (AFTSSS), Fire OS 7, API 28, 32-bit device. Netflix-inspired, original Kinetiq branding, no AI, Manga or offline video downloads.

## Update from GitHub

1. First replace `.github/workflows/aurora-import-build.yml` with the separately delivered QUANTUM workflow. Then upload the complete `Kinetiq-FireOS-update.zip` to the root and commit to main. Do not extract it or use the iOS importer.
2. The workflow imports, tests, lints, builds and verifies the APK using JDK 21, Android SDK 36, Gradle 9.6.1 and Android Gradle Plugin 9.3.1 / Kotlin 2.4.10. The app still targets SDK 35 and requires API 28. No local wrapper is included; for local development use Gradle 9.6.1 / JDK 21 / SDK 36 and `gradle :app:assembleDebug`.
3. Open the successful run's summary for the direct APK link, or use the matching GitHub Release. On permanently signed installations, use Settings → Update Center to check, download and install; Downloader remains a fallback. Stable URL: `https://github.com/Haimiya612/Kinetiq-FireOS/releases/latest/download/Kinetiq.apk` only after a stable signed release exists. Test builds have distinct release links.
4. Install with the same signing identity as your previous build. If you have a temporary debug build, a differently signed APK may require uninstalling the old app and losing local profile data. Set persistent signing before relying on profile data.
5. Create/select a profile and open Settings → Kinetiq Modules. The default repository is fetched automatically. Verify the package checksum and manifest, explicitly approve that exact version, then use Search (module search is now the default; direct catalogues remain available separately). QUANTUM uses QuickJS-KT 1.0.11 with bounded public HTTPS GET/HEAD/POST, transient host-only cookies, safe media headers and CDN URLs. Reapprove each existing module once because its network permission has expanded. Discovery and Live TV require explicit compatible handlers. Browser APIs, persistent cookie sessions, protected media and arbitrary credential headers remain unsupported. A direct authorized catalogue remains available.

## Persistent signing (recommended)

Create and securely back up a dedicated key locally: `keytool -genkeypair -v -keystore aurora.jks -alias aurora -keyalg RSA -keysize 2048 -validity 10000`. Set GitHub Actions repository secrets `AURORA_KEYSTORE_B64` (base64 of keystore), `AURORA_KEYSTORE_PASSWORD`, `AURORA_KEY_ALIAS`, `AURORA_KEY_PASSWORD`. Never commit the keystore or passwords. With these secrets, CI produces `Kinetiq.apk` and retains signing identity across builds; versionCode is allocated monotonically by the existing workflow. Temporary debug APKs across separate runs can use different keys; changing signing key requires uninstall/reinstall and may delete app data. For existing installs never change keys. The V3 workflow publishes a distinct test prerelease without a persistent key and a stable release with the configured permanent key. CI validation does not imply device certification. Private repos' release links may require authentication; ADB is simplest initially.

## Catalogue schema (AURORA JSON v1)

HTTPS only. Root `contractVersion: 1`, `contentType: video`, `items: [...]`. Each title needs stable `id`, `title`, optional `kind` (`movie`, `series`, `anime`, `live`), `description`, `poster`. Either `streams` (single title) or `episodes` with stable `id`, `title`, `streams`. Each stream needs direct authorized HTTPS `url`, optional `label`, `type` (`mp4`, `hls`, `dash` or declared MIME), optional `subtitles` (`url`, `language`, `format`). Relative paths resolve against catalogue URL. No script execution, embed, DRM circumvention, arbitrary request headers or provider cookies in this adapter. No local HTTP servers in this adapter; use HTTPS. Bounded response sizes and artwork cache; content is not downloaded for offline use. The example is a schema template, not a playable catalogue.

## Status / limitations

The source is not an APK and has not been built with the Android SDK here. Portable policy smoke tests ran; full compile, lint, playback, focus, subtitle support and Fire TV acceptance remain open. QUANTUM adds QuickJS, source-owned discovery/Live TV paths and session-based installation; optional AniList metadata is preserved. These are unverified on hardware; no provider-certified legacy module playback, actual Netflix content/service, TMDB episode metadata, EPG, AI, cloud sync, fully redesigned theme layouts or universal automatic source switching yet. Navigation and profile-language support are initial; some labels remain English. Local profiles are convenience partitions, not security boundaries. Resolution is a track-selection preference, not transcoding. Kinetiq-owned dialogs now replace AlertDialogs; Custom Signature transport controls now replace stock Media3 controls; OS keyboard/install prompts remain. Full visual parity remains pending. Build/test before relying on it. See docs/ROADMAP.md, docs/FIREOS_REQUIREMENTS.csv and docs/DEVICE_ACCEPTANCE.md.

### 0.2.0 migration update
The default Kinetiq Modules repository is automatically loaded from `https://raw.githubusercontent.com/Haimiya612/Kinetiq-Modules/main/repository.json`. Open **Settings → Kinetiq Modules** or the empty Home screen's Modules button. Refresh/filter and review a specific package; the app validates SHA-256 and the local V3 manifest against the index, and keeps a bounded private package cache. This is a package-review foundation, not a JavaScript playback engine. Existing direct JSON catalogues still work independently.

Upload the complete `Kinetiq-FireOS-update.zip` to the root of your existing repository. Keep the separately installed `.github/workflows/aurora-import-build.yml` V3 workflow; it imports, builds and distributes the direct APK. Do not reinstall an existing test build over a differently signed APK without considering loss of app data. See `docs/ROADMAP.md` for the pending runtime work.

## 0.3.0 / MEGA 02 checkpoint

Settings → Appearance selects one of the 14 iOS theme palettes for the active profile. Keep Signature branding across themes preserves the original cyan wordmark. These are palette-level implementations, not the complete unique layouts. The demo has been removed. Settings → Update Center checks the public stable GitHub release, downloads the APK privately and verifies version, digest, package identity and signer before opening the Fire OS installer. Use the existing V3 workflow and the same four persistent AURORA signing secrets. Test prereleases are intentionally not installed by the updater. No AI, manga or offline video downloads. See `docs/MEGA_02_CHECKPOINT.md`.

### 0.4.0 ASCENSION
See `docs/ASCENSION_HANDOFF.md` for exact device acceptance. Local isolated JS capability probe, not production module playback. Theme-dependent proportions, RGB Studio, reduced motion, custom Signature transport, subtitle style, opt-in same-episode recovery and local Nexus identity foundation. Existing updater and direct APK workflow unchanged. No cloud sync deployed; no iOS update included.


### ASCENSION 0.4.1 — Update Center recovery
Discover both stable and test GitHub releases (bounded recent list plus stable fallback). Prefer a compatible stable update; allow an explicitly requested test download only when the installed signing certificate matches. Report newer releases with incompatible certificates, connection failures and invalid release metadata distinctly. Never bypass signature, digest, package or version checks. Permanent signing must be configured by the owner; a previously debug-signed APK may need one final clean installation, with loss of unexported local data. Full Android CI and Fire TV acceptance remain pending.

### HORIZON 0.7.0 — playback-first

Read `docs/HORIZON_HANDOFF.md`. Cumulative source update for existing QUANTUM workflow; no YML replacement or signing secret change. The first device gates are Settings → Isolated runtime diagnostics, HTTPS broker diagnostic, Direct playback diagnostic, then approved single-module search and episode playback. Only actual Fire TV results establish streaming support. Optional TMDB uses your own read token stored with Android Keystore; it never enters modules or Nexus data. This product uses the TMDB API but is not endorsed or certified by TMDB.

### HORIZON II 0.7.1 — navigation, artwork and playback diagnostics

See `docs/HORIZON_II_HANDOFF.md`. Existing signing identity and QUANTUM workflow unchanged. Universal Search keeps its input and submit controls mounted while progressive results update. SourceLab is available from Settings and module titles. The visible-artwork pipeline prefers adequate original artwork, then optional unique exact-title AniList/TMDB matches for posters; episode identity and stream URLs are untouched. Anikage is the device-verified baseline; AniWorld failure stage remains to be isolated. No new module permissions or reapproval required solely for this batch.

### HORIZON II.1 0.7.2 — OTA and Developer Reports
The permanent signing key, APK identity and existing release format remain unchanged. Install this cumulative snapshot with the matching separately supplied `aurora-import-build.yml`. The workflow publishes a small stable manifest on the `kinetiq-updates` branch after successful signed APK publication; GitHub API discovery remains a fallback. No new signing secrets. If the installed older updater cannot install 0.7.2, use the direct stable APK with Downloader without uninstalling the old permanently signed app. The next newer release is needed for a real in-app OTA test. See `docs/HORIZON_II_SUPPORT_HANDOFF.md` for diagnostics, report consent and relay deployment.

### AURORA PARITY I — 0.8.0
TV-adapted Title Space, profile Spoiler Shield, episode filter, Scene Memory, Viewing Insights and module-backed category navigation. See `docs/PARITY_01_SWIFT_KOTLIN.md` for source mapping and limits. Install using the existing signed OTA/Importer flow. No additional backend setup.

### AURORA PARITY II — 0.8.1
Includes PARITY I plus profile Quick Deck editor, additional remote player actions, SubStudio appearance, persistent speed/aspect and quality, bounded seeking, same-episode track continuity and real playback information. See `docs/PARITY_02_SIGNATURE_PLAYER.md`. Use the existing importer/workflow; no new signing or Cloudflare setup. Device acceptance remains pending.

### AURORA PARITY III — 0.9.0
Cumulative TV Discovery: Cinematic and Library wall layouts, optional side navigation, approved provider Home shelves, actual provider backdrop support, Anime Calendar (14-day schedule and premieres), trending/genre discovery, optional favorite filtering and explicit module search handoff. Title Space now offers on-demand AniList-related anime, recommendations and external trailer links. No new workflow or signing secrets; keep the existing Support Worker. See `docs/PARITY_03_TV_DISCOVERY.md` for exact port scope and unverified items.

### AURORA PARITY IV — 0.9.5
Use OK on the Universal Search field to open Kinetiq's own D-pad keyboard; type with its keys and select Search. The system IME is not required for title search or the updated catalogue filters. See `docs/PARITY_04_COMPATIBILITY.md` for compatibility and recovery changes, validation and limits. Install using the existing signed OTA workflow; no new secrets or support configuration.

### OMEGA 1.0.0 source candidate

Read [OMEGA handoff](docs/OMEGA_HANDOFF.md) for the new TV library preview, themes, watch plans, queue, player/live controls, memory improvements, local Nexus snapshot, installation and open work. This is a cumulative source update, not a device-certified APK.


### OMEGA OTA 1.0.1
Cumulative over OMEGA. See `docs/OMEGA_OTA_HANDOFF.md` for the new Fire OS 7 installer, permission guidance and update recovery. Existing permanent signing and Support Worker configuration unchanged. Hardware OTA acceptance remains pending.

### INFINITY I 1.1.0 source candidate
Includes OMEGA OTA 1.0.1. See [INFINITY I handoff](docs/INFINITY_I_HANDOFF.md) for the expanded TV library, collections, search, discovery, TV keyboard and playback changes. Upload the complete cumulative ZIP to the existing GitHub workflow; no changes to signing, workflow or Support Worker required.

### INFINITY II — CINEMA 1.2.0 source candidate
Includes INFINITY I and the OMEGA OTA improvements. Source-first Home, direct Swift browse/genre policies, cinematic hero, profile-specific browse scope, full shelf navigation and new Title Space filters. See [INFINITY II handoff](docs/INFINITY_II_CINEMA_HANDOFF.md). Select Settings → Experience → Netflix-inspired theme and Cinematic layout for the intended TV experience; navigation can be switched to Sidebar. Upload the complete cumulative ZIP using the existing workflow.

### CINEMATIC 02 — IMMERSION 1.2.2 source candidate
Includes CINEMATIC 01. Kinetiq Original and Netflix-inspired themes now have a persistent, focus-responsive Home preview on supported screen sizes, expanding navigation, improved shelf/title return focus, compact Search/My List actions, refreshed Calendar and Settings, and memory-pressure artwork cleanup. The ZIP is a complete cumulative source snapshot for the existing importer. See [CINEMATIC 02 handoff](docs/CINEMATIC_02_HANDOFF.md). Local policy/syntax checks passed; the new Android build and device behavior are not yet verified.

### CINEMATIC 03 — INFINITY VISION 1.2.3 source candidate
Home → Explore includes nine independently sourced anime discovery collections with genre-specific palettes, focus-driven artwork previews, and explicit approved-source search or possible catalogue matches. Metadata is not a playback entitlement or a guarantee of availability. Title Space gains related/recommended poster rails, lazy trailer metadata and episode progress/filter refinements. See [CINEMATIC 03 handoff](docs/CINEMATIC_03_HANDOFF.md). Upload the complete cumulative ZIP using the existing importer; no additional configuration. Local portable checks passed; Android compilation and physical TV acceptance for 1.2.3 remain pending.

### CINEMATIC 04 — VISUAL UNITY 1.2.4 source candidate
Movies and Series now offer optional TMDB-powered genre collections alongside provider browsing; Anime retains AniList discovery. Direct catalogue title screens use cinematic headers, paginated episode rows and progress indicators. Search, Settings, Update Center and category navigation share consistent visual treatment. TMDB metadata requires the existing user-owned read token (Settings → Sources & metadata); no token included. Metadata is not a guarantee of playback. See [CINEMATIC 04 handoff](docs/CINEMATIC_04_HANDOFF.md). Complete importer ZIP; local portable tests passed, new Android compilation and physical-device acceptance pending.

### CINEMATIC 05 — MOTION & PERFORMANCE 1.2.5 source candidate
Includes all prior CINEMATIC batches. Shared motion policy, focus-sensitive artwork work scheduling, cancellation of unused image requests, bounded hero fades and low-RAM artwork limits. Upload the complete cumulative ZIP to the existing repository importer; no Python, workflow change or signing changes on the owner side. See [CINEMATIC 05 handoff](docs/CINEMATIC_05_HANDOFF.md). Previous 1.2.4 Android CI passed; 1.2.5 awaits CI and real device acceptance.

### CINEMATIC 06 — Experience Engine (1.2.6 candidate)
14 themes now use the shared cinematic presentation with distinct typography, shapes, ambience and Theme-native layout geometry. Settings includes an Appearance gallery. Improved grid focus and an optional developer-only emulator test harness are included. See [handoff and validation](docs/CINEMATIC_06_HANDOFF.md). The existing ZIP import and release workflow is unchanged.

### CINEMATIC 07 — TRANSCENDENCE × RELIABILITY (1.2.7 candidate)

- Update Center: Download & install, download-only, progress and verified-ready state; session installer primary with standard installer fallback.
- Installer lifecycle: return from unknown-app permission, recover stale sessions, foreground confirmation, explicit retry, installed-build verification. No silent installation; same signer and package verification still mandatory.
- Editorial anime collection tiles and update status panel; no media runtime or signing changes.
- See `docs/CINEMATIC_07_HANDOFF.md` for validation, limitations, and acceptance scenarios. Android CI and device OTA remain pending.
