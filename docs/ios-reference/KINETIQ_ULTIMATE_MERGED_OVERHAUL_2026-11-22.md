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
