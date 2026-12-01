# AURORA HORIZON II — 0.7.1

Baseline: published HORIZON 0.7.0 build 101301, exact local hotfix snapshot; GitHub hashes checked for MainActivity and app Gradle file. Permanent certificate prefix 6322d902, existing workflow and app package unchanged. No AI, manga or offline video downloads. This is a focused cumulative reliability batch, not a Compose migration.

## Implemented

- Universal Search: explicit generated focus IDs and D-pad links for input, submit, filter, manage and direct catalogue actions; request focus on entry; center opens keyboard, right moves to submit, up/down moves between controls; IME Search submits; typed draft is separate from active query. Progressive results update a distinct container and restore result focus, without replacing the input/submit row. Return from module title to originating search, discovery, library or home with best-effort focus/scroll restoration. Other screens still use native focus traversal; full device-wide focus audit remains pending.
- Artwork: explicit high-resolution variants and nested artwork objects; display-sized decoding without premature narrow-axis downsampling; visible-only scheduling, two bounded image workers, one bounded metadata worker, 8 MiB bitmap LRU and best-effort 16 MiB private JPEG cache (24-hour TTL). Public HTTPS image requests with root-only public provider Referer on initial image origin; no cookies, credentials or sensitive headers forwarded. One retry for socket timeout only, not access denial/rate limit. Prefer adequate original artwork; optional AniList and TMDB unique exact-title poster lookup when absent/undersized. Metadata fallback only for title posters, not episode images, live channels or arbitrary media; retain original if better. TMDB uses existing optional encrypted token; never bundle it. No invented artwork URL or cross-title fuzzy matching. Real source compression/resolution and CDN availability may still limit results. Direct catalog artwork now also goes through public HTTPS image safety policy; private-host artwork is not supported by this loader.
- SourceLab: session-only per-source stages for search, discovery, details, episodes, extraction and Media3 state. Counts, fixed error categories, HTTP status, Media3 numeric error code and first-video-frame indication; no raw stream URLs, cookies, tokens, title names or credentials in reports. Accessible from Settings and module title; clearable. The runtime, stream decoder, network policy and recovery mechanism remain unchanged. No provider-specific bypass or unverified AniWorld fix.
- Preserve 0.7.0 Anikage behavior, package identity, version code allocation, existing module approvals, profile keys, signing and updater. HORIZON II source version 0.7.1.

## Verification

- Portable Kotlin checks: 13 new ArtworkPolicy/SourceLab, 15 existing policy, 9 update-selection, 10 Nexus/metadata = 47 passed using Kotlin/JVM 1.9 compiler.
- Exact embedded JS tested with Node fixtures: QUANTUM 11 and HORIZON 10 = 21 passed; no JNI or live HTTP tested.
- Kotlin PSI syntax parse: 47 Kotlin and Gradle Kotlin files, 0 parse errors. Syntax parsing is not Android compilation/type checking.
- Five new JUnit methods (including real org.json artwork fixtures) supplied for CI. Full Android SDK, Gradle and dependencies not installed in local environment; Android compile/lint/QuickJS JUnit not run here. Hardware tests pending.
- Original requirement ledger unchanged; existing workflow not included in importer archive. No signing material included.

## Device acceptance order

1. Update installed HORIZON 0.7.0 to 0.7.1 via existing Update Center. Verify data preservation and signing. If update fails, record exact installer message; do not uninstall permanently signed build.
2. Enter Universal Search using remote. Focus input, open keyboard, type title, move to Search button or submit with keyboard. Search enabled Anikage only first, then all sources. Verify results arrive without replacing keyboard/controls or losing focus. Open a result and return to same row.
3. Browse Anikage and AniWorld catalogue, verify missing/low-res poster recovery (may be gradual, only visible cards). In Settings configure optional TMDB token privately if desired. Check episode artwork remains unchanged.
4. Play a known authorized Anikage episode and verify audio/video, SUB and episode metadata. Do not mark other providers passed.
5. Attempt AniWorld with an authorized source, note whether title, episodes, extraction or Media3 fails. Open SourceLab on title or in Settings and report sanitized stages; do not share stream URLs or credentials. If Media3 fails, record its numeric code / HTTP status. Test public MP4/HLS sample if necessary. This batch diagnoses rather than promises a repair without evidence.
6. Check autoplay, resume, audio/subtitle selection, Live TV, SourceLab and automatic update checks. Report not-tested items explicitly.

## Still planned

Specific AniWorld fix once diagnostic evidence is obtained; complete universal focus and stable virtualized result rows; complete artwork header schema and persistent failure diagnostics; source certification and cross-provider recovery; Compose TV migration, cinematic discovery, infinite scroll, EPG and sports event support, complete metadata/episode intelligence, Nexus cloud sync, 14 full TV experiences, Motionverse, Identity Reborn, Infinity audit. SourceLab is a passive session ledger, not an automated exhaustive provider test suite. User-provided Synthetiq APK/trailer remain references; no copied proprietary implementation/assets. The full 653-reference ledger is not a completion claim.
