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
