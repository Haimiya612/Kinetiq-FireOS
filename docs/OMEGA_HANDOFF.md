# AURORA OMEGA — 1.0.0 candidate

## Baselines and scope
- Cumulative source: delivered PARITY IV 0.9.5 ZIP, not the older published 0.9.0. Includes all prior source files. Reconcile any newer repository changes before importing.
- iOS reference: TITAN 01Q 1.2.7. `KinetiqWatchPlans.swift`, `PlaybackQueueController.swift`, `KinetiqSyncVault.swift`, `AppAppearance.swift` and `ModuleRuntime.swift` inform the portable policies. TV implementation is independent; no proprietary third-party code or artwork is included.
- TV UX direction: earlier Synthetiq APK/trailer investigation, cinematic shelves and a dense library wall. Compose migration is incremental, not a replacement of the full app.
- No AI, manga or offline video downloads. Existing module runtime, network broker, stream decoder, application ID, SDK floor 28, updater, signing and Support Worker remain unchanged. No new secrets or workflow needed.

## Source changes and entry points
| Area | Implementation | Access |
|---|---|---|
| Compose TV | OmegaLibraryActivity, lazy adaptive poster grid, existing stored module titles, exact source-key selection, existing artwork loader | Home > My Library or My List > Open Compose TV library. Classic library remains available. |
| Motion/appearance | OmegaPolicy: 14 separate style specs; font, rounding, spacing, focus presentation, tint, poster/hero preference, optional navigation default | Settings > Experience > TV layout > Theme-native; existing Cinematic and Library overrides still available. Reduced motion disables new native focus animation; low-memory mode suppresses it. |
| Profile selector | Focusable profile cards; profile names and RGB input use native Kinetiq keyboard; optional resume last profile | Settings > Profile & library |
| Settings | Experience, Playback, Profile & library, Sources & metadata, Updates & support | Settings |
| Up next | OmegaStore: ordered profile-local queue, source-scoped IDs, add/move/remove, 100 titles max | Home / My List / title info |
| Watch plans | Local appointment creation/edit/delete, date/time validation, upcoming/all filtering, invitation copy/share; no stream links | Home > Watch plans |
| Player | Gradient transport overlay, focusable timeline, remaining time, D-pad seek, playWhenReady-aware play/pause | Signature Player |
| Live TV | Recent channels stored per profile only on actual playback; previous/next within current provider list, fresh resolution on switch | Live / Signature Player |
| Memory | One scroll observer per artwork view tree, shared disk cache lock, memory trim, low-memory home shelf/card limits | Settings > Updates & support > Memory status |
| Identity | Original new launcher icon/banner, static launch logo, theme-aware wordmark | Launcher and app |
| Nexus | Explicit local JSON snapshot of eligible favorite changes and progress, history reset timestamp; no token stores, title names or stream URLs | Settings > Profile & library > Export local Nexus snapshot. Requires Android document picker. |

## Acceptance limits
- The Compose library is a separate preview activity for saved module titles, not a full Compose migration, and does not guarantee reduced-motion behavior for every Compose widget. Classic library still contains direct catalogue titles. No performance measurements on hardware yet.
- The 14 themes have distinct native design parameters, not 14 separate complete application layouts. Full Motionverse, animated startup, complete cinematic player redesign remain pending.
- Up next is an explicit ordered watch list, not automatic cross-title playback. Watch plans are local invitations, not reminders, watch parties or synchronized playback.
- Nexus snapshot is not the iOS SyncVault wire format or a bidirectional cloud protocol. Only restricted opaque IDs are exported. Review the file privately; opaque provider identifiers can still be sensitive. No automatic import, pairing, Cloudflare sync or cloud deployment.
- AniWorld remains unresolved; no new module handler changes in OMEGA. PARITY IV's custom keyboard and decoder/recovery improvements are included but not physically certified. EPG, live sports parity, dual subtitle languages, automatic cross-provider identity matching and recovery remain pending.
- Android/Compose/JNI compilation, lint, APK packaging, OTA installation, Fire TV remote focus, live playback and regressions all require CI/device confirmation. Local checks below are pure Kotlin, Node fixtures and syntax parsing, not Android execution.

## Local verification
- OmegaSmoke: 203 assertions passed.
- Nine older portable suites passed: Parity IV, III, II, I, Horizon II, Nexus/metadata, support, update selection, base policy.
- Quantum and Horizon JavaScript bootstrap fixtures: 21 assertions passed in Node (not JNI).
- 71 Kotlin/Gradle files parsed without errors; four new JUnit tests added for CI.
- Original 653-row requirement inventory preserved; no assertion that all rows are complete.

## Installation
Upload Kinetiq-FireOS-update.zip to repository root, commit as usual and let existing AURORA workflow run. If successful, update in place via Update Center; use latest signed APK only if OTA fails. Keep existing application data and signing identity. Use normal TV operation and send sanitized Developer Reports for failures, especially keyboard, Compose library, Anikage and live channel transitions.
