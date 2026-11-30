# Kinetiq — Durable Project Memory and Owner Decisions

> TITAN 01F (28 Nov 2026): [AEGIS × NEXUS handoff](KINETIQ_TITAN_01F_HANDOFF.md), based on actual uploaded source (01D-era). Version 0.3.2 build 5, private source/public releases, mandatory simulator proof, native public-only Nexus. Keep publication disabled until CI/device/release review. Unavailable 01E/Hyperdrive code was not merged.

> **TITAN 01D (27 November 2026):** [Merged Infinity Vault + Infinity Reader](KINETIQ_TITAN_01D_HANDOFF.md). Owner has not installed 01C/R2; use this cumulative release. Manga Home and reader upper-left swipes cycle actual installed modules, not translation groups; exact-release picker remains separate. First provider-permitted offline Manga rollout: selected chapter queue, pause/resume, verification, dedicated Manga Downloads and offline Infinity Reader. Foreground only; full-series/volume automation and advanced quality remain open. Preserve prior 653 references and owner exclusions. Source/local fixture evidence, not Apple SDK or device acceptance.

> **TITAN 01C-R2 (27 November 2026):** [Merged Infinity Reader & Source Passport](KINETIQ_TITAN_01C_R2_HANDOFF.md). Owner has not imported 01C; import this cumulative replacement instead. Read Now/Resume asks for an exact readable translation release, with optional explicit installed-module lookup. Upper-left source chip tap/vertical swipe and separate module switch button; retain source-specific records and prevalidate a real destination page before switching at approximate relative page position. No automatic equivalence guess or unreviewed module execution. Prioritize authorized online Manga downloads next, preserving all previous download requirements. Existing 01C glass, Gapless, predictive cache and all 653 references remain. Xcode/physical acceptance pending.

> **TITAN 01C (26 November 2026):** [Infinity Reader Glass & Gapless](KINETIQ_TITAN_01C_HANDOFF.md). Owner reports most 01B fixes and shows MangaKatana consecutive pages; MangaWorld redirect still blocked and deferred. Reversible zero-spacing button, optional chapter dividers, floating translucent reader controls, Reader Studio, guarded scrub and searchable loaded-chapter picker. Preserve predictive loading and all prior owner decisions. This is a source candidate, not Xcode or physical-device acceptance. All 653 references remain tracked.

> **TITAN 01B (26 November 2026):** [Manga Module Convenience & Image Fidelity](KINETIQ_TITAN_01B_HANDOFF.md). Owner reports efficient, lag-free scrolling in TITAN 01A usage (reported PASS, not an FPS benchmark). Trust All then Install All for reviewed exact active compatible Manga releases; preserve installed versions and history. Shared scoped HTTPS redirect handling, Atsu artwork normalization, width-aware page decode, binary raster handling and hidden module author row. New source candidate; CI and provider/device checks remain pending. All 653 references and prior owner decisions remain active except explicit exclusions.

> **OMEGA 09 owner direction (26 November 2026):** [Live TV & Native Reading Expansion](KINETIQ_OMEGA_09_HANDOFF.md). Continue the full cumulative roadmap, not just Live TV. Prioritize native channel compatibility in light of Synthetiq Player 9.0.112+ and AniGo announcements. Keep separate Video/Manga/Live TV mode selection and four tabs. Retain the default-five adjustable chapter buffer and real release countdowns. Full upstream adapters, Mini Player, auto-update/rollback, cross-source recovery and all other 08A–08M/historical requirements stay open until verified. Never mark source-only work as physical acceptance. Standalone music and manual Manga import remain excluded.

> **OMEGA 08 owner override (25 November 2026):** [Intelligent Reading & Release Continuity](KINETIQ_OMEGA_08_HANDOFF.md) records 08A–08M and exact source implementation versus pending work. Rolling chapter lookahead defaults to five, configurable, replenishing after each chapter. Prioritize same language/group with safe fallback, grouped chapters, automatic continuation, shared Anime/Manga release calendar, provider-backed countdown on manga details, and multiple verified metadata providers. Never invent chapter release dates. Preserve all unresolved historical plans, four tabs, Signature player and independent media data. Standalone music and manual Manga import remain excluded. Source candidate is not CI/device completion.

> **OMEGA 06 owner override (24 November 2026):** [Online Reading, Release Intelligence and Live DVR](KINETIQ_OMEGA_06_HANDOFF.md). Remove manual manga file/folder import from the app; prioritize online discovery and native reading. Preserve existing saved offline chapters, progress, favorites and all non-music requirements. This build adds two native provider adapters, review-mode batch updates, exact-release quarantine, version activity/evidence and live DVR. Full upstream Manga Sources runtime and all other unresolved requirements remain open; source implementation is not CI or iPhone certification.

**Updated:** 24 November 2026 (Europe/Berlin)

> **Current owner scope override:** native standalone music playback is not needed; exclude music library, playlists, player and music module execution from future batches. This does not remove video soundtracks, audio-track selection, Apple Music-inspired word-timed subtitle visuals or Motionverse sounds. Preserve every other open requirement, including all historical ledger records, reading/Live TV and additional runtime plans. See [OMEGA 05](KINETIQ_OMEGA_05_HANDOFF.md) for actual implementation and pending checks.

> Next additive implementation: [OMEGA 04 handoff](KINETIQ_OMEGA_04_HANDOFF.md) and [07C integration plan](KINETIQ_OMEGA_03_07C_INTEGRATION_PLAN.md). The complete [395-item ledger](KINETIQ_COMPLETE_FEATURE_LEDGER_0.3.0.md) and [feature atlas](KINETIQ_OMEGA_COMPLETE_FEATURE_ATLAS.md) are included. No roadmap item is closed based on a planning entry or syntax check.

> **Read this file first when resuming Kinetiq from another conversation.**
> This is project memory in version-controlled GitHub documentation, not
> proof that a conversational AI has committed everything to its own private
> long-term memory. Follow the linked canonical roadmap and check the latest
> GitHub source before modifying source files or marking work complete.

## Mission

Build Kinetiq into a distinctive, native SwiftUI all-in-one media experience,
with polished identity, thoughtful animation, powerful offline/local and
streaming capabilities, and source-compatible playback. The owner (Mert)
prefers **big cumulative deliveries**, complete replacement Swift files when
source updates are authorized, a normal `.pbxproj`, and explicit PASS/FAIL
iPhone checklists. **No generator/HTML payloads in place of source Swift.**

## Links that define the real project backlog

1. [Original development roadmap](ROADMAP.md): 12 original phases and
   original 05I–05O repository/stream train; no unchecked requirement is
   cancelled by this memory document.
2. [Master batches](MASTER_MEGA_BATCHES_M01_M12.md): M01–M09 have
   **395 references** (`R001–R170`, `B001–B225`), with M10–M12 additional
   programmes. The complete per-ID ledger is now bundled; do not mark them all done based on summary ranges.
3. [Unified roadmap crosswalk](ULTRA_MEGA_ROADMAP_MERGE_2026-11-22.md):
   historical requirements versus current staged implementation and releases.
4. [Ultimate Merged Overhaul / Ultra-Mega OMEGA](KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md):
   all new NX01–NX08 feature families and the **one larger cumulative
   next-batch** programme.
5. [Motionverse 78 ideas and toggles](KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md):
   `MV-01–78`, motion/SFX/VFX/haptic settings, accessibility and limits.
6. [Future physical iPhone acceptance checklist](KINETIQ_OMEGA_IPHONE_ACCEPTANCE_2026-11-22.md):
   70 individual A–G checks plus the complete redesigned/legacy theme matrix.
7. [Duplicate/reliability audit](ROADMAP_RECONCILIATION_2026-11-16.md):
   source status versus unverified plans.

## Permanent owner decisions — supersede older contradictory instructions

- **ONE Signature player appearance.** Delete/retire the extra seven
  app-player appearances (Cinema, Focus, Studio, Minimal, Classic, Immersive,
  Modern) in a future complete implementation. The owner disliked them.
  Keep and refine the existing excellent Signature player everywhere;
  migrate old player-style preferences with no loss of user media data.
- **App themes are separate from player appearance.** Redesign the
  13 streaming-inspired app experiences (Netflix, Crunchyroll, Disney+,
  Apple TV, Prime Video, HBO Max, YouTube, Plex, HIDIVE, MUBI, Criterion,
  Hulu and Synthetiq). **Plus Kinetiq Original = 14 redesigned choices.**
  The pre-redesign app currently contains Original + 12 inspirations = 13
  legacy designs; `Synthetiq` needs a new stable ID in the redesigned system.
  There must be a visible `Legacy Themes` button and a separate
  **Keep Kinetiq Signature Across Themes** toggle to preserve Kinetiq
  identity even within different discovery/layout styles. Settings owns
  app-wide customization; do not overlay it on playback/Home.
- **Maintain exactly four main tabs:** Home, Favorites, Downloads, Settings.
  Compass/Explore belongs inside Home. Keep source identity/names, bookmarks,
  history, existing features and normal operation under every theme.
- **Local Library and streaming modules stay independent** in favorites,
  histories and sources. An explicit title Passport link may connect verified
  anime identity for continuity without mixing media collections.
- **Cross-source auto-recovery (not just server fallback):** when a source's
  playable episode fails, try its own eligible servers first, then search
  installed enabled alternatives and automatically switch only when identity,
  season, episode, edition and language are reliably matched. Avoid S1 vs S2,
  OVA confusion, loops and false successes. Show A→B, allow Undo and opt-out,
  preserve safe resume/subtitles; ask before uncertain matches.
- **New design requests:** adaptive Home; far richer anime detail/episode
  pages; Cozy/Travel/Cinema/Japanese Study modes; app-wide Spoiler Shield;
  customization studio; private Watch Universe/stats; genuinely useful
  multi-turn, source-grounded Kinetiq Brain. These are NX01–NX08 in OMEGA.
- **Rendered subtitle redesign:** not merely the SubStudio settings screen.
  Text/background transparency, emphasis/scene-reactive contrast, cue
  collision detection at millisecond resolution, multiple non-overlapping
  translation lanes, genuine word-timed optional Live Lyrics/Karaoke, and
  preserved embedded/external PiP support (including HLS bridging).
- **Player display:** Fit/Fill toggle (Fill current default), optional real
  frame-reactive left/right Ambilight, smooth performance bounds and PiP
  restoration. Existing playback controls, source compatibility and audio
  must not regress.
- **Motionverse:** 78 specific SFX/VFX/microinteraction and animation ideas,
  with a global master toggle, per-category controls, sound/haptic levels,
  Reduce Motion, silent mode, battery and thermal respect. Keep functional
  behaviors when effects are off.
- **Downloads:** entire seasons and individual episodes, advanced quality,
  genuine MP4/HLS offline playback, external subtitle inventory, retry,
  storage summaries, Travel Vault, optional measured HEVC compression via
  Quality Forge. ZIP packaging cannot magically shrink video without any
  tradeoff. Preserve prior working downloads.
- **Connected features persist:** all-source search/filters/auto-pagination,
  genre Explore, Home rails, notifications, calendar links, accurate anime
  artwork, Discord playback-first Rich Presence with anime poster/status,
  manga/music/TV/personal servers, Watch Rooms, Source Passport and backup.
- **Cumulative ZIPs authorized again, 23 November 2026.** The owner first
  paused ZIPs to collect requirements and later expressly asked to start the
  largest coherent deliveries possible. Source ZIP authorization does not
  imply permission to push GitHub or assert an unsigned IPA has been built.

## Critical recent QA evidence, not blanket completion

- November 22 `main` imported cumulative source at commit
  `2c865f2527ddeddeaf0f727e7689bc99826092eb` (identified during
  the last audit). Run **#221** corresponds to the owner's M05D discussion;
  inspect current Actions and source instead of assuming the branch is still
  at that SHA when returning later.
- Earlier passed: manual/automatic/repeated PiP, embedded subtitles,
  later external subtitles with the native handoff trick, library isolation,
  Favorites, notification display, subtitle settings and seek after restart.
- Historical known trouble: Synthetiq Flux is source-side broken; owner
  subsequently reported **MegaKino fixed**; Synthetiq One/Anime later worked.
  Keep real test evidence per source/version, not stale permanent FAILs.
- **Brain observed failures:** `roshiderev` became biography; `roshidere`
  correction became 2024 festival schedule; `Search for Roshidere on AniList`
  got zero, while `web search roshidere` found correct anime; `Open our chat
  library` became unrelated Wikipedia research. Add these as regression
  fixtures. The app should admit unknowns and require approval for actions.
- **Caption screenshot:** German panel plus two English captions overlapped;
  styling and layout must be fixed in the actual renderer. HLS/PiP tests
  are mandatory.
- OMEGA Mega 01 now contains Original + 13 inspirations with a new Synthetiq
  case and redesigned source Home layout profiles. Cross-source matching is
  still **policy only**; there is no A→B player handoff. The local stage is
  **not yet an Xcode/iPhone-tested release**. Do not overwrite GitHub blindly.

## 23 November OMEGA Mega 01 checkpoint

The current cumulative source adds Signature-only playback controls, local
and module Fit/Fill, opt-in picture-sampled ambient sides, expanded Kinetiq
caption style/overlap timing, deterministic Brain fixes, 14 theme Home
profiles with Legacy selector, and an opt-in Motionverse foundation. See
`KINETIQ_OMEGA_MEGA_01_IPHONE_HANDOFF.md` for exact files, 30 phone tests
and limitations. **74 Python source-contract tests PASS; no Xcode/iOS PASS
is implied.** M01–M12, NX01–NX08, MV01–MV78 remain open where not verified.

## Next batch contract — Ultra-Mega OMEGA

One **user-visible cumulative** release; internal checkpoints remain essential:
recover current GitHub and prior UM01 source → universal ID/source recovery →
season downloads/Quality Forge → Signature player/subtitles/PiP → Smart Home/
episode details/spoilers/stats → Brain/Compass/notifications → fourteen
new-themed identities and thirteen legacy designs → connected media systems →
accessibility/CI/iPhone regression. Preserve 05I–05O, original phases and
all 395 R/B IDs and never mark an untested feature complete.

**Memory rule:** Treat this document as a durable handoff, read the linked
authoritative tasks before coding, and update this record whenever the
owner changes a meaningful decision. This is documentation of intent and
verification, not a claim that the entire scope can be finished instantly.

## 24 November — OMEGA Ultra Mega 07 owner feedback and candidate

The owner supplied Kinetiq MangaDex discovery/Continue Reading screenshots and Synthetiq chapter list/continuous-reader references. Wants a complete original redesign exceeding the reference in practical usability, continuous full-width vertical scrolling, oldest-first default, selectable latest-first, chapter search, richer reader and details, plus larger integrated batches rather than just manga work. Native online reading is the priority; no manual Manga imports and no standalone music. See [OMEGA 07 handoff](KINETIQ_OMEGA_07_HANDOFF.md) for verified source changes, limits and 30 acceptance tests. Prior work and all non-superseded open programmes remain; source implementation is not CI or physical-device completion. Do not silently cancel automatic module updates/rollback, upstream runtime adapters, Mini Player, cross-source fallback, theme/Motionverse/Brain/subtitle/Quality Forge and continuity plans.


## OMEGA Ultra Mega 10 — Universal Reading Runtime and requirement crosswalk (26 November 2026)

Owner requests actual compatible Manga modules, specifically MangaKatana, plus all historical plans. [OMEGA 10 handoff](KINETIQ_OMEGA_10_HANDOFF.md) records experimental v1 reading runtime, explicit exact-hash approval, scope limits, separate module management, Live TV catalogue refresh improvements and 30 device tests. [Historical requirement crosswalk](KINETIQ_OMEGA_10_REQUIREMENT_CROSSWALK.md) indexes every original 395 feature reference and 78 Motionverse ideas; preserve all M/NX/UM/08A–08M, old feedback and unverified acceptance. Standalone music and manual Manga import excluded; Wikipedia remains removed. Source is not Xcode or device certification. MangaKatana JS v1.0.3 is a compatibility target, not live playback proof; image ZIP remains unsupported. No permission or security certification inferred from a manifest. Do not silently close the rest of the roadmap.

## OMEGA Ultra Mega 11 — Continuous reading & compatibility (26 November 2026)

Owner reports Live TV works except TVApp Live; per-channel regression remains required. Owner requires infinite continuous manga reading, eliminating late hitbox-triggered loads, broader Manga module support, and removal of native preinstalled Pepper & Carrot and xkcd (MangaDex only). Keep historical records and explicit approved upstream source identities. See [OMEGA 11 handoff](KINETIQ_OMEGA_11_HANDOFF.md) for exact implementation, performance limits, compatibility and device acceptance. Five adjustable future chapter manifests remain the target; append without resetting viewport, predecode nearby pages, keep bounded cache, preserve history/translation and stop on ambiguous content. All original 395 references and 78 Motionverse effects, all 08A–08M and other historical programmes remain active except superseded music, manual Manga import, Wikipedia and retired native defaults. No blanket module certification or promise of lag-free performance before iPhone testing.


## TITAN 01A — APEX INFINITY (26 November 2026)

Owner approved larger TITAN release groups and the 180-concept Deep Research expansion. [653-reference ledger](KINETIQ_TITAN_REQUIREMENTS.json), [report](research/Kinetiq_Deep_Research_Expansion_Beyond_TITAN.pdf) and [handoff](KINETIQ_TITAN_01A_HANDOFF.md) preserve all historical scope and evidence; 653 references are not 653 independent completed features. CI #245 compiled, but an obsolete xkcd selection assertion blocked IPA; fix included. Predictive reading, adaptive prefetch/cache and capability review are source candidates. Full offline reading, all formats, automatic updates/rollback, device profiling and remaining TITAN programmes stay open. No new exclusions. No claim of all-module support or lag-free performance before per-source and device verification.
