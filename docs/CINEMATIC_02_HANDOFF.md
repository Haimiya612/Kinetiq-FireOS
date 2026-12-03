# CINEMATIC 02 — IMMERSION / 1.2.2

## Baseline and decisions

The supplied 1.2.1 cumulative source ZIP was reused. Live GitHub main resolved to `75652bd2999696c59c01af13f1f68360862cb0df`; the 130 managed file paths and their Git blob hashes produced the same sorted manifest fingerprint (ef8bcbe1) locally and remotely. Critical individual Git blob hashes for MainActivity.kt, app/build.gradle.kts and ROADMAP.md also matched. GitHub Actions run 46985319147 confirmed that 1.2.1's unit tests, Android lint, APK build/verification, imported-source commit and publication succeeded. This does not certify 1.2.2.

CINEMATIC 02 deliberately retains the native-view Home shell instead of a wholesale Compose migration. The premium changes target Kinetiq Original and Netflix-inspired themes. Library-wall and small-screen fallback, the user's explicit sidebar/top-bar preference, source identities and all prior profiles/settings stay intact. The persistent preview occupies approximately 37% of the available content height, capped for low-memory devices, leaving room for a rail. It displays real source artwork or a neutral background; no invented backdrop or playable genre catalogue. The expanded sidebar overlays content rather than resizing the content viewport every time focus changes. No always-playing trailer, additional dependencies, or full individual theme rewrite in this batch.

## Implemented

| Area | Change |
| --- | --- |
| Home | Sticky preview pane above independently scrolling catalogue shelves on suitable TV viewport sizes; same in-flow preview on smaller displays. A shared module/direct hero choice model and contextual restore key. Source search and provider browse retained when a provider lacks shelves. Personal saved module titles can provide an initial hero when no direct catalogue is selected. |
| Navigation | 52-dp collapsed / 170-dp expanded focus-aware sidebar. Full content descriptions, visible focus, explicit horizontal rail links and D-pad right return to prior content. Source, title and shelf identity keys separate repeated titles. |
| Title return | Restores prior direct-title and shelf focus/vertical scroll, and guards module-title return against detached or superseded scroll views. |
| Search | More concise search introduction and one horizontally scrollable action row in premium themes. Existing progressive source search, diagnostics, input and runtime remain. |
| My List | Compact access to library, collections and queue; retained module and direct favorites. |
| Calendar | Artwork/time/title/episode in one focusable airing row, readable date headings and selection chips. AniList metadata still does not imply source availability. |
| Settings | Selected category chips, left-aligned setting actions, high contrast focus and stable focus tags. |
| Artwork | Severe trim clears offscreen view-held artwork as well as RAM cache. Generation checks prevent stale requests from refilling released or detached views. Cache hits remain registered for trim; pending request overflow retries are bounded. |

## Validation — performed in this session

- Kotlin compiler ran 17,730 new portable IMMERSION assertions, including geometry sweeps, fixed-preview space budgets, source/profile/scope/digest isolation, duplicate shelf identity and stale artwork generations.
- 6,301 earlier Kotlin assertions passed across Cinema Home, Horizon II, Infinity, Nexus, Omega, Parity I–IV, support, update selection, OTA verification, network policy and CINEMATIC 01 geometry/focus. The CINEMATIC 01 geometry runner used the previously compiled jar against its unchanged policy; other listed suites were recompiled from this snapshot. Total 24,031 Kotlin assertions. These are policy assertions, not 24,031 Android end-to-end tests.
- 21 Node bridge fixture assertions passed (not QuickJS/JNI/Android). Kotlin PSI parsed 86 Kotlin/Gradle files with zero syntax errors. HeroChoice callback and metadata mapping type checked in an isolated Kotlin fixture with minimal DTO stubs. Six new JUnit test methods supplied for GitHub CI; not run locally as JUnit tests.
- Full Android SDK/Gradle/emulator not installed in the current environment; network retrieval unavailable. No 1.2.2 APK, Android typecheck/lint, real D-pad rendering, live module playback, RAM benchmark or OTA installation has been performed locally. New UI behavior and performance are unverified on hardware. No GitHub write performed; upload this complete snapshot with the existing importer. No extra YAML or user-side scripts.

## Device/CI acceptance for future QA

Run existing importer CI. On an emulator/Fire TV when available, check Home at 720p/1080p with/without source artwork, D-pad traversal across rails and sidebar, repeated titles in different shelves, focus restoration after opening details and changing favorites, profile switch isolation, source refresh during preview, Search options/keyboard and Calendar/Settings navigation. Check memory trim while browsing and after backgrounding. Verify playback and OTA using existing acceptance contracts. Do not mark device acceptance as passed until exercised.
