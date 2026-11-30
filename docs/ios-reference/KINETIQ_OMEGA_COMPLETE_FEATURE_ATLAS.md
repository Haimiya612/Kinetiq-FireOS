# Kinetiq Ω — Complete Feature Atlas / Source-of-Truth Compilation

**Prepared:** 23 November 2026. **Baseline:** original OMEGA Mega 01 archived source matched GitHub `main` commit `61fff80329d9e2fb3c5c84a346eb1a3024983d4c` for the corrected `ModulePlayerView.swift` file.

This is a **cumulative record of specifications**, not a claim that everything is coded, compiles, or has passed iPhone testing. It deliberately preserves overlapping requirements because the original 395-reference ledger assigns an independent ID to every source item. Do not add the catalogue counts together and mistake them for unique shipped features.

**Permanent conventions:** full replacement Swift files for any changed files; coherent cumulative source deliveries; four fixed tabs; exactly one Signature player across all app themes; fourteen redesigned app identities plus thirteen legacy identities; preserve user data and working media features; re-engineer older systems when the new implementation is better. Proven implementation, source compilation, IPA creation, and iPhone acceptance are separate evidence stages.

**OMEGA Mega 01 CI #233:** importer succeeded, compilation failed with `cannot find '$ambientSides' in scope` at `Kinetiq/Features/Modules/ModulePlayerView.swift:1986`. Fix: add an `@AppStorage` declaration to `ModulePlayerOptionsSheet`. A static Swift syntax parse is not an iOS Xcode build.

**Sections in this compiled atlas**
- 01. The original 395-item reference ledger — `[Library recovered 2026-11-23]`
- 02. OMEGA owner decisions and durable project memory — `docs/KINETIQ_PROJECT_MEMORY.md`
- 03. Ultimate Merged Overhaul — NX01–NX08 and OMEGA checkpoints — `docs/KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md`
- 04. Motionverse — all 78 SFX/VFX ideas — `docs/KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md`
- 05. Unified roadmap — additive inventory and feature reconciliation — `docs/ULTRA_MEGA_ROADMAP_MERGE_2026-11-22.md`
- 06. Original development roadmap — 12 phases, 05I–05O and historical work — `docs/ROADMAP.md`
- 07. Jackpot research — all 170 numbered player capabilities — `docs/research/KINETIQ_JACKPOT_RESEARCH_MASTERPLAN_2026-11-16.md`
- 08. Eight-repository source compatibility programme — `docs/ROADMAP_8_REPOSITORY_2026-11-08.md`
- 09. Existing implementation audit and duplicate reconciliation — `docs/ROADMAP_RECONCILIATION_2026-11-16.md`
- 10. OMEGA physical-iPhone verification checklist — `docs/KINETIQ_OMEGA_IPHONE_ACCEPTANCE_2026-11-22.md`
- 11. OMEGA Mega 01 source handoff and 30 tests — `docs/KINETIQ_OMEGA_MEGA_01_IPHONE_HANDOFF.md`

---

# Part 01 — The original 395-item reference ledger

**Original source:** `[Library recovered 2026-11-23]`

---

# Kinetiq complete feature ledger — version 0.3.0

> **Status:** Planning and acceptance inventory; entries below are NOT claims of implementation. This file preserves every individual row of both user-supplied blueprints, including overlapping entries. Do not delete a source reference when merging engineering work.

## Source accounting

- Research masterplan: **170** individually numbered candidate capabilities (R001–R170).
- PDF blueprint: **225** individually extracted table rows (B001–B225), despite its introductory '180-feature catalogue' label.
- Total preserved source references: **395**. This does NOT mean 395 unique independent features because the lists overlap.
- Cross-cutting six NEXT priorities, ten jackpot systems, `docs/ROADMAP.md`, prior requests, and the 13 theme experiences are additional requirements, not substitutes for these rows.

## Immutable project rules

- Keep Home, Favorites, Downloads and Settings as the four root tabs.
- Preserve the current Discord RPC implementation byte-for-byte.
- Keep app marketing version **0.3.0** until the owner changes it.
- Preserve module compatibility, source identities, local/streaming separation, PiP, subtitles and existing user data.
- Do not represent a proposed, coded or untested item as shipped. No fake buttons, no invented media availability.
- Develop offline-first privacy and transparent compatibility; any media access must respect the user's rights.
- New batches are cumulative. Each feature links to a test and a definitive implementation in future updates.

## Integrated mega-batch programme — exact coverage of all 395 source references

The items below are **engineering ownership groups**, not an assertion of new code or separate app versions. Every original source reference R001–R170 and B001–B225 is assigned exactly once; different references describing the same capability may share one Swift implementation.

| Mega batch | Scope | Original source references | Count |
| --- | --- | --- | ---: |
| **M01** | Universal Identity, Source Flight Control & Continuity | R033–R050, B095–B117, B187–B196 | 51 |
| **M02** | Season Downloads, Travel Vault & Quality Forge | R123–R138, B162–B186 | 41 |
| **M03** | Player Pro, Timeline, Episodes & Canonical Navigation | R001–R032, B001–B038 | 70 |
| **M04** | SubStudio, Caption Reliability & Japanese Language Tools | R067–R092, B069–B094 | 52 |
| **M05** | Smart Media Library, Collections & Metadata Integrity | B142–B161 | 20 |
| **M06** | Kinetiq Brain, Discovery, Learning & Release Radar | R108–R122, B118–B141 | 39 |
| **M07** | Video Studio, Audio Studio & Unified Player Parity | R051–R066, R093–R107, B039–B068 | 61 |
| **M08** | Watch Rooms, Social Freedom & Privacy Center | R139–R153, B197–B214 | 33 |
| **M09** | Accessibility, Diagnostics, Automation & Recovery | R154–R170, B215–B225 | 28 |
| **Total** | 9 mega batches | Every R and B reference exactly once | **395** |

### M01 — Universal Identity, Source Flight Control & Continuity

- **Engineering scope:** Canonical title/episode/edition identity, confidence-based handoff, source provenance, health, fallback and cross-device sync foundations.
- **Acceptance gate:** Wrong season, OVA, dub or alternate cut never auto-resumes; source failure yields a safe fallback; progress merge is recoverable and privacy-scoped.

### M02 — Season Downloads, Travel Vault & Quality Forge

- **Engineering scope:** Robust MP4/HLS episode and season jobs, background controls, subtitles/audio, space budgets, travel rehearsal, locally permitted HEVC sample comparison and rollback.
- **Acceptance gate:** Airplane-mode playback passes with the chosen tracks; resume survives interruption; sample comparisons show actual size and quality without claiming lossless miracles.

### M03 — Player Pro, Timeline, Episodes & Canonical Navigation

- **Engineering scope:** Core controls, advanced seek, bookmarks and chapters, episode actions, recap/intro/ED markers, gestures, profiles and spoiler-aware navigation.
- **Acceptance gate:** The existing player remains the single engine; all actions work or state why unavailable; chapter/episode selections preserve correct progress.

### M04 — SubStudio, Caption Reliability & Japanese Language Tools

- **Engineering scope:** External/embedded captions, dual track display, sync and timing, per-series styling, PiP bridging, transcript/phrase search, furigana and subtitle quality diagnostics.
- **Acceptance gate:** Every subtitle setting persists as scoped; switching source/PiP restores the selected tracks; unsupported ASS/translation capabilities are explicitly conditional.

### M05 — Smart Media Library, Collections & Metadata Integrity

- **Engineering scope:** Unified canonical entities with source-specific records, separate local/streaming data, duplicate/version grouping, notes, ratings, rewatch and smart shelves.
- **Acceptance gate:** Local Library stays independent of streaming modules; false metadata matches are reversible; ratings/watch states survive restart and migrate safely.

### M06 — Kinetiq Brain, Discovery, Learning & Release Radar

- **Engineering scope:** Scoped conversational assistant, recommendations with provenance, franchise and mood search, watch order, source availability, Japanese study deck and calendar alerts.
- **Acceptance gate:** Search never hides source results; AI does not invent availability or access private files by default; notifications/deep links open the correct title search.

### M07 — Video Studio, Audio Studio & Unified Player Parity

- **Engineering scope:** Aspect/rotation/HDR/presentation options, PiP/AirPlay, alternate decoder capabilities, audio-language rules, volume/loudness/delay and dialogue processing.
- **Acceptance gate:** Online and offline preserve the same player behavior; codec/API constraints are reflected in capability checks, not dead toggles; accessibility remains compatible.

### M08 — Watch Rooms, Social Freedom & Privacy Center

- **Engineering scope:** SharePlay/room synchronization, drift, invites, spoiler-safe queues, lists, incognito, local-only profiles, app lock and data-consent controls.
- **Acceptance gate:** No copyrighted media is relayed to peers; sessions align editions before joining; all social sharing is opt-in and the existing Discord RPC files stay byte-for-byte unchanged.

### M09 — Accessibility, Diagnostics, Automation & Recovery

- **Engineering scope:** VoiceOver, one-handed controls, gestures, capability explanations, buffer/stall graphs, sanitized diagnostic bundles, crash restore and presets.
- **Acceptance gate:** Accessibility regression tests pass; support exports exclude tokens/headers; actions pass their capability matrix on local MP4, HLS, modules, AirPlay and PiP.

### M10 — 13 Streaming-Inspired Experiences and RGB Studio (cross-cutting)

- Netflix, Crunchyroll, Disney+, Apple TV, Prime Video, HBO Max, YouTube, Plex, HIDIVE, MUBI, Criterion Channel, Hulu and Synthetiq inspired experiences, implemented as original Kinetiq interface configurations rather than copied brands.
- Preserve four tabs; theme changes affect Home, discovery, details, Favorites, Downloads, Settings and the player appropriately. Theme controls stay in Settings, with existing RGB Studio interaction preserved.
- Acceptance: full navigation/player hitboxes accessible, no overlay collision, reduced-motion handling, existing favorites and playback regression unaffected.

### M11 — ROADMAP Expansion: Manga, Music, Personal Servers and Living Room (cross-cutting)

- Native manga/image reader, text reader, library/catalogue, source adapters, download/offline reading, with media-type-safe separation. Music later, with audio-first queues and background controls.
- Personal server/local network support, Apple TV and living-room handoff, with explicit source rights and credential isolation.
- Acceptance: no cross-contamination of media records and no regression to the four-tab app.

### M12 — Release & Integrity Gates (cross-cutting)

- Maintain this ledger, migrations and a feature-ID-to-test crosswalk; review old roadmap entries before creating duplicates. Keep version 0.3.0 until the user requests a release version change.
- Preserve Discord RPC files with hash comparisons, module compatibility and user data. Provide cumulative full-source ZIPs, manifest and checksum; never silently edit GitHub.
- Acceptance: Xcode CI success plus device smoke/regression tests before calling features DEVICE-PASS.

## Tracking fields for subsequent implementation batches

For each R### and B### source reference, track: `Status` (PLANNED/PARTIAL/CODED/CI-PASS/DEVICE-PASS/CONDITIONAL), `Canonical implementation ID`, `Swift file`, `UI route`, `Acceptance test`, and `Dependencies`. A crosswalk can map multiple source references to one shared component without deleting any source record.

## Nine large implementation batches — all 170 numbered research capabilities

### Batch 01 — Playback, episode navigation and timeline (R001–R032)

- **R001** Play / pause.
- **R002** Previous episode / next episode.
- **R003** Seek backward/forward in separately configurable 5, 10, 15, 30 and 60 second steps.
- **R004** Press-and-hold temporary 1.5x/2x playback, releasing to original speed.
- **R005** Double-tap edge seek with optional haptic feedback.
- **R006** **Undo Last Seek** (save the previous timestamp; restore after accidental swipe).
- **R007** Jump to exact timestamp (hh:mm:ss).
- **R008** Timeline scrub preview thumbnails, if available.
- **R009** Fine scrub (drag farther from timeline = finer adjustment).
- **R010** Jump to chapter, scene marker or bookmarked moment.
- **R011** Next/previous subtitle line navigation.
- **R012** Frame-step for locally accessible decodable media (not generic network HLS).
- **R013** A/B loop with optional repeated count.
- **R014** Repeat entire episode / repeat playlist item / repeat season.
- **R015** Previous scene, next scene and back-to-last-paused position.
- **R016** Always-visible elapsed/remaining time toggle.
- **R017** **What did they say?**: rewind 10 s with temporary captions.
- **R018** Skip opening / skip recap / skip ending / skip preview / reverse mistaken skip, **when verified chapter data exists**.
- **R019** Autoplay-next on/off plus a countdown with Cancel and Play Now.
- **R020** "Pause after this episode", "stop after N episodes", "stop at time" and "sleep after inactivity".
- **R021** Episode list with watched/unwatched/partial/progress badges.
- **R022** Search within episode list and switch numbered/absolute numbering.
- **R023** Change season, movie, special, OVA and recap edition.
- **R024** Canonical watch order vs broadcast/release order vs user custom order.
- **R025** Preview episode title without plot spoiler after watched boundary.
- **R026** Filter by subtitle/dub language, release status and source availability.
- **R027** Mark episode watched/unwatched (manual override with Undo).
- **R028** Reset episode progress without erasing viewing history.
- **R029** Toggle auto-add next episode to queue.
- **R030** Open the series metadata card and franchise relation navigator.
- **R031** Inspect episode duration, year, director, subtitle availability and source response.
- **R032** Copy canonical episode ID or share spoiler-safe metadata link.

### Batch 02 — Sources, failover, continuity and diagnostics (R033–R050)

- **R033** Choose server/source, with original source name preserved.
- **R034** Prefer pinned server / last good server / highest confidence.
- **R035** Pre-flight diagnostics and playability indicator.
- **R036** Source latency, recent failures, estimated throughput and stream format.
- **R037** One-tap fallback to verified same episode.
- **R038** Compare alternatives side by side without hiding "duplicate" results.
- **R039** Retry with exponential backoff and explicit cancellation.
- **R040** Re-select subtitles/audio when changing source.
- **R041** Display exact file cut/resolution/audio/sub version when known.
- **R042** **Portable Resume** with position/confidence preview and 10-second adjustment.
- **R043** Switch to local/downloaded copy when equivalent and available.
- **R044** Restrict to Wi-Fi or avoid mobile data above a user budget.
- **R045** Temporary "do not auto-switch this source" lock.
- **R046** Copy safe playback diagnostics without headers/tokens/stream keys.
- **R047** Preview server health history with data provenance.
- **R048** Report wrong episode/incorrect season/corrupted source to local correction list.
- **R049** Optional background pre-resolve of next episode from trusted sources with bounded resource use.
- **R050** Simulator/test mode for error 401/403/404/429, HLS playback fail and subtitles 503.

### Batch 03 — Video, display, PiP and AirPlay (R051–R066)

- **R051** Quality Auto / original offered quality / manual rendition.
- **R052** Quality info: actual 360/480/720/1080/4K if known, bitrate, fps, codec and HDR.
- **R053** Fit / Fill / Stretch / original pixels, with aspect reset.
- **R054** Safe zoom/pan for letterboxing or subtitles (do not hide text).
- **R055** Rotate portrait/landscape; respect requested player landscape.
- **R056** Brightness slider/gesture where supported by OS.
- **R057** Adjustable contrast, saturation, gamma and warmth for locally rendered content, not unsupported protected streams.
- **R058** Live color/HDR capability and HDR-to-SDR tone mapping when pipeline supports.
- **R059** Black-frame detector / static frame watchdog with opt-in recovery.
- **R060** Match original frame rate or display refresh when supported.
- **R061** Screenshot/scene bookmark where permitted; show capture restriction otherwise.
- **R062** Hide/show controls, never auto-hide while paused if accessibility setting enabled.
- **R063** Compact mini-player, fullscreen and PiP (subject to hardware/API restrictions).
- **R064** AirPlay route picker and remote playback status.
- **R065** Scaled preview thumbnails size and memory cap.
- **R066** Pin orientation independently of main-app theme.

### Batch 04 — SubStudio, captions, language and Japanese reading (R067–R092)

- **R067** Off / From source / Embedded / External subtitle library.
- **R068** SRT/VTT loading and capability-checked ASS/SSA styling.
- **R069** Primary and secondary subtitle tracks (dual-language when both available).
- **R070** Language order and fallback priorities per series.
- **R071** Size, font, weight, stroke, shadow, background and opacity.
- **R072** Vertical offset (avoid face/scene) and safe-area anchoring.
- **R073** Horizontal alignment and line width/wrapping.
- **R074** Color settings and optional auto-contrast from video region.
- **R075** **Subtitle delay fine tuning** +/-0.05 or +/-0.1s; reset.
- **R076** Caption duration/speed adjustment when timing data permits.
- **R077** **Automatic subtitle retry** on transient fetch error, honoring Retry-After.
- **R078** Show track properties: language, SDH, forced-only, default, commentary, group.
- **R079** "Foreign dialogue only" forced-track preference.
- **R080** Smart language-priority auto-selection without losing manual override.
- **R081** Subtitle search in all local imported files; never spoof unlicensed availability.
- **R082** Preview 3–5 lines before choosing a candidate track.
- **R083** Auto-enable captions only for rewind replay then restore.
- **R084** Show/hide captions for the current scene only.
- **R085** Next/previous subtitle and repeat one subtitle interval.
- **R086** Caption scrolling transcript with tap-to-seek (if local/permitted).
- **R087** Select text to translate, define, copy and add to flashcards.
- **R088** Show ruby/furigana in Japanese Study Mode when language tools support it.
- **R089** Dual/subtitle overlap avoidance and per-track vertical offsets.
- **R090** Per-show subtitle style and delay profiles.
- **R091** Repair malformed timings for an imported sidecar with an undoable copy.
- **R092** PiP caption support matrix and fallback, with truthful status.

### Batch 05 — Audio, dubbing and dialogue (R093–R107)

- **R093** Select original/dub audio tracks; show exact language and codec.
- **R094** Volume and mute, respecting system/media route.
- **R095** **Audio delay** fine tuning +/-0.1s and reset where custom pipeline permits.
- **R096** Voice clarity/dialogue boost (only where signal path supports processing).
- **R097** Night mode/dynamic range reduction and equalizer on supported audio output.
- **R098** Audio channel downmix/stereo/mono options when possible.
- **R099** Stereo balance and channel diagnostics.
- **R100** Audio-only background listening where system capability and rights allow.
- **R101** Keep pitch constant while slowing playback.
- **R102** Custom playback speed (e.g. 0.75x to 2.0x as engine permits).
- **R103** Per-series preferred dub and track.
- **R104** Spatial audio route and available output formats (informational where AVPlayer controls externally).
- **R105** Bluetooth/AirPlay output diagnostic and device latency notice.
- **R106** Audio description track preference where provided by media.
- **R107** "Replay dialogue" preset with audio boost if available and temporary captions otherwise.

### Batch 06 — Kinetiq Brain, study, spoilers and personal memory (R108–R122)

- **R108** Ask Kinetiq Brain about this anime/show at the current watched depth.
- **R109** Query "who is this character?" only with grounded metadata; spoiler-safe.
- **R110** Define/translate current subtitle line.
- **R111** Save vocabulary, pronunciation and sentence.
- **R112** Slow + repeat line; A/B learn loop.
- **R113** Hide translation until tapped for self-testing.
- **R114** Generate study card from authorized subtitle cue; export CSV/Anki-compatible cards.
- **R115** Add personal note at timestamp; voice note only with explicit microphone permission.
- **R116** Search timestamped notes, subtitles and chapter headings.
- **R117** Build "Previously on" summary only from available licensed/authorized text and watched range, with source and confidence.
- **R118** Record original title, alternative spelling, Japanese reading, season/canon location.
- **R119** Spoiler Shield strength slider while browsing contextual details.
- **R120** "Find similar shows in my trusted catalog" using AniList traits, displaying failed modules.
- **R121** Show next episode release time and related special/OVA.
- **R122** Export episode progress state and source identity diagnostics.

### Batch 07 — Season downloads, offline, Travel Vault and compression (R123–R138)

- **R123** Download episode / season / selected episodes (source/download availability permitting).
- **R124** Choose quality/audio/subtitle package and storage target.
- **R125** Estimate size before downloading; show unknown if no reliable estimate.
- **R126** Wi-Fi only / mobile data cap / charging preference.
- **R127** Pause/resume/retry/remove queued download.
- **R128** Verify downloaded MP4/HLS and sidecar subtitle presence.
- **R129** Travel Vault: *airplane-mode rehearsal* with actual short decode test on device.
- **R130** Offline quality/compression preview and estimated battery/temperature.
- **R131** Compare original and transcoded clip before accepting conversion.
- **R132** Pin original / roll back transcoded edition.
- **R133** Auto-remove played episodes **only when user opts in**, with recoverable policy.
- **R134** Smart queue reorder, group-by-season, episode language and priority.
- **R135** Add to Favorites/Watch Later/Study Later.
- **R136** Mark Don't Auto Download This Show.
- **R137** Export safe offline manifest and import compatibility report.
- **R138** Duplicate local copy detection with non-destructive review.

### Batch 08 — Watch rooms, social and Discord preservation (R139–R153)

- **R139** Create Watch Room / Join by code or QR / Copy invite.
- **R140** Ready / Not Ready, host request-to-start.
- **R141** Share current progress anchor, not video content.
- **R142** Party drift indicator; "resync with host".
- **R143** Host pause / group pause / individual buffering policy.
- **R144** Late join with source/edition alignment and title mismatch warning.
- **R145** Individual caption, audio, quality and playback preset.
- **R146** Reaction emoji, chat and optional timestamped comments.
- **R147** Spoiler depth enforcement on messages and previews.
- **R148** Rejoin after app restart/network loss without duplicate room.
- **R149** Co-watch queue and vote next episode.
- **R150** Private friend groups and report/block/mute/moderation settings.
- **R151** "Watch later together" invite with time zone and no account leak.
- **R152** Optional share to system Share Sheet, respecting content rights.
- **R153** Existing Discord Presence status **unchanged**, never shared automatically to rooms.

### Batch 09 — Accessibility, player tools, health and regression (R154–R170)

- **R154** Closed-caption quick toggle, VoiceOver output status, Reduced Motion, High Contrast.
- **R155** Larger subtitle and interface font independent of video zoom.
- **R156** Single-handed player controls and left-/right-hand mode.
- **R157** Haptic intensity, disable gesture conflicts, keyboard control shortcuts.
- **R158** Safe-area diagnostics for PiP and landscape.
- **R159** Plain-language error explainer (HTTP, decoding, entitlement, subtitle).
- **R160** Advanced stream information and copyable redacted debug bundle.
- **R161** Buffer graph (last 60 seconds), stall count, dropped frames if API exposes.
- **R162** Data usage per episode and source; user-controlled history retention.
- **R163** Battery/thermal warning before expensive encode or live processing.
- **R164** Source test matrix: probe video, audio, captions and PiP independently.
- **R165** Quick Settings presets: Study, Cinema, Battery Saver, Travel, Low Data, Accessible.
- **R166** Restore factory presets for one episode vs entire application.
- **R167** Configurable shortcuts and Action Search by typing a verb ("sync", "caption delay").
- **R168** Crash-safe playback session restore and optional manual "Report this".
- **R169** Show all enabled capabilities and "why unavailable" explanations.
- **R170** Test every action across Local MP4, HLS, trusted module, AirPlay and PiP, with explicit N/A rather than hiding failure.

## PDF blueprint feature register — all 225 actual rows

**Extraction policy:** Every table row is preserved exactly once. The cleaned label is paired with the text from the entire original row to recover any wording split across PDF columns. The PDF calls this the '180-feature catalogue', but its ten table pages have 225 feature rows.

### Playback

- **B001** Instant play/pause  
  - Source row (PDF p. 3): Zero-lag playback toggle with / Playback Instant play/pause Baseline / haptics
- **B002** 5/10/15/30-sec skip presets  
  - Source row (PDF p. 3): 5/10/15/30-sec skip / Playback Baseline User-configurable seek intervals / presets
- **B003** Variable speed 0.25–4×  
  - Source row (PDF p. 3): Playback Variable speed 0.25–4× Baseline Fine-grained rate picker
- **B004** Temporary 2× hold  
  - Source row (PDF p. 3): Playback Temporary 2× hold Baseline Press-and-hold video to accelerate
- **B005** Smart speed  
  - Source row (PDF p. 3): Optional speed changes around / Playback Smart speed Differentiator / low-information segments
- **B006** Frame step  
  - Source row (PDF p. 3): Playback Frame step Power Advance one frame while paused
- **B007** Previous frame approximation  
  - Source row (PDF p. 3): Previous frame Decoder-supported reverse / Playback Power / approximation stepping where feasible
- **B008** A–B repeat  
  - Source row (PDF p. 3): Playback A–B repeat Baseline/power Loop selected timeline segment
- **B009** Loop episode  
  - Source row (PDF p. 3): Playback Loop episode Baseline Repeat current item
- **B010** Continuous season play  
  - Source row (PDF p. 3): Playback Continuous season play Baseline Auto-next episode
- **B011** Stop after episode  
  - Source row (PDF p. 3): Playback Stop after episode QoL Prevent autoplay
- **B012** Sleep timer  
  - Source row (PDF p. 3): Playback Sleep timer Baseline 15/30/45/60/end-of-episode
- **B013** Auto-pause on sleep detection  
  - Source row (PDF p. 3): Auto-pause on sleep Optional on-device motion/ / Playback Moonshot / detection headphone inactivity heuristics
- **B014** Screen lock  
  - Source row (PDF p. 3): Playback Screen lock Baseline Disable accidental gestures
- **B015** Portrait mini player  
  - Source row (PDF p. 3): Playback Portrait mini player Baseline Shrink while navigating app
- **B016** Audio-only mode  
  - Source row (PDF p. 3): Disable video rendering where / Playback Audio-only mode Baseline / source permits
- **B017** Resume choice  
  - Source row (PDF p. 3): Playback Resume choice Baseline Resume / start over / recap
- **B018** Resume confidence  
  - Source row (PDF p. 3): Explain how resume point was / Playback Resume confidence Differentiator / derived
- **B019** Playback presets  
  - Source row (PDF p. 3): “Anime”, “Movie night”, / Playback Playback presets Differentiator / “Commute”, “Low data”
- **B020** Per-series playback profile  
  - Source row (PDF p. 4): Remember speed/audio/subtitle/ / Playback Per-series playback profile Differentiator / zoom by title

### Timeline

- **B021** Scrub thumbnails  
  - Source row (PDF p. 4): Timeline Scrub thumbnails Baseline Trickplay previews
- **B022** Chapter markers  
  - Source row (PDF p. 4): Timeline Chapter markers Baseline Named embedded chapters
- **B023** Intro marker  
  - Source row (PDF p. 4): Timeline Intro marker Baseline Manual/provider/detected marker
- **B024** Recap marker  
  - Source row (PDF p. 4): Timeline Recap marker Differentiator Separate recap marker
- **B025** Credits marker  
  - Source row (PDF p. 4): Timeline Credits marker Baseline Skip credits
- **B026** Post-credit marker  
  - Source row (PDF p. 4): Timeline Post-credit marker Differentiator Warn of after-credit scene
- **B027** OP/ED markers  
  - Source row (PDF p. 4): Anime Anime-specific opening/ending / Timeline OP/ED markers / differentiator segments
- **B028** Bookmark timestamp  
  - Source row (PDF p. 4): Persistent personal scene / Timeline Bookmark timestamp Baseline/power / bookmark
- **B029** Bookmark note  
  - Source row (PDF p. 4): Timeline Bookmark note Differentiator Attach text/tag to scene
- **B030** Bookmark screenshot  
  - Source row (PDF p. 4): Store user-generated local / Timeline Bookmark screenshot Power / thumbnail when allowed
- **B031** Scene tags  
  - Source row (PDF p. 4): “fight”, “romance”, “quote”, custom / Timeline Scene tags Differentiator / tags
- **B032** Bookmark folders  
  - Source row (PDF p. 4): Timeline Bookmark folders Power Organize memorable scenes
- **B033** Timeline search  
  - Source row (PDF p. 4): Search subtitle text and jump to / Timeline Timeline search Jackpot / matching scene
- **B034** “Where was that line?”  
  - Source row (PDF p. 4): Query dialogue transcript and / Timeline “Where was that line?” Jackpot / jump to timestamp
- **B035** Rewatch heatmap  
  - Source row (PDF p. 4): Private visualization of revisited / Timeline Rewatch heatmap Novel / scenes
- **B036** Progress correction  
  - Source row (PDF p. 4): Timeline Progress correction QoL Manually set watched position
- **B037** Mark watched from here  
  - Source row (PDF p. 4): Set episode progress to / Timeline Mark watched from here QoL / completion
- **B038** Spoiler-safe chapters  
  - Source row (PDF p. 4): Hide future chapter titles/ / Timeline Spoiler-safe chapters Novel / thumbnails

### Video

- **B039** Fit / fill / crop  
  - Source row (PDF p. 4): Video Fit / fill / crop Baseline Standard scaling
- **B040** Custom zoom  
  - Source row (PDF p. 4): Video Custom zoom Power Pinch and numerical zoom
- **B041** Aspect-ratio override  
  - Source row (PDF p. 4): Video Aspect-ratio override Baseline/power 4:3/16:9/2.35/custom
- **B042** Crop editor  
  - Source row (PDF p. 5): Video Crop editor Power Manual safe crop
- **B043** Rotation override  
  - Source row (PDF p. 5): Video Rotation override Power Fix wrongly tagged rotation
- **B044** Flip horizontal/vertical  
  - Source row (PDF p. 5): Video Flip horizontal/vertical Power Useful for malformed files
- **B045** Brightness gesture  
  - Source row (PDF p. 5): Video Brightness gesture Baseline/power Left-side vertical gesture
- **B046** HDR status  
  - Source row (PDF p. 5): HDR10/DV/HLG indicator when / Video HDR status Power / known
- **B047** Tone-map indicator  
  - Source row (PDF p. 5): Show when SDR conversion / Video Tone-map indicator Power / occurs
- **B048** Deinterlace toggle  
  - Source row (PDF p. 5): Video Deinterlace toggle Power Alternative decoder path only
- **B049** Video filter drawer  
  - Source row (PDF p. 5): Sharpen/denoise/deband only / Video Video filter drawer Power / where decoder path allows
- **B050** Match frame rate  
  - Source row (PDF p. 5): Prefer platform-supported / Video Match frame rate Platform / matching
- **B051** Match dynamic range  
  - Source row (PDF p. 5): Video Match dynamic range Platform Respect display capability
- **B052** Rotation lock  
  - Source row (PDF p. 5): Video Rotation lock QoL Lock current orientation
- **B053** Safe-area crop presets  
  - Source row (PDF p. 5): Video Safe-area crop presets QoL Notch/dynamic-island friendly
- **B054** Battery saver playback  
  - Source row (PDF p. 5): Prefer hardware decode/lower / Video Battery saver playback Differentiator / fps/quality

### Audio

- **B055** Track picker  
  - Source row (PDF p. 5): Language/codec/channels / Audio Track picker Baseline / displayed
- **B056** Remember track per series  
  - Source row (PDF p. 5): Remember track per / Audio Differentiator Persist language selection / series
- **B057** Original-language preference  
  - Source row (PDF p. 5): Original-language / Audio Anime value Prefer source-language audio / preference
- **B058** Audio-description preference  
  - Source row (PDF p. 5): Audio-description / Audio Accessibility Automatically select AD / preference
- **B059** Dialogue enhancement  
  - Source row (PDF p. 5): Native/processor-supported / Audio Dialogue enhancement Baseline-inspired / speech emphasis
- **B060** Reduce loud sounds  
  - Source row (PDF p. 5): Audio Reduce loud sounds Baseline-inspired Dynamic-range compression
- **B061** Audio offset  
  - Source row (PDF p. 5): Audio Audio offset Power ± milliseconds
- **B062** Volume boost  
  - Source row (PDF p. 5): Audio Volume boost Power Controlled gain where safe
- **B063** Loudness normalization  
  - Source row (PDF p. 6): Optional perceived-volume / Audio Loudness normalization Power / normalization
- **B064** Mono downmix  
  - Source row (PDF p. 6): Audio Mono downmix Accessibility Route both channels centrally
- **B065** Left/right channel selection  
  - Source row (PDF p. 6): Left/right channel / Audio Power Fix malformed dual-mono files / selection
- **B066** Bluetooth latency profile  
  - Source row (PDF p. 6): Audio Bluetooth latency profile Power Remember offset by route
- **B067** Headphone spatial toggle  
  - Source row (PDF p. 6): Audio Headphone spatial toggle Platform Respect supported spatial audio
- **B068** Audio diagnostics  
  - Source row (PDF p. 6): Codec, channel layout, sample / Audio Audio diagnostics Power / rate

### Subtitles

- **B069** Internal track picker  
  - Source row (PDF p. 6): Subtitles Internal track picker Baseline Show language/forced/SDH
- **B070** External file picker  
  - Source row (PDF p. 6): Subtitles External file picker Baseline/power SRT/VTT/etc. import
- **B071** Auto subtitle matching  
  - Source row (PDF p. 6): Subtitles Auto subtitle matching Baseline/power Match filename/episode metadata
- **B072** Subtitle download provider  
  - Source row (PDF p. 6): Subtitle download / Subtitles Baseline Authorized subtitle APIs / provider
- **B073** Dual subtitles  
  - Source row (PDF p. 6): Subtitles Dual subtitles Differentiator Primary + secondary tracks
- **B074** Subtitle offset  
  - Source row (PDF p. 6): Subtitles Subtitle offset Baseline/power Fine timing adjustment
- **B075** Auto sync assistant  
  - Source row (PDF p. 6): Estimate sync from waveform/ / Subtitles Auto sync assistant Jackpot / transcript where possible
- **B076** Font family  
  - Source row (PDF p. 6): Subtitles Font family Baseline User selection
- **B077** Font size  
  - Source row (PDF p. 6): Subtitles Font size Baseline Slider/presets
- **B078** Weight  
  - Source row (PDF p. 6): Subtitles Weight Baseline Normal/bold
- **B079** Color  
  - Source row (PDF p. 6): Subtitles Color Baseline User control
- **B080** Outline/shadow  
  - Source row (PDF p. 6): Subtitles Outline/shadow Baseline Readability
- **B081** Background opacity  
  - Source row (PDF p. 6): Subtitles Background opacity Accessibility Adjustable caption backing
- **B082** Position  
  - Source row (PDF p. 6): Subtitles Position Baseline/power Move vertically
- **B083** Safe-area avoidance  
  - Source row (PDF p. 6): Subtitles Safe-area avoidance Novel Keep clear of home indicator/UI
- **B084** Speaker labels  
  - Source row (PDF p. 6): Subtitles Speaker labels Accessibility Preserve CC semantics
- **B085** SDH filtering  
  - Source row (PDF p. 6): Prefer/avoid hearing-impaired / Subtitles SDH filtering Power / tracks
- **B086** Forced-only mode  
  - Source row (PDF p. 6): Subtitles Forced-only mode Power Only forced captions
- **B087** “Subtitles on rewind”  
  - Source row (PDF p. 7): Temporarily show captions after / Subtitles “Subtitles on rewind” Baseline-inspired / rewind
- **B088** “Subtitles on mute”  
  - Source row (PDF p. 7): Subtitles “Subtitles on mute” Baseline-inspired Auto temporary captions
- **B089** Subtitle phrase search  
  - Source row (PDF p. 7): Search current/all episode subtitle / Subtitles Subtitle phrase search Jackpot / text
- **B090** Vocabulary bookmark  
  - Source row (PDF p. 7): Subtitles Vocabulary bookmark Language learning Save word/phrase
- **B091** Tap word to define  
  - Source row (PDF p. 7): Subtitles Tap word to define Language learning On-device dictionary
- **B092** Furigana/reading helper  
  - Source row (PDF p. 7): Subtitles Furigana/reading helper Anime/Japanese Metadata permitting
- **B093** Translation comparison  
  - Source row (PDF p. 7): Compare two subtitle tracks side- / Subtitles Translation comparison Power / by-side
- **B094** Subtitle quality score  
  - Source row (PDF p. 7): Timing/CPS/gap/readability / Subtitles Subtitle quality score Jackpot / diagnostics

### Source

- **B095** All-source search  
  - Source row (PDF p. 7): Source All-source search Reported present Search all installed sources
- **B096** Single-source search  
  - Source row (PDF p. 7): Source Single-source search Reported present Restrict explicitly
- **B097** Never-hide-results mode  
  - Source row (PDF p. 7): Source Never-hide-results mode Core principle Preserve every returned result
- **B098** Source Passport  
  - Source row (PDF p. 7): Tie source records to canonical / Source Source Passport Reported present / identity
- **B099** Availability truth panel  
  - Source row (PDF p. 7): Exact source/audio/subtitle/ / Source Availability truth panel Jackpot / quality availability
- **B100** Source health score  
  - Source row (PDF p. 7): Reliability based on local playback / Source Source health score Jackpot / history
- **B101** Last verified timestamp  
  - Source row (PDF p. 7): Source Last verified timestamp Jackpot “Worked 18 min ago” locally
- **B102** Source latency test  
  - Source row (PDF p. 7): Probe manifest response where / Source Source latency test Power / permitted
- **B103** Source bandwidth estimate  
  - Source row (PDF p. 7): Source bandwidth / Source Power Estimate sustainable bitrate / estimate
- **B104** Source capability matrix  
  - Source row (PDF p. 7): Search/play/download/subtitle/ / Source Source capability matrix Core / live/etc. flags
- **B105** Preferred source per title  
  - Source row (PDF p. 7): Source Preferred source per title Differentiator User override
- **B106** Preferred source by language  
  - Source row (PDF p. 7): Preferred source by Dub/sub-specific source / Source Differentiator / language preference
- **B107** Fallback chain  
  - Source row (PDF p. 7): Source Fallback chain Jackpot Ordered recovery sequence
- **B108** Manual source handoff  
  - Source row (PDF p. 8): Source Manual source handoff Core Switch source during episode
- **B109** Seamless source handoff  
  - Source row (PDF p. 8): Reported missing/ / Source Seamless source handoff Resume equivalent episode/time / jackpot
- **B110** Episode identity guard  
  - Source row (PDF p. 8): Source Episode identity guard Jackpot Prevent wrong season/OVA switch
- **B111** Edition identity guard  
  - Source row (PDF p. 8): Detect director’s cut/recap / Source Edition identity guard Jackpot / differences
- **B112** Search timeout tuning  
  - Source row (PDF p. 8): Source Search timeout tuning Power Per-source timeout/concurrency
- **B113** Parallel search streaming  
  - Source row (PDF p. 8): Results appear as each source / Source Parallel search streaming Core / responds
- **B114** Partial-results mode  
  - Source row (PDF p. 8): Never block fast sources on slow / Source Partial-results mode Core / ones
- **B115** Search diagnostics  
  - Source row (PDF p. 8): Show which modules failed/ / Source Search diagnostics Power / returned zero
- **B116** Retry failed source  
  - Source row (PDF p. 8): Source Retry failed source QoL Individual retry
- **B117** Result provenance  
  - Source row (PDF p. 8): Explain exactly which module / Source Result provenance Jackpot / produced result

### Discovery

- **B118** Global search  
  - Source row (PDF p. 8): Titles/episodes/people/local/ / Discovery Global search Baseline / downloads
- **B119** Natural-language Compass  
  - Source row (PDF p. 8): Natural-language Reported present/ / Discovery “12-ep completed romance” / Compass basic
- **B120** Conversational Copilot  
  - Source row (PDF p. 8): Discovery Conversational Copilot Reported missing Multi-turn discovery
- **B121** Time-to-watch filter  
  - Source row (PDF p. 8): Discovery Time-to-watch filter Differentiator “I have 35 minutes”
- **B122** Mood filter  
  - Source row (PDF p. 8): Discovery Mood filter Differentiator cozy/intense/sad/etc.
- **B123** Completion-status filter  
  - Source row (PDF p. 8): Discovery Completion-status filter Baseline/power complete/airing/upcoming
- **B124** Dub/sub availability filter  
  - Source row (PDF p. 8): Discovery Dub/sub availability filter Anime Verified source availability
- **B125** Runtime filter  
  - Source row (PDF p. 8): Discovery Runtime filter Baseline Movies/episodes by duration
- **B126** Unwatched-local filter  
  - Source row (PDF p. 8): Discovery Unwatched-local filter Reported present Find unseen local titles
- **B127** “Already available to me” filter  
  - Source row (PDF p. 8): “Already available to me” Only playable via current sources/ / Discovery Jackpot / filter local
- **B128** “Best source first” sort  
  - Source row (PDF p. 8): Discovery “Best source first” sort Differentiator Health + quality + language
- **B129** Explain recommendations  
  - Source row (PDF p. 8): Discovery Explain recommendations Differentiator “Why this?”
- **B130** Negative preference controls  
  - Source row (PDF p. 9): Negative preference / Discovery Differentiator “Less horror / no harems” / controls
- **B131** Recommendation corrections  
  - Source row (PDF p. 9): Recommendation Teach model without deleting / Discovery Differentiator / corrections search results
- **B132** Similar-by-structure  
  - Source row (PDF p. 9): Match pacing/length/tone, not / Discovery Similar-by-structure Novel / just genre
- **B133** Franchise graph  
  - Source row (PDF p. 9): Discovery Franchise graph Jackpot Sequels, OVAs, films, manga links
- **B134** Watch-order modes  
  - Source row (PDF p. 9): release/chronological/community- / Discovery Watch-order modes Jackpot / verified
- **B135** Upcoming calendar  
  - Source row (PDF p. 9): Discovery Upcoming calendar Baseline Air dates/releases
- **B136** Availability calendar  
  - Source row (PDF p. 9): Discovery Availability calendar Jackpot Released vs actually playable
- **B137** New-source alert  
  - Source row (PDF p. 9): Favorite appears on a preferred / Discovery New-source alert Novel / source
- **B138** Subtitle-language alert  
  - Source row (PDF p. 9): Notify when preferred subtitle / Discovery Subtitle-language alert Novel / arrives
- **B139** Dub-availability alert  
  - Source row (PDF p. 9): Discovery Dub-availability alert Anime Preferred dub release
- **B140** Trailer hub  
  - Source row (PDF p. 9): Discovery Trailer hub Baseline Official trailers
- **B141** Extras/deleted scenes  
  - Source row (PDF p. 9): Local-media / Discovery Extras/deleted scenes Extras hierarchy / baseline

### Library

- **B142** Unified title identity  
  - Source row (PDF p. 9): Library Unified title identity Core One canonical media entity
- **B143** Source-specific child records  
  - Source row (PDF p. 9): Source-specific child / Library Core Preserve each version / records
- **B144** Favorites  
  - Source row (PDF p. 9): Library Favorites Reported present Saved titles
- **B145** Smart collections  
  - Source row (PDF p. 9): Library Smart collections Differentiator Rule-driven dynamic groups
- **B146** Manual collections  
  - Source row (PDF p. 9): Library Manual collections Baseline User-curated
- **B147** Watchlist  
  - Source row (PDF p. 9): Library Watchlist Baseline Want-to-watch
- **B148** Dropped/on-hold states  
  - Source row (PDF p. 9): Library Dropped/on-hold states Anime MAL-style status
- **B149** Rewatch state  
  - Source row (PDF p. 9): Library Rewatch state Power Separate rewatch progress
- **B150** Ratings  
  - Source row (PDF p. 9): Library Ratings Baseline Personal score
- **B151** Notes  
  - Source row (PDF p. 9): Library Notes Power Private title notes
- **B152** Tags  
  - Source row (PDF p. 9): Library Tags Power Custom taxonomy
- **B153** Local-file matcher  
  - Source row (PDF p. 10): Library Local-file matcher Core Map files to metadata
- **B154** Manual match override  
  - Source row (PDF p. 10): Library Manual match override Core Correct false matching
- **B155** Duplicate detector  
  - Source row (PDF p. 10): Library Duplicate detector Core Same episode/file across storage
- **B156** Version grouping  
  - Source row (PDF p. 10): Library Version grouping Power Remux/encode/director’s cut
- **B157** Franchise shelf  
  - Source row (PDF p. 10): Library Franchise shelf Differentiator Entire property grouped
- **B158** “Haven’t watched” radar  
  - Source row (PDF p. 10): Library “Haven’t watched” radar Reported present Local + saved
- **B159** Recently added  
  - Source row (PDF p. 10): Library Recently added Baseline New local/source items
- **B160** Recently available  
  - Source row (PDF p. 10): Library Recently available Novel New source availability
- **B161** Recently improved  
  - Source row (PDF p. 10): Library Recently improved Novel Better-quality version discovered

### Offline

- **B162** Episode download  
  - Source row (PDF p. 10): Offline Episode download Reported present Single-item offline
- **B163** Season download  
  - Source row (PDF p. 10): Offline Season download Reported present Whole season
- **B164** Smart next episode  
  - Source row (PDF p. 10): Offline Smart next episode Baseline Automatic next item
- **B165** Download queue  
  - Source row (PDF p. 10): Offline Download queue Baseline Ordered tasks
- **B166** Queue priorities  
  - Source row (PDF p. 10): Offline Queue priorities Power Drag priority
- **B167** Wi‑Fi only  
  - Source row (PDF p. 10): Offline Wi‑Fi only Baseline Network policy
- **B168** Charging-only  
  - Source row (PDF p. 10): Offline Charging-only QoL Preserve battery
- **B169** Night schedule  
  - Source row (PDF p. 10): Offline Night schedule QoL Scheduled downloads
- **B170** Storage budget  
  - Source row (PDF p. 10): Offline Storage budget Baseline GB limit
- **B171** Per-series budget  
  - Source row (PDF p. 10): Offline Per-series budget Novel Series-specific cap
- **B172** Auto-delete watched  
  - Source row (PDF p. 10): Offline Auto-delete watched Baseline-ish Configurable retention
- **B173** Keep N next episodes  
  - Source row (PDF p. 10): Offline Keep N next episodes Differentiator Rolling cache
- **B174** Travel Vault  
  - Source row (PDF p. 10): Reported present/ / Offline Travel Vault Offline readiness check / basic
- **B175** Subtitle readiness  
  - Source row (PDF p. 10): Offline Subtitle readiness Jackpot Validate offline caption tracks
- **B176** Audio readiness  
  - Source row (PDF p. 10): Validate preferred language / Offline Audio readiness Jackpot / offline
- **B177** Integrity check  
  - Source row (PDF p. 10): Offline Integrity check Jackpot Validate media before travel
- **B178** Expiry/license indicator  
  - Source row (PDF p. 10): Offline Expiry/license indicator Platform Show authorized expiry
- **B179** Download repair  
  - Source row (PDF p. 10): Offline Download repair Novel Retry missing/corrupt pieces
- **B180** Resume interrupted background task  
  - Source row (PDF p. 11): Resume interrupted / Offline Platform Native continuation / background task
- **B181** Live Activity download progress  
  - Source row (PDF p. 11): Live Activity download System download progress / Offline Platform 2026 / progress surface
- **B182** Download size estimator  
  - Source row (PDF p. 11): Offline Download size estimator QoL Estimate before starting
- **B183** Smart quality chooser  
  - Source row (PDF p. 11): Offline Smart quality chooser Differentiator Target storage and screen size
- **B184** Server transcoded download  
  - Source row (PDF p. 11): Server transcoded / Offline Power Authorized personal server / download
- **B185** Local HEVC conversion  
  - Source row (PDF p. 11): Reported missing/ / Offline Local HEVC conversion User-owned/authorized files / advanced
- **B186** Quality-vs-size preview  
  - Source row (PDF p. 11): Encode sample before whole / Offline Quality-vs-size preview Jackpot / episode

### Continuity

- **B187** Unified progress  
  - Source row (PDF p. 11): Same canonical episode across / Continuity Unified progress Reported missing / sources
- **B188** Per-source progress  
  - Source row (PDF p. 11): Continuity Per-source progress Core Preserve raw source position
- **B189** Confidence-based resume  
  - Source row (PDF p. 11): Continuity Confidence-based resume Jackpot Exact / aligned / uncertain status
- **B190** Cross-device sync  
  - Source row (PDF p. 11): Continuity Cross-device sync Reported missing iPhone/iPad/tvOS continuity
- **B191** Offline sync merge  
  - Source row (PDF p. 11): Reconcile progress after / Continuity Offline sync merge Differentiator / reconnect
- **B192** Conflict resolution UI  
  - Source row (PDF p. 11): Continuity Conflict resolution UI Power Pick newer/furthest/manual
- **B193** Trakt scrobble adapter  
  - Source row (PDF p. 11): Continuity Trakt scrobble adapter Baseline/power Optional external history
- **B194** AniList/MAL status sync  
  - Source row (PDF p. 11): Continuity AniList/MAL status sync Anime Optional list/progress sync
- **B195** Import histories  
  - Source row (PDF p. 11): Continuity Import histories Power Trakt/MAL/AniList/etc.
- **B196** Export history  
  - Source row (PDF p. 11): Continuity Export history Privacy Portable JSON/CSV

### Social

- **B197** SharePlay watch together  
  - Source row (PDF p. 11): Social SharePlay watch together Reported missing Native synchronized session
- **B198** Cross-source watch together  
  - Source row (PDF p. 11): Cross-source watch Each user uses own authorized / Social Jackpot / together source
- **B199** Shared watchlist  
  - Source row (PDF p. 11): Social Shared watchlist Baseline-ish Collaborative queue
- **B200** Shared collections  
  - Source row (PDF p. 11): Social Shared collections Novel Collaborative themed lists
- **B201** Friend recommendations  
  - Source row (PDF p. 11): Social Friend recommendations Baseline-ish Send title with note
- **B202** Presence Studio  
  - Source row (PDF p. 11): Social Presence Studio Prior concept Privacy-aware status templates
- **B203** Spoiler-safe presence  
  - Source row (PDF p. 12): Social Spoiler-safe presence Differentiator Hide episode/title fields
- **B204** Watch-room reactions  
  - Source row (PDF p. 12): Social Watch-room reactions Moonshot Local timed emoji/reactions
- **B205** Scene share card  
  - Source row (PDF p. 12): Share timestamp metadata, not / Social Scene share card Novel / copyrighted video

### Privacy

- **B206** Incognito playback  
  - Source row (PDF p. 12): Privacy Incognito playback Differentiator No history/scrobble/presence
- **B207** Local-only profile  
  - Source row (PDF p. 12): Privacy Local-only profile Differentiator Never sync profile
- **B208** App lock  
  - Source row (PDF p. 12): Privacy App lock Baseline/power Face ID/passcode
- **B209** Hidden collection  
  - Source row (PDF p. 12): Privacy Hidden collection Power Secure private shelf
- **B210** Data dashboard  
  - Source row (PDF p. 12): Privacy Data dashboard Jackpot Exactly what leaves device
- **B211** Per-integration consent  
  - Source row (PDF p. 12): Privacy Per-integration consent Core Granular permissions
- **B212** Clear source telemetry  
  - Source row (PDF p. 12): Privacy Clear source telemetry Core Reset health history
- **B213** Delete AI context  
  - Source row (PDF p. 12): Privacy Delete AI context Core Clear semantic/history data
- **B214** Export all user data  
  - Source row (PDF p. 12): Privacy Export all user data Core Portable backup

### Diagnostics

- **B215** Playback health panel  
  - Source row (PDF p. 12): Bitrate, stalls, dropped frames, / Diagnostics Playback health panel Jackpot / route
- **B216** Stream manifest viewer  
  - Source row (PDF p. 12): Diagnostics Stream manifest viewer Power Sanitized HLS metadata
- **B217** Codec inspector  
  - Source row (PDF p. 12): Diagnostics Codec inspector Power Codec/profile/level/HDR/audio
- **B218** Buffer graph  
  - Source row (PDF p. 12): Diagnostics Buffer graph Power Buffered vs played timeline
- **B219** Network throughput graph  
  - Source row (PDF p. 12): Network throughput / Diagnostics Power Rolling throughput / graph
- **B220** Stall log  
  - Source row (PDF p. 12): Diagnostics Stall log Power Timestamped playback stalls
- **B221** Source retry log  
  - Source row (PDF p. 12): Diagnostics Source retry log Power Recovery attempts
- **B222** Decoder path indicator  
  - Source row (PDF p. 12): AVPlayer/alternate/server / Diagnostics Decoder path indicator Power / transcode
- **B223** Battery cost indicator  
  - Source row (PDF p. 12): Diagnostics Battery cost indicator Moonshot Relative energy estimate
- **B224** Copy support bundle  
  - Source row (PDF p. 12): Diagnostics Copy support bundle Power Sanitized diagnostic export
- **B225** Playback issue reporter  
  - Source row (PDF p. 12): Diagnostics Playback issue reporter Baseline Attach diagnostics with consent

## Beyond the two catalogues: cross-cutting product programmes

1. Conversational Kinetiq Brain with privacy-scoped real tools, evidence and explicit write approvals.
2. Universal Identity Graph and Scene Passport across modules, local files, downloaded editions and sources.
3. Quality Forge: sample-based A/B quality comparison and honest HEVC storage estimates; no 'miracle ZIP' claims.
4. Automatic, encrypted, opt-in cross-device synchronization with conflict resolution and offline merge.
5. Synchronized watch rooms, SharePlay where available, drift management and privacy-aware social features.
6. The full 13 streaming-inspired experience designs without changing the four navigation tabs.
7. Ten jackpot systems: Anime Identity Graph, Scene Passport, Source Flight Control, SubStudio/Japanese Learning, Private Media Intelligence, Recovery Ledger, Spoiler Firewall, Personal Release Radar, Universal Smart Queue, and Private Scene Memory.
8. Full ROADMAP.md phase coverage: module system, discovery, media library, manga, music, personal servers/Apple TV, offline, downloads, security, synchronization, diagnostics, and release gates.

## Delivery and verification policy

- Continue using cumulative full-source ZIPs with the original folder structure and integrated project.pbxproj.
- Preserve originals in the source tree; do not change GitHub remotely without user permission.
- Compile on a macOS/Xcode runner before claiming build pass; test on iPhone before claiming device pass.
- Treat conditionally supported iOS, codec or media capabilities as CONDITIONAL rather than dropping them.
- Maintain feature cross-references when multiple ideas are implemented by a single shared service.

---

# Part 02 — OMEGA owner decisions and durable project memory

**Original source:** `docs/KINETIQ_PROJECT_MEMORY.md`

---

# Kinetiq — Durable Project Memory and Owner Decisions

**Updated:** 23 November 2026 (Europe/Berlin)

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
   programmes. Their full original per-ID ledger is not bundled with this
   source; do not mark them all done based on summary ranges.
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

---

# Part 03 — Ultimate Merged Overhaul — NX01–NX08 and OMEGA checkpoints

**Original source:** `docs/KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md`

---

# Kinetiq Ultimate Merged Overhaul — owner-approved scope (22 November 2026)

> **Status: accepted for implementation; not yet implemented or verified in an iPhone build.**
> This is an additive specification and release coordination record, not a
> declaration that feature code, iPhone tests or the 13 redesigned experiences
> are complete. The owner has explicitly authorized implementation of the
> eight newer feature families. **Do not create or upload a new ZIP** until the
> owner separately requests one. The staged `ultra_mega_stage` project is not a
> verified clone of GitHub Run #221; reconcile the latest build before final
> source integration. Preserve all approved, working prior behavior.

## Immutable owner decisions

1. **Preserve all old work.** Original 12 phases, 05I–05O, M01–M12, the
   395 R/B references, prior 06A–06N improvements, UM01 corrections and the
   78 Motionverse candidates are **cumulative**. A new name is a grouping,
   not permission to mark incomplete work done, drop it or duplicate code.
2. **Four tabs** stay Home, Favorites, Downloads and Settings. Compass/Explore
   lives inside Home. Local Library and module collections/histories remain
   strictly independent except for explicitly approved identity links.
3. **One Signature player**, period. Retire the seven unwanted Player
   Appearance variants without clearing user watch progress, subtitle profiles
   or queue. Player controls, AirPlay, real HLS/MP4, PiP and subtitle handoff
   must survive every theme and experience mode.
4. **Thirteen redesigned streaming-inspired app experiences** remain separate from player styles:
   Netflix, Crunchyroll, Disney+, Apple TV, Prime Video, HBO Max, YouTube,
   Plex, HIDIVE, MUBI, Criterion Channel, Hulu and Synthetiq-inspired. Design
   substantially different layouts, content hierarchy, cards, details,
   browse, Favorites, Downloads, Settings, transitions and microinteractions;
   these are original Kinetiq implementations, not third-party branded clones.
   **Plus Kinetiq Original makes 14 selectable redesigned identities.** The
   current Swift enum has only 13 cases total: Kinetiq Original plus **12**
   service inspirations; Synthetiq is missing and needs a new stable identity.
5. **Signature branding override:** Settings → Experience Studio →
   `Keep Kinetiq Signature Across Themes` (default **on**). When enabled,
   retain the Kinetiq logo/identity, signature app-shell elements and
   primary navigation behavior while still giving each theme its distinct
   discovery and content layout. When off, allow a fuller themed shell.
   Neither setting resurrects alternate Player Appearance styles.
6. **Legacy Themes button:** Settings → Themes → `Legacy Themes` opens a
   versioned gallery of the **13 existing designs** (Original + 12 inspirations) exactly as they appear
   before the redesign. `Redesigned Themes` returns to the new gallery.
   Preserve selected `KinetiqVisualTheme` raw values and RGB presets. A user
   should be able to change legacy/new **without losing the selected theme**
   and roll back the design independently of media preferences. The new
   Synthetiq experience has **no historical legacy version**: on switching
   to Legacy, temporarily show Kinetiq Original's legacy layout while
   retaining the saved Synthetiq identity to restore upon returning.
7. **Opt-out controls** for features, not hidden destructive changes.
   Motionverse/SFX/Haptics, scene-reactive captions, Live Lyrics, ambient sides,
   automatic cross-source recovery, adaptive recommendations and spoiler
   protection have clear on/off/preset controls; respect Reduce Motion,
   silent mode, battery and thermal limits. Keep play/pause/save/download
   working when cosmetics are off.

## New owner-approved eight feature families (NX01–NX08)

| ID | Family | Existing Kinetiq foundation to extend | Missing acceptance work |
| --- | --- | --- | --- |
| NX01 | Adaptive, personally useful Home | `KinetiqSmartDiscovery`, existing source/genre rails, resume, Favorites | Editable rail hierarchy, relevant unfinished/backlog suggestions, time/context presets, provenance and local-only preference ranking; never send watch history in public anime queries |
| NX02 | Cinematic anime details and episode cards | `KinetiqMetadataEnrichment`, `ModuleAnimeEpisode`, source details | Uncropped hero, correct season/edition, titles/stills, previews/trailers with genuine availability, cast/summary, episode and season downloads, graceful fallback images |
| NX03 | Universal Media Passport and **automatic cross-source recovery** | `KinetiqContinuity`, server health, installed modules, All Sources search | Deterministic title/edition/episode match, verified alternate playable stream, bounded automatic handoff, resume/progress and selected subtitles, user-facing notification + Undo and per-title opt-out |
| NX04 | Experience modes: Cozy, Travel, Cinema, Japanese Study | Travel Vault, player, study deck and Motionverse controls | One reversible mode state coordinating download-first behavior, sound/motion, spoilers, reading/subtitles and shell density; no mode can silently replace user-owned source or track preferences |
| NX05 | App-wide Spoiler Shield | `KinetiqSpoilerShield` episode rules/settings | Apply protection consistently to Home rails, notifications, calendar, suggestions, details, search and episode images; momentary reveal and watched-state refresh; no plot spoilers from Brain summaries |
| NX06 | **Experience Studio: 13 redesigns, signature override, Legacy Themes** | `KinetiqVisualTheme`, theme gallery, RGB Studio, current app-theme layouts | Completely redesigned 13 layouts; toggle Kinetiq signature shell across all; Legacy Themes gallery and clean mode migration; safe area, taps, contrast and persistent independent settings |
| NX07 | Personal, private Watch Universe / Stats | `KinetiqViewingInsightsView`, history, favorites, download audit | Watch-time trend, episode/season completions, genres, preferences, yearly recap, progress heatmap, robust dedupe and undo; on-device with export/delete, no covert telemetry |
| NX08 | **Reliable conversational Kinetiq Brain** | `KinetiqBrain`, native on-device planner, Compass, AniList and Wikipedia lookup | Understand user corrections, synonyms/aliases (Roshidere = Alya), intent across turns, source-grounded results, truthful no-results, clear search vs local commands and explicit confirmation for actions |

### NX03: automatic *different-source* failover, detailed state machine

This is **not** the existing automatic switch between multiple stream URLs
from a single module. Cross-source failure recovery is an additional level.

1. **Detect failure honestly.** Only initiate after the player actually fails
   to advance or encounters a fatal media error, has exhausted the eligible
   same-source servers and performed its single permitted stream re-resolution.
   Network-offline, deliberate pause, app backgrounding or user cancellation
   must never look like a source failure.
2. **Resolve identity.** Capture canonical anime ID when known, original and
   translated names/aliases, source content ID, explicit season, episode,
   OVA/special status, dub/sub and selected audio/subtitle language. A text
   match alone can find candidates but **cannot authorize auto-play**. Season
   mismatch, an incompatible edition or unknown episode identity requires
   a confirmation screen instead of a silent switch.
3. **Search only installed, enabled and trusted compatible modules** using
   the existing All Sources search and module runtime, deduplicating by
   source/content/season/episode. Respect source readiness, source permissions
   and rate limits. Failed/offline/unavailable modules cannot be auto-picked.
4. **Verify the actual episode** (not just a search card): matching canonical
   ID or a user-approved Source Passport mapping, season, episode type/number,
   language and available stream. A positive catalogue result is *not* proof
   of playback. Rank verified healthy alternatives; cap concurrent requests,
   timeouts, redirect hops and total attempts.
5. **Bounded handoff.** Avoid the failed source plus every source/episode
   combination already attempted in this recovery chain. Never ping-pong.
   Preserve current progress and subtitles where matching tracks exist; seek
   only when episode edition/cut duration makes time transfer safe, otherwise
   start safely with an optional `Resume near previous scene` action.
6. **Visible continuity.** Show nonblocking `Source A failed → continuing on
   Source B`, with source provenance, `Undo`, `Keep this source` and `Stop
   automatic switching for this title`. Store a reversible continuity link.
   If no validated candidate exists, keep current error + copyable diagnostics
   and offer a manual source picker. No false “success” banner before playback
   advances.
7. **Preferences:** Settings → Playback → `Automatically try another source`
   (owner-requested default **on**); per-title override; `Only confirmed
   matches` as strict default, with manual review of possible matches.
   Automatic fallback affects online module playback only, never user-imported
   local media or an offline downloaded file.

**NX03 regression:** A breaks while B has same exact show S01E05 EN-sub →
B starts once, title/episode stays correct and playback advances. A has Blue
Box S1 while B has Blue Box S2 → **no automatic switch**. Dub mismatch,
OVA-vs-episode mismatch and two different cuts → ask user. No candidate,
source auth failure, offline mode, app background/PiP, failure loops and
per-title opt-out → safe, bounded and diagnosable. Ensure no credentials,
signed URLs or cookies leak into the title-matching store.

### NX06: redesign/legacy selection contract

- The selected **experience identity** remains the existing raw theme string
  (`signature`, `cinema`, `anime`, ... `nebula`). This prevents favorites, RGB
  and saved theme choice from being reset.
- A **separate, versioned design generation** determines `Redesigned` vs
  `Legacy`; this switch changes views/layout tokens, not catalog data.
- A **separate signature override** determines which Kinetiq identity elements
  survive the themed shell. When enabled, the 13 layouts still differ.
- The **one Signature player** is not controlled by these two switches.
- A screen-wide UI review must confirm the 13 existing legacy presets and
  14 redesigned identities (13 inspirations plus Kinetiq Original) on Home,
  Favorites, Downloads, Settings, Compass, source browsers and anime details.
- Introduce new views behind switches, preserve old layouts while verifying,
  then make Redesigned the default only after device acceptance. Legacy remains
  selectable. This is a reversible migration, not 13 permanent duplicated
  business-logic engines.
- Full accessibility: VoiceOver, dynamic type, large tap targets, color contrast,
  Reduce Motion, iPhone landscape, no theme settings overlapping player.

### NX04 and settings precedence

`Experience Mode` is a temporary high-level preset, not an alternate player
theme: `Standard` (unchanged), `Cozy` (softer motion/sounds, next-up comfort),
`Travel` (verified offline-first, storage/readiness), `Cinema` (minimal chrome,
Fit/Ambient choice, preserve playback), `Japanese Study` (SubStudio and
word-timed line/romaji tools only where tracks exist). Explicit per-feature
user choices override recommendations; leaving a mode restores the previous
values. Mode cannot impersonate watch progress or invent subtitle timing.

### NX08: owner-provided failed Brain queries to retain as fixtures

- `Can you find me roshiderev` → correction request or plausible Roshidere
  candidate; **not** a biography query.
- `I'm sorry, i meant roshidere` → resolve correction to `Roshidere`, not a
  `2024 roshidere festival schedule`.
- `Search for Roshidere on AniList` → real relevant result or explicit network
  error, not fabricated zero results.
- `Alya hides her feelings in russian` → recognize the anime title/alias and
  offer the canonical show, not philosophical discussion of emotions.
- `Open our chat library` → same permission-confirmed app route as `Open chat
  library`, not Wikipedia `Fireside chats` or `Shadow library`.
- `Find reliable information about Roshidere` → show relevant cited sources,
  not an invented studio-focused search.
- `web search roshidere` was observed to surface correct AniList entries;
  preserve that working path while repairing the broader intent parser.

## Consolidated NEXT release: Ultra-Mega OMEGA (UM-Ω)

**One owner-visible cumulative batch** containing all **unfinished** M01–M12
and 05I–05O obligations, UM01 corrections, NX01–NX08 and Motionverse. This is
larger than the previous Ultra-Mega group, but one release does **not** mean
one enormous unverified code edit. Internal engineering checkpoints are
mandatory and must be merged into the same cumulative working tree.

| Internal checkpoint (not a separate owner release) | Dependency/owner |
| --- | --- |
| Ω0 Recover and compare Run #221 / M05D / UM01 state | M12, prior passes, preserve owner data and untouched workflows |
| Ω1 Universal IDs, Source Passport, cross-source recovery | M01, Phase 5/6, 05I–05O, NX03 |
| Ω2 Season/episode downloads, Travel Vault, Quality Forge | M02, Phase 10, NX04 Travel |
| Ω3 Signature Player Pro, real caption renderer, HLS/PiP, scene effects | M03–M04, M07, Motionverse, Fit/Fill/Ambient, Live Lyrics |
| Ω4 Smart Home, metadata, Spoiler Shield, personalized stats | M05, NX01–02, NX05, NX07, Phase 3/4 |
| Ω5 Brain, Compass, calendar, notification routes | M06, NX08, Phase 4, accessibility |
| Ω6 13 redesigned streaming inspirations + Kinetiq Original, signature/legacy settings | M10, NX06, Phase 11, Motionverse |
| Ω7 Watch Rooms, social/Discord, studios, manga/music/server/tvOS foundations | M07–M08, M11, Phase 7/8/9 |
| Ω8 Integrity, accessibility, recovery, migrations, performance/CI | M09, M12, Phase 12, all source/module formats |

**Release gate:** every internal checkpoint includes unit/contract checks,
compilation, controlled sample fixtures and a rollback point. Before any
importable delivery, run Xcode build/CI and device tests on **all 13 themes in
both generations** for critical navigation. Separately test real HLS, MP4,
PiP auto/manual/return, embedded and external subtitle bridging, duplicate
caption collision correction, AirPlay, resume, original/HEVC downloads,
Airplane Mode, season identity, source fallback and user settings persistence.
High-risk work cannot be marked PASS merely because the IPA is produced.

**Physical-iPhone acceptance matrix:**
[KINETIQ_OMEGA_IPHONE_ACCEPTANCE_2026-11-22.md](KINETIQ_OMEGA_IPHONE_ACCEPTANCE_2026-11-22.md)
defines 70+ individual PASS/FAIL checks, including the full new/legacy theme
matrix, and does **not** replace previous batch handoffs.

### Release acceptance journal — no fabricated completion

- [ ] Run #221/GitHub current source compared with staged UM01; integration
  baseline identified and owner changes preserved.
- [ ] NX01 adaptive Home is fully implemented and iPhone tested.
- [ ] NX02 detail/episode redesign is fully implemented and iPhone tested.
- [ ] NX03 verified cross-**source** automatic fallback is implemented,
  including real HLS progression and positive/negative identity tests.
- [ ] NX04 all four additional Experience Modes implemented and reversible.
- [ ] NX05 Spoiler Shield extended beyond episode cards and tested.
- [ ] NX06 all 14 redesigned identities (Original + 13 inspirations), 13 legacy
  designs (Original + 12 inspirations), signature override
  and the single Signature player verified.
- [ ] NX07 privacy-respecting complete watch statistics implemented and tested.
- [ ] NX08 grounded multi-turn Brain passes every regression above.
- [ ] M01–M12 original 395 refs individually reconciled with owner ledger;
  no ID marked complete without corresponding proof.
- [ ] 05I–05O, 12-phase original roadmap and Motionverse toggles reconciled.
- [ ] M04 Japanese transcript/Romaji track-available case tested (historical
  outstanding test).
- [ ] QA matrix and Xcode/GitHub Actions green; owner receives explicit
  request-for-testing list **only after** owner authorizes source delivery.
- [ ] ZIP **not** created until separately requested.

## Active source/version caveat

### Staged starter code — written, **unbuilt**, not delivered

The owner explicitly authorized implementation on 22 November; the following
foundations were added to **local `ultra_mega_stage` source only**:

- `Kinetiq/Core/Design/AppAppearance.swift`: separate, persisted
  redesigned/legacy generation and a default-on Kinetiq Signature preference.
  The old 13 theme raw values remain unchanged.
- `Kinetiq/Core/Design/KinetiqPalette.swift`: in **Redesigned** mode only,
  signature identity retains the existing Kinetiq accent/highlight colors.
  **Legacy** mode keeps its original palette, including RGB Studio precedence.
- `Kinetiq/Features/Settings/SettingsView.swift`: interactive `Legacy Themes`
  / `Redesigned Themes` buttons and `Keep Kinetiq Signature Across Themes`
  toggle. **Selecting Redesigned does not mean the new layouts exist yet**.
- `Kinetiq/Core/Media/KinetiqContinuity.swift`: cross-source candidate
  validator with no stream URLs/credentials, canonical identity or confirmed
  Passport guard, season/episode/language checks, loop prevention, cut-safe
  seek estimation, and a default-on preference/per-title opt-out.
- `KinetiqTests/KinetiqRecoveryStudyContractsTests.swift`: initial allow,
  wrong-season, unknown-title, attempted-loop and opt-out contract cases.

**Not implemented yet:** automatic discovery and live source/player handoff,
13 redesigned layouts, all eight complete NX features, and full retirement of
the seven old player style branches. No macOS Xcode/Swift toolchain is present
here; these changes have **not compiled or been run on iPhone**. This is an
initial checkpoint inside UM-Ω, not a ZIP or owner-released build.

At planning time `ultra_mega_stage` is a **local staged source snapshot,
not a Git repository**. Git `status` inside this directory reports no `.git`.
The GitHub connector confirmed default branch `main` and latest visible
commit `2c865f2527ddeddeaf0f727e7689bc99826092eb` (imported cumulative
source, 22 November). Its `ROADMAP.md`, `AppAppearance.swift`, and
`KinetiqContinuity.swift` Git blob hashes **exactly match** those three
files in the local `m05d_delivery/Kinetiq-iOS-main` baseline. This is a
valuable baseline check, **not** proof that the whole `ultra_mega_stage` tree
or UM01 prepared work is exactly the latest GitHub source. Do not force-push
or overwrite the latest GitHub version. Use
`ROADMAP_RECONCILIATION_2026-11-16.md`,
`MASTER_MEGA_BATCHES_M01_M12.md`, `ROADMAP.md`, the Motionverse idea bank and
the existing UM01 handoff as sources of truth; rebase carefully before
shipping. Implementing NX features in this staged snapshot must be labelled
**staged / unbuilt**, not **delivered / PASS**.

---

# Part 04 — Motionverse — all 78 SFX/VFX ideas

**Original source:** `docs/KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md`

---

# Kinetiq — Motionverse: App-Wide SFX / VFX / Animation Idea Bank

**Collected 22 November 2026 at the owner's request.** Planning-only
brainstorm: no Swift changes, ZIP, CI run, GitHub commit or removal of a working
feature is authorized yet. This expands the separate owner decision to **retire
the eight-style Player Appearance feature and use Signature as the sole
player**. The thirteen complete **app-wide** streaming-inspired experiences
remain a separate programme; they do not own independent player chrome.

## Design philosophy

Make Kinetiq feel responsive, cinematic and original. Motion should explain
cause/effect, emphasize real state or reward a deliberate action. Don't copy
another service's branded sounds, logos or proprietary animation assets.
Animations must be cancellable and never add artificial loading latency. Keep
essential controls tappable throughout transitions.

### A. Navigation and app shell (01–08)

01. **Living tab indicator:** a softly sliding accent that follows the four
    Home/Favorites/Downloads/Settings destinations, with accessible static
    state when motion is reduced.
02. **Shared-element route handoff:** an anime poster expands into its details
    hero, then restores to the correct source card on Back.
03. **Gesture-locked transitions:** sheets, pages and navigation move with the
    user's drag rather than triggering unrelated canned movement.
04. **Responsive touch springs:** small press-depth and release confirmation on
    appropriate cards/buttons; no fake 3D Touch pressure sensing.
05. **Contextual tab-bar glow:** accent reflects the current app experience and
    RGB preference without covering media or changing tab locations.
06. **Scroll-aware navigation:** safely shrink oversized chrome after scrolling
    and restore it on upward scroll or accessibility focus.
07. **Real content-ready launch:** a brief animated intro/skeleton remains
    until usable content is ready, not an artificial fixed splash delay.
08. **Recoverable transitions:** cancel/interrupt animations during rapid taps,
    backgrounding and deep links without leaving the UI half-presented.

### B. Home, Compass and discovery (09–18)

09. **Living posters:** slight perspective shift on deliberate drag/long-press;
    use static artwork for Reduced Motion and low-power mode.
10. **Artwork-lighted rails:** poster colors softly illuminate their card
    background or nearby Home shelf, distinct from video-reactive ambilight.
11. **Cinematic hero reveal:** poster/banner/metadata appear in coherent stages
    after content loads, with an instant skip if the user taps Play.
12. **Momentum shelves:** carousel settling feels natural, preserving hitboxes
    and accessibility focus instead of using endless decorative motion.
13. **Genre atmosphere:** each genre receives a gently changing, original
    palette and typography hierarchy, not a duplicated Search page.
14. **Compass focus ripple:** selecting a genre chip triggers a small visual
    response while a real search runs, with no fake results animation.
15. **Search-result reshuffle:** cards move smoothly when genuine ranked data
    changes, with stable keys and no misleading recycled artwork.
16. **Continue Watching portal:** progress ring and artwork visually connect
    the Home card to the actual Signature player.
17. **Source-switch crossfade:** show which module is selected while preserving
    its own source identity, and avoid showing stale results as fresh.
18. **Discovery mystery reveal:** optional playful animation for an explicitly
    chosen Random Unwatched suggestion; no gambling/forced streaks.

### C. Anime details and episodes (19–26)

19. **Uncropped poster-to-banner transition:** maintain real image framing;
    avoid the old fixed-335pt hero zoom problem.
20. **Animated season navigator:** season groups expand/morph without losing
    episode identity, specials, OVAs or scroll position.
21. **Episode-progress tracks:** real watched progress animates into place,
    never guesses unseen watched state.
22. **Trailer reveal:** user-triggered inline trailer presentation with clean
    video handoff, explicit mute state and graceful unavailable fallback.
23. **Voice cast / staff carousel:** source-grounded metadata cards, optional
    subtle flip only after a deliberate action.
24. **Spoiler curtain:** tap to reveal protected synopsis/artwork with an
    accessible fade; never autoplay spoilers during scrolling.
25. **Download choices morph:** Episode / Season / Missing Only selection
    changes a real queue preview before any user confirmation.
26. **Franchise timeline:** connected seasons, films and OVAs illuminate as a
    user navigates canonical order; uncertainty remains visible.

### D. Signature player and subtitles (27–36)

27. **Signature HUD choreography:** transport, source and caption panels fade
    and reposition as one system rather than multiple appearance branches.
28. **Double-tap seek wave:** focused ±10-second feedback, short haptic and
    non-blocking ripple that never obstructs subtitles.
29. **Timeline precision mode:** scrub knob enlarges temporarily, optional
    seek ticks and real available preview frames; no invented thumbnail.
30. **Chapter snap / episode handoff:** accessible visual marker and calm Next
    Episode transition tied to a real source response.
31. **Video-reactive ambient sides:** sample actual safe video frame colors,
    blur with adjustable responsiveness, and preserve Fill/Fit semantics.
32. **Scene-reactive CaptionFlow:** optional contrast, card tint and emphasis
    adjustments against genuine video, keeping translations unchanged.
33. **Word-timed Karaoke captions:** real per-word timestamp highlights,
    line-only fallback for captions without word timing and no false accuracy.
34. **Subtitle overlap solver:** cue-millisecond and measured-rectangle-aware
    lanes for all active SubStudio tracks, with steady motion and deduplication.
35. **Transport status cues:** subtle real feedback for PiP, AirPlay, quality,
    selected caption, buffering and failed source recovery.
36. **PiP restoration animation:** gently restore the player's saved state on
    return, without claiming Kinetiq-owned VFX render in system PiP.

### E. Favorites, Library and Downloads (37–46)

37. **Favorite-heart constellation:** tiny, single-shot accent burst and
    satisfying haptic on deliberate add/remove; no constant particles.
38. **Shelf reordering:** cards animate to their actual saved list position,
    maintaining touch target accessibility.
39. **Watched-progress ring:** circle/lane fills from real stored playback
    duration and survives force quits.
40. **Smart collection reveal:** categorization chips and collections expand
    with an understandable relationship to saved media.
41. **Local Library import pulse:** live progress indicator and subtle
    completion state without exposing user filenames in analytics.
42. **Download queue cascade:** queued episode cards enter once and settle in
    their actual priority order; no animated fictitious throughput.
43. **Download progress arcs:** live transfer progress with clear paused,
    failed, resumed and completed states; avoid loud per-percent effects.
44. **Quality Forge comparison:** show authentic original vs re-encoded sample
    preview, measured saved bytes and reversible completion confirmation.
45. **Travel Vault transition:** distinct visual state for truly downloaded,
    verified and playable Airplane Mode media.
46. **Recoverable remove/undo:** deletion confirmation, honest recoverable
    window if supported, and no misleading Undo when the file is already gone.

### F. Brain, modules and updates (47–56)

47. **Brain source reveal:** animate provenance cards only after real AniList/
    Wikipedia or other approved results arrive; never animate fake citations.
48. **Correction suggestions:** gently highlight recognized anime aliases and
    contextual typo corrections (e.g. Roshidere) without auto-changing intent.
49. **Confirmed action preview:** a small visual action proposal morphs into
    an explicit Allow/Cancel sheet, with Cancel guaranteed to do nothing.
50. **Research progress:** separate model reasoning, source lookup and cited
    synthesis stages based on actual observable state, not fake typing.
51. **Privacy cue:** subtle visual indicator when approved local-only tools
    are used versus a public web query.
52. **Module card identity:** transitions keep installed module title/version,
    source identity and status readable.
53. **Trust badge reveal:** animate Verified only after real signature/
    publisher checks; a checksum-only package never gets the same badge.
54. **Installation progress wave:** grouped module installs/updates show
    actual progress and nonblocking compact failure notification.
55. **Update-diff flip:** real version/changelog presentation, safe staged
    rollback and before/after state, no theatrical false success.
56. **Diagnostics focus cue:** gently draw attention to the actionable part
    of an error with copyable redacted diagnostics and no screen shake loop.

### G. Calendar, notifications and social (57–64)

57. **Release-calendar timeline:** day highlight, true premiere time and
    clearly explained local timezone on an accessible scrollable timeline.
58. **New-episode preview:** optional episode poster/name accent that deep
    links to verified all-source search without spoiling unwatched content.
59. **Notification stack choreography:** banners slide and group by real
    events with reduced-motion alternatives and no touch blocking.
60. **Progress notification morph:** one download/install event updates in
    place rather than spawning repeated alerts.
61. **Discord activity cue:** subtle in-app status indicator for playback
    only; never resume browsing presence or expose a private token.
62. **Watch Room readiness ring:** future room members see actual ready-state
    and synchronized host transport, not shared protected video frames.
63. **Lightweight reaction particles:** owner-controlled ephemeral effects in
    a future Watch Room, with moderation, spoiler and motion preferences.
64. **Spoiler protection reveal:** motion explains hidden episode discussions
    and can always be bypassed by accessible controls.

### H. Settings, multimedia and future TV (65–78)

65. **Theme crossfade:** change between 13 full app experiences while
    retaining the four tabs, settings-owned RGB and single Signature player.
66. **RGB Studio spectrum:** controlled real-time accents, optional ambient
    responsiveness and a static fall-back for Low Power Mode.
67. **Live motion preview:** show a miniature, accessible sample before a
    user enables a stronger motion preset.
68. **SFX sample board:** preview short original sound families and configure
    separate navigation, success, warning and media controls.
69. **Haptic signature library:** coordinated soft, click, success and warning
    patterns used consistently and never excessively.
70. **Sound/motion profile export:** optionally share settings across user's
    own devices without migrating media or credential secrets.
71. **Image-gallery immersion:** smooth zoom/fit and album transitions for
    the future local image library.
72. **Manga page turn:** vertical/horizontal/RTL animated reader choices,
    disabled or simplified when reduced motion is requested.
73. **Text reader flow:** page-progress and chapter transition without
    artificial scroll motion or lost reading position.
74. **Music album glow:** soundtrack/album-art palette effects and properly
    synchronized, user-owned lyric timing, if valid media metadata exists.
75. **Server link feedback:** clear connected/buffering/offline indicators
    for real personal-server status.
76. **TV focus beam:** D-pad focus halo, smooth remote-navigation transitions
    and large hitboxes for future tvOS/Android TV/Fire TV.
77. **Shared watch-state handoff:** a visual continuation link between paired
    devices only after verified title/episode identity and user approval.
78. **Accessibility-first fallbacks:** no effect is required to understand an
    action; every animated state has static, spoken or haptic alternatives.

## Motion/SFX system contract

### Individual toggle design (required)

**Settings → Experience → Motion & Effects**:

| Setting | Intended effect |
| --- | --- |
| Enable Motionverse | Master switch for optional SFX/VFX/motion. Off suppresses all decorative effects while retaining choices for later restoration. |
| Motion Intensity | Off / Subtle / Cinematic, plus a genuine preview. |
| UI Transitions | Navigation, sheets, four-tab indicator, route handoffs. |
| Animated Posters | Living cards, hero reveals, shelf movement. |
| Parallax & Depth | Perspective and 3D-style visual movement. |
| Glows & Ambient Backgrounds | Reactive card light and app RGB flourishes; preserving RGB's own Settings owner. |
| Particles & Celebrations | Hearts, season completion and download-success bursts. |
| Loading & Progress Motion | Skeleton shimmer and real transfer/progress animations. |
| Notification & Calendar Motion | Banners, episode release previews and calendar transitions. |
| Discovery & Card Motion | Genre, search, Compass and recommendation transitions. |

**Settings → Experience → Sounds & Haptics**:

| Setting | Intended effect |
| --- | --- |
| Enable Sound Effects | Global optional app SFX. |
| SFX Volume | Independent bounded sound volume. |
| Sound categories | Navigation, Favorites, Downloads/Modules, Notifications, Player, Warnings. |
| Mute app SFX during playback | Prevent sound cues from competing with anime audio by default. |
| Enable Haptics | Separate global haptic preference, independent of SFX. |
| Haptic categories | Selection, confirmation, success, warning and player seeking. |

**Player → Playback / Display** (not a new theme owner): Fill/Fit Screen,
Ambient Sides On/Off and effect strength, seek-ripple feedback, and optional
Scene-Reactive CaptionFlow / Live Lyrics highlight animations. SubStudio owns
its existing track/transparency choices. None reintroduces the retired player
appearance picker.

When Motionverse is off, the underlying search, downloads, playback, subtitle
tracks, module actions and app navigation **still operate immediately**. Any
master or child toggle persists across restart and honors system Reduced Motion
and accessibility settings. Existing RGB Studio choices remain intact when
optional glow animation is disabled.

- **Quick feedback:** target about 100–200 ms for simple tap/select events;
  **page transitions:** about 200–400 ms; cinematic scenes may be longer only
  when they remain interruptible and do not block the user's next action.
- **Presets:** Off / Subtle / Cinematic. Independent toggles for sounds,
  haptics, particles, scene sampling, background glow and karaoke motion.
- **Audio policy:** never interrupt or duck episode dialogue for a routine
  navigation sound; respect silent state, in-app SFX volume, VoiceOver, user
  choice and multiple simultaneous events.
- **Accessibility:** Reduce Motion may replace parallax, zoom, blur and spatial
  travel with fades or immediate layout changes. Respect contrast, Dynamic
  Type, Dim Flashing Lights, touch targets and screen reader focus.
- **Performance:** budget GPU/CPU and thermal use; no full-frame sampling on
  every video frame when a downsampled lower-frequency ambient effect works;
  no battery-intensive permanent particle loops.
- **Honest state:** progress, trust, completion, source availability and AI
  citations only animate in response to real verified events.
- **No source or player regressions:** preserve subtitle/HLS/PiP, local/module
  separation, watch progress, downloads, four tabs, source identities and
  saved user data. Signature is the only player appearance.

## How to select from this bank

**P0 foundation:** motion tokens, sound/haptic bus, global permissions,
Reduce Motion/Low Power handling, responsive navigation, content-ready loaders
and Signature player UI stability. **P1 core delight:** 01–08, 09–18,
19–26, 27–36, 37–56 and 57–60. **P2 specialized/expensive:** GPU frame
sampling, complex particle systems, validated karaoke alignment, advanced
multi-device/Watch Room effects and platform-specific TV focus.

These **78 candidate concepts include expansions of existing owner requests**,
not 78 necessarily distinct new roadmap tasks. They are not a claim of
implemented features or an
instruction to ship fake placeholder controls. Reconcile overlaps with the
master 395-reference catalogue and original ROADMAP.md, then track status,
owner files and acceptance evidence for each item selected into a future
authorized Ultra-Mega release.

---

# Part 05 — Unified roadmap — additive inventory and feature reconciliation

**Original source:** `docs/ULTRA_MEGA_ROADMAP_MERGE_2026-11-22.md`

---

# Kinetiq — Unified Roadmap and Ultra-Mega Release Backlog

**Planning reconciliation:** 22 November 2026. This is an additive roadmap overlay, **not** a replacement for the original 12 phases, the 8-repository research train, or the 395-reference M01–M09 catalogue. Its purpose is to prevent a feature from disappearing when a new release name, redesigned screen, or existing partial implementation overlaps older work.

> **New owner-approved extension (22 November):** all eight NX01–NX08
> feature families, with automatic recovery across **different sources**,
> new versions of all 13 streaming experience layouts, the Signature branding
> override, and `Legacy Themes`, are merged into an even larger *single*
> cumulative **Ultra-Mega OMEGA** release programme. The authoritative
> detailed design, internal checkpoint ownership and acceptance list live in
> [KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md](KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md).
> Older 12-phase, 05I–05O, M01–M12 and UM01 items remain open until verified.
> **No new ZIP** is authorized yet; code/release completion is not asserted.

## Source of truth and completion rules

Read these together; keep each source's original numbering and unchecked tasks:

1. [`ROADMAP.md`](ROADMAP.md) — twelve historical phases, checkboxes, 05I–05O repository/stream compatibility train, and previous acceptance evidence.
2. [`MASTER_MEGA_BATCHES_M01_M12.md`](MASTER_MEGA_BATCHES_M01_M12.md) — canonical **R001–R170 and B001–B225** ownership (395 IDs), plus M10–M12 programmes. **The original per-ID catalogue is not in this source tree**; ranges and counts alone do not prove item-level completeness.
3. [`ROADMAP_RECONCILIATION_2026-11-16.md`](ROADMAP_RECONCILIATION_2026-11-16.md) — real source versus candidate/untested work, duplicate prevention, offline safety and platform boundaries.
4. [`ROADMAP_8_REPOSITORY_2026-11-08.md`](ROADMAP_8_REPOSITORY_2026-11-08.md) — module contract and eight-upstream research evidence; never infer compatibility from a manifest or catalogue entry.
5. [`research/KINETIQ_JACKPOT_RESEARCH_MASTERPLAN_2026-11-16.md`](research/KINETIQ_JACKPOT_RESEARCH_MASTERPLAN_2026-11-16.md) — research candidates, six fixed priorities, full player control catalogue, privacy and acceptance criteria.
6. Owner's iPhone reports and cumulative handoffs, especially [`KINETIQ_ULTRA_MEGA_01_IPHONE_HANDOFF.md`](KINETIQ_ULTRA_MEGA_01_IPHONE_HANDOFF.md), are evidence for **specific tested scenarios**, never a blanket phase-completion declaration.

**Status vocabulary:** `Planned` / `Source in progress` / `Prepared in ZIP, not imported` / `Imported, Xcode unverified` / `CI built` / `iPhone verified` / `Blocked by source or platform`. Do not use a single `Done` status for all these distinct states. Retain the originating ID, file ownership, change ID, test case, date, source version and remaining gaps in the eventual line-item ledger. Reopened bugs stay linked to the same feature; implementation does not erase future redesign work.

**As of this reconciliation:** M05C Run #220 was reported **23/23 iPhone PASS**. Ultra-Mega 01 is a **prepared cumulative ZIP**, including M05D fixes and additional downloads/Compass/Brain work; Xcode, import to GitHub and physical-iPhone acceptance of that ZIP are **not confirmed here**. Do not interpret this document as a GitHub commit or app release.

### Owner design decision — Signature-only player and app-wide effects (22 November 2026)

**Expanded idea bank:**
[`KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md`](KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md)
contains 78 numbered motion/sound/visual design candidates (including
extensions of existing ambilight, subtitles and player requests),
from Home/Compass to Library, Brain, modules, calendar, music and TV. These
are proposals pending later owner authorization and per-feature acceptance.

**This supersedes all future plans to maintain or redesign eight selectable
player appearances.** The owner dislikes the Cinema/Focus/Studio/Minimal/
Classic/Immersive/Modern design direction and explicitly wants to **scrap the
entire Player Appearance selection feature**. **Signature / Default is the one
canonical Kinetiq player** going forward. The historical M05C Run #220 PASS
report remains valid for that tested historical build, not a commitment to
keep those variants. Do not confuse this decision with the separate **13
app-wide streaming-inspired experiences**, which remain planned for Home,
discovery, details, lists, downloads, Settings and visual accents; they must
not reintroduce an eight-style player selector.

- **Future authorized implementation:** remove the separate player-appearance
  picker, preview gallery and appearance-specific chrome branches; consolidate
  all actual playback controls into one polished Signature player for local,
  offline and module streams. Preserve all functioning panels, subtitle/PiP,
  AirPlay, lock, aspect, queue, source/server, diagnostics and accessibility.
  Migrate users who saved a now-retired appearance to Signature without losing
  other player settings, favorites, histories, playback position or downloads.
- **One motion/SFX/VFX design system across the entire app:** refined screen
  transitions, kinetic card/rail interactions, responsive launch/content-ready
  states, source switching, modal sheets, calendar, search, Favorites, download
  progress and completion, install/update notifications, RGB/theme switching,
  and a cohesive Signature player HUD. Include optional ambient lighting,
  subtle blur/glow, gradients, particles/light trails where meaningful,
  haptic events and short high-quality app sound cues. Never add fake buttons
  or effects that obscure content or delay essential navigation.
- **Controls and accessibility:** a global **Sound Effects** switch and sound
  intensity/volume controls, haptic toggle, motion level (off/subtle/full),
  per-effect categories where practical, and respect for the iPhone silent
  state, Reduce Motion, accessibility contrast, Low Power Mode, thermals and
  VoiceOver. Avoid spamming sound on repeated download progress updates or
  interrupting video dialogue/audio with navigation effects.
- **Performance/reliability:** preloaded and cancelable effects, reusable
  motion tokens, stable animation during fast gestures, bounded GPU/CPU work
  for any shaders or particle systems, no flashing/strobing and no new overlap
  with Dynamic Island or navigation. Benchmark on the owner's physical iPhone
  and keep animations optional on older Android/TV devices in future.

**Acceptance:** there is only one Player Appearance (Signature) and no user-
visible selector; every previously working action survives; an old saved
appearance seamlessly opens as Signature; all four app tabs and 13 planned
app experiences remain unaffected. App-wide sound, haptic and motion controls
switch immediately, persist across restart and honor mute/accessibility. Video,
HLS, external subtitles and PiP must not be interrupted by app SFX/VFX.

**Collection-only instruction remains in force:** do **not** make a new ZIP,
change Swift source, run CI or push to GitHub until the owner explicitly
authorizes the next build.

## Permanent requirements: never remove or silently reset

- **Four primary tabs:** Home, Favorites, Downloads, Settings. Explore lives within Home; Local Library remains a separate collection from module streaming media, with independent histories and favorites. A future fifth destination may be architecturally possible but is not a permission to change today's four tabs.
- **Identity and data:** preserve module/source names, IDs, versions, source-specific search, saved favorites/history/progress, installed modules, queue, offline files, downloaded subtitles, RGB/theme settings and Discord preferences. Cross-source identity is an **additional verified mapping**, not a silent rewrite of existing IDs.
- **Playback:** preserve the Signature/default player **as the sole future player appearance**; retire the seven alternate appearance choices under the superseding owner decision above. Preserve PiP (automatic/manual), AirPlay, external and embedded subtitles including the established PiP bridge, real transport/actions, resume/seek, speed, aspect, lock, queue, servers and diagnostics. Local and module players should use shared capabilities while retaining source-specific availability.
- **Existing useful work:** keep the notification banner/history, all-source search/filter, source/genre paging, calendar, episode alerts, animation preferences, native AVPlayer runtime, offline MP4/HLS engine, season batch preparation, local Quality Forge code, 13 streaming-inspired theme selectors and Discord playback-first status. Redesign them in place when needed; avoid duplicate stores or second configuration owners.
- **Settings owns app-wide themes/RGB:** theme controls must not overlap Home or the player. Preserve the existing prompt semantics when switching themes with RGB Studio active.
- **Honest capabilities:** a working search is not proof of playable stream; a ZIP source is not an IPA; ZIP compression does not magically preserve identical video quality at radically fewer bytes. AI cannot invent verified results or silently perform destructive actions.

## Two-way crosswalk: original phases and canonical programmes

| Original roadmap obligation | Canonical batch ownership | Keep/improve in Ultra-Mega programme |
| --- | --- | --- |
| Phase 1 — SwiftUI foundation, four tabs, GitHub Actions, logging, loading/empty/error states, accessible components | M09, M10, M12 | UM02–04 incremental UI cleanup, stable app navigation, crash/recovery and faster CI; retain all unfinished Phase 1 items |
| Phase 2 — AVPlayer, queue, all tracks, PiP/AirPlay, seek gestures, subtitles, thumbnails, retry, diagnostics | M03, M04, M07, M09 | UM02 continuity/episode thumbnails; UM03 single Signature Player Pro redesign and removal of alternate appearances, SubStudio/Japanese study tools; UM04 media studios |
| Phase 3 — local library, photos/images, collections/playlists, favorites, search, imports, storage cleanup | M01, M05, M09 | UM02 Smart Library, media doctor, images, configurable shelves, bulk actions, data-preserving migrations; UM03 full visual pass |
| Phase 4 — discovery, search, catalogue, seasons/episodes, metadata, recommendations | M01, M06, M10 | UM02 season-safe AniList/TMDB metadata/detail overhaul; UM03 Compass, research, recommendations, calendar, infinite loading and true full experiences |
| Phase 5 — repository formats, source runtime, permissions, security, updates/rollback, provenance | M01, M09, M11, M12 | UM02 source identity/reliability; UM03–04 05I–05O security and certification, separate Synthetiq ZIP, manga index, AROKI, AnyGo adapters |
| Phase 6 — HTTP/HLS/MP4 transport, headers, source/server fallback, captions, native playback | M01, M03, M04, M09 | UM02 offline playback verification and source flight; UM03 player, subtitle/PiP and network recovery; continuous regression |
| Phase 7 — manga, image and novel readers, chapter progress, offline reading | M05, M11 | UM04 complete reader and compliant module adapters; retain novel/text/publications and page-image coverage |
| Phase 8 — music library, metadata, background audio, playlists, Now Playing | M07, M11 | UM04 dedicated audio studio/player and music modules; not a renamed video tab |
| Phase 9 — personal servers, local-network media and remote-first tvOS | M01, M11 | UM04 server profiles, pairing, native tvOS design; later Android/Fire TV target rather than treating an iOS IPA as an APK |
| Phase 10 — verified downloads, storage, offline playback, resumable work, optional sync | M02, M05, M09 | UM02 Travel Vault, episode/season quality, subtitles, HEVC preview and rollback; UM04 encrypted sync/conflicts/export |
| Phase 11 — themes, RGB, language, privacy, playback preferences and settings | M03, M04, M06, M10 | UM02 defaults, UM03 thirteen fully redesigned experiences and player settings, UM04 accessibility/privacy |
| Phase 12 — CI/Xcode, physical device tests, signing, releases, profiling and security | M09, M12 | Cross-cutting gate **for every Ultra-Mega release**, never postponed as abandoned cleanup |

**Historical 05I–05O remains active:** 05I physical playback baselines; 05J runtime fixtures; 05K real discovery handlers; 05L signatures/publisher trust; 05M safe HLS and network transport; 05N update/rollback; 05O certification/diagnostics. The eight upstream repository formats stay separate, and the extracted historical module archive remains available for regression. This is **not** an instruction to redownload or remerge eight repositories already federated in `Kinetiq-Modules`.

## Ultra-Mega releases: large integrations, fewer user-visible builds

Each is a **delivery group**, not a separate canonical phase or permission to cross off 395 items. Work inside one group may have multiple engineering checkpoints, yet the owner receives fewer cumulative source releases.

### Ultra-Mega 01 — prepared corrective and expansion handoff

- **Prepared:** M05D SubStudio transparency, scrollable Minimal tools, Studio/Immersive/Modern refinements, Discord's redundant card removal, bounded Apple Intelligence research planning and confirmed Brain app navigation.
- **Prepared additions:** richer season batch choices, safer download management, more actual AniList genres and Compass pagination.
- **Gate still open:** ZIP import status, GitHub SHA, Xcode compilation and actual iPhone 40-point acceptance. Do not rebuild any of these from scratch during UM02; fix them if owner testing finds failures.

### Ultra-Mega 02 — Ultimate Offline, Universal Continuity and Smart Library

1. **Downloads/Travel Vault:** complete single-episode, full-season, missing-only, range and queued downloads; bitrate/track inventory; MP4 and HLS saved and played in Airplane Mode after force quit; subtitle inventory/selection, resume/retry/cancel, background persistence, storage-pressure recovery and package health. Show honest progress and redacted errors. Improve the existing queue/store rather than replacing it.
2. **Quality Forge:** preview sample, show measurable estimated size/quality tradeoffs, offer original and supported native HEVC transcodes for user-authorized files, guard thermal/battery/storage states; verify output before safe replacement, keep rollback. ZIP can package metadata/export, **not** magically losslessly shrink a compressed movie.
3. **Universal identity/continuity:** Source Passport for source/season/episode/language/edition identity, manual confirmation on ambiguity, reversible mappings, correct resume and continuity across source switches without moving Local Library content into module collections.
4. **Smart Library:** customizable Home rails, complete Favorites filters/hitboxes, collections, watchlists, smart lists, local video playlists, bulk actions, duplicate detection, scoped Files/Photos imports, still images, cached thumbnails, storage cleanup and backups. Preserve module/local separation while letting the user explicitly link a verified title identity.
5. **Anime details overhaul:** fix cropped/zoomed banners; episode artwork, accurate titles, synopsis, seasons, alternate names, trailers/previews, cast and metadata confidence; safe AniList/TMDB matching (avoid Blue Box season confusion), Download Episode/Season and autoplay-next. Show source/provenance and fallback labels.

### Ultra-Mega 03 — Full Experience Redesign, Player Pro and Kinetiq Brain

1. **All 13 streaming-inspired app experiences:** Netflix, Crunchyroll, Disney+, Apple TV, Prime Video, HBO Max, YouTube, Plex, HIDIVE, MUBI, Criterion Channel, Hulu and Synthetiq. Each must redesign **Home, Favorites, Downloads, Settings, search/discovery, details, cards, transitions and app-wide animation accents** coherently; not a color swap. **All experiences share the same Signature player** without reviving its retired appearance picker. Keep Kinetiq's independent identity, four tabs, and settings-owned RGB. Test hitboxes/safe areas and performance on the iPhone.
2. **Single Signature Player Pro:** remove Cinema, Focus, Studio, Minimal, Classic, Immersive and Modern appearance choices and their dedicated chrome. Refine Signature alone with a shared capability-driven Power Deck, timeline/thumbnails, episode/server controls, quality/audio/subtitle settings, source recovery, lightweight effects and unobstructed overlays. Migrate previously selected retired appearances without resetting user data.
3. **SubStudio + Japanese:** opacity, font/color/outline/position, reliable clear/defaults, primary/secondary/tertiary tracks, caption sync, optional Romaji, transcript/study deck and speaker ID **only when credible tracks/models exist**; external/embedded PiP handoff and iOS-owned PiP limitations clearly represented.
4. **Brain N1:** on-device Apple Intelligence where supported, explicit fallback on unsupported phones, grounded public research across real engines/providers and sources with citations, conversational follow-ups, permissioned access to saved anime/downloads/local library, preview/confirm/revoke for each mutating action. No unrestricted device control or fabricated web crawl.
5. **Discovery and social polish:** calendar tap routes to correct title or all-source lookup; auto-paging for source and genre results, spoiler-safe recommendations, release radar, richer notifications with correct episode name/poster and deep link, user-friendly Discord status templates and playback-only presence.
6. **App-wide animation, sound and visual effects:** one cohesive system for screen/rail/card transitions, loaders, notification animations, RGB glows, microinteractions, haptics and brief optional SFX; per-user motion/sound preferences, Reduce Motion and low-power fallbacks, plus performance profiling.

### Ultra-Mega 04 — Connected Platform, Creators and Recovery

1. **Watch Rooms N5:** invites/QR, ready check, host transport and late-join, buffering/drift correction, individual subtitle choices, chat/reactions, spoilers, moderation and privacy. Synchronize state only; other viewers supply their own permitted source.
2. **Sync N4:** optional end-to-end-protected favorites, queue, watch progress, Source Passport links, settings, bookmarks and download *manifests*; robust conflict rules, export/delete and offline-first behavior. Never sync the user's media files or Discord credentials by accident.
3. **Video/Audio Studio M07:** legitimate media processing, audio routing, accessibility, real-time diagnostics and parity across local/module playback; preserve sources and originals.
4. **Manga/novels/images, music and servers M11:** separate verified adapters, chapter and page reader, text/publication reader, offline reading, native music player/background audio, personal server connections and a TV-remote-first interface. Do not discard Phase 7–9 because video features took priority.
5. **Accessibility and recovery M09:** VoiceOver, Dynamic Type, Reduce Motion, color contrast, localization, large remote targets, battery/memory and startup profiling, private diagnostics, data repair, backup/migrations and recoverable errors.

### Later platform programme — after the stable iOS core

Android phone and Android TV / older 1080p Fire TV Stick **APK** targets are future distinct native builds (with D-pad focus and low-memory decoding tests). An iOS SwiftUI IPA does not run on Fire TV; reuse shared contracts, modules, schemas and acceptance cases, not a one-click SwiftUI compilation assumption. Keep tvOS, personal-server and future platform support in the backlog.

## Redesign register — existing means *improvable*, not frozen

| Surface | Intended visible improvement | Preserve/check |
| --- | --- | --- |
| Home / Discover | Designed rails, useful recommendations, true content readiness, accessible cards and less empty padding | Four-tab shell, current source picker, RGB, all-source search |
| Search / Genres / Calendar | Better filters, infinite-scroll loading, correctly linked calendar/alerts | Per-source identities, dedupe, source failure disclosure |
| Anime Details / Episode List | Better uncropped hero, trailers, accurate metadata, artwork, language/season grouping and download actions | Original source title, specials/OVAs, precise season identity |
| Favorites / Smart Library | Strong card hitboxes, lists/collections, smart progress and undo | Local and modules independent; user-approved title linking |
| Downloads / Storage | Informative transfer queue, quality and size visibility, storage planning, error recovery | Current MP4/HLS records, downloaded subtitles, real Airplane Mode playback |
| Player / SubStudio | One fully refined Signature control system, redesigned rendered captions and tasteful, configurable motion/SFX/VFX | Retire seven alternate style choices without losing PiP/AirPlay/lock/seek, subtitle selection, queue or preferences |
| Brain / Research | Source-grounded broad search, multi-turn understanding, permissions and visible actions | Private chat history, deterministic fallbacks, no phantom AI control |
| Module Manager / Updates | Real versions, descriptive full-screen update center, trust status, diff/rollback, compact error banner | Installed modules, publisher IDs, diagnostics, source names |
| Notifications / Discord | Episode name/artwork/deep links, templates, nonblocking banners | Playback-first activity, Keychain token handling |
| Settings / RGB / Themes | One clean owner for all preferences, theme previews, 13 full experiences | No themed settings overlay on Home or in playback |
| Manga / Music / Servers / TV | Native purpose-built reading/audio/remote layouts | All original roadmap Phase 7–9 requirements |

## Deferred or historically broken is **not** dropped

### Owner request — Player Fit/Fill screen option and live side ambilight (22 November 2026)

**Disposition:** Future Player Pro / appearance redesign feature to be
implemented only when the owner authorizes the next build. **No source-code
change, ZIP, GitHub commit, or CI run from this feedback collection.**

- Add an explicit, persistent video-sizing control to the player's existing
  **Playback / Display** settings rather than a competing theme setting:
  **Fill Screen** (current default, may crop picture edges) and **Fit Screen**
  (preserve the complete source frame and its native aspect ratio). Keep
  current aspect controls/gestures and offer a clearly labelled reset.
- Add optional **Ambient Sides / Ambilight** for Fit Screen: use colors sampled
  from **actual currently displayed video frames**, separately near the left
  and right edges, to paint a soft blurred and dynamically transitioning
  background in otherwise unused letterbox/pillarbox areas. Do not mistake
  a fixed poster gradient for content-reactive ambilight.
- Allow **ambient on/off, strength, blur, brightness and responsiveness** (or
  compact presets). Default behavior must not unexpectedly change previously
  accepted Signature/Default, player appearances or saved sizing preferences.
- Avoid stretched frames, hard flashes, high-frequency flicker and unwanted
  image cropping; handle portrait/landscape, ultrawide/4:3/16:9 sources,
  black-edge videos, light/dark scenes and fast cuts. Respect reduced motion,
  low-power/thermal conditions and video decoding overhead; cap sampling and
  smooth changes rather than processing every full-resolution frame.
- Keep local and module players visually consistent where the capability is
  supported. Include actual HLS streams, seek/resume, overlays/subtitles,
  rotation, player Lock and PiP transitions in the regression plan. iOS system
  PiP may not reproduce Kinetiq-owned ambient areas; regular playback must
  remain correct and its selected size/track settings must restore on return.

**Acceptance:** In a widescreen video, Fill visibly fills the player with
expected cropping; Fit reveals the entire uncropped frame. With Ambient Sides
on, side regions follow changing scene colors smoothly, separately on each
side, and turn off immediately on request. Try black bars, rapid cuts,
portrait/landscape, a real HLS anime stream and PiP in/out; all controls,
subtitles, frame rate, audio and source playback remain usable. Save and
restart to verify choices persist.

### Run #221 owner observation — actual caption-renderer redesign and cue collisions (22 November 2026)

**Evidence:** owner-provided anime playback screenshot shows a German caption
panel behind/above two simultaneous English subtitle lines. The separate
semi-transparent rounded backgrounds and text regions visibly overlap, making
the text hard to read even though SubStudio settings exist. **This request is
about redesigning the subtitles actually painted on the video, not only
redesigning SubStudio's settings interface.** Collect requirements only: do
not build code, create a ZIP, push GitHub changes or run CI until explicitly
instructed by the owner.

- **Redesign the rendered subtitle system:** cohesive, lightweight captions
  with adjustable foreground/text opacity and *independent* background-card
  transparency, typography, size, outline, shadow, rounding, vertical anchor,
  line spacing, language/track badges, safe-area margins and useful presets.
  Keep controls readable over light/dark anime scenes and ensure reduced-motion
  and accessibility options remain available.
- **Scene-reactive caption appearance (new owner request):** preserve the
  expressive emphasis visible in Run #221 screenshots, such as italicized
  English dialogue, and offer an optional scene-aware style that adapts
  *contrast, caption card tint and subtle animation* to the actual current
  frame. Prefer existing cue markup and trustworthy dialogue emphasis; do not
  infer a character's emotion or silently rewrite translation text from
  color analysis. Smooth transitions and a stable readability/contrast floor
  must beat flashy effects. Allow off / gentle / expressive presets.
- **Live Lyrics / Karaoke subtitle mode (new owner request):** optional
  Apple Music/Spotify-like line progression and per-word/per-phrase highlight
  synced to the playback clock, with customizable highlight fill, easing,
  subtle scale/slide animation and pause/seek/speed handling. Use **genuine
  word-level timing** when provided (e.g. WebVTT internal timestamp tags or
  supported karaoke/caption formats). When only whole-line SRT/VTT cues are
  available, offer honest line-by-line highlighting or separately marked
  approximate alignment; never claim true word accuracy from line timestamps.
  Keep normal static captions as default and let SubStudio choose track(s)
  independently of the optional rendered animation style.
- **Separate research-only live transcription idea:** if the owner later
  wants *new* captions generated from speech without a subtitle track,
  investigate optional on-device speech recognition of user-authorized audio
  with availability, language, delay and privacy disclosure. Do not imply
  Apple Speech can capture every HLS/DRM stream or that transcription is the
  same feature as karaoke-style timed highlighting.
- **Millisecond-resolution cue collision detection when SubStudio multi-track
  playback is enabled:** compare each caption's actual cue time interval using
  media timestamps at millisecond (or finer supported) precision, after
  applying track offsets, seeks, rate changes, HLS discontinuities and active
  caption selection. Detect both temporal co-occurrence and measured subtitle
  layout-region intersection. Allocate separate non-overlapping lanes with
  priority for primary/secondary/tertiary captions and stable motion/anchor;
  never silently drop a distinct translation to hide the defect.
- **Avoid duplicate and flickering overlays:** if the same cue/track is emitted
  twice by a handoff, identify a real duplicate using stable cue identity and
  timing; distinguish deliberately different translations. Maintain stable
  positions during fast cue changes and scrubbing, with debug evidence for
  simultaneous subtitle intervals and their chosen lanes.
- **Keep performance and fallback bounded:** cap layout work, invalidate on
  size/orientation changes, handle long wrapped lines, three active tracks,
  portrait/fullscreen, transparent backgrounds, and readable contrast.
- **Preserve existing playback and PiP:** include HLS master/variant streams,
  external SRT/VTT, native embedded captions, multiple tracks and the
  established external-to-PiP bridge. Test system PiP start/seek/pause/resume,
  leaving/reentering the app and track restoration. App-owned SwiftUI caption
  overlays do not automatically become captions in the iOS-owned PiP video;
  use the supported media/PiP path and document any native limitations instead
  of promising identical custom overlays in every PiP mode.

**Future acceptance:** play a known HLS anime clip with three simultaneously
active language/translation cues. Force overlaps at short intervals (including
1–100 ms boundaries), seek backward/forward, change playback speed, toggle
tracks and SubStudio, move to PiP and back, and restart the app. Every distinct
cue remains readable, the primary line is anchored predictably, no overlapping
rectangles cover each other, no duplicate artifacts appear, caption selection
and transparency persist, and ordinary HLS/PiP/AVPlayer playback has no
regression. Record which captions the system PiP actually displays, separately
from fullscreen Kinetiq-owned rendering. For the new visual modes, test a
known word-timed caption file and a line-only subtitle file: word highlight
must be clock-accurate only for the former, and the latter must accurately
identify its line-level fallback. Change scene colors, fast cuts, rate/seek,
Reduce Motion and PiP; verify scene-aware contrast stays readable and optional
animations never disrupt playback or the system PiP fallback.

### Run #221 owner observation — Kinetiq Brain unreliable AI (22 November 2026)

**Evidence:** nine owner-provided Kinetiq Brain screenshots, while the on-device
Conversational AI, automatic research, and confirmed actions toggles were on.
**Disposition:** Regression/quality issue to fix in the next **authorized**
Ultra-Mega build. **Feedback capture only**: no source-code patch, ZIP, GitHub
commit or build should be initiated from this report alone.

- **Intent classification fails on proper names and common aliases.** "Can you
  find me roshiderev" became the irrelevant query `roshiderev biography`;
  the correction "I'm sorry, I meant roshidere" became `2024 roshidere
  festival schedule`. Brain should repair typos and maintain the correction's
  conversational context instead of introducing unsupported biography/events.
- **Anime-title recognition breaks even when a correct database match exists.**
  "Alya hides her feelings in russian" was treated as a request for Russian
  expressions or emotional suppression, yielding unrelated Wikipedia content.
  "Find reliable information about Roshidere" became `Roshidere, Japan,
  anime studio` and found zero results. "Search for Roshidere on Anilist"
  became `Roshidere anime database entries on Anilist` and found zero, while
  an explicit "Web search roshidere" correctly showed AniList results for
  *Alya Sometimes Hides Her Feelings in Russian* and a separate season entry.
- **Wrong retrieval routing and irrelevant sourced summaries.** "Search on
  anilist" returned general anime streaming history and unrelated Wikipedia
  cards (Anime, Anime Network, VRV, Nebula). Brain gave a sourced summary even
  though the sources did not answer the current intent. Treat low-confidence
  relevance as an honest "no relevant result" with useful correction choices,
  not a confidently formatted answer from adjacent topics.
- **Natural language action parsing is too brittle.** "Open compass" and
  "Open chat library" reached the explicit approval flow, but "Open our chat
  library" was interpreted as public research and returned irrelevant items
  including Fireside chats and Chat Moss. Recognize safe paraphrases while
  preserving the per-action approval requirement and no-op on Cancel.
- **Conversation continuity is not reliable.** A user's immediate correction
  or rephrasing should reference the previous failed search; the planner must
  not start unrelated generic searches with each turn. Do not send private
  library/history context to public search when implementing this.

**Suggested acceptance cases for a later build:** resolve typo and correction
`roshiderev -> roshidere`; link `Roshidere` to the canonical English/Japanese
anime title through AniList alias metadata; recognize `Alya hides her feelings
in russian` as the show; interpret `search for Roshidere on AniList` as an
explicit AniList-only lookup; refuse to summarize unrelated encyclopedia
cards; accept `open our chat library` as a proposed **confirmed** app action;
and retain exact `open compass` / `open chat library` and opt-out behavior.
Report actual linked results and their provenance separately from the model's
interpretation; benchmark success and failure with on-device AI on and off.


| Item | Current honest disposition | Acceptance trigger |
| --- | --- | --- |
| Synthetiq Flux playback | Last owner report: source-side broken | Re-test only when source/version behavior changes; keep redacted evidence |
| MegaKino | Later owner report: **fixed**; older roadmap says broken | Keep a real playback/seek fixture and regression check, do not reopen from stale notes |
| ReAnime / FlixCloud rotation and media-probe failures | Unresolved compatibility experiment | Reproduce on permitted current source; distinguish module bug from player transport |
| DramaFun / AnimeHeaven / TRfilm.Net and other source failures | Mixed historical failures, not current blanket claims | Version-bound source contract, iOS runtime, actual video/reader evidence |
| External and embedded subtitles in PiP | Owner reported PASS for working paths | Retest all relevant local/module paths and subtitle-size/sync choices after player changes |
| Japanese transcript/Romaji | M04 owner's one NOT TESTED due to unavailable Japanese track | Test against a real supported Japanese caption stream/model; never mark PASS just from UI |
| Trailers/previews | Owner couldn't test earlier | Test a real trailer, launch/close, fallback and correct anime attribution |
| Background episode notification payloads | Design request; delivery scope varies | Lock-screen/background/cold-launch artwork, title, correct deep link |
| Source-catalogue integration & security 05I–05O | Historical research/partial feature implementations | Fixture + publisher trust + transport + rollback + iOS device matrix |
| 395 exact catalogue tasks | Only ID ranges/counts available locally | Recover original 170 R and 225 B item descriptions; audit each before declaring 100% |

## Every cumulative ZIP and future release must pass these gates

1. **Preflight:** inspect current GitHub commit, working-tree diff, this overlay and all original roadmap unchecked items; cross off proven duplicates **by mapping**, never by deleting an old requirement.
2. **Change ledger:** each modified file/feature links back to a canonical R/B ID or original Phase/05I–05O item, status, source and exact acceptance test; add newly proposed designs as new IDs without overwriting the old namespace.
3. **Build gate:** Swift/Xcode compile on exact candidate commit, useful XCTest/fixture checks, unsigned IPA packaging and clean archive validation; document what static checks alone cannot prove.
4. **Device gate:** play/seek/resume, subtitles and PiP, local/remote isolation, modules, search, themes, favorites, downloads in Airplane Mode, settings, Discord, Brain, accessibility, crash/restart, and evidence for the new features. Record PASS/FAIL/NOT TESTED with screenshot/diagnostic where needed.
5. **Data and security gate:** reversible migrations, preserved source IDs, no leaked credentials, safe cancellation/rollback, privacy permissions and signed-package policy. A failed provider is diagnosed, not automatically a reason to weaken app-wide isolation.
6. **Handoff:** cumulative Swift-only source tree + regular pbxproj + manifest/checksums + precise changed-file list and iPhone checklist; owner imports/commits. Do not claim GitHub updated until the commit/Actions result is actually observed.

**Policy:** Ultra-Mega means **bigger coherent updates and fewer builds**, not fewer obligations. An implemented feature can remain listed under **improvement**, **redesign**, **device verification** and **regression** simultaneously. No original roadmap checkbox, research candidate, or user-reported bug should disappear merely because a batch name changes.

---

# Part 06 — Original development roadmap — 12 phases, 05I–05O and historical work

**Original source:** `docs/ROADMAP.md`

---

# Kinetiq -- Development Roadmap

> **Durable owner/project memory (23 November 2026):**
> [KINETIQ_PROJECT_MEMORY.md](KINETIQ_PROJECT_MEMORY.md) records the current
> overriding decisions and links to every live roadmap component. Start
> there when resuming in another conversation. This is a roadmap record,
> not an assertion that all work is implemented or tested.

> **Ultra-Mega integration overlay (22 November 2026):**
> [ULTRA_MEGA_ROADMAP_MERGE_2026-11-22.md](ULTRA_MEGA_ROADMAP_MERGE_2026-11-22.md)
> merges the original 12 phases, 05I–05O repository work, the M01–M12
> canonical programmes, research priorities, owner-reported bugs and future
> full-screen redesigns. **All original unchecked items below remain active.**
> **Superseding player direction (22 November):** Retire the eight-style
> Player Appearance selector in a future authorized build and keep **Signature
> as the sole player**, with preserved playback functionality; invest instead
> in app-wide SFX/VFX, motion, ambilight and scene-reactive captions. Historical
> M05C/M05D player-style test records below remain evidence of past builds,
> not active requirements to keep those alternate styles.
> **Motionverse programme:** All 78 numbered proposals and the owner's
> individual SFX/VFX/animation toggle requirements are in
> [KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md](KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md).
> See the additional future-programme checklist at the end of this roadmap;
> none of these proposals is marked implemented merely by listing it.
> This additive planning link does not establish a GitHub commit, build, or
> device PASS for the prepared Ultra-Mega 01 source ZIP.

> **Master-batch ownership:** The 395-reference M01–M09 plan and M10–M12
> programmes are tracked in [MASTER_MEGA_BATCHES_M01_M12.md](MASTER_MEGA_BATCHES_M01_M12.md).
> The separate M05A corrective delivery does **not** complete the canonical
> M05 Smart Library batch (B142–B161). For iPhone-only source updates while
> GitSync is unavailable, see [IPHONE_ZIP_TO_GITHUB.md](IPHONE_ZIP_TO_GITHUB.md).

Kinetiq is an independent, native iOS media platform designed to bring video,
anime, manga, images, music, and personal media sources into one unified
experience.

The product direction is simple:

**Build the media experience people want, without limiting Kinetiq to the
capabilities of another player.**

Kinetiq is heavily inspired by Synthetiq Player, particularly its unified
media experience, extensible content ecosystem, and approach to bringing
different media types together.

Synthetiq Player is an important product reference. Its public documentation,
store listings, and module contract are useful sources of product and
architecture requirements. Kinetiq will implement its own native systems,
visual identity, architecture, and security model.

Kinetiq is not intended to be a rebranded copy of another application.
The goal is to build upon the ideas that make modern media platforms useful
and create an even more capable, flexible, and polished experience.

---

# Product Principles

1. **Native first:** Prioritize native iOS technologies and APIs.
2. **Performance:** Avoid unnecessary overhead and prioritize smooth operation.
3. **Privacy:** Keep personal media and user data under the user's control.
4. **Local first:** Local media management must remain useful without an account.
5. **Modularity:** Build systems that can be extended without rewriting the application.
6. **Reliability:** Preserve existing functionality when introducing new features.
7. **Recoverability:** Provide clear errors and recovery paths instead of silent failures.
8. **Security:** Verify external content and packages wherever supported.
9. **Consistency:** Maintain a unified design language across all media experiences.
10. **Independent identity:** Kinetiq has its own implementation and visual identity.
11. **No fake functionality:** Controls must perform their advertised actions.
12. **Testability:** Every major feature must have a testing strategy before being considered complete.

### M04 iPhone verification and M05 execution — 21 November 2026

Owner's M04 checklist: **9 PASS / 1 NOT TESTED** (Japanese transcript/Romaji
unverified because the tested modules did not expose a Japanese caption track).
Player redesign, Lock, Quick Deck, transport confirmation, transitions,
SubStudio baseline, PiP, theme integration and fullscreen notifications passed.

**M05A — owner confirmed 13/13 iPhone PASS on 20 November 2026:**

- Player failure always offers an independent Close action before landscape;
  portrait player header is offset below the iPhone status bar.
- SubStudio second/third-track selection uses a scrollable sheet, not a
  non-scrolling nested Menu. Mutually exclusive track IDs remain enforced.
- Softer supplementary captions and adjustable color intensity; tightly
  bounded extra-caption heights; a custom subtitle stack still cannot be
  drawn on the iOS-owned system PiP surface.
- Three selectable player chrome styles with tappable, live-changing previews;
  app-wide saved setting shown in Settings and the player Playback panel.
- Optional PiP auto-return when the app enters the foreground; off by default.
- Exact title / prefix / phrase result ranking across existing four concurrent
  source workers, source-suffix preference, and per-source identity dedupe.
- "Find similar" uses explicitly requested AniList public genre metadata, not
  inferred module playback or AI-generated recommendations.
- Brain can opt in to locally storing a bounded conversation transcript;
  clearing it requires explicit confirmation. AI model context is not replayed.
- Discord receives no player activity before the first real video frame, and
  rapid seek bursts suppress title rotation / activity updates for 30 seconds.
- The Home loading label is now "Finding titles for you…".

**M05B — cumulative source delivery prepared, Xcode/device verification pending:**

- Persistent SubStudio track gap and color choices (including primary subtitle ink),
  with explicit restore-layout defaults.
- Cinema and Focus have different playback layouts; new Studio, Minimal and
  Classic styles join them. Signature retains the original M04 chrome.
- Similar-anime sheet requests subsequent AniList pages, dedupes results, and
  supports continued discovery instead of a fixed first-page cap.
- Brain opt-in local library with multiple named conversations, new chats,
  rename/delete and bounded protected storage; older single chats migrate.
- Explicit Wikipedia public article search (with thumbnails), AniList ratings
  and posters, and TMDB exact-title lookup using the owner's existing token.
  This is *not* arbitrary full-web search or a remote chatbot.
- Discord intent-driven pause updates and optional, separately opt-in browsing
  presence for app sections, source catalogues and anime details; stream
  playback takes priority. Discord external visibility is not guaranteed.

See [KINETIQ_M05B_IPHONE_HANDOFF.md](KINETIQ_M05B_IPHONE_HANDOFF.md).

**M05B-R2 corrective source (21 November 2026; CI/iPhone verification pending):**
Owner provided visual feedback after installing M05B: Cinema/Studio obscured
too much video; redesigned chrome overlapped the status bar in portrait;
SubStudio listed a fourth color without explaining Romaji; Brain's "web"
prefix was only a Wikipedia prefixsearch (unrelated matches such as rose
species for the anime nickname Roshidere), and strict exact-title TMDB
matching omitted English aliases; browsing RPC consumed limited update slots,
and a pause intent could be mistaken for resume during AVPlayer buffering.
The corrective package addresses these issues with compact player overlays,
a separate portrait header, three labeled track colors plus optional Romaji,
Brave Web Search using a user-supplied Keychain key, AniList-assisted TMDB
title aliases, less verbose sourced research cards, playback-only RPC and a
12-second coalescing window for repetitive seeking. See
[KINETIQ_M05B_R2_IPHONE_HANDOFF.md](KINETIQ_M05B_R2_IPHONE_HANDOFF.md).

**M05C — Player Experience / Free Brain source prepared (21 November 2026;
Xcode and iPhone verification still required):**

- Signature/Default keeps its original player body; no visual or playback
  callback changes in that branch. Existing selections survive the update.
- Cinema, Focus, Studio, Minimal and Classic use significantly different
  layouts and control hierarchies; additional Immersive and Modern choices.
  All styles provide primary playback, scrubbing, close, panels and the
  available PiP/lock/aspect/AirPlay controls, with tools accessible by menu
  where the appearance deliberately hides a traditional toolbar.
- Appearance picker now previews each distinct layout, rather than one
  generic mockup with different colors. The portrait safe-area offset is
  preserved in the non-Signature player.
- Brain no longer uses Brave, search credits or a payment card. Its public
  results combine AniList and Wikipedia, with an in-app Safari browser
  option to run a broader search. The browser page is **not** scraped or
  falsely described as verified full-web research. Search cards identify
  sources. On supported Apple Intelligence devices, an opt-in ephemeral
  local session can summarize the public snippets only.
- Protected on-device Brain chat library and existing Discord playback-only
  presence are preserved. The title label now includes the actual first
  question instead of collapsing unrelated sessions into one generic label.
- See [KINETIQ_M05C_IPHONE_HANDOFF.md](KINETIQ_M05C_IPHONE_HANDOFF.md).

**M05C owner acceptance — Actions Run #220, 21 November 2026:**
All **23/23 iPhone checks PASS**, as reported by the owner: eight distinct
player appearances and persistence (9), transport/PiP/SubStudio/safe-area
behavior (5), Brain public research and chat library (5), and Discord playback
presence with standard four-tab/module regressions (4). This is physical-device
acceptance of the tested M05C features, not proof that every master programme
item was implemented. The owner confirmed the Run #220 build succeeded;
the detailed CI job/test-step status was not independently retrieved.

**M05D — Player Experience polish / SubStudio opacity / Discord + Brain
(source prepared 21 November 2026; Xcode/iPhone verification pending):**

- Add an explicit persisted SubStudio subtitle transparency slider (0–75%
  transparency) for the *app-owned* primary and supplemental caption overlay.
  Restore subtitle layout defaults also restores full visibility. Native system
  PiP subtitles remain iOS-owned and are not falsely promised to obey it.
- Replace the oversized native player tools Menu used by Minimal and other
  redesigned appearances with an actual scrollable, accessible SwiftUI sheet,
  grouping Transport, Player panels and Display/Device actions, including an
  AirPlay route control. Opening it suspends control auto-hide.
- Minimal has direct access to lock/AirPlay/PiP/aspect controls in the header.
  Immersive has a compact five-action island instead of an edge-to-edge wide
  capsule; Modern gets a thinner, separated footer and accurately says
  "NOW PLAYING"; Studio's preview-monitor dock is lighter and more compact.
  Signature stays identical to the previously accepted default.
- Remove the obsolete "Browsing updates disabled" information card from the
  Discord Presence Lab screen; playback-only activity policy and the
  unsupported-personal-account safety disclosure stay unchanged.
- Brain adds opt-in, on-device Apple Intelligence classification of public
  research questions before querying AniList/Wikipedia, with up to 15 AniList
  and 12 relevant Wikipedia source cards plus a separately opened wider-web
  browser search. On-device synthesis can use eight bounded source snippets.
  Actual Google search results are **not** fetched by Kinetiq.
- Brain gains an optional, individually confirmed in-app action pilot for
  opening Compass, the chat library, research settings, and starting a new
  chat. The model has no unrestricted execution or access to other apps;
  broad app-wide action tools are a later M06 permissioned programme.
- See [KINETIQ_M05D_IPHONE_HANDOFF.md](KINETIQ_M05D_IPHONE_HANDOFF.md).

**Ultra-Mega 01 — cumulative M05D and multi-programme source prepared
(22 November 2026; Xcode/iPhone verification pending):** The owner chose fewer,
larger deliveries with increased regression risk and a single cumulative ZIP
handoff. The package includes the entire M05D corrective programme above,
plus selectable missing/next-N/episode-range/retry-only season batches (maximum
60 per preparation), confirmed queue preview, searchable/sortable offline
downloads with bounded bulk retry and copyable redacted failures, confirmed
removal of one offline item, automatic scroll-near-end Compass pagination and
more genuine AniList genre chips/source attribution, and Brain's expanded
confirm-before-open navigation to the four main tabs, library, calendar,
module catalogue and all-source search. Previously implemented season
downloads, background queue, Quality Forge for imported local files and
source-browser auto-pagination have **not been duplicated**. Static unit
contracts are not an iOS build or device acceptance. See
[KINETIQ_ULTRA_MEGA_01_IPHONE_HANDOFF.md](KINETIQ_ULTRA_MEGA_01_IPHONE_HANDOFF.md).

**M05E and later (not implemented yet):** actual live frame-reactive ambilight
sampling with a performance/off toggle; browsing inside Kinetiq with an
app-owned PiP/mini-player; explicit user-confirmed cross-source favorite and
playback-progress transfer after exact title/season/episode matching; granular
broader Brain action tools with per-action permissions; subtitle-speaker
identity when a trustworthy local transcript or supported model can identify
the speaker; full 13-experience visual redesign and more context-aware motion.
Do not mark these complete from an M05A ZIP alone.

Kinetiq will not copy proprietary source code, assets, or private
implementations from other applications.

---

## Current implementation reconciliation — 16 November 2026

### V2 source expansion — 17 November 2026 (NOT YET IMPORTED)

The previously delivered all-in-one **V1 source ZIP has not yet been imported,
committed or iPhone-tested by the owner**. The cumulative V2 full-source tree
keeps all V1 additions and adds the **48-command player Action Finder**, a
reorderable, eight-slot per-device Quick Deck with real capability checks,
optional episode-level **Spoiler Shield** (Off/Unwatched/Strict), Study/Cinema
presets and a stop-at-local-clock player timer. App version remains `0.3.0`;
Discord RPC and the four original tabs are not changed. Details and exact
test gates: `KINETIQ_ALL_IN_ONE_V2_HANDOFF.md`.

Still outstanding from both research blueprints: live synchronized watch
rooms, automatic end-to-end-protected device sync, broad codec/subtitle
coverage, universal scene-level source matching, AI tool permissions and
many advanced playback/UX controls. **No Xcode/IPA build has been certified**
for this expansion. Fixing Actions Run is deferred by owner decision.

### All-in-One Power Center delivery — 17 November 2026

This source release adds grounded Kinetiq Brain tools and an optional
Apple Intelligence multi-turn conversation (iOS 26+ and supported device
configuration only; no cloud model), private
Scene Passport progress and confirmed-link seek suggestions, scene bookmarks,
contextual module-player timeline controls (custom seek step, undo seek, exact
timestamp, bookmark notes and navigation), non-destructive native HEVC Quality
Forge, portable manual Sync Vault, local Viewing Insights, exportable privacy-safe
Travel Vault offline manifests, and shareable Watch
Plans with QR invitations, plus a read-only KinetiqMedia Library Doctor for
unwatched-file counts and bounded exact-duplicate checks. The four tabs and
the original Discord RPC implementation are preserved. See
`ALL_IN_ONE_RELEASE_2026-11-17.md` for code owners, acceptance checks and the
honest distinction between implemented systems and the unfinished research
inventory. Both original research blueprints are shipped in `docs/research/`.

Still open: generative AI for unsupported devices or a consented cloud model;
automatic, protected cross-device cloud sync; synchronized live Watch Rooms/SharePlay;
frame-accurate universal source alignment; expanded media codec engine and the
remaining player/UX capabilities in the masterplan. Physical-device acceptance
and macOS Xcode compilation are required before claiming release readiness.

---

**Baseline:** `Haimiya612/Kinetiq-iOS` commit `b5e832c` (before the season
queue changes in this delivery). This section supersedes the historical
"current focus" and provisional batch statements later in this document;
the 8-repository engineering programme remains a historical research record.

- [x] Four-tab navigation, Home local-library access, module picker, and
  Video/Manga selector exist in SwiftUI. Manga mode still contains placeholder UI.
- [x] Episode download manager, per-episode MP4/HLS queue creation, HLS
  advertised-quality selection, external subtitle sidecars, and offline
  player routing exist in source. **This is an implementation check, not a
  successful offline-device acceptance.**
- [x] Eight-source *catalogue aggregation* exists in the separate
  `Kinetiq-Modules` repository: 152 catalogue entries, 43 video ZIP candidates
  as of its checked-in verification snapshot; five Node catalogue tests pass.
  This does **not** mean 152 installable or functioning modules.
- [ ] Confirm manual MP4/HLS episode download, Airplane Mode, restart,
  cancellation, storage quotas, and subtitle playback on a physical iPhone.
- [ ] Confirm batch season queue preparation, per-episode failure handling,
  valid HLS quality selections, Wi-Fi policy and rate-limit behavior on iPhone.
- [ ] Design and benchmark optional Kinetiq storage-efficient offline media:
  selected source renditions first, then tested HEVC encoding when permitted;
  do not promise lossless dramatic ZIP size reductions.
- [ ] Design a shared media identity linking modules, imported local files,
  downloaded episodes, watch history and metadata without guessing matches.
- [x] Add an initial cross-source search engine with bounded parallel module
  requests, all returned valid title results visible, and a Favorites source
  chooser (Batch 06P1 source implementation; requires iPhone acceptance).
- [ ] Verify four-worker search under slow/failed modules, source-only search,
  cancellation, unfiltered duplicate titles, and Favorites switching on iPhone.

**Duplicate-task ownership rule:** A capability has one implementation owner.
Other roadmap phases may document cross-cutting acceptance criteria, but must
not trigger a second implementation of the same component.

| Repeated or overlapping scope | Canonical owner | What remains distinct |
| --- | --- | --- |
| Phase 1 and Phase 3 Home/navigation/library merge | Phase 1 navigation and Phase 3 library data | User data, collections, and local/module media identity remain Phase 3/06P |
| Phase 2 and Phase 6 quality, subtitles, PiP, player retry | Phase 2 native player | Phase 6 supplies verified remote streams, headers and safe server fallback |
| Phase 4 discovery and 05J/05K/06Q discovery work | Phase 4/06Q | Metadata matching and live all-source results still require tests |
| Phase 5 repository updates and 05L–05O/06S | Phase 5/06S | Publisher signatures, rollback and native runtime security are not proven by catalogue aggregation |
| Phase 10 episode downloads and 06K/06N/06O | Phase 10/06O | Existing manual download code needs offline acceptance; season queue is an extension |
| Phase 11 themes and earlier design batches | Phase 11 | Full-screen layout/theme regressions require separate device checks |
| 07A eight-source catalogue and Phase 7 manga | Separate `Kinetiq-Modules` catalogue (already created) | Phase 7 in this iOS roadmap still means building the reader, not repeating the catalogue merge |

`Kinetiq` (the Kotlin/Quest project) is a separate platform and should not
be counted as iOS phase completion. `VRPQuest` is a fork and not an iOS
implementation deliverable. See `ROADMAP_RECONCILIATION_2026-11-16.md` for
the evidence and remaining acceptance gates.

---

# Phase 1 -- Foundation & Application Architecture

**Goal:** Establish a reliable foundation for the entire application.

## Application

- [x] Create the native iOS application using SwiftUI.
- [x] Establish the main application structure.
- [x] Implement primary tab navigation.
- [x] Establish the initial Kinetiq design language.
- [x] Create the Kinetiq app icon and visual identity.
- [x] Implement appearance selection.
- [x] Implement persistent appearance preferences.
- [x] Implement launch tagline selection.
- [x] Implement the What's New system.
- [x] Show What's New only when unseen release notes exist.
- [x] Pin the What's New continuation action to the bottom of its presentation.

## Development Infrastructure

- [x] Refine the primary navigation around four destinations: Home, Favorites, Downloads, and Settings.
- [x] Merge the local Library experience into Home instead of dedicating a bottom-navigation destination to it.
- [x] Add a source/module picker at the top of Home, below the Dynamic Island and safe-area region.
- [x] Add a Video/Manga mode switch directly below the source picker (manga content remains planned).
- [ ] Keep the navigation architecture extensible for a future fifth destination.

- [x] Configure the GitHub repository.
- [x] Configure GitHub Actions.
- [x] Configure simulator testing.
- [x] Configure unsigned iOS builds.
- [x] Configure unsigned IPA packaging.
- [x] Configure CI artifact uploads.
- [ ] Establish a consistent project-wide logging system.
- [ ] Establish a shared error-reporting architecture.
- [ ] Improve project-wide code organization.
- [ ] Expand automated test coverage.
- [ ] Audit accessibility across all screens.
- [ ] Establish reusable loading, empty, and error states.

**Status:** Foundation established. Architectural cleanup remains ongoing.

---

# Phase 2 -- Playback & Player Experience

**Goal:** Build a reliable, polished native media player before expanding
into remote content and additional media categories.

## Core Playback

- [x] Integrate AVPlayer.
- [x] Implement local video playback.
- [x] Build a full-screen player interface.
- [x] Implement playback controls.
- [x] Implement playback speed selection.
- [x] Implement aspect-ratio controls.
- [x] Implement audio track selection.
- [x] Implement embedded subtitle selection.
- [x] Implement a sleep timer.
- [x] Import videos through Files.
- [x] Import videos through Photos.
- [x] Keep imported video files in the application's local media directory.

## Playback Memory

- [x] Implement persistent playback history.
- [x] Remember the last playback position.
- [x] Automatically resume from saved positions.
- [x] Add Continue Watching to Home.
- [x] Display playback progress indicators.
- [x] Detect completed media.
- [x] Automatically remove completed entries from Continue Watching.
- [x] Preserve playback history after app restarts.
- [x] Limit stored playback history to a bounded number of entries.
- [x] Validate restored history data.

## Queue Management

- [x] Implement persistent playback queues.
- [x] Implement Next and Previous.
- [x] Implement queue selection.
- [x] Implement queue removal.
- [x] Implement queue reordering.
- [x] Implement Play Next.
- [x] Implement Shuffle.
- [x] Implement Repeat Off.
- [x] Implement Repeat All.
- [x] Implement Repeat One.
- [x] Preserve the current queue item when reordering.
- [x] Persist queue state.
- [x] Add a queue panel to the player.
- [x] Handle unavailable queue files.

## Player Experience

- [ ] Generate and cache local video thumbnails for both Library and Home's Continue Watching cards.
- [ ] Persist generated thumbnail files so they survive app restarts and are not regenerated unnecessarily.
- [ ] Associate thumbnails with stable media identifiers and invalidate them when media changes or is removed.
- [ ] Prefer source/module-provided episode artwork for remote media when available.
- [ ] Generate a representative frame from a playable remote stream when source artwork is unavailable and the stream permits it.
- [ ] Provide a consistent artwork fallback for media without a usable thumbnail.
- [ ] Display technical video resolution.
- [ ] Display local file size.
- [ ] Display file format and duration.
- [ ] Implement Picture-in-Picture support.
- [ ] Integrate the native AirPlay route picker.
- [ ] Implement double-tap seeking.
- [ ] Display seek feedback.
- [ ] Implement a playback retry path that replaces failed AVPlayerItems.
- [ ] Provide a way to skip a failed queue item.
- [ ] Add external subtitle file support for SRT and WebVTT.
- [ ] Synchronize external subtitles with the active media item and playback timeline.
- [ ] Combine embedded and external subtitle tracks in one player selection interface.
- [ ] Detect media capabilities from the currently loaded item and its source/module.
- [ ] Show only playback options supported by the current media and source.
- [ ] Detect and expose selectable audio tracks, subtitle tracks, and alternate video tracks when available.
- [ ] Detect available HLS quality variants and provide Auto and manual quality selection when supported.
- [ ] Keep quality selection unavailable for fixed-quality local files and sources without selectable variants.
- [ ] Add automatic Picture-in-Picture activation when the user leaves the app during active playback.
- [ ] Configure the playback audio session and background playback requirements for reliable automatic PiP.
- [ ] Preserve playback and player state when transitioning from the full-screen player into PiP.
- [ ] Render selected external SRT and WebVTT subtitles inside the system PiP video presentation.
- [ ] Respect the player's subtitle setting in PiP: selected subtitles appear, while Off suppresses them.
- [ ] Ensure external subtitle rendering in PiP remains synchronized through seeking, pausing, resuming, and queue changes.
- [ ] Add subtitle appearance customization.
- [ ] Add chapter and timestamp navigation.
- [ ] Add configurable seek intervals.
- [ ] Add playback gesture preferences.
- [ ] Improve playback interruption handling.
- [ ] Add detailed playback diagnostics.
- [ ] Improve playback performance and stability.
- [ ] Test playback on physical devices.
- [ ] Test common containers and codecs.
- [ ] Test high-resolution and high-frame-rate media.
- [ ] Test long-duration playback and memory usage.
- [ ] Test AirPlay and Picture-in-Picture on physical hardware.

**Status:** Core local playback, playback memory, and queue management
are implemented. The advanced player experience remains in progress.

---

# Phase 3 -- Advanced Media Library

**Goal:** Turn the local library into a complete personal media management
system.

## Organization

- [x] Merge the local Library into the Home experience while retaining a dedicated in-Home library destination/view (same implemented navigation as Phase 1).
- [x] Implement the Home source/module picker (same implemented control as Phase 1).
- [x] Implement the Video/Manga mode switch beneath the source picker (same implemented control as Phase 1; no reader yet).
- [ ] Implement media categories.
- [x] Implement the Favorites destination and its saved-media collection.
- [x] Implement favorites for local media and module-provided media (unified title identity remains open).
- [ ] Implement custom collections.
- [ ] Implement playlists for local video.
- [ ] Add sorting options.
- [ ] Add filtering options.
- [ ] Implement library search.
- [ ] Add recently added media.
- [ ] Add recently played media.
- [ ] Add media detail pages.
- [ ] Add bulk selection and actions.
- [ ] Add duplicate media detection.
- [ ] Support multiple import locations.
- [ ] Improve Files and Photos integration.

## Images and Photos

- [ ] Support importing still images from Files.
- [ ] Support importing still images from Photos.
- [ ] Create an image library.
- [ ] Generate image thumbnails.
- [ ] Implement a full-screen image viewer.
- [ ] Support zoom and image scaling.
- [ ] Support image metadata.
- [ ] Add image collections.
- [ ] Add image favorites.

## Storage

- [ ] Display local library storage usage.
- [ ] Add cache management.
- [ ] Add storage cleanup tools.
- [ ] Detect missing files.
- [ ] Detect inaccessible files.
- [ ] Add import progress.
- [ ] Improve large-file import reliability.
- [ ] Add safe cancellation for long-running imports.

---

# Phase 4 -- Discovery & Content Catalogue

**Goal:** Build a unified discovery experience for different types of media.

## Discovery

- [ ] Implement the Discover interface.
- [ ] Add featured content sections.
- [ ] Add trending content sections.
- [ ] Implement cross-category search.
- [ ] Create media detail pages.
- [ ] Support movies and television series.
- [ ] Support seasons and episodes.
- [ ] Implement watchlists.
- [ ] Add recently updated content.
- [ ] Integrate metadata providers.
- [ ] Implement recommendations.
- [ ] Connect discovery results to playback and reading.

## Catalogue Architecture

- [ ] Define a common media-item model.
- [ ] Define metadata-provider interfaces.
- [ ] Define artwork-provider interfaces.
- [ ] Implement metadata caching.
- [ ] Implement image caching.
- [ ] Handle missing metadata gracefully.
- [ ] Support multiple metadata providers.
- [ ] Avoid coupling catalogue data to a specific source module.

---

# Phase 5 -- Kinetiq Module Engine

**Goal:** Build a secure, extensible module ecosystem.

This phase must be researched and designed before implementation.
The Synthetiq public module documentation provides a useful reference for
module packaging, content types, runtime contracts, and source resolution.

Kinetiq should not become dependent on another application's private
implementation. The goal is to support a documented, independently
implemented adapter architecture.

## Repository Management

- [ ] Implement repository management.
- [ ] Support adding external repositories.
- [ ] Parse repository indexes.
- [ ] Parse repository manifests.
- [ ] Validate repository URLs.
- [ ] Build a module catalogue.
- [ ] Display module descriptions.
- [ ] Display module versions.
- [ ] Display module changelogs.
- [ ] Support default repositories.
- [ ] Support private repositories.
- [ ] Handle unavailable repositories.
- [ ] Cache repository metadata.

## Package Format

- [ ] Define the Kinetiq module package format.
- [ ] Define a versioned JSON manifest.
- [ ] Define package identity and version rules.
- [ ] Define module entry points.
- [ ] Define module dependencies.
- [ ] Define supported content types.
- [ ] Define package size limits.
- [ ] Define runtime resource limits.
- [ ] Define module compatibility rules.
- [ ] Publish a module creation guide.
- [ ] Publish example modules.
- [ ] Publish a module validation tool.

## Content Types

- [ ] Video modules.
- [ ] Image modules.
- [ ] Text and novel modules.
- [ ] Music modules.
- [ ] Live-stream modules.
- [ ] Define common content models.
- [ ] Define content-specific extraction interfaces.

## Runtime

- [ ] Research JavaScript runtime options.
- [ ] Define the host-to-module API.
- [ ] Define request and response models.
- [ ] Define networking permissions.
- [ ] Define timeout limits.
- [ ] Define response-size limits.
- [ ] Define concurrency limits.
- [ ] Define memory limits.
- [ ] Define cancellation behavior.
- [ ] Implement runtime isolation.
- [ ] Prevent modules from accessing unrelated application data.
- [ ] Implement runtime diagnostics.
- [ ] Implement module crash recovery.

## Source Resolution

- [ ] Define search handlers.
- [ ] Define detail handlers.
- [ ] Define episode handlers.
- [ ] Define stream-resolution handlers.
- [ ] Define chapter handlers.
- [ ] Define image extraction handlers.
- [ ] Define text extraction handlers.
- [ ] Define source-specific configuration.
- [ ] Define request-header handling.
- [ ] Define redirect handling.
- [ ] Define stream validation.
- [ ] Keep playback inside Kinetiq's native playback engine.

## Installation and Management

- [ ] Implement module installation.
- [ ] Implement module uninstallation.
- [ ] Implement module updates.
- [ ] Add version management.
- [ ] Implement compatibility checks.
- [ ] Handle dependencies.
- [ ] Display installation progress.
- [ ] Display update progress.
- [ ] Maintain installation history.
- [ ] Implement package rollback.

## Security

- [ ] Implement SHA-256 package verification.
- [ ] Implement signature verification where supported.
- [ ] Establish repository trust management.
- [ ] Define module permissions.
- [ ] Define module capabilities.
- [ ] Restrict file-system access.
- [ ] Restrict sensitive application APIs.
- [ ] Protect user credentials.
- [ ] Prevent credential exfiltration.
- [ ] Validate all module responses.
- [ ] Audit the runtime sandbox.
- [ ] Document security limitations.

## Synthetiq Compatibility Research

Public Synthetiq module documentation describes:

- A ZIP-based package.
- A JSON manifest.
- A JavaScript entry point.
- A versioned module contract.
- Video, image, and text content types.
- Search and detail extraction handlers.
- Episode and stream extraction for video.
- Chapter and image extraction for image content.
- Chapter and text extraction for text content.
- Runtime capability limits.
- A repository index that references downloadable packages.

Research tasks:

- [ ] Obtain and inspect the complete public technical contract.
- [ ] Identify the exact manifest requirements.
- [ ] Identify runtime behavior and supported JavaScript APIs.
- [ ] Identify networking behavior.
- [ ] Identify response and error conventions.
- [ ] Identify package validation rules.
- [ ] Build a compatibility matrix.
- [ ] Implement a compatibility adapter where technically possible.
- [ ] Test compatible modules individually.
- [ ] Document unsupported functionality.
- [ ] Avoid claiming compatibility until real runtime tests pass.

**Important:** A compatible manifest is not sufficient to establish runtime
compatibility. Search results, details, and episode extraction are not proof
that a resolved stream can actually play.

Compatibility with third-party modules depends on documented runtime
requirements, technical compatibility, signatures, and applicable
permissions. Kinetiq will not bypass security checks or redistribute
packages without authorization.

---

# Phase 6 -- Streaming Engine

**Goal:** Connect external content sources to Kinetiq's native playback engine.

## Stream Support

- [ ] Implement HTTP streaming.
- [ ] Support HLS.
- [ ] Support direct MP4 playback.
- [ ] Support supported remote media formats.
- [ ] Implement adaptive streaming quality.
- [ ] Add manual quality selection.
- [ ] Display available stream qualities.
- [ ] Support external subtitle sources.
- [ ] Support required request headers.
- [ ] Implement secure session handling.
- [ ] Implement stream validation.
- [ ] Add server selection.
- [ ] Implement playback failover.
- [ ] Improve network error recovery.
- [ ] Add caching where appropriate.
- [ ] Implement playback diagnostics.

## Playback Integration

- [ ] Connect module resolution to AVPlayer.
- [ ] Keep module networking separate from the player UI.
- [ ] Support stream metadata.
- [ ] Support audio-track metadata.
- [ ] Support subtitle metadata.
- [ ] Support episode navigation.
- [ ] Support source switching.
- [ ] Preserve playback history across source changes.
- [ ] Preserve queue behavior for remote streams.

**Architecture principle:** Modules resolve content. Kinetiq validates,
loads, and plays it.

---

# Phase 7 -- Manga & Image Reader

**Goal:** Introduce a complete reading experience.

## Library and Discovery

- [ ] Create a dedicated manga library.
- [ ] Integrate manga discovery.
- [ ] Implement manga detail pages.
- [ ] Support chapters.
- [ ] Display reading progress.
- [ ] Add favorites.
- [ ] Add reading lists.
- [ ] Add recently read content.

## Reader

- [ ] Build a dedicated image reader.
- [ ] Support vertical scrolling.
- [ ] Support horizontal page navigation.
- [ ] Implement right-to-left reading.
- [ ] Add zoom and image scaling.
- [ ] Implement page navigation.
- [ ] Remember reading position.
- [ ] Add bookmarks.
- [ ] Support offline reading.
- [ ] Add image preloading.
- [ ] Add reading preferences.
- [ ] Integrate compatible image modules.

## Text Reading

- [ ] Build a text and novel reader.
- [ ] Support chapter navigation.
- [ ] Remember reading position.
- [ ] Add typography preferences.
- [ ] Add themes.
- [ ] Add bookmarks.
- [ ] Add reading progress.

---

# Phase 8 -- Music Experience

**Goal:** Expand Kinetiq into a complete music platform.

- [ ] Build a music library.
- [ ] Support artists and albums.
- [ ] Retrieve music metadata.
- [ ] Generate album artwork.
- [ ] Implement playback queues.
- [ ] Support playlists.
- [ ] Add shuffle and repeat.
- [ ] Support background audio.
- [ ] Integrate iOS Now Playing.
- [ ] Support Lock Screen controls.
- [ ] Support audio output routing.
- [ ] Remember playback history.
- [ ] Integrate compatible music modules.

---

# Phase 9 -- Personal Media Servers & Living Room Experience

**Goal:** Allow users to access their personal media libraries remotely
and use Kinetiq across their Apple devices.

## Server Management

- [ ] Implement server management.
- [ ] Support server authentication.
- [ ] Browse remote media libraries.
- [ ] Support remote playback.
- [ ] Retrieve remote metadata.
- [ ] Display server connection status.
- [ ] Investigate supported discovery protocols.
- [ ] Securely store server credentials.
- [ ] Support standard media server protocols.
- [ ] Implement connection diagnostics.
- [ ] Handle unavailable servers.
- [ ] Support multiple server profiles.

## Apple TV

- [ ] Research a dedicated tvOS target.
- [ ] Design a remote-first interface.
- [ ] Implement a TV library.
- [ ] Implement TV playback.
- [ ] Implement favorites and history.
- [ ] Implement playback progress.
- [ ] Design secure device pairing.
- [ ] Implement device-to-device transfer.
- [ ] Support transferring favorites and playback progress.
- [ ] Test local network transfer.
- [ ] Test remote-control navigation.

---

# Phase 10 -- Offline, Downloads & Synchronization

**Goal:** Make media accessible across different network conditions
and devices.

## Downloads

- [x] Add Downloads as a primary bottom-navigation destination.
- [x] Implement a download manager (source implementation; on-device verification pending).
- [x] Support download queues (source implementation; on-device verification pending).
- [x] Display download progress (source implementation; on-device verification pending).
- [x] Support pausing downloads (source implementation; on-device verification pending).
- [x] Support resuming downloads (source implementation; on-device verification pending).
- [x] Support cancelling downloads (source implementation; on-device verification pending).
- [ ] Resume interrupted downloads.
- [x] Validate downloaded files (MP4/partial-file and HLS package checks exist; real-media QA pending).
- [x] Display download sizes (recorded completed bytes).
- [x] Add storage management (quota controls and deletion; actual quota enforcement under pressure needs device QA).
- [ ] Support offline playback.

## Synchronization

- [ ] Define a synchronization model.
- [ ] Synchronize playback history.
- [ ] Synchronize favorites.
- [ ] Synchronize library information.
- [ ] Investigate iCloud synchronization.
- [ ] Handle synchronization conflicts.
- [ ] Support multiple devices.
- [ ] Implement backup and restore.
- [ ] Define account requirements.
- [ ] Keep local-only mode available.
- [ ] Make cloud functionality optional.

---

# Phase 11 -- Personalization & Advanced Settings

**Goal:** Give users control over their Kinetiq experience.

- [ ] Add customizable Home sections.
- [ ] Implement theme selection.
- [ ] Add accent color customization.
- [ ] Add playback preferences.
- [ ] Add subtitle preferences.
- [ ] Add language preferences.
- [ ] Allow default quality selection.
- [ ] Allow default module selection.
- [ ] Add privacy settings.
- [ ] Add storage settings.
- [ ] Add diagnostic settings.
- [ ] Add cache preferences.
- [ ] Add accessibility preferences.
- [ ] Add configurable player gestures.
- [ ] Add configurable seek intervals.
- [ ] Add library layout preferences.

---

# Phase 12 -- Release, Testing & Optimization

**Goal:** Prepare Kinetiq for a stable and reliable release.

## Testing

- [ ] Expand unit tests.
- [ ] Add integration tests.
- [ ] Add UI tests.
- [ ] Test module installation.
- [ ] Test module updates.
- [ ] Test module compatibility.
- [ ] Test playback on physical devices.
- [ ] Test different media formats.
- [ ] Test network interruptions.
- [ ] Test offline functionality.
- [ ] Test synchronization.
- [ ] Test AirPlay.
- [ ] Test Picture-in-Picture.
- [ ] Test accessibility.
- [ ] Test long-duration playback.

## Optimization

- [ ] Improve startup performance.
- [ ] Optimize memory usage.
- [ ] Improve battery efficiency.
- [ ] Optimize image loading.
- [ ] Optimize video loading.
- [ ] Audit application security.
- [ ] Review accessibility.
- [ ] Improve error reporting.
- [ ] Profile scrolling performance.
- [ ] Profile playback performance.
- [ ] Test cache eviction.

## Release

- [ ] Establish release versioning.
- [ ] Finalize the update log system.
- [ ] Prepare release documentation.
- [ ] Establish release channels.
- [ ] Complete final quality assurance.
- [ ] Prepare store assets.
- [ ] Complete final privacy review.
- [ ] Complete final security review.

---

# Current Development Status


<!-- KINETIQ_8_REPO_STATUS_BEGIN -->

**Research status (8 November 2026):** The eight-repository audit informed
new Batch 05I–05O engineering gates across existing Phases 5 and 6, with
Phase 7 reserved for manga. The checked-in app at
`4a74bbe73ac59d0e85b6bdaadd3e0faadb32be6b` supports much of the V3/V4
video runtime, but **does not yet have the separately prepared 0.4.0 discovery
candidate merged**. `Kinetiq-Modules` supplies 43 extracted current modules and
38 matching backup folders. Do not treat submitted ZIP files, static Swift parsing,
source-site resolution or anecdotal AniWorld success as a full CI/device pass.
See **Eight-Repository Integration Programme** below for the new detailed plan.

<!-- KINETIQ_8_REPO_STATUS_END -->

**Current focus:** Module reliability, source discovery and secure imports (Batch 05I physical-device baseline; unmerged 05J discovery/fixture candidate; 05K–05O hardening). Earlier Phase 2 and 11 verification requirements remain open.

**Earlier 03G baseline:** `d065edd9f23347f9f37bbdbb6e9d185909a2ab5c` on `main`,
inspected on 7 November 2026. The implementation has advanced beyond the older
phase checklist. An unchecked task remains planned or awaiting its required
verification; source-code presence alone does not certify completion.

The inspected baseline contains source code for:

- Four bottom destinations: Home, Favorites, Downloads, and Settings.
- Local Library access within Home, the source picker, and Video/Manga mode controls.
- Existing local playback, queue, import, thumbnail, and subtitle systems.
- Batch 01: module compatibility adapters and a player using the local player's visual design.
- Batch 02: stream/server selection, diagnostics, and recovery paths.
- Batch 03A: source-specific anime Favorites and Recent Episodes.
- Batch 03B: global anime Favorites and remote Continue Watching.
- Batch 03C: anime discovery controls and shared artwork caching.
- Batch 03D: source-specific episode/language progress, watched state, and continuation controls.
- Batch 03E: optional module SRT/WebVTT metadata, selection and in-app rendering.
- Batch 03F: HLS quality preferences, 20 quality test cases and the restored 18
  subtitle test cases. All five repository files match the 03F delivery.

These observations describe source code, not a fresh build or device acceptance
result. Manga reading, downloads, cloud synchronization, metadata providers, and
all other unchecked requirements retain their places in the roadmap.

## Phase progression and verification gates

Batch numbers identify deliveries, not completed roadmap phases. Work follows the
phase dependencies below; overlapping foundations (such as Phase 6 streaming for
Phase 2 playback) can be developed together. Before starting each batch, inspect
the latest code and the earlier phases' unchecked tasks. Distinguish missing code
from implemented code that still needs verification, so features are not rebuilt
or silently skipped. Add discovered gaps to their owning phase and retain every
existing requirement.

| Phase | Next implementation or verification gate |
| --- | --- |
| 1 — Foundation | Verify the four-tab/source navigation, shared states and project configuration; track accessibility and architecture cleanup. |
| 2 — Playback | Finish and verify quality controls, subtitle preferences, automatic PiP, external PiP subtitles, interruptions and gestures. |
| 3 — Library | Audit existing Favorites/search/sorting first, then address remaining collections, playlists, bulk actions, images and storage tools. |
| 4 — Discovery | Verify anime discovery before expanding common catalogue models, movies/series, metadata and recommendations. |
| 5 — Modules | Test actual source contracts and playback; close compatibility, lifecycle, diagnostics, trust and additional-content-type gaps. |
| 6 — Streaming | Verify real HLS/MP4 playback, quality preferences, headers, subtitles, failover and history; distinguish server choices from quality choices. |
| 7 — Manga/Reader | Begin after the relevant image-module contract and discovery path are understood; deliver chapters, reader and reading progress incrementally. |
| 8 — Music | Build on verified audio/background playback and library foundations. |
| 9 — Servers/TV | Add protocol/authentication and remote-library foundations before device-transfer and tvOS expansion. |
| 10 — Downloads/Sync | Implement real queues/storage/offline playback before optional synchronization and conflict handling. |
| 11 — Personalization | Deliver preferences alongside the features they control; retain a later audit of all remaining settings. |
| 12 — Stabilization/Release | Test throughout development; defer full Actions debugging as requested, then require build/device/compatibility evidence before release. |

Batch 03F is on `main`. Batch 03G adds subtitle appearance and language preferences.
Batch 03H is planned for automatic PiP and background playback, subject to the
latest code audit. External subtitles inside system PiP require a separate
rendering investigation. Follow with a stabilization checkpoint and an audit of
remaining Phase 3–6 gaps before committing to a manga batch number. No later
phase or previously planned feature is removed by this sequence.

A phase is not complete merely because its replacement files were delivered.
Applicable exit evidence includes Swift compilation, executed regression tests,
real source/device acceptance and documented remaining limitations.

## Batch 03D -- Episode Progress and Continue Watching

**Implementation status:** Replacement source prepared; iOS validation pending.

Scope is based on two gaps in the inspected 03C baseline: remote history kept
only one episode/language position per title, and completed episodes could stay
in Continue Watching.

- Keep independent episode progress per source, anime, episode, and Sub/Dub language.
- Migrate the existing saved collection without resetting Favorites or its latest
  valid playback position. Earlier positions already overwritten by 03B cannot
  be reconstructed.
- Record watched state at the existing 97% completion threshold or a real end event.
- Offer per-language Mark Watched / Mark Unwatched actions in anime details.
- Show episode progress, watched counts, episode-number search, and watched filters.
- Resume an available unfinished episode, otherwise offer the first unwatched
  playable episode in the source's own order.
- Hide finished episodes from Continue Watching. Hiding a card or removing a
  Recent Episodes entry retains its underlying episode progress and artwork.
- Preserve same-language position during server recovery; use independent saved
  progress when changing Sub/Dub.
- Save progress on pause, completed seeking, leaving the active app, handoff, and close.

The existing collection remains bounded to 400 titles; episode history is bounded
to 8,000 records across retained titles, with older records pruned first. Watched
marks remain until explicitly reset or removed by those storage limits. Replaying
a watched episode does not silently mark it unwatched.

Validation required before closing the relevant roadmap tasks:

- [ ] Run the added migration, persistence, completion, and continuation XCTest cases.
- [ ] Compile and link the full app with the project's Xcode configuration.
- [ ] Exercise Sub/Dub switching, episode changes, server recovery, and app restarts on iPhone.
- [ ] Verify details layout, scrolling, accessibility, and the unchanged player controls on iPhone.
- [ ] Recheck real module search → details → episode → stream → playback.

Full GitHub Actions build debugging is temporarily deferred to stabilization.
Local Swift syntax parsing and source-consistency checks are recorded in
`docs/BATCH_03D.md`. They do not replace Swift type checking, simulator tests,
module compatibility tests, or physical-device playback verification.


## Batch 03E -- Module Subtitle Tracks

**Implementation status:** Replacement source prepared; compilation, XCTest, and
physical-device validation pending.

The 03D module player exposes embedded AVPlayer subtitle tracks, but its stream
model does not retain external subtitle descriptors. This batch adds optional
source subtitle metadata and in-app SRT/WebVTT rendering to the existing player.

- Decode supported `subtitles`, `tracks`, and `captions` metadata without changing
  the existing direct URL, flat label/URL, or alternative-server stream inputs.
- Display embedded and source subtitles in the existing Subtitles panel with Off,
  loading state, sanitized errors, and retry.
- Fetch only the chosen subtitle file; bound body size and cue count, restrict
  credential forwarding, cancel superseded requests, and keep subtitle URLs in memory.
- Follow AVPlayer time through seeking, pausing, rate changes, and episode/server
  transitions; clear the previous stream's cues before loading new ones.
- Retain an external language choice within the current player session when the
  new stream supplies a matching track. Off stays Off through stream transitions.
- Preserve the existing local subtitle implementation, player controls, four tabs,
  source identities, Favorites, and Batch 03D playback history.

External subtitle metadata is an optional Kinetiq extension: the retrieved public
Synthetiq guide does not define these fields. Availability depends on actual module
output. This batch does not manufacture subtitle URLs or modify source modules.
The in-app text overlay does not render in system PiP or remote AirPlay video.
Native PiP subtitle rendering, subtitle appearance customization, timing offsets,
ASS/SSA/TTML, and broader format support remain separate future work.

- [ ] Execute the new `ModuleRemoteSubtitleTests` cases in the existing test target.
- [ ] Validate HTTPS downloads, redirects, cancellation, and provider headers with real subtitle sources.
- [ ] Test selection, Off, backwards seeking, overlapping cues, episode transitions, and server recovery on iPhone.
- [ ] Confirm no regression to embedded subtitles, local subtitles, playback history, or existing player controls.

See `docs/BATCH_03E.md` for the optional metadata schema, verification limits, and
acceptance checklist. All earlier roadmap requirements remain in place.


## Batch 03F -- HLS Quality Preferences

**Owning phases:** Phase 2 (Playback) and Phase 6 (Streaming).
**Implementation status:** Replacement source prepared; Xcode, XCTest and device
validation pending. This does not close the manual-quality roadmap tasks.

- Discover the active AVURLAsset's native HLS variants asynchronously, without
  rewriting playlists or introducing a separate source-networking path.
- Add Auto and advertised resolution preferences to the existing Playback panel.
  Label manual choices “Up to …”; Apple treats these as preferences, not strict
  resolution locks. Show current presentation dimensions separately.
- Group equal resolutions, display known peak bitrates, and omit manual choices
  for empty/single-resolution ladders. Unknown peaks do not become invented caps.
- Apply preferences to the current player item without seeking or replacing it.
  Reset to Auto on episode/server changes; persistent defaults remain Phase 11.
- Bound metadata processing and detection UI wait time; ignore stale results after
  handoff/close and offer retry without treating metadata failure as playback failure.
- Restore the 18 missing 03E subtitle tests and add 20 quality regression cases.
  None have been executed in the current environment.

Discovered follow-up gaps are retained explicitly:

- [ ] Validate preferred versus observed HLS quality under low bandwidth and buffered playback on iPhone.
- [ ] Investigate exact variant locking without losing alternate audio, subtitles, live behavior or source credentials.
- [ ] Support useful quality choices for bitrate-only ladders without resolution metadata.
- [ ] Assess codec, HDR and frame-rate capability reporting without claiming every advertised variant is playable.
- [ ] Validate quality discovery cancellation, timeout, retry and stale-result handling with AVFoundation.
- [ ] Execute the restored 03E tests and the new 03F quality tests in the existing test target.

See `docs/BATCH_03F.md` for the implementation boundaries and acceptance steps.

## Batch 03G — Subtitle Preferences

Phases 2 and 11 share this batch. The source is prepared for Xcode and device verification.
Settings → Playback → Subtitles contains the saved language, text size, colour, background
and a preview. The local and module players use the saved language for available tracks.
The module player can also match captions supplied by a source. Its Sub/Dub audio stream
choice remains a separate control.

Automatic uses the system's embedded selection. Off disables optional tracks. An exact
language tag takes priority over a compatible primary language. Equal matches prefer
embedded captions. An in-player choice takes priority for the session, and “Use saved
subtitle default” resumes automatic matching.

Appearance applies to Kinetiq's source captions and native WebVTT text style rules.
Other native formats use the system renderer. See `docs/BATCH_03G.md` for acceptance steps.

- [ ] Run the preference XCTest cases and verify persistence after a full app relaunch.
- [ ] Test exact, regional and missing language matches, manual overrides and required native tracks on iPhone.
- [ ] Check source SRT/WebVTT and embedded WebVTT appearance, system accessibility settings, queue changes and server recovery.
- [ ] Connect the existing local SRT/WebVTT import and saved file-selection helpers to the local player's Subtitles panel.

---

<!-- KINETIQ_8_REPO_ROADMAP_2026_11_08_BEGIN -->

# Eight-Repository Integration Programme -- November 2026

**Research checkpoint:** 8 November 2026. **Scope:** Phases 2, 4, 5, 6, 7, 8, 10, 11 and 12.
**Kinetiq reference:** [`main` at `4a74bbe73ac59d0e85b6bdaadd3e0faadb32be6b`](https://github.com/Haimiya612/Kinetiq-iOS/tree/4a74bbe73ac59d0e85b6bdaadd3e0faadb32be6b).
**Principle:** The original twelve phases and all previous unchecked tasks remain in force. This section adds engineering detail and acceptance gates; it does not override or silently complete earlier work.

## Decision record and verification status

The audit compared eight GitHub repositories, repository manifests/indexes, selected full source files and relevant tests/docs. It was **not** an exhaustive line-by-line audit of every file, a cryptographic certification, a live-website availability guarantee or an iPhone playback pass. Do not label those activities complete until their evidence exists.

- **Preserve the working native video path.** Kinetiq already has JavaScriptCore, `fetchv2`, timed calls, cookies, redirects, stream-header parsing, native AVPlayer, quality preferences, subtitles and server-health history. **AniWorld has reportedly begun playing on the user's device**, which is encouraging anecdotal evidence, not a reproducible regression certificate. Never discard the player/runtime to implement another module format.
- **Correct the discovery contract.** Synthetiq One, Synthetiq Anime, Synthetiq Flux and AniWorld expose optional `discoveryHome()` and `discoveryFeed(feedId, page)`. Source-provided Home sections are distinct from `searchResults` and must not be fabricated from genre suggestions.
- **Separate distribution formats.** Player `repository.json` + ZIP + local `module.json`/`index.js`, Manga Sources `index.json` + loose manifests/entry scripts, AROKI declarative signed connector indexes and AnyGo source JSON are *different contracts*. No importer should guess one format from another.
- **Separate integrity from authenticity.** A valid package SHA-256 and manual user approval do not authenticate a publisher. Signed catalogs require known, independently pinned public keys and exact canonical-message verification; unsigned community catalogs must remain visibly separate.
- **Report the evidence level.** Distinguish `CONTRACT_PASS`, `FIXTURE_PASS`, `LIVE_NODE_PASS`, `IOS_RUNTIME_PASS`, `PARTIAL` and `FAIL`. Successful search, 200 HTTP, returned stream URL, playable segment and physical iPhone playback are **not interchangeable**.
- **Maintain independent Kinetiq identity and user data.** Preserve source-provided module names, IDs, stable source family identity, favorites, watched progress and local queue. Never silently reset user data, relabel a language or switch source/provider because a stream failed.

### Audit inventory (not a live provider-availability claim)

| Reference | Observed snapshot | Engineering application |
| --- | --- | --- |
| [kas021/Synthetiq-Modules](https://github.com/kas021/Synthetiq-Modules) | 38 advertised modules (31 video, 6 image, 1 music); signed production index | Production versions, ZIP package integrity, quality/release rules |
| [kas021/Module-Testing-PL](https://github.com/kas021/Module-Testing-PL) | 45 advertised (38 video, 6 image, 1 music); unsigned test index with mixed per-module signatures | ECDSA verification, release-revision binding, imports, fallback/artwork testing |
| [Synthetiq-HQ/synthetiq-manga-sources](https://github.com/Synthetiq-HQ/synthetiq-manga-sources) | 47 entries: 36 page-image, 4 text, 3 publication, 4 audio | Loose-file importer, reader contracts, `pagev2`, certification |
| [kas021/AROKI-Connectors](https://github.com/kas021/AROKI-Connectors) | 11 video connector index entries | Sandboxed declarative operation descriptors, immutable releases |
| [kas021/Testing-Modules-AR](https://github.com/kas021/Testing-Modules-AR) | 4 experimental connector index entries | AniWorld Home regression, Flux/Anime qualification |
| [kas021/AnyGo-Sources](https://github.com/kas021/AnyGo-Sources) | 1 Synthetiq One source | Small typed API resolver and episode artwork templates |
| [kas021/Testing-Modules-1-2-3-4](https://github.com/kas021/Testing-Modules-1-2-3-4) | 2 unsigned FRAnime test modules | Flat ZIP/bundle build rules, IDs, archive safety and redirect fixtures |
| [Haimiya612/Kinetiq-Modules](https://github.com/Haimiya612/Kinetiq-Modules) | 43 current module folders and 38 backup folders; 38 backup/current matches byte-identical | Exact V3/V4 JavaScript and manifest regression fixtures |

**Archive preservation:** Five current extracted module IDs not present in the production index snapshot are `ev01-v1`, `latanime-v1`, `stcine-v1`, `synthetiq-movies-v1` and `yastream-v1`. Retain them as historical fixtures, *not* as presumed current production offers. Extracted-vs-catalog version examples: Flux 1.0.3-beta.5 vs TEST beta.8; Shahiid 2.1.2 vs production 2.1.3-beta.3; AniPM beta.4 vs TEST beta.5; AniKoto beta.2 vs TEST beta.3. The extracted Flux manifest has conflicting `moduleVersion` beta.5 and `version` beta.4, which needs a validation warning. Do not mutate historical packages merely to make versions match.

## Release train: 05I–05O (Phases 5 and 6 with supporting Phases 2, 4, 11, 12)

**Priority:** P0 = correctness / regressions / device blocking; P1 = security and user-facing integration; P2 = lifecycle and quality. Batches are engineering deliveries, **not** phase-completion certificates. Batch labels refer to this integration train even when existing work is shared between batches.

### Batch 05I -- Physical-device video baseline (P0)

**Status: [ ] Device evidence pending.** AniWorld intermittently working is a valuable test case. Current source playback already handles a number of redirect, cookie and stream alternatives, but results are provider- and device-dependent.

- [ ] Record source ID, installed version, package hash, source type and attempted route (without logging signed URLs, headers, tokens or cookies).
- [ ] On iPhone, test Synthetiq One, Anime, Flux and AniWorld: search → details → episodes → stream resolution → AVPlayer ready → at least 30 seconds playback → seek → audio/subtitle/quality → resume.
- [ ] Test HLS master/variant/media playlist, key and segment request classes, including `Referer`, `Origin`, user agent, cookies and cross-host redirects.
- [ ] Confirm a previously working AniWorld episode still plays before and after the next patch; record one passing and one failing test case if available.
- [ ] Re-test cold start, 403, 429, empty response, timeout, alternate server and repeated retry; never consider returned HTTP 200 sufficient.
- [ ] Preserve the 05I log/result as a sanitized regression baseline, identifying `RESOLVED`, `MEDIA_BYTES_OK`, `AVPLAYER_READY`, `ADVANCING`, `SEEK_OK`, `AUDIO_OK`, `CAPTION_VISIBLE` separately.

**Exit:** Physical-device pass/fail report with exact installed module versions and an explicit header/redirect diagnosis; no unverified claim of full provider certification.

### Batch 05J -- Contract and regression fixture suite (P0)

**Status: [ ] Unmerged delivery candidate / Xcode execution pending.** A separate Kinetiq 0.4.0/05J ZIP was prepared on 8 Nov 2026 with discovery code and six proposed tests. This is not proven merged into `main` or compiled; do not check it off simply because a ZIP exists. The earlier research plan called discovery 05K; that functionality is now included in the combined 05J candidate, with 05K retained for integration hardening.

- [ ] Build sanitized, deterministic input/output fixtures from representative *authorized* extracted V3/V4 modules; preserve original identities and maintain a fixture provenance manifest with SHA, version and relevant handler.
- [ ] Test `searchResults`, `extractDetails`, `extractEpisodes`, `extractStreamUrl` and optional `discoveryHome` / `discoveryFeed` with true provider response shapes.
- [ ] Test source-specific `href`/ID behavior; nested `streams`, `servers`, `qualities`, HLS vs MP4 hints, per-variant headers, subtitles, empty/error objects, duplicates and malformed URLs.
- [ ] Test `fetchv2` methods, `followRedirects: false`, bounded `maxBytesHint`, binary response bytes, 3xx `Location`, case-insensitive headers, timers, 403/429/cold starts and oversized bodies.
- [ ] Test ZIP root layout (`module.json` and `index.js`), SHA-256, identity, version mismatches, incomplete manifests, caps, unsafe paths and unsupported contract revisions.
- [ ] Run test fixtures in GitHub Actions without depending on real provider uptime, then compare live behavior separately with 05I.

**Exit:** Green XCTest suite on a specified commit/Xcode version, with sanitized fixture sources and explicit known gaps. Parsing a Swift file is not an executed test.

### Batch 05K -- Real source Home and discovery hardening (P1)

**Status: [ ] Implementation candidate exists in 0.4.0 ZIP; merge, build and on-device validation pending.** Keep the already-prepared optional Home implementation, then verify the full app route.

- [ ] Call `discoveryHome()` only if exported; decode real `sections`, `id`, `title`, `style`, `items` and `viewAll` descriptors with bounds.
- [ ] Call `discoveryFeed(feedId, page)` from source-advertised links; support `hasMore` and safe pagination without guessed page counts.
- [ ] Support `href`/ID media identity, poster fallbacks, module-supplied FAST/cached flags and source-provided metadata without renaming or inventing rankings.
- [ ] Make discovery errors and absent optional handlers fall back to existing search/favorites/Continue Watching, not an empty or crashing Home.
- [ ] Add per-source stale-response cancellation, refresh, pagination deduplication and separate loading/error/empty states.
- [ ] Confirm AniWorld Home is not confused with a successful search; test Synthetiq One, Anime and Flux separately.

**Exit:** On-device Home → details → episodes → playback for at least one real catalog item per available test source, plus passing fixtures and no regression to local Home.

### Batch 05L -- Publisher identity, signing and provenance (P1, security gate)

**Status: [ ] Planned.** Current Kinetiq package hashing is **not** publisher verification.

- [ ] Create typed repository trust states: trusted verified publisher, community manually trusted, invalid signature, retired, revoked and incompatible.
- [ ] Verify production repository and package descriptors with independent trusted P-256 public-key pins; use CryptoKit SHA-256/ECDSA raw 64-byte (`r || s`) signatures and exact canonical newline-field order **only** for the appropriate schema.
- [ ] Verify signed revision (`publishedAtMs`), repository ID, package path, checksum, module ID/family/number and version; reject malformed Base64, duplicate identities and tampered revisions.
- [ ] Keep TEST public keys separate from production trust; do not promote the public example/test keys to production authority.
- [ ] Permit explicitly confirmed unsigned community sources where policy allows without silently downgrading a previously trusted signed installation.
- [ ] Keep separately signed native subtitle providers and artwork metadata separate from module trust; never infer that one signature authenticates another asset class.
- [ ] Show the publisher, source URL, installed SHA, version, advertised version and trust reason in management UI.

**Exit:** Tamper tests cover signed index, signature bytes, revision, package bytes, mismatched owner and trust downgrade; only verified keys receive a verified badge.

### Batch 05M -- Network isolation and HLS transport (P1, security/reliability gate)

**Status: [ ] Planned; preserve AniWorld's working transport during changes.** The undocumented AVFoundation HTTP header-field option is only best-effort and does not guarantee headers on child HLS requests.

- [ ] Enforce HTTPS and a per-module host allowlist on initial requests and **every redirect**, including refreshed DNS/public-address checks and rejection of local, loopback, link-local, private and credentials-in-URL targets.
- [ ] Restrict forbidden request headers; do not leak source credentials or cookies to unrelated hosts, to UI diagnostics or to persistent cache keys.
- [ ] Keep bounded response bytes, deadlines, concurrency, host cooldown, cancellation and retry handling; distinguish 403, 429, redirects, source-side empty data and binary/media errors.
- [ ] Evaluate a safe native HLS transport solution for header-dependent child requests, without claiming undocumented AVURLAsset options guarantee success.
- [ ] Validate media bytes rather than suffix alone when required; distinguish HLS playlists, TS/fMP4 segments, encryption keys and direct MP4 media.
- [ ] Handle cross-host redirects securely; test signed URL expiry and refresh without persisting URLs or tokens.

**Exit:** Both private-host/redirect attacks and legitimate authorized header-dependent media fixtures are covered; real iPhone playback still works.

### Batch 05N -- Updates, immutable releases and rollback (P2)

**Status: [ ] Planned.** A cached catalogue, archived package or installed copy does not imply a current source.

- [ ] Compare installed version/hash against the current advertised production or testing repository entry and display status: current, update available, experimental, retired, unlisted, incompatible, repository unavailable.
- [ ] Preserve installed modules, saved titles, history, favorites and downloads when a listing disappears or a repository is disconnected.
- [ ] Stage updates atomically; verify signatures/identity/zip bounds before swapping, retain a last-known-good package by hash and roll back if post-install validation fails.
- [ ] Do not silently import a TEST identity over production or downgrade publisher trust; do not overwrite immutable release assets.
- [ ] Add opt-in preview for separately hashed artwork packs and explicit source-ID-based asset matching.
- [ ] Allow fallback mappings only after verified title/season/episode/language/source equivalence and user consent; avoid arbitrary cross-source identity guesses.

**Exit:** Update, downgrade refusal, rollback and repository-disconnection tests preserve user data.

### Batch 05O -- Diagnostics, source quality and certification UX (P2)

**Status: [ ] Planned.** Source responsiveness is not equivalent to content correctness.

- [ ] Separate status for repository validity, fixture behavior, live handler result, decoded media, native AVPlayer startup, seeking, audio language, subtitles and physical device.
- [ ] Derive real HLS/MP4 resolution when observable, keep Auto only when appropriate, and label preferred-quality caps as preferences rather than exact locks.
- [ ] Preserve provider-provided Dub/Sub and captions; never fabricate a track or claim spoken language from a source label alone.
- [ ] Group seasons naturally while respecting source order and keeping specials/films distinguished; do not invent missing seasons.
- [ ] Build source health, safe copyable redacted diagnostics, rate-limit cooldown and user-visible supported/unverified badges.
- [ ] Introduce a compact module certification matrix with `CONTRACT_PASS`, `FIXTURE_PASS`, `LIVE_NODE_PASS`, `IOS_RUNTIME_PASS`, `PARTIAL` and `FAIL` and dated, version-bound evidence.
- [ ] Add a release gate: test at least three representative titles including the reported failing title; validate first/middle/latest episode routes and one full playback/seek path on iPhone.

**Exit:** One source has reproducible, version-specific certification evidence and no sensitive URLs/cookies/tokens appear in results.

## Phase crosswalk and future work -- existing phase numbering preserved

### Phase 4 -- Shared catalogue and metadata

- [ ] Define Kinetiq-owned `MediaItem`, `Episode`, `Chapter`, `StreamChoice`, `SourceReference` and `ArtworkReference` models independent of distribution format.
- [ ] Keep original source identities distinct from optional shared metadata IDs (e.g. MAL/AniList), never collapse two titles solely from display-name similarity.
- [ ] Add exact/season-aware search presentation, explicit movie/OVA/special grouping, and optional artwork-only packs with no media authorization implication.
- [ ] Allow media artwork previews and generation only through appropriate authenticated/cache-scoped flows.

### Phase 5 -- Independent repository adapters and module SDK

- [ ] Implement a strict Player ZIP/repository adapter with V3/V4 capability negotiation, `moduleVersion` vs `version` consistency warnings and per-handler contract tests.
- [ ] Implement a separate Manga Sources loose-file index/manifest/script/icon importer (contract v1) with index → manifest → script/icon SHA integrity and explicit trust.
- [ ] Implement an opt-in AROKI **declarative** connector adapter: signed `index.json`, immutable manifest digest, typed HTTPS methods, selectors/transforms, bounded mirror steps; no implicit execution of downloaded JS.
- [ ] Implement an opt-in AnyGo simple source adapter for declarative catalogue URL, resolver route, header mapping, language flags and artwork templates; avoid transferring embedded demo/API secrets to production.
- [ ] Publish Kinetiq module authoring, manifest/schema/version, exact handler return-shape, trust and testing documentation.
- [ ] Preserve high-quality, sanitized fixtures for historical 43-module archive; maintain a machine-readable inventory and file-by-file/line-by-line audit **before** claiming complete code review.

### Phase 6 -- Streaming Engine (not the manga phase)

- [ ] Complete P0/P1 media transport and header propagation gates before treating remote streams as stable.
- [ ] Preserve actual source label, server, HLS variant, effective non-secret header-name set, subtitle metadata and evidence-based failover.
- [ ] Validate stream availability and media data independently of source search results; isolate per-host and per-request failures.
- [ ] Keep source-resolving modules separate from Kinetiq's local/native player so device fixes do not require source-name changes.

### Phase 7 -- Manga & Image Reader

**07A -- Loose-file source importer:**
- [ ] Parse `index.json`, `modules/<slug>/manifest.json`, `index.js` and icon descriptors; verify SHA and identity/host/capability rules; reject untrusted or unsafe scripts and local-HTTP fallback URLs.
- [ ] Support `pageImages` module handlers: search, details, `extractChapters`, `extractImages`; handle complete pagination, chapter ordering, stable IDs, per-image request headers and bounded image caching.

**07B -- Reader experience:**
- [ ] Build manga Home/details/chapter reader, vertical/horizontal/RTL reading, zoom, image prefetch, chapter/page progress, bookmarks, favorites and offline reading.
- [ ] Support source-image failures honestly: HTML/challenge instead of image, missing page, 403/429, expired URL, mixed HTTP origins and scrambled-image metadata.

**07C -- Restricted interactive web bridge:**
- [ ] Prototype `pagev2` only when explicitly declared by an approved module; use isolated ephemeral WKWebView, per-hop allowed-host policy, strict time/response limits and no app credentials or unrestricted JavaScript capabilities.
- [ ] Do not describe a JSCore `fetchv2` substitute as equivalent to browser-backed page state, or promise protected sources will work without live iOS verification.

**07D -- Text/publications:**
- [ ] Add `extractText`/`extractResources`, HTML/text sanitization, typography/bookmarks, EPUB/PDF file safety and legal/public-license metadata where required by the source; content safety and content rights are separate checks.

### Phase 8 -- Music, Phase 9 -- Servers/TV, Phase 10 -- Downloads/Sync

- [ ] Treat the manga index's `audio` entries and Player `music` modules as **new separate audio contracts**, not video or manga readers with renamed tabs. Add background playback, Now Playing controls and music metadata after a dedicated threat model.
- [ ] Explore Live TV only with a genuine source type, time/EPG semantics, media health and rights/authorization checks; do not infer Live support from merely finding stream URLs.
- [ ] Extend verified media-specific downloads to audio, publications and manga after video offline playback/retry/cleanup tests pass; support cancellation, resume, expiring URLs and storage quotas.

### Phase 12 -- Independent release gates

- [ ] CI: source formatting/lint, Swift syntax, full compile/link, XCTest suites and package-security checks on **the exact commit** proposed for release.
- [ ] Integration: installer/repository → source Home → search → details → episodes → stream → AVPlayer with module-version and source IDs preserved.
- [ ] Device: iPhone startup, play/seek/resume, audio/subtitle language, quality, PiP/AirPlay if relevant, long playback and memory; keep simulator, Node and device evidence distinct.
- [ ] Security: publisher-signature pinning, redirect/public-address/host policy, ZIP paths/hashes, raw credentials in logs, fail-closed boundaries and private data retention.
- [ ] Release: documented changed files, test commands/results, failed tests, known source-side limitations, reversible update and user-visible release notes; do not claim fully certified from static analysis alone.

## Sequencing and release acceptance

| Gate | Dependencies | Completion evidence |
| --- | --- | --- |
| Playback safety, 05I | Existing v0.3 source + actual installed modules | Physical-device regression record |
| Compatibility, 05J | 05I sample shapes + extracted 43-module archive | Exact fixture/XCTest reports |
| Discovery, 05K | 05J decode and real optional handlers | Home/feed tests + iPhone details/play path |
| Publisher trust, 05L | Verified production key ownership | CryptoKit tamper suite + explicit trust state UI |
| Network and HLS, 05M | 05I failures and 05L trust policy | Per-redirect host tests + iPhone media checks |
| Lifecycle/certification, 05N–05O | Verified install/update transport and diagnostics | Rollback tests + honest evidence badge |
| Manga, 07A–07C | Separate indexed format and web-bridge permissions | Fixture, reader and iOS WKWebView tests |
| Later audio/connector expansion | Ownership/licensing review, typed contract architecture | Format-specific tests and native playback/reading |

**Release milestone target:** The next *candidate* is called **Kinetiq 0.4.0 -- Module Discovery and Compatibility**. The prepared 05J ZIP is not an installed binary and not automatically a shipped version. Version/date/title are provisional until source merge, CI and device checks pass. Keep incomplete existing Phase 1–12 items unchecked even when their code appears present.

**No scope deletion:** This programme augments the original roadmap. Earlier Phase 2 PiP/subtitle/quality requirements, Phase 3 library tasks, Phase 9 personal servers/tvOS, Phase 10 downloads/sync and Phase 11 personalization remain intact and are not replaced by the module-engine train.

<!-- KINETIQ_8_REPO_ROADMAP_2026_11_08_END -->

## All-in-one integration candidate — 2026-11-16

- [x] Candidate source files: Kinetiq Compass (explicit metadata rules, not LLM),
  local imported unwatched inventory, untouched-favorites radar, opt-in
  Source Passport links, Travel Vault local-file audit, All-scope local files.
- [x] Retain existing 06O season downloading / 06P1 exhaustive source search
  and keep experimental Discord token routing exactly as supplied.
- [ ] Gate: Xcode iOS simulator compile + `KinetiqCompassContractTests` and
  existing regression tests on the integrated commit.
- [ ] Gate: iPhone playback, PiP, offline Airplane Mode, real modules, and
  Discord status visual verification on that same build.
- [ ] Future: true AI assistant, verified cross-edition playback handoff,
  privacy-first sync and device-appropriate re-encoding.

See [All-in-One Experience handoff](ALL_IN_ONE_EXPERIENCE_2026_11_16.md).

# Reference Research

The following public sources inform Kinetiq's product and architecture
planning.

## Synthetiq Player

- Synthetiq Player -- App Store:
  https://apps.apple.com/us/app/synthetiq-player/id6757483803

- Synthetiq Player -- Google Play:
  https://play.google.com/store/apps/details?id=k.Synthetiq.Player

- Synthetiq Player -- Apple TV listing:
  https://apps.apple.com/vg/app/synthetiq-player/id6757483803?platform=tv

- Synthetiq Player -- Public GitHub repository:
  https://github.com/Synthetiq-HQ/synthetiq-player

- Synthetiq -- Products:
  https://synthetiq.uk/products

- Synthetiq -- Module documentation:
  https://synthetiq.uk/modules/

<!-- KINETIQ_8_REPO_REFERENCES_BEGIN -->

## Eight-repository evidence snapshot (8 November 2026)

- [Synthetiq production Player modules](https://github.com/kas021/Synthetiq-Modules)
- [Synthetiq TEST Player modules and cryptographic regressions](https://github.com/kas021/Module-Testing-PL)
- [Synthetiq Manga Sources](https://github.com/Synthetiq-HQ/synthetiq-manga-sources)
- [AROKI declarative connectors](https://github.com/kas021/AROKI-Connectors)
- [AROKI testing connectors](https://github.com/kas021/Testing-Modules-AR)
- [AnyGo source adapters](https://github.com/kas021/AnyGo-Sources)
- [FRAnime testing modules](https://github.com/kas021/Testing-Modules-1-2-3-4)
- [Kinetiq-Modules extracted Synthetiq Player archive](https://github.com/Haimiya612/Kinetiq-Modules)

Research snapshot only: module versions, releases, trust and provider availability
can change. The integration programme above gives scope and acceptance tests.

<!-- KINETIQ_8_REPO_REFERENCES_END -->

## Kinetiq

- Kinetiq -- Repository:
  https://github.com/Haimiya612/Kinetiq-iOS

- Kinetiq -- iOS build and signing guide:
  docs/IOS_BUILD_AND_SIGNING.md

---

## Same-version foundation expansion — 17 November 2026

- [x] Add searchable player Action Finder with 35 connected controls and
  explicit capability gating; no extra main tab.
- [x] Add module Binge Guard with completion-based 1/2/3 episode pause
  limits and a persistent autoplay preference.
- [x] Add a private Recovery Center for actual resolution/playback faults,
  numeric status, action history, deduplication and sanitized export.
- [x] Add manual scene-linked Japanese flashcards, local review scheduling
  and CSV export with spreadsheet-injection protection.
- [x] Keep Discord RPC, supplied source identities, four tabs and original
  Xcode app version unchanged.
- [ ] Verify new Swift contract tests, native playback and sheet transitions
  on iOS using the existing Actions/iPhone process (user deferred Run).
- [ ] Ship validated watch rooms, encrypted live device sync, automatic
  subtitle extraction/translation and remaining blueprint controls only when
  their underlying engines and permission models are real.

See [Foundation expansion details](KINETIQ_FOUNDATION_EXPANSION_2026-11-17.md).

*Kinetiq -- One platform. Every kind of media.*

---

# Future Programme — Motionverse, SFX, VFX and App-Wide Animation

> **Owner-approved subsequent integration (22 November 2026):** all 78
> Motionverse ideas remain subject to the toggle matrix below and have been
> combined with eight additional NX01–NX08 feature families in a single
> *Ultra-Mega OMEGA* release programme. This includes automatic switching to
> another installed source only after safely proving the same title, season,
> episode and edition; complete new versions of the 13 app-wide themes;
> `Keep Kinetiq Signature Across Themes`; and a `Legacy Themes` selector for
> today's designs. The player always retains one Signature appearance.
> Full design and test contract:
> [KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md](KINETIQ_ULTIMATE_MERGED_OVERHAUL_2026-11-22.md).
> Nothing in the original 12 phases, 05I–05O or M01–M12 is retired by this
> new release grouping. **Owner authorized cumulative ZIP creation on
> 23 November 2026.**

**Owner decision, 22 November 2026; planning only.** The complete 78-concept
inventory (IDs **MV-01 through MV-78**) and acceptance philosophy are
maintained in [Kinetiq Motionverse — 78 Ideas](KINETIQ_MOTION_SFX_VFX_IDEA_BANK_2026-11-22.md).
This future-programme addition keeps every historical Phase 1–12 checkbox and
all 395 canonical reference IDs. Overlapping concepts are improvements to
existing systems, **not** duplicate stores or a claim of 78 already-shipped
functions. The owner originally paused ZIP creation to collect requirements,
then explicitly authorized cumulative source ZIP development and delivery on
23 November 2026. This does not imply GitHub changes or CI passed.

## Functional scope (all currently unchecked)

- [ ] MV-01–08: four-tab navigation motion, shared-element transitions,
      real content-ready loading and reversible gestures.
- [ ] MV-09–18: poster lighting, atmosphere-aware Home, Compass/genres,
      source changes, continuation and discoverability transitions.
- [ ] MV-19–26: anime details, uncropped artwork, season/episode layouts,
      trailer handling, spoiler protection and franchise timelines.
- [ ] MV-27–36: **Signature-only** player motion, seek/timeline gestures,
      ambient sides, captions, karaoke-style highlighting and PiP restoration.
- [ ] MV-37–46: Favorites, Smart Library, real download progress, Quality
      Forge previews, Travel Vault and honest deletion/undo behavior.
- [ ] MV-47–56: Kinetiq Brain confidence/research display, user-confirmed
      actions, module trust, version/update status and copyable diagnostics.
- [ ] MV-57–64: release calendar, deep-linked episode alerts, notification
      grouping, Discord playback feedback and later Watch Room effects.
- [ ] MV-65–78: app themes, RGB, sound/haptics, user settings, image/manga/
      music reading, personal servers, multi-device handoff and remote-first TV.

## Required user controls — never force the effects

- [ ] Add **Settings → Experience → Motion & Effects** with master **Enable
      Motionverse** switch. Turning it off disables optional animations and
      decorative VFX instantly without breaking navigation or functionality;
      it does not erase the user's saved sub-settings.
- [ ] Add **Motion Intensity** (`Off`, `Subtle`, `Cinematic`) with a working
      preview. When the master switch is disabled, optional motion is off
      regardless of intensity.
- [ ] Add independently persistent **UI Transitions**, **Animated Posters**,
      **Parallax/Depth**, **Glows/RGB Effects**, **Particles/Celebrations**,
      **Loading Motion**, **Notification Motion**, **Download Effects** and
      **Discovery/Card Motion** toggles. A category Off state must really stop
      its effect, including after app restart.
- [ ] Add **Settings → Experience → Sounds & Haptics** with separate **Enable
      Sound Effects**, **SFX Volume**, **Enable Haptics**, and categories for
      Navigation, Favorites, Download/Install, Alerts, Player and Errors.
- [ ] Default routine app sounds to respect iPhone silent behavior and never
      obscure dialog/video audio. Include **Mute app SFX during playback**,
      with a safe default that avoids competing with an anime soundtrack.
- [ ] Keep **Player → Playback / Display** as the owner for **Fill/Fit Video**,
      **Ambient Sides**, scene sampling/effect strength, seek ripple, subtitle
      scene-reactivity and karaoke animations. Keep SubStudio's text/track
      settings separate; no reintroduction of the Player Appearance selector.
- [ ] Respect OS **Reduce Motion**, Reduce Transparency where applicable,
      Dim Flashing Lights, VoiceOver, Low Power Mode, thermal pressure and
      battery constraints. Provide static/fade alternatives, never disable
      subtitle accessibility, and never delay/cancel user actions solely to
      finish a decorative animation.
- [ ] Keep the 13 complete streaming-inspired **app** experiences and RGB
      Studio settings in the main Settings area, independent from Motionverse
      master state; all share the same Signature player.

## Acceptance and release gate

- [ ] Every MV ID selected for implementation maps to original Phase/Batch
      owners and concrete Swift/test files; existing functionality is reused.
- [ ] Test motion/SFX/haptic category Off, all Off, app restart, iOS silent
      state, active video playback, Reduced Motion, portrait/landscape and
      Low Power Mode on the owner's actual iPhone.
- [ ] Regress local/streaming separation, all four tabs, source identities,
      downloads, HLS, subtitles/CaptionFlow, PiP, Discord playback-first,
      Brain research reliability and the new Signature-only preference
      migration. No untested visual effect may masquerade as a working action.
- [x] Owner authorized local Swift development and cumulative ZIP creation
      on 23 November 2026. GitHub writes and CI remain separate operations.

## OMEGA Mega 01 — 23 November source integration (not Xcode/device verified)

One cumulative snapshot over M05D and the prepared Ultra-Mega 01 stage.
The original Phase 1–12 and M01–M12 ledgers are preserved. Individual files,
test steps and limitations are in
[OMEGA Mega 01 iPhone handoff](KINETIQ_OMEGA_MEGA_01_IPHONE_HANDOFF.md).

- [x] Source: four tabs, source IDs, Xcode project, workflows, earlier
      downloads/Compass/Brain and independent Local Library retained.
- [x] Source: Signature-only shared player, retired player appearance picker,
      saved-style migration, persistent Fit/Fill and optional sampled ambient
      sidebar colors with black fallback. Native PiP renderer untouched.
- [x] Source: subtitle transparency, adjustable background, dialogue-emphasis
      motion and millisecond SubStudio two-track overlap detection.
- [x] Source: Brain aliases/corrections for Roshidere and explicit AniList
      lookup, plus expanded confirmed chat-library command.
- [x] Source: 14 theme identities including Synthetiq-inspired, redesigned
      source Home rail layouts, Legacy selection and Signature branding toggle.
- [x] Source: Motionverse master and category controls, background motion,
      app haptics and optional generated UI click sound.
- [x] Local static Python contracts: 74/74 PASS, **not an iOS build**.
- [ ] Run GitHub Actions Xcode build/test and real iPhone HLS/MP4, captions,
      PiP, ambient, 14 themes and downloaded-media regression.
- [ ] Implement actual automatic source A→B handoff and undo. The strict
      policy and manual chooser exist, but no silent cross-module playback
      transfer is wired yet; never claim it works before the iPhone test.
- [ ] Complete all-theme Favorites/Downloads/Settings/Details redesign,
      true word-timed Karaoke/Live Lyrics, scene analysis, 78 Motionverse IDs,
      older M-series gaps, manga, music and TV.

## OMEGA Mega 01 importer v2 — 23 November 2026

- [x] Source: replace the fixed-name/folder-allowlisted importer with a
      complete project snapshot sync for root `Kinetiq*.zip` releases.
- [x] Source: import `Kinetiq.xcodeproj/project.pbxproj` and explicitly
      stage all archive paths even when ignored; retain project schemes,
      nested assets, hidden configuration and Actions workflows.
- [x] Source: validate ZIP CRC, path safety, content completeness and
      project format before touching tracked files; delete only stale
      tracked files inside represented managed folders.
- [x] Local importer integration tests cover complete import, missing
      Xcode project rejection and unsafe path rejection.
- [ ] Replace `.github/workflows/import-kinetiq-zip.yml` on GitHub manually
      **once** (old workflow intentionally cannot update `.github`).
- [ ] Verify project.pbxproj is updated in the resulting GitHub commit,
      run Xcode CI and retest HLS/PiP on iPhone.

See [importer v2 installation guide](KINETIQ_IMPORTER_V2_HANDOFF.md).

---

# Part 07 — Jackpot research — all 170 numbered player capabilities

**Original source:** `docs/research/KINETIQ_JACKPOT_RESEARCH_MASTERPLAN_2026-11-16.md`

---

# Kinetiq — The All-in-One "Jackpot" Experience

**Deep research and product specification — 16 November 2026**

**Status:** Research and architectural proposal, **NOT implemented software**. The six locked priorities below are the **next major integration**. This document does not certify an Xcode build, ship an IPA, or imply any code is already complete.

## 0. Executive direction

Kinetiq should be the place where a user's anime/video life comes together, not simply a larger player. The moat is **interoperability + personal control + graceful failure**:

- A title has one persistent identity across official metadata, trusted modules and user-selected local files.
- The user can switch editions/sources while preserving the correct season, episode, approximate scene, preferred language and watched state.
- The same timeline feeds a genuine, privacy-aware assistant, quality automation, downloads, notifications, playback notes and watch parties.
- Every advanced operation is reversible, diagnosable and opt-in. Never hide a failing source, alter original source names, silently delete local video, run an untrusted module, or silently upload watch history/filenames.
- Preserve exactly **four main tabs: Home, Favorites, Downloads, Settings**. New experiences live in sheets, destinations, the existing Player and Settings.
- Preserve working unofficial Discord Presence implementation, its storage and formatting exactly as-is. It is experimental, so no other feature may ingest, share or log that credential.
- Music is not a required priority. Anime, film, series, local video and eventually manga/novels are the priority.
- Do not inflate IPA size for its own sake; optional downloaded language/model packs can make the installed app larger when there is a useful capability.

**Current-source guardrail:** docs/ALL_IN_ONE_EXPERIENCE_2026_11_16.md describes an existing 06P1/06O handoff: deterministic Kinetiq Compass discovery, user-confirmed Source Passport links, local unwatched inventory and Travel Vault, episode/season download scaffolding. Do not falsely label those as a conversational model, automatic universal matching, reliable offline acceptance, compression, cloud sync or watch rooms. Device validation is still outstanding.

## 1. The six immovable NEXT priorities

| ID | Priority | User-visible contract | Hard requirement | Dependency |
| --- | --- | --- | --- | --- |
| N1 | **Kinetiq Brain: conversational AI** | Multi-turn chat understands permitted metadata, imported folders, your saved shows, download inventory, playback progress, source results and controls. "Which unwatched romance under 13 episodes can I watch offline?" returns grounded choices and actions. | Zero invented stream links; show provenance and confidence; never read files outside selected grants; never send local filenames/history to online model without explicit opt-in. | Canonical identity N2; permissioned index; optional local model or explicitly configured hosted model. |
| N2 | **Universal continuity** | Switch source/edition mid-episode and return to the matching point, same language and correct subtitle track where possible; progress follows title identity, not only module ID. | "Same title" alone is insufficient: protect against different cuts, numbering, films, specials, dub editions and duration mismatch; confirmation for uncertain matches; reversible mapping. | Identity Graph and manual Source Passport confirmation. |
| N3 | **Kinetiq Quality Forge** | For owned/authorized offline media, preview estimated file size, compare sample frames and re-encode to supported efficient codec/bitrate; preserve playable copy, subtitles, audio and progress. | No claims of dramatic lossless video compression: conventional ZIP won't shrink already encoded video much. Never delete original until full verification. Thermal/battery limits and rights checks. | Offline store; asset compatibility; AVFoundation/VideoToolbox; integrity ledger. |
| N4 | **Cross-device sync** | An opt-in account or secure pairing carries favorites, watch state, source mappings, settings, bookmarks, queue and download *manifests* across Kinetiq devices. | End-to-end protection, conflict resolution, export/delete controls; never assume sync of media payloads or sharing of module credentials; no false "cloud sync" without backend. | N2 IDs; event log; encrypted storage; transport. |
| N5 | **Kinetiq Watch Rooms** | Persistent rooms with invite code/QR, ready check, host controls, synchronized pause/seek, late join, individual captions, chat/reactions and spoiler protection. | Sync *playback state* and permitted metadata only; participants obtain their own authorized content access. No redistribution or DRM bypass. | Time alignment from N2; backend or approved SharePlay entitlement; network recovery. |
| N6 | **Streaming-experience consolidation** | Bring all researched controls, personalization, discovery, accessibility and resilience together in one feature-complete native player and four-tab shell. | Existing 06P1 functions remain intact, no feature theater/placeholder buttons, no broken Discord change, and no duplicate UI owner for settings. | Player componentization; continuous acceptance matrix. |

### Acceptance tests for the six priorities

1. **N1**: Ask for *unwatched imported romance under 13 episodes*, then refine *only English subs and downloaded*; results must expose data source; refusing access must leave private data private. No generic AI text disguised as verified catalog results.
2. **N2**: Open S1E4 at 10:27 in provider A. Switch to provider B with verified same episode/duration; present sensible mapped resume time. Repeat with OVA/S2E4, incompatible cut and failed server: prevent wrong jump; preserve original A history.
3. **N3**: Choose permitted local MP4. Preview 30–60 seconds, request HEVC conversion, force low storage/thermal state and cancel. Verify original remains playable. Completed result keeps correct duration, subtitle/audio options, checksum and progress; report measured, not promised, savings.
4. **N4**: Offline watch on A then offline favorite edit on B; reconnect, resolve conflicts per-item and show a traceable result. Export and restore onto a clean installation. Settings sync must not upload Discord user token.
5. **N5**: Two clients use different permitted sources of the same matched episode, host seeks 10:05, late join at 13:00, one buffers 8 seconds, one changes captions. Both remain within an appropriate tested drift budget; neither switches the other's captions.
6. **N6**: All player buttons are accessible and have real capability state; unsupported options explain *why*; local and module player show equivalent control categories and correct fallbacks; 06P1/06O, PiP, external captions, AirPlay and Discord regression suite remains green.

## 2. What competitors ALREADY have (do not claim inventions)

| Provider/player | Verified experience | Stronger Kinetiq adaptation |
| --- | --- | --- |
| Netflix | Downloads for You, auto next-episode download, Moments clip bookmarks | A private **travel readiness rehearsal** with local module recordings, subtitles, battery/storage budget and source-based recovery; clips only where capture/export is lawful. |
| Crunchyroll | SharePlay, offline episode/season downloads, release calendar, new accessibility/speed/caption controls | Synchronized **cross-source** watch rooms, anime-specific identity/editions, language-specific release radar with proper distinctions. |
| Prime Video | X-Ray cast/trivia, AI text/video recaps, scene search/jump | Spoiler-aware **source-independent** context and personal timeline notes, linked to local media and all available permitted providers. |
| Apple TV | InSight contextual actors/characters/music and Enhance Dialogue | Contextual anime characters, voice actors, staff, canon order, glossary, per-source audio filters where physically supported. |
| YouTube | Ask YouTube conversational AI on supported content | Kinetiq Brain crosses a user's granted local media + anime metadata + personal queue, rather than being only a video chatbot. |
| Plex | Discover/universal watchlist; community discussion of Watch Together reinstatement | Real local/remote progress **identity transfer**, reliable persistent room across episodes, not only a provider launch link. |
| Infuse | Advanced codec support, local/server files, metadata, sync and upscaling | Subtitle reliability, provider/source repair, selective local conversion with a real quality preview and anime identity context. |
| mpv | A–B loop, fine subtitle/audio offset, seek-to-subtitle, screenshot, filters | Put professional-level controls into an ergonomic iOS interface; this control *inventory* is not itself new. |
| Jellyfin | Chapter thumbnails and structured intro/outro media segments | Universal scene map and intelligent chapter marks spanning imported files and trusted modules. |
| Viki | Former Learn Mode (officially sunset 31 July 2023) | Modern **Japanese Study Deck** with dual captions, line loop, furigana/dictionary, study history and safe local-only storage. |
| Trakt / Simkl / AniList | Tracker APIs, import/export, scrobbling, graph relations and schedule data | Identity-based optional interoperable sync with explicit user connections and API-compliant permissions. |

**Research correction:** Some previously suggested "unique" features (SharePlay, AI recap, caption personalization, season downloads, clip sharing, voice scene jump, smart downloads) already exist elsewhere. Unique value comes from combinations and executing them reliably in a modular/local environment.

## 3. Actual customer pain points — design evidence

These are specific self-selected anecdotes, **not representative surveys**:

| 2025–26 user feedback | Design consequence |
| --- | --- |
| Crunchyroll: accidentally starting a show pollutes Continue Watching; hiding it should not erase history. | Minimum meaningful-play threshold; Hide from Row, Unwatch, Clear Progress and Delete History as four distinct operations. |
| Crunchyroll: favorite shows with new seasons disappear under dubbed re-releases; watchlist sorting misorders. | Distinguish NEW EPISODE, NEW SEASON, DUB RELEASE, SUBTITLE AVAILABILITY and CATALOG UPDATE; notification and sort filters. |
| Infuse: "please show captions for ten seconds after I rewind." | Single **What did they say?** control: rewind 10 s, enable temporary captions, restore prior setting. |
| Infuse: subtitle server sends 503 + Retry-After and player silently deselects track. | Subtitle Recovery retries bounded by retry policy, shows loading badge, retains user preference, can pick alternate track. |
| Infuse: forced-only non-English dialogue subtitles are hard to distinguish; bookmarks/watch progress lost after metadata sync changes. | Detect and display forced/default/SDH flags, preview tracks, keep backup snapshots and avoid destructive rematches. |
| Plex: Watch Together removal broke long-distance shared viewing; Nov 2026 users discuss its return. | Rooms persist across episodes and devices; readiness barrier; buffer-aware synchronization and episode advance. |
| Plex: users complain about misplaced/removed playback-speed/subtitle-delay controls and unwieldy on-screen controls. | Permanent location of controls, hideable pro panel, searchable actions, predictable tap zones. |
| Anime viewers juggling multiple subscriptions want a single place to track episodes. | Personal "What is new across my saved shows?" with source availability and canon order; no fabricated access to licensed catalogs. |

## 4. The real differentiation — ten jackpot systems

**J1. Anime Identity Graph** (foundational): local stable KinetiqMediaID; optional AniList/MAL/TMDB references; provider-specific IDs kept intact; editions, language, episode S/E plus absolute count, OVAs, specials, recaps, films; aliases in Japanese/romanized/English/German; confidence and user corrections; bidirectional links with audit trail. AniList's official Media GraphQL exposes sequel/prequel relations, schedule and other relations. Never hide duplicate source search results.

**J2. Scene Passport:** export/import a personal playback anchor containing verified media identity, episode, progress seconds, duration, subtitle cue index and optional scene note. Resume on another source with confidence tiers: exact file+episode match; same episode with normalized timestamp; subtitle-text landmark; optional media fingerprint from *accessible* files. Manual adjustment when source cut differs. Display "approximate match" honestly.

**J3. Source Flight Control:** opt-in probes measure playable protocol, current stalls, startup latency, declared language, quality, privacy, host responsiveness. Rank with a visible rationale and preserve names; no aggressive scraping. On failure, pause and offer ranked proven candidates matching episode/edition; never randomly move to a different episode. User can pin a source and disable fallback.

**J4. SubStudio + Japanese Learning:** SRT/VTT/embedded plus ASS/SSA where legal/compatible; dual-language tracks, vertical position, line-specific offsets, retry, forced captions, per-show presets, repeat subtitle, study flashcards, pronunciation shadowing, simple furigana, vocabulary export, PiP fallback. A real ASS engine can require additional native library size and rendering integration.

**J5. Private Media Intelligence:** with a user-chosen directory permission, index filename, duration, video codec, language, hash and watch state; surface Unwatched, Partially Watched, Possible Duplicates, Space Hogs, Missing Next Episode, Incomplete Season. No automatic deletion. iOS grants selected-folder access via document picker/security-scoped URLs—not arbitrary access to all apps' storage.

**J6. Recovery Ledger:** every interrupted playback/download/encode/source update records recoverable step and error reason; a one-tap Recovery Center offers Retry, Switch Source, Restore Original, Copy Diagnostics, Explain Error, File Health Test, and module quarantine recommendation. No full-screen block for routine update failures.

**J7. Spoiler Firewall:** timeline-aware community posts and AI context; hide screenshots, titles, comments, descriptions, trailers, final-season recommendations past the verified latest watched episode. Granular safe-depth controls; remove as appropriate after marking watched.

**J8. Personal Release Radar:** connect favorite series to season relations and release feed, distinguish time zone, sub/dub language, postponement, official availability versus source-module availability; open all-source search from a calendar entry; offer silent daily digest.

**J9. Universal Smart Queue:** drag and drop episodes across local + trusted module sources; play-next contract, manual "Watch in chronological/franchise order", opt-in quality fallback, binge timer, pause after X episodes, alarm-based "Stop at hh:mm"; persistent handoff to downloads and watch room.

**J10. Private Scene Memory:** with permission, capture legal screenshots or just text/timestamps, personal notes/bookmarks, memorable scenes, quote/character context and spoiler-free review. Export sharable links/reference to content availability where possible; no unauthorized redistribution of protected video.

## 5. Kinetiq Brain — a concrete AI agent, not a chatbot label

### Tool permissions

| Tool | Example question | Read/write policy |
| --- | --- | --- |
| Public anime metadata | "Find an anime about a quiet loner and a teasing girl, finished, under 13 episodes" | Public AniList metadata and public search; display exact match rationale; no invented titles. |
| Unwatched inventory | "Which downloaded series haven't I finished?" | Read only media imported into Kinetiq or explicit user-picked scoped directories. |
| Source catalog | "Where is Blue Box available among my installed trusted modules?" | Search permitted module metadata with existing all-source path; report timeouts and absent results separately. |
| Playback state | "What was the last scene of episode 4 I reached?" | Read user's own tracked position and notes; do not invent story knowledge. |
| Quality planning | "Can I save 3 GB for the train?" | Analyze locally measurable bytes/codec, suggest reversible options, ask before transcoding/removing. |
| Calendar/taste | "Notify me for new romance seasons but not new English dubs" | Draft setting and show affected titles; confirm before writing. |
| Diagnostics | "Why did this stream fail?" | Explain captured error code, server retry options; redact protected URLs/tokens. |
| Library actions | "Mark this as watched", "queue this season" | Explicit confirmation for destructive/bulk actions, undo history, clear provenance. |

Architecture: start with **deterministic search and grounding** reused from 06P1 Compass; add an optional on-device model when Apple's Foundation Models is available and performs acceptably; provide a clear alternative for unsupported devices; cloud model requires user opt-in and a real securely configured service. Never ship API secrets in the IPA. A device model is not guaranteed available on every iOS 17+ device. Include model/version state, hallucination tests and bounded function calls. Account for animation/accessibility.

## 6. Player navigation: maximize power, minimize obstruction

Current unified module player already has a transport row, scrubber, AirPlay/PiP/aspect actions and seven bottom panels: **Episodes / Servers / Audio / Playback / Subtitles / Queue / More**. Existing content includes speed, aspect, multiple subtitle routes, quality, sleep, diagnostics, Discord Presence and retry. Build on this rather than putting 100 overlapping icons on the video.

Proposed navigation:

- **Always visible while chrome active:** close, title, AirPlay, PiP (if supported), seek +/-10, play/pause, prev/next episode, slider, elapsed/remaining, current source badge, subtitle quick switch and *More*.
- **One-tap Quick Deck:** Speed, Quality, Subs, Audio, Server, Queue, Sleep, Report Problem — user-customizable and rearrangeable.
- **Power Deck:** Playback, Timeline, Video, Audio, Captions, Sources, Anime Info, Study, Social, Downloads, Diagnostics, Accessibility. Scrollable sections; action search and favorites.
- **Long-press video:** context menu of 5–8 pinned actions. **Double-tap:** programmable seek. **Two-finger gesture:** optional, documented, off by default; accessible button equivalent always exists.
- **Capability matrix:** unsupported options disabled with explanation, never dead buttons. Allow compact/standard/advanced density with VoiceOver/large-text-friendly layout.
- **Settings-owned app theme:** all global RGB/theme controls remain in Settings; player may inherit accents but never host the primary app customization UI.

### Accessibility invariants

Every action exposes an accessible label/hint and at least usable target area, VoiceOver rotor and switch-control order. Dynamic Type in sheets, reduced motion, no controls behind sensor notch or Home indicator, landscape safe-area support. Do not use color alone to distinguish untrusted, failed or selected sources. Timing adjustments must work with keyboard/assistive actions.

## 7. The module player: comprehensive control catalogue

These are **action candidates**, not an assertion that every one is implemented or that they need 150+ simultaneous visible buttons. Some already exist in Kinetiq; the acceptance pass must mark each as EXISTING / NEW / CONDITIONAL / INAPPLICABLE and link its implementation. A control may display only when the content/device supports it.

### A. Essential transport and timeline

1. Play / pause.
2. Previous episode / next episode.
3. Seek backward/forward in separately configurable 5, 10, 15, 30 and 60 second steps.
4. Press-and-hold temporary 1.5x/2x playback, releasing to original speed.
5. Double-tap edge seek with optional haptic feedback.
6. **Undo Last Seek** (save the previous timestamp; restore after accidental swipe).
7. Jump to exact timestamp (hh:mm:ss).
8. Timeline scrub preview thumbnails, if available.
9. Fine scrub (drag farther from timeline = finer adjustment).
10. Jump to chapter, scene marker or bookmarked moment.
11. Next/previous subtitle line navigation.
12. Frame-step for locally accessible decodable media (not generic network HLS).
13. A/B loop with optional repeated count.
14. Repeat entire episode / repeat playlist item / repeat season.
15. Previous scene, next scene and back-to-last-paused position.
16. Always-visible elapsed/remaining time toggle.
17. **What did they say?**: rewind 10 s with temporary captions.
18. Skip opening / skip recap / skip ending / skip preview / reverse mistaken skip, **when verified chapter data exists**.
19. Autoplay-next on/off plus a countdown with Cancel and Play Now.
20. "Pause after this episode", "stop after N episodes", "stop at time" and "sleep after inactivity".

### B. Episode, edition and canon navigation

21. Episode list with watched/unwatched/partial/progress badges.
22. Search within episode list and switch numbered/absolute numbering.
23. Change season, movie, special, OVA and recap edition.
24. Canonical watch order vs broadcast/release order vs user custom order.
25. Preview episode title without plot spoiler after watched boundary.
26. Filter by subtitle/dub language, release status and source availability.
27. Mark episode watched/unwatched (manual override with Undo).
28. Reset episode progress without erasing viewing history.
29. Toggle auto-add next episode to queue.
30. Open the series metadata card and franchise relation navigator.
31. Inspect episode duration, year, director, subtitle availability and source response.
32. Copy canonical episode ID or share spoiler-safe metadata link.

### C. Server, stream and resilience

33. Choose server/source, with original source name preserved.
34. Prefer pinned server / last good server / highest confidence.
35. Pre-flight diagnostics and playability indicator.
36. Source latency, recent failures, estimated throughput and stream format.
37. One-tap fallback to verified same episode.
38. Compare alternatives side by side without hiding "duplicate" results.
39. Retry with exponential backoff and explicit cancellation.
40. Re-select subtitles/audio when changing source.
41. Display exact file cut/resolution/audio/sub version when known.
42. **Portable Resume** with position/confidence preview and 10-second adjustment.
43. Switch to local/downloaded copy when equivalent and available.
44. Restrict to Wi-Fi or avoid mobile data above a user budget.
45. Temporary "do not auto-switch this source" lock.
46. Copy safe playback diagnostics without headers/tokens/stream keys.
47. Preview server health history with data provenance.
48. Report wrong episode/incorrect season/corrupted source to local correction list.
49. Optional background pre-resolve of next episode from trusted sources with bounded resource use.
50. Simulator/test mode for error 401/403/404/429, HLS playback fail and subtitles 503.

### D. Video and display

51. Quality Auto / original offered quality / manual rendition.
52. Quality info: actual 360/480/720/1080/4K if known, bitrate, fps, codec and HDR.
53. Fit / Fill / Stretch / original pixels, with aspect reset.
54. Safe zoom/pan for letterboxing or subtitles (do not hide text).
55. Rotate portrait/landscape; respect requested player landscape.
56. Brightness slider/gesture where supported by OS.
57. Adjustable contrast, saturation, gamma and warmth for locally rendered content, not unsupported protected streams.
58. Live color/HDR capability and HDR-to-SDR tone mapping when pipeline supports.
59. Black-frame detector / static frame watchdog with opt-in recovery.
60. Match original frame rate or display refresh when supported.
61. Screenshot/scene bookmark where permitted; show capture restriction otherwise.
62. Hide/show controls, never auto-hide while paused if accessibility setting enabled.
63. Compact mini-player, fullscreen and PiP (subject to hardware/API restrictions).
64. AirPlay route picker and remote playback status.
65. Scaled preview thumbnails size and memory cap.
66. Pin orientation independently of main-app theme.

### E. Captions and subtitle studio

67. Off / From source / Embedded / External subtitle library.
68. SRT/VTT loading and capability-checked ASS/SSA styling.
69. Primary and secondary subtitle tracks (dual-language when both available).
70. Language order and fallback priorities per series.
71. Size, font, weight, stroke, shadow, background and opacity.
72. Vertical offset (avoid face/scene) and safe-area anchoring.
73. Horizontal alignment and line width/wrapping.
74. Color settings and optional auto-contrast from video region.
75. **Subtitle delay fine tuning** +/-0.05 or +/-0.1s; reset.
76. Caption duration/speed adjustment when timing data permits.
77. **Automatic subtitle retry** on transient fetch error, honoring Retry-After.
78. Show track properties: language, SDH, forced-only, default, commentary, group.
79. "Foreign dialogue only" forced-track preference.
80. Smart language-priority auto-selection without losing manual override.
81. Subtitle search in all local imported files; never spoof unlicensed availability.
82. Preview 3–5 lines before choosing a candidate track.
83. Auto-enable captions only for rewind replay then restore.
84. Show/hide captions for the current scene only.
85. Next/previous subtitle and repeat one subtitle interval.
86. Caption scrolling transcript with tap-to-seek (if local/permitted).
87. Select text to translate, define, copy and add to flashcards.
88. Show ruby/furigana in Japanese Study Mode when language tools support it.
89. Dual/subtitle overlap avoidance and per-track vertical offsets.
90. Per-show subtitle style and delay profiles.
91. Repair malformed timings for an imported sidecar with an undoable copy.
92. PiP caption support matrix and fallback, with truthful status.

### F. Audio

93. Select original/dub audio tracks; show exact language and codec.
94. Volume and mute, respecting system/media route.
95. **Audio delay** fine tuning +/-0.1s and reset where custom pipeline permits.
96. Voice clarity/dialogue boost (only where signal path supports processing).
97. Night mode/dynamic range reduction and equalizer on supported audio output.
98. Audio channel downmix/stereo/mono options when possible.
99. Stereo balance and channel diagnostics.
100. Audio-only background listening where system capability and rights allow.
101. Keep pitch constant while slowing playback.
102. Custom playback speed (e.g. 0.75x to 2.0x as engine permits).
103. Per-series preferred dub and track.
104. Spatial audio route and available output formats (informational where AVPlayer controls externally).
105. Bluetooth/AirPlay output diagnostic and device latency notice.
106. Audio description track preference where provided by media.
107. "Replay dialogue" preset with audio boost if available and temporary captions otherwise.

### G. Learning and personal intelligence

108. Ask Kinetiq Brain about this anime/show at the current watched depth.
109. Query "who is this character?" only with grounded metadata; spoiler-safe.
110. Define/translate current subtitle line.
111. Save vocabulary, pronunciation and sentence.
112. Slow + repeat line; A/B learn loop.
113. Hide translation until tapped for self-testing.
114. Generate study card from authorized subtitle cue; export CSV/Anki-compatible cards.
115. Add personal note at timestamp; voice note only with explicit microphone permission.
116. Search timestamped notes, subtitles and chapter headings.
117. Build "Previously on" summary only from available licensed/authorized text and watched range, with source and confidence.
118. Record original title, alternative spelling, Japanese reading, season/canon location.
119. Spoiler Shield strength slider while browsing contextual details.
120. "Find similar shows in my trusted catalog" using AniList traits, displaying failed modules.
121. Show next episode release time and related special/OVA.
122. Export episode progress state and source identity diagnostics.

### H. Offline, queue and storage

123. Download episode / season / selected episodes (source/download availability permitting).
124. Choose quality/audio/subtitle package and storage target.
125. Estimate size before downloading; show unknown if no reliable estimate.
126. Wi-Fi only / mobile data cap / charging preference.
127. Pause/resume/retry/remove queued download.
128. Verify downloaded MP4/HLS and sidecar subtitle presence.
129. Travel Vault: *airplane-mode rehearsal* with actual short decode test on device.
130. Offline quality/compression preview and estimated battery/temperature.
131. Compare original and transcoded clip before accepting conversion.
132. Pin original / roll back transcoded edition.
133. Auto-remove played episodes **only when user opts in**, with recoverable policy.
134. Smart queue reorder, group-by-season, episode language and priority.
135. Add to Favorites/Watch Later/Study Later.
136. Mark Don't Auto Download This Show.
137. Export safe offline manifest and import compatibility report.
138. Duplicate local copy detection with non-destructive review.

### I. Rooms, profile and social

139. Create Watch Room / Join by code or QR / Copy invite.
140. Ready / Not Ready, host request-to-start.
141. Share current progress anchor, not video content.
142. Party drift indicator; "resync with host".
143. Host pause / group pause / individual buffering policy.
144. Late join with source/edition alignment and title mismatch warning.
145. Individual caption, audio, quality and playback preset.
146. Reaction emoji, chat and optional timestamped comments.
147. Spoiler depth enforcement on messages and previews.
148. Rejoin after app restart/network loss without duplicate room.
149. Co-watch queue and vote next episode.
150. Private friend groups and report/block/mute/moderation settings.
151. "Watch later together" invite with time zone and no account leak.
152. Optional share to system Share Sheet, respecting content rights.
153. Existing Discord Presence status **unchanged**, never shared automatically to rooms.

### J. Accessibility, diagnostics and automation

154. Closed-caption quick toggle, VoiceOver output status, Reduced Motion, High Contrast.
155. Larger subtitle and interface font independent of video zoom.
156. Single-handed player controls and left-/right-hand mode.
157. Haptic intensity, disable gesture conflicts, keyboard control shortcuts.
158. Safe-area diagnostics for PiP and landscape.
159. Plain-language error explainer (HTTP, decoding, entitlement, subtitle).
160. Advanced stream information and copyable redacted debug bundle.
161. Buffer graph (last 60 seconds), stall count, dropped frames if API exposes.
162. Data usage per episode and source; user-controlled history retention.
163. Battery/thermal warning before expensive encode or live processing.
164. Source test matrix: probe video, audio, captions and PiP independently.
165. Quick Settings presets: Study, Cinema, Battery Saver, Travel, Low Data, Accessible.
166. Restore factory presets for one episode vs entire application.
167. Configurable shortcuts and Action Search by typing a verb ("sync", "caption delay").
168. Crash-safe playback session restore and optional manual "Report this".
169. Show all enabled capabilities and "why unavailable" explanations.
170. Test every action across Local MP4, HLS, trusted module, AirPlay and PiP, with explicit N/A rather than hiding failure.

**Important:** This is a candidate catalogue of 170 numbered *actions/capabilities*, not 170 independently shippable features. Some are currently present (e.g. normal seeking, PiP, AirPlay, basic download, speed, subtitles, diagnostics, Discord status). Some are conditional on available media/OS/rights (e.g. screenshots, HDR filters, audio EQ, full ASS support). Make the baseline audit before deciding what is truly new.

## 8. Where the rest of the product fits (four tabs unchanged)

| Surface | New destination/feature |
| --- | --- |
| **Home** | Kinetiq Brain search entry; franchise timeline/canon order; Just Released for My Favorites; Time-to-finish picker; hidden-spoiler recommendations; Source Health status; "Watch a random unwatched episode" with filters. |
| **Favorites** | Universal title groups by canonical identity; per-source editions visible; Missing Episodes, Upcoming Season, Unwatched, Rewatch, Dub Arrived; smart collections; Source Passport matching confidence; optional list import/export and tracker sync. |
| **Downloads** | Travel Vault; Quality Forge; Airplane Mode rehearsal; smart per-season queues; storage optimization and undo; file doctor; per-episode language inventory and playback verification. |
| **Settings** | Theme and RGB owner; accessibility and player button layout; Brain privacy/model provider; sync/account/device pair; watch-party safety; player presets; release notification rules; module trust; Discord Presence unchanged. |
| **Inside detail sheet** | Related seasons/specials/OVAs, legal availability, anime calendar, alt titles, voice cast, soundtrack metadata if legally sourced, episode ratings, cast/canon spoilers, watched-depth gated discussion. |
| **Inside module player** | The 170-candidate Power Deck above, contextual one-click actions, explanation of unsupported controls, and player-specific presets. |

## 9. Architectural contract — how to avoid a 4,000-line player

### Shared models

- **KinetiqMediaID**: stable internal UUID; optional canonical external IDs; aliases and edition ID.
- **ProviderMediaRef**: module ID, provider item ID, resource location and trust state. Never rewrite existing provider identifiers.
- **EpisodeIdentity**: season ID, episode number, absolute number, kind (episode/OVA/special/film/recap), release year/edition and language.
- **PlaybackAnchor**: content/episode identity, seconds, duration, last subtitle cue, track preferences, cut offset and confidence. Manual corrector with Undo.
- **ProgressEvent**: per-device timestamp and user intent (started/progress/completed/reset/rewatched) for conflict-free sync; reset and rewatch must not be overwritten by naive max-progress merge.
- **SourceCapability**: declared/observed player protocol, captions/audio, seek/PiP, rights and recent probe outcome; no speculative quality labels.
- **WatchRoomState**: matched episode, logical timeline, host state, participant readiness, drift samples; no video payload.
- **QualityForgeJob**: source authorized file, encoded rendition, presets, progress, thermal state, integrity and original rollback path.
- **PermissionLedger**: which local directory, user data and model service may be read or transmitted, and revocation timestamps.

### Swift ownership

The present project is **Swift 5 mode, iOS 17+**, with no explicitly configured strict concurrency/default actor isolation in the inspected project settings. Plan careful boundaries:

- Data models and diffable immutable snapshots are Sendable where appropriate.
- Shared source probing, subtitle retry queues, sync event storage and encoding jobs belong to focused actors; cancellation is explicit.
- UI-owned state lives on MainActor and narrow view dependencies; off-main work must not block playback or scrolling.
- User-facing features share an independent PlayerAction abstraction; each action declares label, icon, capability, availability reason, handler and diagnostic ID. No hard-coded dead buttons.
- Keep AVPlayer/module runtime adapters stable; add a unified playback capability layer rather than duplicating module versus local player UI.
- Componentize views by panel and feature. Avoid extending existing large ModulePlayerView.swift without extracting reusable model/controller/view slices; this protects compile performance and regression testing.
- VoiceOver, iOS 17 fallback and future iOS 26 APIs need explicit availability guards.

Proposed feature folders (not yet created):

    Kinetiq/Core/Identity/
    Kinetiq/Core/PlaybackContinuity/
    Kinetiq/Core/PlaybackCapabilities/
    Kinetiq/Core/Privacy/
    Kinetiq/Features/Brain/
    Kinetiq/Features/Player/PowerDeck/
    Kinetiq/Features/Player/SubtitleStudio/
    Kinetiq/Features/Downloads/QualityForge/
    Kinetiq/Features/Sync/
    Kinetiq/Features/WatchRooms/
    Kinetiq/Features/ReleaseRadar/
    KinetiqTests/PlayerCapabilityContractTests.swift
    KinetiqTests/IdentityAlignmentTests.swift
    KinetiqTests/QualityForgeRecoveryTests.swift
    KinetiqTests/SyncConflictTests.swift

### Resilience invariants

- N2 matching refuses cross-episode auto-seek on uncertain identity; a user confirmation is the recovery.
- N3 never modifies an original until replacement has been fully decoded/verified and written atomically with rollback.
- N4 syncs history/settings/manifests; actual offline video and protected sources do **not** cross-device automatically.
- N5 room telemetry is consented and ephemeral; server cannot access local media content.
- New AI tools cannot mutate watch state or enqueue 60 downloads without user confirmation.
- All-source search remains exhaustive among *installed trusted* modules; failures are surfaced, not treated as zero results.
- Show owner and model/feature versions in exported diagnostics; redact credentials and stream keys.

## 10. The honest 7 MB → 50 / 100 MB / larger decision

Increasing IPA size is not, by itself, a development milestone. Evaluate features by user value, RAM, app start, battery, heat, download size, licensing, maintenance and whether Apple already supplies the engine.

| Payload | Approximate footprint approach | Recommendation |
| --- | --- | --- |
| Universal identity graph, typed event sync, player deck, accessibility and quality telemetry | Mostly Swift code/data; do not assume fixed MB from LOC | **Ship in base app**. These are the important capabilities regardless of binary size. |
| Transcoding video via AVFoundation/VideoToolbox | Native Apple APIs included in OS; custom support code often far smaller than a full codec toolkit | **Ship native backend first**. Benchmark actual compatible export and audio/subtitle passthrough before introducing new libraries. |
| ASS/SSA anime subtitle renderer and fonts | Additional renderer/dependencies and font assets may add a nontrivial amount | **Optional if quality is proven**. Audit licensing and PiP/AVPlayer constraints. |
| Local voice transcription or subtitle generation | Downloadable ML model weights can run from tens to hundreds of MB or more, depending on model/quantization; Core ML also creates compiled caches | **Optional model pack**, downloaded with Wi-Fi/storage consent; never claim a specific size without measuring the selected artifact. |
| Local embedding or anime personalization model | Also model/runtime-dependent; compact model may fit more easily than general conversational LLM | **Consider only after offline evaluation** against deterministic Compass search. |
| Full conversational local language model | Typically substantially more runtime/model memory than a small metadata engine | Prefer Apple Foundation Models on supported devices, otherwise optional hosted provider or clearly disclosed deterministic fallback. Never silently promise "offline AI" on all iOS 17 devices. |
| Complete offline anime video files | Gigabytes of user data; not an IPA feature | Keep in managed user storage and explicit offline manifest. |

Apple's app-thinning documentation distinguishes compressed app size from the installed/thinned size. Keep an actual post-build size report in CI. A 7 MB IPA can expose powerful built-in OS frameworks; a 100 MB IPA can still be a poor product if it bundles dead libraries. Aim for usefulness, not a number.

### Compression example (not a guarantee)

For a 24-minute video at a **5 Mb/s video bitrate**, payload is about 900 MB (before audio, subtitles and container overhead). If an authorized HEVC encode can preserve acceptable subjective quality at **2 Mb/s**, video payload is about 360 MB, a 60% bitrate reduction. For other inputs, the result may be visually worse or even larger. The resolution can remain 1080p, but pixel dimensions do **not** guarantee the original fidelity. Measure on actual anime footage (flat gradients/banding, fast motion, fine line art, subtitles); compare reference and output with independent perceptual metric plus human inspection; never call it lossless. Preserve source, quality profile and cancel/rollback.

For streaming HLS and DRM-protected sources, do not turn Quality Forge into a stream capture/decryption tool. Only process properly obtained local files or downloadable media the source explicitly permits for this use.

## 11. Prioritization: what earns the first engineering hours

The six fixed priorities N1–N6 remain next. The ranking below is a **dependency order inside one eventual integration**, not a promise to split delivery into many user-visible micro-batches.

| Rank | System | User advantage | Risk | Why now |
| --- | --- | --- | --- | --- |
| **P0** | Identity Graph + Source Passport expansion (N2, J1) | One title, every edition, reliable resume | High | Without it AI, rooms, history and sync can report the wrong episode. |
| **P0** | Playback capability registry + Power Deck (N6) | Professional controls without hidden failure | Medium | Gives 170-candidate plan an organized/testable home. |
| **P0** | Caption/rewind recovery + Subtitle Studio (N6, J4) | Directly fixes real complaints | Medium | High differentiation for anime and already adjacent to existing PiP captions. |
| **P0** | Kinetiq Brain grounded tools (N1) | Ask for personal and cross-source actions | High | Build deterministic trusted tools before generative text. |
| **P0** | Safe Quality Forge proof of concept (N3) | Less offline storage with clear tradeoff | High | Can fail safely while preserving original; requires real device measurements. |
| **P1** | Sync event log and encrypted transport (N4) | Keep one library on every device | High | Must define merge and authentication rather than just "enable CloudKit". |
| **P1** | Persistent Watch Rooms (N5) | Social differentiator | High | Requires sync transport, accurate identity and lawful content delivery. |
| **P1** | Source Flight Control + Recovery Ledger (J3/J6) | Avoid repeated E01-style dead ends | Medium | Reuse existing diagnostics and server-switch UI. |
| **P1** | Release Radar + Spoiler Firewall (J7/J8) | New season alerts that mean what they say | Medium | Metadata exists; need per-provider availability honesty. |
| **P1** | Private Library Doctor / user-approved scoped folder scan (J5) | Makes local and remote media feel one | Medium | iOS sandbox grants restrict what can be indexed. |
| **P2** | Japanese Study Deck and transcript search | Distinctive learning use case | Medium/High | Requires subtitles and careful native renderer support. |
| **P2** | Social comments/reactions and moderation | Greater engagement | High | Only after room privacy, abuse handling and data retention are designed. |
| **P3** | Advanced video filters, AI-generated captions, scene semantic index | Specialist power tools | Very high | Hardware/rights/model-size gated; should not delay sound core playback. |

### Single-integration release gates

1. **Freeze existing contract:** no changes to RPC credential path; retain 4 tabs; preserve data IDs, source names, module trust and 06P1/06O functions.
2. **Build shared models and migration:** import existing history/downloads/favorites; no user-data loss; identity match confidence exposed and manual undo.
3. **Make player controls real:** map each proposed action to implementation and capability; inaccessible ones show a reason. Add a contract test for every action's availability and non-noop handler.
4. **Integrate private AI/search:** use public metadata, user-approved local index and source search; stress privacy, latency and error reporting.
5. **Integrate encoding and sync safely:** cancel/reboot/low-storage/thermal/dueling-devices cases; do not overwrite source or discard progress.
6. **Prove room semantics:** late join, offset mismatch, buffering, reconnect, moderation, spoiler levels, separate captions.
7. **Build with Xcode 26 CI and test on device:** simulator tests, physical iPhone landscape/PiP/AirPlay, one HLS and MP4, external PiP subtitle, airplane mode, module error cases, compare data before/after update.
8. **Check app size as evidence:** compressed IPA, installed/thinned size, optional model/cache sizes, frame rate, background CPU, memory and battery. No success claim without results.

### Must-not-break regression matrix

| Scenario | Expected |
| --- | --- |
| Existing Discord RPC token and status | Value/storage/format unchanged; no new log/upload path. |
| Trusted/untrusted module filtering | Only explicitly trusted modules execute; all trusted search results appear; timeout source reported. |
| Favorite's Source Passport current links | Existing confirmed mapping retained; no auto-removal. |
| Local media open + saved progress | Same file opens after migration and restart. |
| MP4 vs HLS streaming | Both retain seek, subtitles, progress and queue where supported. |
| PiP local/module/external subtitles | Existing working flows remain; unsupported pipeline shows truthful status. |
| Offline Downloads/Travel Vault | Current entries remain; file health and on-device offline test still required. |
| Player theme and 4-tab shell | No player-themed controls overlay main-app Settings or erase theme selections. |
| CPU/battery/thermal | Scans, encodes, and AI tasks cancel or suspend without UI freezes. |
| iOS 17 baseline / iOS 26 AI features | Build succeeds on baseline; new APIs gated and unavailable features explained. |

## 12. Research links and provenance

Research was conducted against official provider documentation, open-source project documentation, primary developer APIs and **anecdotal** 2025–2026 viewer discussions. Provider capabilities are time-sensitive and device/region/subscription-specific. This document makes **no statistically representative claims** about review frequency.

### Mainstream services, established features

1. Netflix, Smart Downloads: https://help.netflix.com/en/node/122916
2. Netflix, Downloads for You: https://help.netflix.com/en/node/119204
3. Netflix, Download Next Episode: https://help.netflix.com/en/node/101262
4. Netflix, saved Moments/clips: https://help.netflix.com/en/node/210664027435620
5. Crunchyroll, SharePlay: https://help.crunchyroll.com/hc/en-us/articles/20365134443668-Crunchyroll-Shareplay
6. Crunchyroll, release calendar: https://help.crunchyroll.com/hc/en-us/articles/22745725145364-Is-there-a-release-calendar-available
7. Crunchyroll, offline season download: https://help.crunchyroll.com/hc/de/articles/19203280609172-Wie-lade-ich-Inhalte-herunter-um-sie-offline-anzusehen
8. Crunchyroll, accessibility: https://help.crunchyroll.com/article/accessibility-features
9. Amazon Prime X-Ray AI recaps: https://www.aboutamazon.com/news/entertainment/amazon-prime-video-x-ray-recaps
10. Amazon AI video recap: https://www.aboutamazon.com/news/entertainment/ai-plot-summary-video-recaps-prime-video
11. Amazon Alexa+ scene jump: https://www.aboutamazon.com/news/devices/fire-tv-alexa-plus-jump-to-the-scene
12. Apple TV InSight and Enhance Dialogue: https://support.apple.com/en-al/guide/iphone/iphaec9fc22f/ios
13. YouTube, conversational Ask YouTube: https://support.google.com/youtube/answer/14110396
14. Plex Universal Watchlist and Discover: https://support.plex.tv/articles/universal-watchlist/
15. Plex Discover: https://www.plex.tv/discover/

### Anime, local-player and API foundations

16. Viki Learn Mode officially retired in 2023: https://support.viki.com/hc/en-us/articles/17924295071251-Sunsetting-of-Learn-Mode-Feature
17. mpv stable manual (A/B, subtitle delay, dual captions, seek): https://mpv.io/manual/stable/
18. mpv input commands: https://github.com/mpv-player/mpv/blob/master/DOCS/man/input.rst
19. Jellyfin structured media segments: https://jellyfin.org/docs/general/server/metadata/media-segments/
20. Jellyfin chapter thumbnails: https://jellyfin.org/docs/general/server/metadata/chapter-images/
21. Infuse feature overview: https://firecore.com/infuse
22. AniList Media relations and schedules: https://docs.anilist.co/reference/object/media
23. AniList relation types (sequel, prequel, parent): https://docs.anilist.co/reference/enum/mediarelation
24. Trakt official scrobbling and watchlist API: https://developer.trakt.tv/
25. Simkl official API repository with API usage caveats: https://github.com/SIMKL/API
26. libass ASS/SSA renderer: https://github.com/libass/libass
27. Netflix VMAF perceptual comparison: https://github.com/Netflix/vmaf
28. FFmpeg licensing: https://ffmpeg.org/legal.html

### iOS engineering constraints, official sources

29. User-granted directory access/security-scoped URL: https://developer.apple.com/documentation/uikit/providing-access-to-directories
30. Group Activities entitlement: https://developer.apple.com/documentation/xcode/configuring-group-activities
31. Foundation Models availability: https://developer.apple.com/documentation/foundationmodels
32. Foundation Models tasks and supported devices: https://developer.apple.com/documentation/foundationmodels/generating-content-and-performing-tasks-with-foundation-models
33. VideoToolbox compression session: https://developer.apple.com/documentation/videotoolbox/vtcompressionsession
34. AVFoundation alternative video export: https://developer.apple.com/documentation/avfoundation/exporting-video-to-alternative-formats
35. AVPlayer stall counts: https://developer.apple.com/documentation/avfoundation/avplayeritemaccesslogevent/numberofstalls
36. Apple size reporting/app thinning: https://developer.apple.com/documentation/xcode/reducing-your-app-s-size
37. OpenAI Whisper official model table: https://github.com/openai/whisper
38. WhisperKit Core ML implementation: https://github.com/argmaxinc/argmax-oss-swift

### Firsthand user feedback, not prevalence estimates

39. Crunchyroll: hide accidental Continue Watching separately from erased history (Aug 2026): https://www.reddit.com/r/Crunchyroll/comments/1vrdd1p/things_i_wish_crunchyroll_would_change/
40. Crunchyroll: missed new seasons because dubs changed sort order (Jul 2026): https://www.reddit.com/r/Crunchyroll/comments/1uvuui1/why_is_there_no_way_to_view_if_there_is_anything/
41. Crunchyroll: misordered saved shows (Nov 2026): https://www.reddit.com/r/Crunchyroll/comments/1xmbjxs/new_episodes_from_my_list_dont_show_at_top_after/
42. Infuse: temporary captions after a 10-second rewind (Nov 2025): https://www.reddit.com/r/infusevideoplayer/comments/1ozzmps
43. Infuse: background subtitle retry after 503 + Retry-After (Oct 2026): https://www.reddit.com/r/infusevideoplayer/comments/1xe3czl/retry_external_subtitles_that_are_not_ready_yet/
44. Infuse: forced captions and progress concerns (Jul 2026): https://www.reddit.com/r/infusevideoplayer/comments/1vbo3vc/occasional_subs_not_displaying_a_couple_of_update/
45. Plex: lost Watch Together on newer clients (Sep 2025): https://www.reddit.com/r/PleX/comments/1nl7c2g/missing_watch_together/
46. Plex: Nov 13 2026 discussion of Watch Together's planned return, including persistent-room user wish: https://www.reddit.com/r/PleX/comments/1xutcme/watch_together_is_finally_coming_back/
47. Plex: subtitle adjustment control complaint (Oct 2026): https://www.reddit.com/r/PleX/comments/1xagh1h/did_they_remove_the_option_to_delay_and_speed_up/

## 13. Final decision

**Greenlight the six locked priorities as the next integrated Kinetiq expansion**, with universal identity and capability checks as the shared foundation. The most defensible unique experience is:

> **"I can search, understand, play, transfer, repair, learn from, save and watch the same anime with friends—across my trusted sources and my own files—without losing my place or my preferences."**

Do not call the implementation finished until CI, device tests, data migration, failure recovery and privacy controls all pass. Keep this specification as the durable checklist; mark future items with implementation paths and test evidence, not just feature names.

---

# Part 08 — Eight-repository source compatibility programme

**Original source:** `docs/ROADMAP_8_REPOSITORY_2026-11-08.md`

---

# Eight-Repository Integration Programme -- November 2026

**Research checkpoint:** 8 November 2026. **Scope:** Phases 2, 4, 5, 6, 7, 8, 10, 11 and 12.
**Kinetiq reference:** [`main` at `4a74bbe73ac59d0e85b6bdaadd3e0faadb32be6b`](https://github.com/Haimiya612/Kinetiq-iOS/tree/4a74bbe73ac59d0e85b6bdaadd3e0faadb32be6b).
**Principle:** The original twelve phases and all previous unchecked tasks remain in force. This section adds engineering detail and acceptance gates; it does not override or silently complete earlier work.

## Decision record and verification status

The audit compared eight GitHub repositories, repository manifests/indexes, selected full source files and relevant tests/docs. It was **not** an exhaustive line-by-line audit of every file, a cryptographic certification, a live-website availability guarantee or an iPhone playback pass. Do not label those activities complete until their evidence exists.

- **Preserve the working native video path.** Kinetiq already has JavaScriptCore, `fetchv2`, timed calls, cookies, redirects, stream-header parsing, native AVPlayer, quality preferences, subtitles and server-health history. **AniWorld has reportedly begun playing on the user's device**, which is encouraging anecdotal evidence, not a reproducible regression certificate. Never discard the player/runtime to implement another module format.
- **Correct the discovery contract.** Synthetiq One, Synthetiq Anime, Synthetiq Flux and AniWorld expose optional `discoveryHome()` and `discoveryFeed(feedId, page)`. Source-provided Home sections are distinct from `searchResults` and must not be fabricated from genre suggestions.
- **Separate distribution formats.** Player `repository.json` + ZIP + local `module.json`/`index.js`, Manga Sources `index.json` + loose manifests/entry scripts, AROKI declarative signed connector indexes and AnyGo source JSON are *different contracts*. No importer should guess one format from another.
- **Separate integrity from authenticity.** A valid package SHA-256 and manual user approval do not authenticate a publisher. Signed catalogs require known, independently pinned public keys and exact canonical-message verification; unsigned community catalogs must remain visibly separate.
- **Report the evidence level.** Distinguish `CONTRACT_PASS`, `FIXTURE_PASS`, `LIVE_NODE_PASS`, `IOS_RUNTIME_PASS`, `PARTIAL` and `FAIL`. Successful search, 200 HTTP, returned stream URL, playable segment and physical iPhone playback are **not interchangeable**.
- **Maintain independent Kinetiq identity and user data.** Preserve source-provided module names, IDs, stable source family identity, favorites, watched progress and local queue. Never silently reset user data, relabel a language or switch source/provider because a stream failed.

### Audit inventory (not a live provider-availability claim)

| Reference | Observed snapshot | Engineering application |
| --- | --- | --- |
| [kas021/Synthetiq-Modules](https://github.com/kas021/Synthetiq-Modules) | 38 advertised modules (31 video, 6 image, 1 music); signed production index | Production versions, ZIP package integrity, quality/release rules |
| [kas021/Module-Testing-PL](https://github.com/kas021/Module-Testing-PL) | 45 advertised (38 video, 6 image, 1 music); unsigned test index with mixed per-module signatures | ECDSA verification, release-revision binding, imports, fallback/artwork testing |
| [Synthetiq-HQ/synthetiq-manga-sources](https://github.com/Synthetiq-HQ/synthetiq-manga-sources) | 47 entries: 36 page-image, 4 text, 3 publication, 4 audio | Loose-file importer, reader contracts, `pagev2`, certification |
| [kas021/AROKI-Connectors](https://github.com/kas021/AROKI-Connectors) | 11 video connector index entries | Sandboxed declarative operation descriptors, immutable releases |
| [kas021/Testing-Modules-AR](https://github.com/kas021/Testing-Modules-AR) | 4 experimental connector index entries | AniWorld Home regression, Flux/Anime qualification |
| [kas021/AnyGo-Sources](https://github.com/kas021/AnyGo-Sources) | 1 Synthetiq One source | Small typed API resolver and episode artwork templates |
| [kas021/Testing-Modules-1-2-3-4](https://github.com/kas021/Testing-Modules-1-2-3-4) | 2 unsigned FRAnime test modules | Flat ZIP/bundle build rules, IDs, archive safety and redirect fixtures |
| [Haimiya612/Kinetiq-Modules](https://github.com/Haimiya612/Kinetiq-Modules) | 43 current module folders and 38 backup folders; 38 backup/current matches byte-identical | Exact V3/V4 JavaScript and manifest regression fixtures |

**Archive preservation:** Five current extracted module IDs not present in the production index snapshot are `ev01-v1`, `latanime-v1`, `stcine-v1`, `synthetiq-movies-v1` and `yastream-v1`. Retain them as historical fixtures, *not* as presumed current production offers. Extracted-vs-catalog version examples: Flux 1.0.3-beta.5 vs TEST beta.8; Shahiid 2.1.2 vs production 2.1.3-beta.3; AniPM beta.4 vs TEST beta.5; AniKoto beta.2 vs TEST beta.3. The extracted Flux manifest has conflicting `moduleVersion` beta.5 and `version` beta.4, which needs a validation warning. Do not mutate historical packages merely to make versions match.

## Release train: 05I–05O (Phases 5 and 6 with supporting Phases 2, 4, 11, 12)

**Priority:** P0 = correctness / regressions / device blocking; P1 = security and user-facing integration; P2 = lifecycle and quality. Batches are engineering deliveries, **not** phase-completion certificates. Batch labels refer to this integration train even when existing work is shared between batches.

### Batch 05I -- Physical-device video baseline (P0)

**Status: [ ] Device evidence pending.** AniWorld intermittently working is a valuable test case. Current source playback already handles a number of redirect, cookie and stream alternatives, but results are provider- and device-dependent.

- [ ] Record source ID, installed version, package hash, source type and attempted route (without logging signed URLs, headers, tokens or cookies).
- [ ] On iPhone, test Synthetiq One, Anime, Flux and AniWorld: search → details → episodes → stream resolution → AVPlayer ready → at least 30 seconds playback → seek → audio/subtitle/quality → resume.
- [ ] Test HLS master/variant/media playlist, key and segment request classes, including `Referer`, `Origin`, user agent, cookies and cross-host redirects.
- [ ] Confirm a previously working AniWorld episode still plays before and after the next patch; record one passing and one failing test case if available.
- [ ] Re-test cold start, 403, 429, empty response, timeout, alternate server and repeated retry; never consider returned HTTP 200 sufficient.
- [ ] Preserve the 05I log/result as a sanitized regression baseline, identifying `RESOLVED`, `MEDIA_BYTES_OK`, `AVPLAYER_READY`, `ADVANCING`, `SEEK_OK`, `AUDIO_OK`, `CAPTION_VISIBLE` separately.

**Exit:** Physical-device pass/fail report with exact installed module versions and an explicit header/redirect diagnosis; no unverified claim of full provider certification.

### Batch 05J -- Contract and regression fixture suite (P0)

**Status: [ ] Unmerged delivery candidate / Xcode execution pending.** A separate Kinetiq 0.4.0/05J ZIP was prepared on 8 Nov 2026 with discovery code and six proposed tests. This is not proven merged into `main` or compiled; do not check it off simply because a ZIP exists. The earlier research plan called discovery 05K; that functionality is now included in the combined 05J candidate, with 05K retained for integration hardening.

- [ ] Build sanitized, deterministic input/output fixtures from representative *authorized* extracted V3/V4 modules; preserve original identities and maintain a fixture provenance manifest with SHA, version and relevant handler.
- [ ] Test `searchResults`, `extractDetails`, `extractEpisodes`, `extractStreamUrl` and optional `discoveryHome` / `discoveryFeed` with true provider response shapes.
- [ ] Test source-specific `href`/ID behavior; nested `streams`, `servers`, `qualities`, HLS vs MP4 hints, per-variant headers, subtitles, empty/error objects, duplicates and malformed URLs.
- [ ] Test `fetchv2` methods, `followRedirects: false`, bounded `maxBytesHint`, binary response bytes, 3xx `Location`, case-insensitive headers, timers, 403/429/cold starts and oversized bodies.
- [ ] Test ZIP root layout (`module.json` and `index.js`), SHA-256, identity, version mismatches, incomplete manifests, caps, unsafe paths and unsupported contract revisions.
- [ ] Run test fixtures in GitHub Actions without depending on real provider uptime, then compare live behavior separately with 05I.

**Exit:** Green XCTest suite on a specified commit/Xcode version, with sanitized fixture sources and explicit known gaps. Parsing a Swift file is not an executed test.

### Batch 05K -- Real source Home and discovery hardening (P1)

**Status: [ ] Implementation candidate exists in 0.4.0 ZIP; merge, build and on-device validation pending.** Keep the already-prepared optional Home implementation, then verify the full app route.

- [ ] Call `discoveryHome()` only if exported; decode real `sections`, `id`, `title`, `style`, `items` and `viewAll` descriptors with bounds.
- [ ] Call `discoveryFeed(feedId, page)` from source-advertised links; support `hasMore` and safe pagination without guessed page counts.
- [ ] Support `href`/ID media identity, poster fallbacks, module-supplied FAST/cached flags and source-provided metadata without renaming or inventing rankings.
- [ ] Make discovery errors and absent optional handlers fall back to existing search/favorites/Continue Watching, not an empty or crashing Home.
- [ ] Add per-source stale-response cancellation, refresh, pagination deduplication and separate loading/error/empty states.
- [ ] Confirm AniWorld Home is not confused with a successful search; test Synthetiq One, Anime and Flux separately.

**Exit:** On-device Home → details → episodes → playback for at least one real catalog item per available test source, plus passing fixtures and no regression to local Home.

### Batch 05L -- Publisher identity, signing and provenance (P1, security gate)

**Status: [ ] Planned.** Current Kinetiq package hashing is **not** publisher verification.

- [ ] Create typed repository trust states: trusted verified publisher, community manually trusted, invalid signature, retired, revoked and incompatible.
- [ ] Verify production repository and package descriptors with independent trusted P-256 public-key pins; use CryptoKit SHA-256/ECDSA raw 64-byte (`r || s`) signatures and exact canonical newline-field order **only** for the appropriate schema.
- [ ] Verify signed revision (`publishedAtMs`), repository ID, package path, checksum, module ID/family/number and version; reject malformed Base64, duplicate identities and tampered revisions.
- [ ] Keep TEST public keys separate from production trust; do not promote the public example/test keys to production authority.
- [ ] Permit explicitly confirmed unsigned community sources where policy allows without silently downgrading a previously trusted signed installation.
- [ ] Keep separately signed native subtitle providers and artwork metadata separate from module trust; never infer that one signature authenticates another asset class.
- [ ] Show the publisher, source URL, installed SHA, version, advertised version and trust reason in management UI.

**Exit:** Tamper tests cover signed index, signature bytes, revision, package bytes, mismatched owner and trust downgrade; only verified keys receive a verified badge.

### Batch 05M -- Network isolation and HLS transport (P1, security/reliability gate)

**Status: [ ] Planned; preserve AniWorld's working transport during changes.** The undocumented AVFoundation HTTP header-field option is only best-effort and does not guarantee headers on child HLS requests.

- [ ] Enforce HTTPS and a per-module host allowlist on initial requests and **every redirect**, including refreshed DNS/public-address checks and rejection of local, loopback, link-local, private and credentials-in-URL targets.
- [ ] Restrict forbidden request headers; do not leak source credentials or cookies to unrelated hosts, to UI diagnostics or to persistent cache keys.
- [ ] Keep bounded response bytes, deadlines, concurrency, host cooldown, cancellation and retry handling; distinguish 403, 429, redirects, source-side empty data and binary/media errors.
- [ ] Evaluate a safe native HLS transport solution for header-dependent child requests, without claiming undocumented AVURLAsset options guarantee success.
- [ ] Validate media bytes rather than suffix alone when required; distinguish HLS playlists, TS/fMP4 segments, encryption keys and direct MP4 media.
- [ ] Handle cross-host redirects securely; test signed URL expiry and refresh without persisting URLs or tokens.

**Exit:** Both private-host/redirect attacks and legitimate authorized header-dependent media fixtures are covered; real iPhone playback still works.

### Batch 05N -- Updates, immutable releases and rollback (P2)

**Status: [ ] Planned.** A cached catalogue, archived package or installed copy does not imply a current source.

- [ ] Compare installed version/hash against the current advertised production or testing repository entry and display status: current, update available, experimental, retired, unlisted, incompatible, repository unavailable.
- [ ] Preserve installed modules, saved titles, history, favorites and downloads when a listing disappears or a repository is disconnected.
- [ ] Stage updates atomically; verify signatures/identity/zip bounds before swapping, retain a last-known-good package by hash and roll back if post-install validation fails.
- [ ] Do not silently import a TEST identity over production or downgrade publisher trust; do not overwrite immutable release assets.
- [ ] Add opt-in preview for separately hashed artwork packs and explicit source-ID-based asset matching.
- [ ] Allow fallback mappings only after verified title/season/episode/language/source equivalence and user consent; avoid arbitrary cross-source identity guesses.

**Exit:** Update, downgrade refusal, rollback and repository-disconnection tests preserve user data.

### Batch 05O -- Diagnostics, source quality and certification UX (P2)

**Status: [ ] Planned.** Source responsiveness is not equivalent to content correctness.

- [ ] Separate status for repository validity, fixture behavior, live handler result, decoded media, native AVPlayer startup, seeking, audio language, subtitles and physical device.
- [ ] Derive real HLS/MP4 resolution when observable, keep Auto only when appropriate, and label preferred-quality caps as preferences rather than exact locks.
- [ ] Preserve provider-provided Dub/Sub and captions; never fabricate a track or claim spoken language from a source label alone.
- [ ] Group seasons naturally while respecting source order and keeping specials/films distinguished; do not invent missing seasons.
- [ ] Build source health, safe copyable redacted diagnostics, rate-limit cooldown and user-visible supported/unverified badges.
- [ ] Introduce a compact module certification matrix with `CONTRACT_PASS`, `FIXTURE_PASS`, `LIVE_NODE_PASS`, `IOS_RUNTIME_PASS`, `PARTIAL` and `FAIL` and dated, version-bound evidence.
- [ ] Add a release gate: test at least three representative titles including the reported failing title; validate first/middle/latest episode routes and one full playback/seek path on iPhone.

**Exit:** One source has reproducible, version-specific certification evidence and no sensitive URLs/cookies/tokens appear in results.

## Phase crosswalk and future work -- existing phase numbering preserved

### Phase 4 -- Shared catalogue and metadata

- [ ] Define Kinetiq-owned `MediaItem`, `Episode`, `Chapter`, `StreamChoice`, `SourceReference` and `ArtworkReference` models independent of distribution format.
- [ ] Keep original source identities distinct from optional shared metadata IDs (e.g. MAL/AniList), never collapse two titles solely from display-name similarity.
- [ ] Add exact/season-aware search presentation, explicit movie/OVA/special grouping, and optional artwork-only packs with no media authorization implication.
- [ ] Allow media artwork previews and generation only through appropriate authenticated/cache-scoped flows.

### Phase 5 -- Independent repository adapters and module SDK

- [ ] Implement a strict Player ZIP/repository adapter with V3/V4 capability negotiation, `moduleVersion` vs `version` consistency warnings and per-handler contract tests.
- [ ] Implement a separate Manga Sources loose-file index/manifest/script/icon importer (contract v1) with index → manifest → script/icon SHA integrity and explicit trust.
- [ ] Implement an opt-in AROKI **declarative** connector adapter: signed `index.json`, immutable manifest digest, typed HTTPS methods, selectors/transforms, bounded mirror steps; no implicit execution of downloaded JS.
- [ ] Implement an opt-in AnyGo simple source adapter for declarative catalogue URL, resolver route, header mapping, language flags and artwork templates; avoid transferring embedded demo/API secrets to production.
- [ ] Publish Kinetiq module authoring, manifest/schema/version, exact handler return-shape, trust and testing documentation.
- [ ] Preserve high-quality, sanitized fixtures for historical 43-module archive; maintain a machine-readable inventory and file-by-file/line-by-line audit **before** claiming complete code review.

### Phase 6 -- Streaming Engine (not the manga phase)

- [ ] Complete P0/P1 media transport and header propagation gates before treating remote streams as stable.
- [ ] Preserve actual source label, server, HLS variant, effective non-secret header-name set, subtitle metadata and evidence-based failover.
- [ ] Validate stream availability and media data independently of source search results; isolate per-host and per-request failures.
- [ ] Keep source-resolving modules separate from Kinetiq's local/native player so device fixes do not require source-name changes.

### Phase 7 -- Manga & Image Reader

**07A -- Loose-file source importer:**
- [ ] Parse `index.json`, `modules/<slug>/manifest.json`, `index.js` and icon descriptors; verify SHA and identity/host/capability rules; reject untrusted or unsafe scripts and local-HTTP fallback URLs.
- [ ] Support `pageImages` module handlers: search, details, `extractChapters`, `extractImages`; handle complete pagination, chapter ordering, stable IDs, per-image request headers and bounded image caching.

**07B -- Reader experience:**
- [ ] Build manga Home/details/chapter reader, vertical/horizontal/RTL reading, zoom, image prefetch, chapter/page progress, bookmarks, favorites and offline reading.
- [ ] Support source-image failures honestly: HTML/challenge instead of image, missing page, 403/429, expired URL, mixed HTTP origins and scrambled-image metadata.

**07C -- Restricted interactive web bridge:**
- [ ] Prototype `pagev2` only when explicitly declared by an approved module; use isolated ephemeral WKWebView, per-hop allowed-host policy, strict time/response limits and no app credentials or unrestricted JavaScript capabilities.
- [ ] Do not describe a JSCore `fetchv2` substitute as equivalent to browser-backed page state, or promise protected sources will work without live iOS verification.

**07D -- Text/publications:**
- [ ] Add `extractText`/`extractResources`, HTML/text sanitization, typography/bookmarks, EPUB/PDF file safety and legal/public-license metadata where required by the source; content safety and content rights are separate checks.

### Phase 8 -- Music, Phase 9 -- Servers/TV, Phase 10 -- Downloads/Sync

- [ ] Treat the manga index's `audio` entries and Player `music` modules as **new separate audio contracts**, not video or manga readers with renamed tabs. Add background playback, Now Playing controls and music metadata after a dedicated threat model.
- [ ] Explore Live TV only with a genuine source type, time/EPG semantics, media health and rights/authorization checks; do not infer Live support from merely finding stream URLs.
- [ ] Extend verified media-specific downloads to audio, publications and manga after video offline playback/retry/cleanup tests pass; support cancellation, resume, expiring URLs and storage quotas.

### Phase 12 -- Independent release gates

- [ ] CI: source formatting/lint, Swift syntax, full compile/link, XCTest suites and package-security checks on **the exact commit** proposed for release.
- [ ] Integration: installer/repository → source Home → search → details → episodes → stream → AVPlayer with module-version and source IDs preserved.
- [ ] Device: iPhone startup, play/seek/resume, audio/subtitle language, quality, PiP/AirPlay if relevant, long playback and memory; keep simulator, Node and device evidence distinct.
- [ ] Security: publisher-signature pinning, redirect/public-address/host policy, ZIP paths/hashes, raw credentials in logs, fail-closed boundaries and private data retention.
- [ ] Release: documented changed files, test commands/results, failed tests, known source-side limitations, reversible update and user-visible release notes; do not claim fully certified from static analysis alone.

## Sequencing and release acceptance

| Gate | Dependencies | Completion evidence |
| --- | --- | --- |
| Playback safety, 05I | Existing v0.3 source + actual installed modules | Physical-device regression record |
| Compatibility, 05J | 05I sample shapes + extracted 43-module archive | Exact fixture/XCTest reports |
| Discovery, 05K | 05J decode and real optional handlers | Home/feed tests + iPhone details/play path |
| Publisher trust, 05L | Verified production key ownership | CryptoKit tamper suite + explicit trust state UI |
| Network and HLS, 05M | 05I failures and 05L trust policy | Per-redirect host tests + iPhone media checks |
| Lifecycle/certification, 05N–05O | Verified install/update transport and diagnostics | Rollback tests + honest evidence badge |
| Manga, 07A–07C | Separate indexed format and web-bridge permissions | Fixture, reader and iOS WKWebView tests |
| Later audio/connector expansion | Ownership/licensing review, typed contract architecture | Format-specific tests and native playback/reading |

**Release milestone target:** The next *candidate* is called **Kinetiq 0.4.0 -- Module Discovery and Compatibility**. The prepared 05J ZIP is not an installed binary and not automatically a shipped version. Version/date/title are provisional until source merge, CI and device checks pass. Keep incomplete existing Phase 1–12 items unchecked even when their code appears present.

**No scope deletion:** This programme augments the original roadmap. Earlier Phase 2 PiP/subtitle/quality requirements, Phase 3 library tasks, Phase 9 personal servers/tvOS, Phase 10 downloads/sync and Phase 11 personalization remain intact and are not replaced by the module-engine train.

---

# Part 09 — Existing implementation audit and duplicate reconciliation

**Original source:** `docs/ROADMAP_RECONCILIATION_2026-11-16.md`

---

# Kinetiq — repository and batch reconciliation (16 November 2026)

This is a **source audit**, not a claim that GitHub Actions compiled or the
physical iPhone accepted any new change. The iOS baseline is
`Haimiya612/Kinetiq-iOS@b5e832ca0d8d1f6720f06f89df07b6108c81f358`.
The Batch 06O season queue edits accompanying this report are local changes
*after* that commit and have not been pushed to GitHub.

## What was inspected

| Repository | Purpose | Finding |
| --- | --- | --- |
| [Kinetiq-iOS](https://github.com/Haimiya612/Kinetiq-iOS) | Native iOS | Four-tab SwiftUI shell, local and module players, module library, per-episode MP4/HLS offline store, metadata enrichment and Discord integration in source. The old README and Phase 10 checkboxes described an earlier state. |
| [Kinetiq-Modules](https://github.com/Haimiya612/Kinetiq-Modules) | Unified module catalogue | Eight upstream catalogues combined in metadata. The checked-in snapshot contains 152 entries; only 43 are video ZIP candidates (3 local + 40 upstream). `npm test`: 5 passed; `npm run check`: passed. Neither proves device playback. |
| [Kinetiq](https://github.com/Haimiya612/Kinetiq) | Kotlin/Quest/Android project | A distinct planned platform with its own roadmap. Do not mark iOS functionality complete from Kotlin code or delete its roadmap as a duplicate. |
| [VRPQuest](https://github.com/Haimiya612/VRPQuest) | Upstream Kotlin fork | Not a Kinetiq-iOS implementation or a completed batch. Do not merge its code into iOS to satisfy an iOS checkbox. |

The iOS `docs/ROADMAP.md` contains 12 phases plus a historically dated
eight-repository research section. Its old 05I–05O candidate statuses and
provisional 0.4.0 wording do not describe the current state of `main`.
`Kinetiq-Modules` labels its eight-repository catalogue work **Batch 07A**;
that is *not* the iOS roadmap's Phase 7 manga reader. Keep those namespaces
separate in future planning.

## Duplicate and overlapping work to stop reimplementing

| Original descriptions/batches | Action | Acceptance still needed |
| --- | --- | --- |
| Phase 1 four tabs and Phase 3 Home/Library navigation | **Implemented once; both checkboxes reconciled** | Future media-library *data unification* belongs to 06P, not another tab redesign |
| Phase 2 and Phase 6 audio/subtitle/quality, PiP and player retry | Keep a single native player implementation and one reusable verification suite | Quality support differs by stream; offline and PiP subtitle combinations still need source/device checks |
| Phase 3 Favorites vs 03A–03D remote history/Favorites | Existing local/module favorites stores remain; no second favorites UI | Link matching titles cautiously under shared 06P media identity |
| Phase 4 discovery versus 05J/05K/06Q | Reuse existing source browsing, metadata, calendar and pagination work | Device test cross-source search, pagination, trailers, and ambiguous title matches |
| Phase 5 repository management versus 05L–05O/06S | Reuse module installation and update center; don't rebuild catalogue ingestion | Signed provenance, verified rollback, trust policy, module isolation, live compatibility certification |
| Phase 10 downloads versus 06K/06N/06O | Keep current `KinetiqOfflineDownloadStore`; extend it for seasons | Airplane Mode, HLS/media selections, background recovery, storage pressure |
| Phase 11 themes versus earlier overhaul batches | Keep settings-owned theme preferences and existing Home/Player redesign work | Each full theme and system component needs iPhone layout/accessibility regression |
| `Kinetiq-Modules` 07A federation versus iOS Phase 7 | **Catalogue complete as a separate project; no duplicate 8-upstream merge batch** | Actual manga/novel runtime/reader and adapters still missing |

Historical batch numbers document deliveries, not acceptance of every task in
their named phase. No unchecked manga/music/cloud/task is being marked done
simply because metadata or a placeholder is visible.

## Verified in source vs unresolved

**Verified from source and local tests:**

- `MainTabView.swift` defines Home, Favorites, Downloads and Settings.
- `HomeView.swift` contains the module picker, Video/Manga selection, and
  a local-library entry point. Manga remains placeholder UI.
- `KinetiqOfflineDownloads.swift` has background MP4 sessions, HLS asset
  sessions, persistent download entries, queue/pause/resume/remove, size
  records, offline file checks, and individual episode/source IDs.
- `KinetiqOfflineViews.swift` presents per-episode quality/track options and
  the new season queue-preparation workflow.
- The `Kinetiq-Modules` checks described above pass in Node 24.
- `Kinetiq-iOS`'s six Python roadmap-merger tests pass locally.

**Not proven:**

- iOS Swift compilation in this Linux environment (no Xcode/Swift toolchain).
- Current unsigned IPA quality, code-signing, PiP, subtitles, local library
  matching, batch download completion, or real offline playback on iPhone.
- Source-specific failures: user reports Synthetiq Flux broken, MegaKino
  fixed; current live URLs and modules must be retested before changing that.
- Compatibility of any module just because its ZIP is listed and hashed.

## Next unique work packages

1. **06O — Offline acceptance:** Test one MP4 and one HLS on iPhone in
   Airplane Mode; test restart, cancellation, resume, subtitle selection,
   quality, storage and the new season queue. Record source/episode IDs and
   failures without publishing protected stream URLs.
2. **06P — Unified media identity:** Introduce linked provider references
   while preserving module ID, local file ID, language and episode progress.
   Ask for user confirmation when two titles are ambiguous.
3. **06Q — Discovery verification:** Test calendar all-source navigation,
   automatic browsing, trailer handling, and actual metadata coverage.
4. **06R — Source-safe player recovery:** Retry/fail over only when series,
   season, episode, language and playback position are proven to match.
5. **06S — Package/runtime certification:** Publisher trust and signatures,
   safe updates/rollback and per-module live iOS test matrix.
6. **Phase 7/8:** Reader and dedicated music engine after 06O/06P are sound.

## Kinetiq offline package and compression proposal

The desired experience is a small offline copy that reopens normally at
720p/1080p with subtitles. **A ZIP cannot create a dramatically smaller but
bit-for-bit identical copy of an already compressed video** in general.
Quality and storage must be treated as a measured tradeoff.

Recommended architecture:

1. Prefer a provider's genuinely available lower-bitrate HLS rendition.
   The current app's Storage Saver setting already selects advertised
   variants; fixed-bitrate MP4s do not become smaller just by choosing it.
2. For authorized files that permit re-encoding, experiment with native
   HEVC/H.265 conversion using `AVAssetReader`/`AVAssetWriter` or supported
   export presets. Benchmark sample clips on a *physical iPhone* for
   artifacts, subtitles, battery, temperature, encoding time and file size.
   A 1080p dimension may stay 1080p even with fewer encoded bits, but exact
   image quality cannot be guaranteed.
3. Store a **Kinetiq offline manifest** for title/source/episode metadata,
   actual codec, duration, resolution, bytes, captions and integrity. Keep
   the playable native MP4 or Apple HLS `.movpkg` as files; AVPlayer should
   receive a normal file/asset URL. A ZIP is suitable for optional import or
   export, not direct random-access playback or HLS segment delivery.
4. Avoid simultaneous originals and converted duplicates without capacity
   checks; use atomic replacement only after the new file plays and passes
   checksum/metadata validation. Preserve original playback progress.
5. Never bypass DRM, export keys, or media-provider restrictions. Compress
   only media the user is authorized to keep and process.

Illustrative bitrate math (not a predicted result): for a 24-minute episode,
5 Mbps of video data is about 900 MB; 1.5 Mbps is about 270 MB before audio,
subtitles and container overhead. A 70% *bitrate* reduction is not a 70%
*quality-preserving* guarantee. Some anime scenes retain attractive quality
at substantially lower bitrates; others show visible artifacts.

## Device acceptance for season downloads

- [ ] A source with explicitly labelled Season 1 exposes **Download Season 1**.
- [ ] A flat source list shows **All Listed Episodes**, with no invented S1.
- [ ] Sub/Dub availability is checked per episode and never auto-switched.
- [ ] Queueing an existing episode does not produce a duplicate entry.
- [ ] Resolve and queue failures identify the episode, while other episodes
  can continue preparing.
- [ ] The 60-episode ceiling is enforced; dismissing/stopping only prevents
  further queue preparation and does not cancel already queued downloads.
- [ ] Background transfers persist across app restart, but unfinished batch
  *resolution* is not falsely claimed to resume itself.
- [ ] Real MP4 and HLS downloads work offline, including applicable subtitles,
  correct resolution, and cleanup after deletion.

References: [Apple AVFoundation offline HLS](https://developer.apple.com/documentation/avfoundation/using-avfoundation-to-play-and-persist-http-live-streams),
[Apple background downloads](https://developer.apple.com/documentation/foundation/downloading-files-in-the-background),
[Apple media export](https://developer.apple.com/documentation/avfoundation/avassetexportsession),
and the [App Review Guidelines](https://developer.apple.com/app-store/review/guidelines/).

---

# Part 10 — OMEGA physical-iPhone verification checklist

**Original source:** `docs/KINETIQ_OMEGA_IPHONE_ACCEPTANCE_2026-11-22.md`

---

# Kinetiq Ultra-Mega OMEGA — physical-iPhone acceptance contract

**Status: NOT TESTED.** Owner authorized a cumulative source ZIP on
23 November 2026. This larger checklist tracks the whole **future** Omega
programme, not proof that every feature has been implemented. The first
OMEGA Mega 01 ZIP has a narrower, concrete iPhone test plan in
`KINETIQ_OMEGA_MEGA_01_IPHONE_HANDOFF.md`. Every item here stays unchecked
until the owner supplies PASS/FAIL from an actual Xcode-built IPA.

## A. Upgrade safety, navigation and source ownership

- [ ] A01 Upgrade from actual Run #221/current GitHub build without losing
  favorites, history, local imports, downloaded episodes or subtitle settings.
- [ ] A02 Exactly four tabs: Home, Favorites, Downloads, Settings.
- [ ] A03 Local Library stays independent of streaming-module favorites,
  Continue Watching and history after restart.
- [ ] A04 Source names and IDs remain intact; all-source search and one-source
  filtering return the expected records.
- [ ] A05 Installed modules survive upgrades and failed updates; Update Center
  shows trustworthy versions, changelog, provenance, rollback and diagnostics.
- [ ] A06 UI launches with Reduce Motion and VoiceOver without clipping or
  inaccessible buttons, including long German and Japanese labels.
- [ ] A07 RGB Studio theme-switch Yes/No notification respects the selected
  preference and never silently wipes saved colors.

## B. Automatic recovery across *different* streaming sources

- [ ] B01 Play known S01E05 on Source A; simulate fatal media failure after
  exhausting A's servers; installed Source B with same confirmed title/season/
  episode/language automatically starts and video time advances.
- [ ] B02 Visible source A → B banner identifies the real source and allows
  `Undo`, `Keep Source` or `Don't auto-switch this title`.
- [ ] B03 Server retry within Source A still happens first and does not
  unnecessarily trigger cross-source switching.
- [ ] B04 Blue Box S1 vs Blue Box S2 must **never** auto-switch.
- [ ] B05 `Episode 1` vs `OVA 1`, recap or special must never auto-switch.
- [ ] B06 Japanese/sub source must not silently switch to an incompatible dub
  or an unrelated selected subtitle language.
- [ ] B07 No stable anime identity or user-confirmed Source Passport mapping
  → show a preview/confirm screen, not silent playback.
- [ ] B08 A fails → B fails → A: no source ping-pong; bounded tries and
  recoverable diagnostics.
- [ ] B09 Resume near previous time only with compatible cuts; don't seek
  to the wrong scene when runtimes differ materially.
- [ ] B10 Cross-source fallback toggled off globally or per title → remains
  on the user's original source and offers manual selection.
- [ ] B11 Offline local video, imported Files/Photos and saved HLS packages
  do not initiate remote source recovery.
- [ ] B12 Background, manual pause, screen lock, brief buffering and
  network-offline are not misclassified as a failed source.
- [ ] B13 Cross-source recovery preserves selected metadata, accurate
  history/progress and source-specific favorites; no duplicate Local Library.
- [ ] B14 Recovery during and after PiP: no lost playback or false success;
  manual recovery remains possible if system PiP prevents an automatic UI.

## C. Theme generation and identity

- [ ] C01 Open Settings → Themes; `Redesigned Themes` and `Legacy Themes`
  have clear states, preview, selectable cards and working back navigation.
- [ ] C02 Legacy theme selector reproduces the previous 13 designs,
  colors, layouts and persisted selected theme without metadata loss.
- [ ] C03 Redesigned theme selector presents 13 streaming-inspired **substantially reworked**
  Home/Favorites/Downloads/Settings/Compass/detail layouts, not palette swaps.
  Kinetiq Original remains a fourteenth redesigned identity.
- [ ] C04 `Keep Kinetiq Signature Across Themes` ON keeps the intended Kinetiq
  logo/identity/app shell while each experience layout remains distinct.
- [ ] C05 Signature override OFF allows each full-themed shell but never
  changes the one Signature video player.
- [ ] C06 Switch redesigned ↔ legacy mid-session; preserve exact selected
  theme, current source, RGB settings, queue, position and data.
- [ ] C07 Only one Signature Player Appearance remains; no former
  Cinema/Focus/Studio/Minimal/Classic/Immersive/Modern **player** picker.
- [ ] C08 Current Favorites filters are tappable in each mode; posters do not
  steal touch targets, even in Landscape and Dynamic Type.

**Repeat C03, C06, C08 on all 13 existing legacy theme identities; also test
new Synthetiq-inspired redesigned mode. New Synthetiq has no historical
legacy design: Legacy mode should use the Original layout temporarily without
overwriting the selected Synthetiq experience ID:**

| Theme identity | Redesigned layout verified | Legacy fallback verified |
| --- | --- | --- |
| Kinetiq Original / Signature | [ ] | [ ] |
| Netflix-inspired | [ ] | [ ] |
| Crunchyroll-inspired | [ ] | [ ] |
| Disney+-inspired | [ ] | [ ] |
| Apple TV-inspired | [ ] | [ ] |
| Prime Video-inspired | [ ] | [ ] |
| HBO Max-inspired | [ ] | [ ] |
| YouTube-inspired | [ ] | [ ] |
| Plex-inspired | [ ] | [ ] |
| HIDIVE-inspired | [ ] | [ ] |
| MUBI-inspired | [ ] | [ ] |
| Criterion Channel-inspired | [ ] | [ ] |
| Hulu-inspired | [ ] | [ ] |
| Synthetiq-inspired | [ ] | [ ] |

## D. Signature player, rendered captions, PiP and ambilight

- [ ] D01 Local, module MP4 and real HLS share the Signature HUD and
  usable controls: play/pause, seek, speed, quality, audio, subtitle, server.
- [ ] D02 Fit Screen reveals entire video; Fill Screen keeps current default
  with expected crop. Settings persist after restart and rotation.
- [ ] D03 Ambient Sides reacts to actual left/right scene colors, not a fixed
  poster gradient, with smooth anti-flicker and visible off switch.
- [ ] D04 HLS live/on-demand, resume, AirPlay, background audio and manual/
  automatic PiP still work with Fit/Ambient and subtitles enabled.
- [ ] D05 Correct primary/secondary/tertiary rendered captions with separate
  text/background alpha, outline, typography, safe areas and contrast.
- [ ] D06 Millisecond cue overlaps allocate stable non-overlapping lanes;
  no German/English/English triple collision in the owner sample.
- [ ] D07 Scene-reactive captions change contrast/emphasis without inventing
  translation or losing legibility on rapid cuts.
- [ ] D08 Live Lyrics/Karaoke per-word highlight only when real word timing
  exists; line-only tracks do not pretend word timing is verified.
- [ ] D09 Embedded subtitles visible in system PiP; restore correctly to
  normal player with no double overlay.
- [ ] D10 External captions use the working HLS native PiP handoff/bridge
  when supported; fallback honestly when unavailable.
- [ ] D11 Pause, seek forward/back, 1.5x speed, return from PiP and change
  episode do not desync captions or leave stale overlays.
- [ ] D12 Force landscape, player Lock and manual close are reliable after
  repeated enter/exit cycles, with copyable diagnostics for real errors.

## E. Offline, storage and Quality Forge

- [ ] E01 Single episode download shows real bytes, progress and cancel.
- [ ] E02 Full season, missing-only and bounded episode range have correctly
  numbered files and a truthful batch summary.
- [ ] E03 Advanced quality and language/subtitle selection reflect actual
  available audio/video variants, not invented 1080p/720p labels.
- [ ] E04 DRM-free native MP4/HLS downloads and required HTTPS CDN redirects
  work where the source permits; no attempt to defeat encryption/DRM.
- [ ] E05 Force-quit, Airplane Mode, reopen → fully saved MP4 and HLS episodes
  play in the same player with subtitles and progress intact.
- [ ] E06 Download pause/retry and missing/corrupt file recovery do not
  duplicate or overwrite a healthy media file.
- [ ] E07 Quality Forge previews size/quality accurately, preserves original
  before verifying output and uses real video compression rather than ZIP
  size claims; test original vs supported HEVC output.
- [ ] E08 Storage inventory, cleanup and export do not erase unselected
  imports, local histories or module progress.

## F. Home, anime details, modes, privacy and AI

- [ ] F01 Home rails reflect Continue Watching, unwatched favorites, release
  radar and explicitly selected preferences, without duplicate search UI.
- [ ] F02 Anime detail hero is uncropped; accurate name, season, episode title,
  artwork, summary, trailers and episode/season download buttons.
- [ ] F03 Wrong-season artwork/metadata is flagged or absent, never silently
  presented as accurate.
- [ ] F04 Standard / Cozy / Travel / Cinema / Japanese Study modes visibly
  affect intended settings but restore previous user choices on exit.
- [ ] F05 Spoiler Shield protects new episode stills across Home, Details,
  Notifications, Calendar and Brain; reveal remains reversible.
- [ ] F06 Personal watch insights show accurate progress/episode totals,
  genres and viewing heatmaps without uploading private watch history.
- [ ] F07 Brain recognizes Roshidere/Alya alternate names and genuine
  follow-up correction; no nonsensical festival/biography rewrites.
- [ ] F08 Brain `Open our chat library` requests the same confirmed app action
  as `Open chat library`; no irrelevant Wikipedia result.
- [ ] F09 Brain on-device/public research transparently distinguishes
  verified AniList results from external browser searches and unknowns.
- [ ] F10 Calendar tap and episode notification open correct all-source
  title lookup/details after background or cold launch.
- [ ] F11 All-source search, per-source filter, genre Explore and full source
  browser auto-page until exhausted without endless duplicate requests.

## G. Motionverse, social and legacy-original roadmap

- [ ] G01 Master Motionverse toggle turns visual/SFX/haptic embellishments
  off while all app behavior still functions.
- [ ] G02 Motion intensity, named categories, sounds per category, SFX volume,
  haptics, RGB, particle and ambient controls persist individually.
- [ ] G03 iOS silent mode, Reduce Motion, low power and thermal conditions
  gracefully reduce effects; no audio overplaying the anime.
- [ ] G04 Notification banners remain nonblocking, history/grouping correct,
  and player diagnostics copyable without dismissing content.
- [ ] G05 Discord Rich Presence shows actual playing title/episode and anime
  poster when available; no fabricated activity while merely browsing.
- [ ] G06 Watch Rooms, sync/export, Study Deck, manga reader, music, personal
  server and TV work remain tied to M07/M08/M11 rather than silently dropped.
- [ ] G07 Full R001–R170, B001–B225 original ledger and 12-phase roadmap
  audited against actual code; no duplicate/crossed-off task without proof.
- [ ] G08 05I–05O source compatibility, trust, network isolation, rollback,
  and recoverable diagnostics regression still passes.
- [ ] G09 Xcode CI archive + direct unsigned IPA works; source ZIP import is
  only produced on explicit owner request and doesn't alter `.github`.
- [ ] G10 Battery, RAM, file storage, startup and 30-minute streaming playback
  stay within measured device-appropriate limits without UI jank/crashes.

**Reporting format:** `A01 PASS`, `B04 FAIL — wrong season auto-launched`,
`D10 NOT TESTED — no suitable external HLS subtitle sample`, with screenshot
and copied redacted diagnostics for failures. A checkbox cannot be marked PASS
by a code review alone. This checklist extends, rather than replaces, all
existing M05D and Ultra-Mega 01 handoffs.

---

# Part 11 — OMEGA Mega 01 source handoff and 30 tests

**Original source:** `docs/KINETIQ_OMEGA_MEGA_01_IPHONE_HANDOFF.md`

---

# Kinetiq OMEGA Mega 01 — cumulative iPhone handoff

**23 November 2026 · full source ZIP · unverified iOS release candidate**

This includes the M05D baseline, the prepared Ultra-Mega 01 improvements,
and OMEGA Mega 01. The source is **not yet Xcode-compiled, signed, sideloaded,
or proven to play HLS in system Picture in Picture**. Static contract tests
are useful but do not substitute for an iPhone. Neither `ROADMAP.md` nor the
existing R001–R170/B001–B225 ledger is reset.

## Included from M05D and the earlier Ultra-Mega stage

- Original independent local player and streaming-module engines, four tabs,
  source identities, history, Favorites, resume, downloads and player errors.
- Established PiP native-caption bridge, external/embedded subtitles and
  SubStudio multi-track overlays. The new optional visuals do not rewrite
  `NativeHLSSubtitleBridge.swift`.
- Real bounded season download selection (all missing, Next 1/3/5/10/20/60,
  episode ranges and retry failed), confirmation, queue previews, existing
  transfers, downloadable HLS/MP4 where supported and offline playback.
- Downloads search/filter/order, bulk retry, redacted diagnostics and safe
  per-item deletion confirmation. No unrequested library deletion.
- Compass genre chips, indexed results, natural pagination and AniList ID
  deduplication. Module runtime permission/trust checks remain in place.
- Kinetiq Brain opt-in on-device model, attributed public research, protected
  local conversations and explicit confirmation for the small allowlist of
  actions. Never sends local history to public sources.
- Source Passport/manual Change Source flow, Same-Source server retries,
  Kinetiq Recovery Center and the strict new cross-source matching policy.

## New OMEGA Mega 01 changes

1. **Player identity:** local and module chrome always renders Signature.
   The old UI appearance picker is no longer accessible. An older saved
   appearance resets to Signature when the player opens; the deprecated
   type/methods remain only as source-level compatibility scaffolding.
2. **Fit/Fill:** default screen filling is persistent and can be changed in
   Settings → Playback → Signature Player or in the module playback panel.
   All four navigation tabs remain unchanged.
3. **Ambient Video Sides:** opt-in frame sampler checks the actual AVPlayer
   frame around twice per second for left/right colors in Fit mode, never
   substitutes a second video renderer and stops for system PiP. If sampling
   returns no frame, both sidebars remain black. Test HLS and MP4 separately.
4. **Subtitle appearance:** app-owned captions now offer independent text
   visibility (25–100%), backdrop strength (0–100%), and toggleable subtle
   punctuation-emphasis animations. Native system PiP captions retain iOS
   rendering; this is not arbitrary HLS text injection.
5. **SubStudio timing:** secondary/tertiary timed cues detect upcoming true
   overlap to millisecond precision; when close, the app-owned stack adds
   clearance instead of drawing text on top of other text. This does not
   transcribe audio or fabricate word timings.
6. **Brain regression guardrail:** `roshidere`, `roshiderev`, full Alya title,
   explicit `Search for Roshidere on AniList`, and corrections like `I meant
   Roshidere` get deterministic catalog routing before optional AI research.
   `Open our chat library` is a confirmed in-app action, not a web query.
7. **Themes:** Redesigned/Legacy selector is functional for source Home rail
   layout, not merely a label. Each of the 14 named identities receives a
   new source Home ordering/masthead profile; the 13 original identities keep
   their Legacy path. Synthetiq-inspired is a new identity (no historical
   Legacy clone); the full multi-tab redesign is still unfinished.
8. **Signature branding:** toggle persists across theme changes and can
   preserve Kinetiq cyan/blue/violet independently from themed layouts;
   existing RGB Studio override and prompt are preserved.
9. **Motionverse foundation:** global Enable switch, intensity, animated
   background atmosphere, fluid filter transitions, tactile selections and
   optional gentle locally generated click SFX. All are independently saved;
   effects master Off overrides the categories without deleting choices.
   SFX defaults Off and uses a short system sound, not the video audio engine.
10. **Verification:** Swift XCTest cases added for Brain corrections and
    cue overlap; local Python source contracts expanded to **74/74 PASS**.
    Xcode compilation and real playback are still untested.

## Not implemented in this source ZIP

- Fully automatic **cross-module** video handoff after exhausting every
  same-source server. The preexisting strict candidate matching and manual
  search are not a working A→B playback transfer. A production handoff still
  needs source discovery, canonical show+season identification, candidate
  validation, a new episode session, resume and undo without PiP regressions.
- Full 14-layout redesign of Favorites, Downloads, Settings, Compass and
  Details; Home is the first reworked surface.
- Live speech recognition, real karaoke word synchronization, true per-scene
  subtitle brightness/position analysis, cross-device watch rooms, TV apps,
  all 78 Motionverse items and every other open M01–M12 item.
- Dramatically shrinking already encoded media without video re-encoding;
  merely zipping a season does not do this. Quality Forge remains distinct.

## Import and build

1. Put the full `Kinetiq-update.zip` at the GitHub repository root and run the
   existing `.github/workflows/import-kinetiq-zip.yml` import action (or
   replace the full folder structure manually). Do not upload individual
   Swift files on top of an incompatible older source tree.
2. Check the importer committed the modified files and `Kinetiq.xcodeproj`.
   A green import action does **not** mean the app compiles.
3. Run the normal macOS Actions build/test; fix any actual Swift diagnostics.
4. Download/sign/sideload the fresh unsigned IPA. Start the tests below with
   at least one HLS module and one local MP4 to catch regressions immediately.

## iPhone acceptance — reply `PASS / FAIL / NOT TESTED` for each

| ID | Test | Expected behavior |
| --- | --- | --- |
| O01 | Launch upgraded app | Four tabs, previous favorites/history/local data |
| O02 | Open local MP4 | Signature controls, play/seek works |
| O03 | Open trusted HLS module | Same working HLS stream/servers as before |
| O04 | Open player Playback panel | No eight-style appearance picker |
| O05 | Player Settings → Fill default ON | Crops edges, fills screen |
| O06 | Turn Fill OFF and restart | Complete original frame, preference persists |
| O07 | Fit + Ambient ON with MP4 | Soft side colors follow frame, no stutter |
| O08 | Fit + Ambient ON with HLS | Plays normally, changing sides or black fallback |
| O09 | Switch Fill while playing | No audio discontinuity or frozen frame |
| O10 | Start manual PiP | Original video/audio remain visible and playable |
| O11 | Automatic PiP, return, repeat | No iOS rejected-PiP error or stuck sampler |
| O12 | Embedded HLS subtitles in PiP | Native subtitles/restoration as before |
| O13 | External SRT/VTT in PiP | Working existing bridge/handoff if supported |
| O14 | Adjust subtitle transparency/background | App-owned captions visibly respond |
| O15 | Subtitle-emphasis ON/OFF | Questions/exclamations animate; OFF is steady |
| O16 | SubStudio two timed tracks overlap | Multiple lines stack without visual collision |
| O17 | Rapid seek/back/forward + 1.5× | Captions re-sync; no duplicate/stale text |
| O18 | Brain: `Can you find me roshiderev` | AniList title results, not biography |
| O19 | Brain: `I'm sorry, I meant Roshidere` | Corrected same anime search |
| O20 | Brain: `Search for Roshidere on AniList` | Actual AniList card/source link |
| O21 | Brain: `Open our chat library` | Approval prompt; Cancel does nothing |
| O22 | Themes: Redesigned + Netflix/Anime/Synthetiq | Distinct Home mastheads/rail order |
| O23 | Themes: Legacy and back | Old layouts intact; selection/data retained |
| O24 | Keep Kinetiq Signature switch | Branding effect changes; player never changes |
| O25 | Motionverse master OFF | Decorative animation/haptics/SFX stop |
| O26 | Turn master ON, enable SFX | Soft click on theme/filter selection |
| O27 | iOS Reduce Motion ON | No continuous animated orb or emphasized text |
| O28 | Season downloads + offline playback | Existing queue, subtitles and file data survive |
| O29 | Local Library ↔ module sources | Favorites/progress stay independent |
| O30 | Same-source server failure | Server retry/diagnostic behavior remains intact |

Report screenshots or copied diagnostics for FAIL. Do not mark cross-source
automatic recovery PASS on this build: it is not connected yet.
