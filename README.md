# Kinetiq-FireOS · AURORA 01A

Kotlin-native Fire TV source candidate. Version 0.1.0; package `com.kinetiq.player.fireos`. Primary target: Fire TV Stick 3rd Gen (AFTSSS), Fire OS 7, API 28, 32-bit device. Netflix-inspired, original Kinetiq branding, no Manga or offline video downloads.

## First run from GitHub

1. Create a separate **Kinetiq-FireOS** repository (private recommended while testing). Extract this archive and upload its contents, including `.github/workflows/android-ci.yml`, directly to the repository root. Do not upload into Kinetiq-iOS or use the iOS importer.
2. Commit to `main`. Open Actions → **AURORA Fire OS APK**. It uses Java 17, Android SDK 35, Gradle 8.9, Android Gradle Plugin 8.7.3. It runs unit tests and lint before assembling and verifying the APK. No local wrapper is included; the workflow installs Gradle explicitly. Locally use Gradle 8.9 / JDK 17 / SDK 35 and `gradle :app:assembleDebug`.
3. Open the successful run → Artifacts → `Kinetiq-FireOS-APK`. Extract the APK from the artifact ZIP. If no signing secrets are configured this is `Kinetiq-test.apk` signed by the runner's temporary debug key. For repeated installs without deleting profiles, configure persistent signing before your first serious installation.
4. On Fire TV, enable Developer Options (Settings → My Fire TV → About → select device 7 times, if hidden). Enable ADB debugging and install using Android platform-tools: `adb connect FIRE_TV_IP:5555` then approve on TV and `adb install -r Kinetiq-test.apk`. Alternatively use a trusted Downloader URL for a signed APK. Turn off ADB debugging when done. Do not publish private stream URLs or credentials.
5. Create two profiles, test playback demo, then add a catalogue you own or have permission to access. See `examples/catalog.json`. Host that sample via GitHub raw HTTPS or your own HTTPS server, then paste its URL in Settings → Add catalogue. Legacy Synthetiq JS module packages are not supported in 01A; no automatic module imports are implied.

## Persistent signing (recommended)

Create and securely back up a dedicated key locally: `keytool -genkeypair -v -keystore aurora.jks -alias aurora -keyalg RSA -keysize 2048 -validity 10000`. Set GitHub Actions repository secrets `AURORA_KEYSTORE_B64` (base64 of keystore), `AURORA_KEYSTORE_PASSWORD`, `AURORA_KEY_ALIAS`, `AURORA_KEY_PASSWORD`. Never commit the keystore or passwords. With these secrets, CI produces `Kinetiq.apk` and retains signing identity across builds; versionCode is workflow run number. Temporary debug APKs across separate runs can use different keys; changing signing key requires uninstall/reinstall and may delete app data. For existing installs never change keys. Manual publish input creates an explicit prerelease only with persistent signing; leave disabled until the same source candidate passes device tests. Private repos' release links may require authentication; ADB is simplest initially.

## Catalogue schema (AURORA JSON v1)

HTTPS only. Root `contractVersion: 1`, `contentType: video`, `items: [...]`. Each title needs stable `id`, `title`, optional `kind` (`movie`, `series`, `anime`, `live`), `description`, `poster`. Either `streams` (single title) or `episodes` with stable `id`, `title`, `streams`. Each stream needs direct authorized HTTPS `url`, optional `label`, `type` (`mp4`, `hls`, `dash` or declared MIME), optional `subtitles` (`url`, `language`, `format`). Relative paths resolve against catalogue URL. No script execution, embed, DRM circumvention, arbitrary request headers or provider cookies in this adapter. No local HTTP servers in 01A; use HTTPS. Bounded response sizes and artwork cache; content is not downloaded for offline use. The example uses an open movie; demo availability requires network.

## Status / limitations

The source is not an APK and has not been built with the Android SDK here. Portable policy smoke tests ran; full compile, lint, playback, focus, subtitle support and Fire TV acceptance remain open. No legacy modules, actual Netflix content/service, metadata APIs, EPG, AI, cloud sync, advanced themes or universal automatic source switching yet. Navigation and profile-language support are initial; some labels remain English. Local profiles are convenience partitions, not security boundaries. Resolution is a track-selection preference, not transcoding. Standard Media3 player controls form the initial Signature direction; full visual parity remains pending. Build/test before relying on it. See docs/ROADMAP.md, docs/FIREOS_REQUIREMENTS.csv and docs/DEVICE_ACCEPTANCE.md.
