# Validation report
- Exact iOS archive opened; source inventory and 653 unique requirement rows retained.
- Portable Kotlin policy smoke runner compiled and passed all 15 checks for HTTPS, identity, host-scoped cooldown and 401/403/429/503 behavior.
- XML and JSON syntax checked. Kotlin compiler without Android dependencies reported expected unresolved references; this is not a successful app compilation or typecheck. JUnit catalogue tests and Android lint are included for CI, not executed here.
- No Android SDK/Gradle distribution in local environment; network downloads unavailable. APK build, Android runtime tests, source tests and physical Fire TV validation are pending. CI not run. No repository write or release was made.

## 0.2.0 validation
- GitHub Actions run 46456868579 confirmed successful tests, lint, compilation, direct artifact and release publication for 0.1.0 only. Owner reported app works.
- Matched five original local Kotlin blob hashes to GitHub source. Original iOS archive and module contract inspected.
- Kotlin PSI parsed all 14 Kotlin/Kotlin Gradle files: zero syntax errors. Existing portable Kotlin policy smoke runner: 15 assertions passed. New JUnit module contract fixtures included, not executed locally (Android/Gradle and org.json dependency unavailable).
- New Android compile and physical device validation remain pending. No remote commit or publication made.

## 0.3.0 / MEGA 02 checkpoint
- Live GitHub 0.2.0 build.gradle.kts and MainActivity.kt blob hashes match the input source ZIP exactly.
- Kotlin PSI parsed all 20 Kotlin/Gradle source files with zero syntax errors. Existing portable policy smoke: 15 assertions passed.
- Added JVM regression tests for stable release metadata, downgrade and malformed release rejection and iOS result decoder. These are CI tests, not locally executed.
- XML and JSON parsed; original 653 requirements retained. ZIP integrity and unchanged workflow confirmed.
- No Android SDK/Gradle available locally. No new APK build, installer acceptance, runtime/source certification or cloud sync claim. No repository write.

## 0.5.0 ASCENSION II
- Opened both exact user archives; ZIP CRC passed. FireOS 0.4.1; iOS 1.2.5 build 13. Compared 74 Swift hashes against the existing inventory, all match. 653 original ledger rows preserved unchanged.
- Kotlin PSI parsed 36 .kt/.kts files with zero syntax errors. Portable Kotlin compiler executed 15 original policy assertions, 8 original ASCENSION interpreter/identity assertions, 9 update-selection assertions, 5 new bridge assertions and 10 Nexus/metadata assertions (47 total). Rhino local 1.7.14; project 1.7.15. Bridge tests use injected responses, not live sources or Android Binder.
- Added six JVM regression methods in `AscensionIITest.kt` for CI. Full Android typecheck/build/lint and Android/Fire TV acceptance not run: no Android SDK/Gradle/dependency cache available here. No live module playback, OTA installation, TMDB or cloud sync verification. No source publication.

## 0.5.0 ASCENSION II compiler hotfix
- GitHub CI build 100801 failed at ModuleBridge.kt:59: OkHttp 4.12.0 Dns is not a functional interface. Replaced lambda construction with an explicit object implementing lookup(String): List<InetAddress>. Same-origin and public-address restrictions remain unchanged. Version 0.5.0 retained for the failed release candidate.
- Full Android CI remains required.


## 0.6.0 QUANTUM validation
- Source based on 0.5.1 delivery ZIP; GitHub confirmed stable 0.5.1 and matching 0.5.0 signer. Compared original workflow SHA to current repository: a5f6488f1d63ced817745c5797addb17e4135340. New workflow is a separate file preserving signing and release metadata.
- Kotlin PSI syntax parse: 39 .kt/.kts files, zero syntax errors. Node mock of the exact embedded JS adapter: 11 assertions passed (not QuickJS/JNI). Kotlin portable policy: 15 assertions passed; update selection: 9 assertions passed. New JUnit fixtures included for CI, not executed locally.
- Android Gradle, SDK and QuickJS artifacts unavailable locally; no Android typecheck, lint, APK build, JNI or live source playback certified. ZIP/YAML/XML integrity checked separately. No remote write.

## HORIZON local validation

- 21 Node bridge assertions (11 prior + 10 new), 15 decoder assertions (production decoder with local JSON/DTO stand-ins), 15 rate-policy assertions, 9 update-selection assertions and 10 Nexus/metadata assertions: 70 local checks. Tests are not equivalent to Android integration tests. `HorizonTest` adds eight JUnit cases for CI. Full APK/Android lint, JNI runtime and physical device playback/OTA still require verification. No source was certified playable during this delivery.

## HORIZON 0.7.0 CI hotfix
- Reported build 101201: Android debug Kotlin compilation and unit test compilation completed; 45 of 46 tests passed. `HorizonTest.nestedTypedStreamsAndRootCaptions` failed with a ComparisonFailure. The supplied log omits the expected/actual values. Reproduced the ordering hazard: Java HashMap iterates Mirror B before Mirror A, whereas the previous local fixture used LinkedHashMap. `ModuleMedia` now orders named object-map entries deterministically while preserving explicit array priority. The original MIME assertions remain, strengthened with mirror names and both branches' inherited headers/captions. Added an order regression covering nested maps, fallback maps and arrays.
- Production Kotlin decoder with unordered-map JSON/DTO test doubles: 21 portable checks passed. Actual org.json and Android Gradle/JNI dependencies are unavailable locally; the corrected CI run and lint remain pending. Version 0.7.0 retained because the reported candidate failed prior to publication. No workflow, signing, SDK, permission or player changes.

## HORIZON II 0.7.1

47 portable Kotlin assertions, 21 existing Node JS fixture assertions, 47 Kotlin/Gradle files syntax-parsed without errors. Five new JUnit methods supplied, not executed locally. Full Android compilation/lint/JNI and physical device focus/artwork/playback/OTA tests pending. See `HORIZON_II_HANDOFF.md`. No workflow or signer changes.

## PARITY III 0.9.0
69 new Kotlin portable policy checks, 25 PARITY I checks, 36 PARITY II checks, 21 existing Node bridge fixture assertions passed. 61 Kotlin/Kotlin Gradle files PSI parsed without syntax errors. Four new JUnit methods await GitHub CI. No Android SDK or Gradle integration run locally; no live metadata, APK, device or OTA validation implied. Preserve the 653-row reference ledger and existing workflow/signing/support relay. See PARITY_03_TV_DISCOVERY.md.

### PARITY IV (0.9.5)
Local: 104 portable policy assertions, prior 69/36/25 portable assertions, 21 JS fixtures, 66 Kotlin/Gradle syntax parses. Six new Android/JUnit tests await GitHub Actions. No Android SDK/Gradle toolchain or real device here; dependency download unavailable. Exact AniWorld failure and remote keyboard acceptance remain unverified.

## OMEGA 1.0.0 local validation

203 new pure Kotlin assertions passed; nine existing portable suites passed; both bridge JavaScript fixtures (21 assertions) passed in Node. 71 Kotlin/Gradle files parsed without errors. Four OMEGA JUnit tests added, pending CI. Android compilation/lint, native runtime and device acceptance not performed locally (no Android SDK/Gradle or Maven access). See OMEGA_HANDOFF.md. 

## INFINITY I 1.1.0
175 new portable Kotlin assertions, 529 earlier portable assertions across 11 suites, 21 existing Node fixtures; 78 Kotlin/Gradle source files PSI parsed without syntax errors. Five new Android JUnit methods supplied, not executed locally. Exact source baseline and ledger checks, ZIP/XML/JSON integrity. No Android SDK/Gradle/JNI compilation or live API/device testing performed. Existing OTA and signing preserved. See INFINITY_I_HANDOFF.md.

## CINEMATIC 02 — IMMERSION 1.2.2
The 1.2.1 source snapshot matches live main's 130 managed paths/blob manifest fingerprint; prior Android CI run 46985319147 passed. Local 1.2.2: 17,730 new portable Kotlin assertions, 6,301 previous portable assertions (24,031 total), 21 Node bridge fixture checks and 86 Kotlin/Gradle PSI syntax parses passed. Six JUnit methods added for CI; full new Android compilation/lint, hardware UI, playback, OTA and memory benchmarking pending. See CINEMATIC_02_HANDOFF.md.

## CINEMATIC 05 / 1.2.5

1.2.4 Android CI run 47127490338 passed. Local 1.2.5: 4,116 new portable assertions plus 99,425 prior assertions across 17 smoke programs (103,541 total); two Node fixtures, 21 assertions; 95 Kotlin/Gradle PSI parses, zero syntax errors. Four new JUnit methods included for CI, not executed here. No Android compile/lint/emulator, JNI, actual TV frame timing, memory measurements, authenticated metadata, playback or OTA test for the new candidate. See CINEMATIC_05_HANDOFF.md.

## CINEMATIC 06 / 1.2.6
1.2.5 Android CI run 47134800533 passed; all 146 input files match the live Git blob manifest. 6,553 new portable assertions + 103,541 prior portable assertions (110,094 total), 21 Node fixture assertions, six UI-harness self-tests and 98 Kotlin/Gradle syntax parses passed. XML/JSON resources parsed. Three JUnit methods await CI. Real Android build/lint, UI smoke, physical rendering, playback and performance tests remain unverified. See CINEMATIC_06_HANDOFF.md.

## CINEMATIC 07 / 1.2.7
1.2.6 CI run 47143984016 succeeded and baseline matches 151 managed files. 5,159 new SDK-independent assertions plus 110,094 existing assertions (115,253 total), 21 Node fixture checks, six UI-harness fixture tests. Kotlin PSI syntax parses: 101, zero errors. Four JUnit methods included for CI, not run locally. Android compilation, lint, actual OTA, physical TV rendering and playback remain unverified. See CINEMATIC_07_HANDOFF.md.
