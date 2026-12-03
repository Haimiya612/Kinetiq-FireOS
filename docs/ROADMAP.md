# AURORA — Fire OS roadmap

Baseline: Kinetiq-iOS-main 12.zip, commit 2953b077dc90adf9ed0acb8748443a74828a501e, 1.2.5 / project build 13. The iOS project remains independent and unchanged. Reference copies and 653-row crosswalk are included; mixed requirements need item-level disposition before declaring parity.

Owner decisions: Fire OS first, Netflix-inspired interface, separate profiles, no AI, no manga, no offline media downloads. Maintain original Kinetiq brand and a single Signature player direction. TV navigation replaces iOS's four tabs; no iOS tab rule applies to this branch. Fire OS 7 / API 28 primary; other Fire OS versions and Android TV are not certified. Use Kotlin/native views for first-generation performance; no Google Play Services requirement.

| Batch | Scope | State |
| --- | --- | --- |
| 01A | Native TV shell, profiles, profile-scoped persistence, declarative HTTPS catalogues, player, remote controls, CI | CI and owner launch passed; individual hardware tests pending |
| 01B | Existing video module contracts, secure JavaScript sandbox, package integrity/trust, version manager, approved provider fixtures, all-source live search/pagination | Partial: default index, static package review, cache; runtime pending |
| 01C | Signature player polish, safe automatic same-episode recovery, server health, subtitle styling, media keys, seek controls, verified skip markers | Partial: Kinetiq-native prompts; recovery and other player work pending |
| 01D | Netflix-inspired cinematic discovery, responsive focus, metadata and episode artwork, trailers, genre browsing, recommendations | Partial initial rails; pending polish |
| 01E | Personal media server integrations, authorized Live TV, EPG, source filters, title passport; separate local and module namespaces | Pending except declarative live stream category |
| 01F | Profile avatars, language completeness, PIN/parental features, accessibility, watch history management, per-profile recommendations | Partial profile foundation |
| 01G | App themes / RGB Studio / legacy themes and Motionverse performance gates | Pending; Netflix-inspired layout is default |
| 01H | Universal compatibility, health, cooldown and recovery diagnostics, app updates | Partial reactive rate policy |
| 01I | Explicit consent cross-platform sync, official supported Discord integration where feasible, backup/restore | Pending |
| 01J | Family acceptance, memory and storage budgets, performance measurements, security and stable signed distribution | Pending |

## Existing module migration contract

The iOS RuntimeManifest requires video content, local JS mode, entry script, HTTPS base URL and bounded caps (response bytes, timeout, concurrency, home results). Runtime exports include searchResults, extractDetails, extractEpisodes, extractStreamUrl and optionally liveHome. The bridge provides fetchv2, timer scheduling/cancel, Promise completion and native network policy. Preserve approved package identity/hash, reviewed trust, source-scoped request cookies, default/stream headers, explicit content type and known result wrappers/aliases. Do not execute arbitrary scripts in the main UI process or expose native interfaces, credentials or filesystem. Establish an isolated runtime, bounded resource limits, host restrictions and package validation before enabling execution. The initial AURORA JSON v1 catalogue is a separate declarative adapter, not compatible with legacy JS packages. No built-in unlicensed streaming sources.

## Explicit scope exclusions

Manga, reader UI/continuity, Manga RPC, offline media downloads, Hyperdrive offline queues and Quality Forge compression, Travel Vault offline storage, iOS-specific signing, iOS PiP bridge and touch-only interactions. TV-appropriate alternatives to mixed features remain pending. No silent deletion of reference records: the original ledger remains unchanged and ambiguous items are pending review. No claims of universal TV or source compatibility.

## AURORA 01B.1 — Default module repository × Signature UI (0.2.0)

- 01A: GitHub Actions run 46456868579 compiled/tested and published a direct APK; owner reported app launches on Fire TV. Feature-by-feature acceptance remains pending.
- 01B.1: built-in Kinetiq-Modules index auto-refresh, cached last-known catalogue, video-only filtering, identity/version/digest manifest preflight, bounded non-executing package review and storage cleanup. Default repository is the owner's existing index. No module is certified playable by this step; duplicate conflicting IDs are excluded instead of guessing latest. Current observed repository contains 42 video candidates before filtering.
- 01C partial: Kinetiq-owned dialog surfaces for player errors, audio/subtitles, servers, profile creation/editing, source entry, language, quality, history deletion and profile deletion. The Android Dialog is only a window host; the system keyboard and OS installation/security prompts remain system-owned. Media3 standard transport controls remain for now.
- Preserve source identity, profile storage schema, direct catalogue playback and reactive rate gate. No manga or offline video downloads.
- Next 01B.2: isolate JS execution and port the iOS fetch/timer bridge, bounded resource handling, runtime export invocation, discovery/details/episode/playback response mapping, reviewed trust and actual device certification. Test with authorized fixtures before enabling executable provider modules. No automatic arbitrary script execution in 01B.1.
- Next subsequent: built-in updater and Identity Reborn icon/banner; maintain direct APK workflow and permanent signing.

## AURORA MEGA 02 — cumulative train, checkpoint 0.3.0

Owner decisions (30 November 2026): preserve iOS Signature header and theme identities, remove all playback demo UI, move the native Update Center forward, no AI on Fire OS (iOS AI remains unchanged), continuous two-way profile sync on both platforms, separate family profiles. The old 01B–01J rows above are historical dependency labels, not separate release promises. All 653 original requirements remain in the ledger. Do not equate palette implementation with full 14-theme layout parity.

| Cumulative train | Target | Current checkpoint |
|---|---|---|
| MEGA 02 — Source Nexus × Signature | Secure existing video module execution; discovery; iOS brand and palette parity; own player; updater; Live TV/metadata | Header/logo, per-profile 14 palettes, optional fixed Signature branding, demo removal, stable APK updater implemented in source. Actual module execution, cinematic layouts and metadata remain pending. |
| MEGA 03 — Universal Continuity | Shared profile sync schema, Workers + D1 service, ongoing authenticated encrypted push/pull, pairing, revocation, conflict handling; both apps | Design pending deployment and client implementation. No cloud requests or accounts in 0.3.0. |
| MEGA 04 — Ascension | 14 fully distinct streaming-inspired layouts, legacy themes, RGB Studio, Motionverse TV constraints, Identity Reborn, accessibility, companion | Pending. |
| MEGA 05 — Final | Full requirement reconciliation, device matrix, security/performance, release acceptance | Pending. |

### Early Update Center

Stable public GitHub release metadata is read using the existing V3 workflow's release body and single Kinetiq.apk asset; no workflow modification or extra asset. Version and build must increase, package ID must match, release notes and asset digest/size must agree, and SHA-256, APK archive version and installed signer are checked before opening the OS installer. No automatic installation or uninstall. Explicit user download; bounded private cache; automatic metadata checks at startup/foreground with six-hour success TTL. If the current APK is a temporary debug build with a different certificate, the updater refuses installation. Configure the four existing AURORA signing secrets for permanent family use. Fire OS permission and confirmation are unavoidable system prompts.

### Scope

AI, manga and offline media downloads are excluded from Fire OS. Temporary update APK caching is not a media download feature. One Signature player regardless of theme. Original logo reused from supplied iOS source; future icon replacement is a distinct Identity Reborn task.

The checkpoint also ports iOS search/episode response decoding contracts as a bounded standalone decoder with fixtures. Executable sandbox, bridge and live module wiring remain open.

## AURORA ASCENSION — cumulative 0.4.0 checkpoint (MEGA 02–04)

Owner requested larger all-in-one updates. Keep 653-row iOS reference ledger unchanged; this checkpoint advances several tracks together, but does not close MEGA 02 or claim iOS parity.

- Source Nexus: local isolated Android service (no permissions inherited), Rhino interpreter, Java class access denied, bounded script/result sizes, instruction/time/stack limits, Promise resolution and handler allowlist. Settings diagnostic exercises an internal non-media fixture. A reviewed package can be explicitly probed offline after rechecking SHA-256 and manifest. No automatic execution; no network, timers, cookies, browser DOM, crypto adapters or native networking bridge. ES6 interpreter does not guarantee modern async/await support. Provider playback and live search remain pending. A successful offline probe is not a trust or playback certificate.
- Signature player: Media3 remains decoder/rendering engine; hide its stock controller and use our own D-pad-focused play/pause, 10s seek, timeline, position, audio/subs, quality, speed, SubStudio and server/episode controls. Recovery is optional, default off, at most one alternate within the exact same episode before explicit intervention; no recovery after access denial/rate limit/cooldown. Hardware focus, seek and caption testing remain pending.
- Visual Ascension: retain iOS logo and 14 palette IDs. Add theme-specific card/hero proportions, per-profile RGB hex accent, iOS-compatible theme-change confirmation (Yes disables RGB; No retains it), and reduced focus animation. These are differentiated proportions, not 14 complete layout redesigns. Search now filters existing direct catalogues by content type and source. No AI, Manga or offline media downloads.
- Nexus: preserve existing preference namespace; new progress saves include reversible source-scoped identity; favorites have timestamped add/remove state; clear history records a timestamp. Local status shows counts; no cloud requests, pairing, credentials, conflict engine or backend deployment. Existing hashed-only progress is still readable; no destructive migration. iOS remains unchanged.
- Update Center: preserve stable signed release validation and current direct APK workflow. No workflow replacement. Identity Reborn icon/banner still pending.


### ASCENSION 0.4.1 — Update Center recovery
Discover both stable and test GitHub releases (bounded recent list plus stable fallback). Prefer a compatible stable update; allow an explicitly requested test download only when the installed signing certificate matches. Report newer releases with incompatible certificates, connection failures and invalid release metadata distinctly. Never bypass signature, digest, package or version checks. Permanent signing must be configured by the owner; a previously debug-signed APK may need one final clean installation, with loss of unexported local data. Full Android CI and Fire TV acceptance remain pending.

## AURORA ASCENSION II — 0.5.0 cumulative source checkpoint
Baseline: owner-uploaded FireOS 0.4.1 and iOS 1.2.5 build 13. All 74 Swift inventory hashes match the original reference inventory; all 653 original requirements retained. No iOS change or new workflow. Kinetiq-Home paused. AI/Manga/offline video excluded. Do not mark the remaining iOS requirements complete.

- Source Nexus: explicitly approve exact checksum-verified package versions. Isolated Rhino plus bounded native broker for same-origin public IPv4 HTTPS GET/HEAD. Supports fetch/fetchv2 Promise chains, multiple positional handler arguments, search/details/episodes/stream resolution. No cookie, credentials, protected-media bypass, arbitrary headers, binary crypto, cross-domain or modern async/await parity. Direct MP4/HLS/DASH with explicit type/extension and same-origin captions only. Module search across approved candidates sequentially, cancellable; source-scoped favorites and resume. Module next-episode/autoplay is still manual because each stream is resolved on demand. No verified live provider claim.
- Metadata: user-triggered AniList anime lookup with bounded cache and exact unique title matching; no source ID substitution. Details mismatches require explicit confirmation. TMDB, episode artwork/name supplements and trailer parity remain open.
- Signature: independent seek presets 5/10/15/30/60, per-profile audio/subtitle preferences, Binge Guard (direct multi-episode session), incognito progress suppression. Preserve custom player/dialogs, RGB Studio and all 14 palettes. Full theme layout, Motionverse, identity overhaul and Live TV EPG remain open.
- OTA: 15-minute foreground polling, direct navigation shortcut, optional automatic download of compatible stable updates (default off), verification unchanged, explicit native install required. No silent installation. Keep signed GitHub release V3 workflow unchanged. Owner confirmed permanent signing, actual matching 0.4.1→0.5.0 OTA acceptance pending.
- Nexus: pure server-revision conflict reducer prototype (favorite tombstones, intentional rewind, history reset and profile separation). Continuous Cloudflare sync, pairing, encryption, iOS client migration, and deployment remain unfinished. No cloud requests in this update.

### ASCENSION II.1 (0.5.1)

Device diagnostics and same-signer OTA trial. The default Search tab opens module search, distinguishes enabled and reviewed packages, and reports per-source runtime/network/result outcomes. Update Center displays the installed signing certificate prefix. No broader runtime certification is claimed; preserve all existing restrictions and workflow.


## AURORA ASCENSION III — QUANTUM (0.6.0)

- Runtime V2 replaces Rhino with QuickJS-KT 1.0.11 using an isolated service, 24 MiB JS memory ceiling, bounded evaluation, stack, timer and broker request budgets. Async/await, Promise.all, fetch/fetchv2, headers, binary buffers, Base64 and bounded timers supported by the new adapter. Actual JNI/device validation remains pending. Network requests are serialized on the broker; only public HTTPS DNS names on port 443, GET/HEAD/POST, limited headers, transient host-only cookies within one invocation, per-request caps and revalidated redirect destinations. No arbitrary browser DOM, WebView, credentials or protected media. Reapproval required because the permission scope changed. Source rate gate remains reactive and host-specific.
- Media: explicit direct HLS/MP4/DASH CDN addresses and limited inherited safe stream headers, attached only to selected media host. No private IP access, protected-media bypass, cookie transfer or DRM; module playback acceptance remains pending.
- Search: source-grouped poster shelves, select an available result while other searches run, one-step explicit checksum/install/approve. Source-owned discoveryHome / discoveryFeed browse with numeric page and deduplicated cards. Live TV uses compatible liveHome and opaque channel IDs for extractStreamUrl, categories and title filtering. No EPG, live sports certification or provider guarantees.
- OTA: verified APK install via PackageInstaller.Session, explicit receiver and categorized platform status; retain standard installer fallback and 15-minute foreground checks. No silent updates. Existing four signing secrets, release metadata, app ID and monotonically allocated versionCode retained. CI now uses JDK21, SDK36, Gradle9.6.1, AGP9.3.1 and Kotlin2.4.10, checks native 32-bit ARM presence before publishing. Replace workflow separately before committing ZIP.
- Preserve 653-row iOS ledger, all current profiles, 14 palettes, RGB and custom player. No Compose migration, TMDB, actual Cloudflare sync, identity redesign, full iOS parity or final module certification yet. Kinetiq-Home paused; Fire OS excludes AI/Manga/offline video.

## ASCENSION IV — HORIZON (0.7.0): playback-first cumulative checkpoint

See `HORIZON_HANDOFF.md` for implemented contracts, evidence, device gates and remaining work. Prior 653 iOS requirements remain unchanged. This checkpoint expands transport capacity, browser primitives, decoder compatibility, bounded search concurrency, module episode continuity, metadata and TV UI; full viewing certification is still P0. Keep permanent signer and existing QUANTUM workflow. Compose TV, cloud Nexus pairing/sync, cross-provider recovery, complete EPG and visual/optimization work remain in the cumulative train and must not be declared finished.

## ASCENSION IV — HORIZON II (0.7.1): real-device reliability

Based on user-verified Anikage catalogue, episode artwork/name and SUB playback on HORIZON 0.7.0. AniWorld catalogue works, playback fails; Universal Search inaccessible by remote; missing/low-quality covers. This checkpoint introduces explicit search focus links, a retained query/control row with a separately updated results area, return-to-origin navigation, visible poster loading and optional metadata fallbacks, and SourceLab stage diagnostics. It does not certify the AniWorld fix or other providers. See `docs/HORIZON_II_HANDOFF.md` for exact scope and test gates. All earlier roadmap items and the unchanged original 653-row ledger remain in scope subject to Fire OS exclusions.

## HORIZON II.1 (0.7.2) — OTA reliability and private support intake
- [x] Compact stable release manifest published on dedicated `kinetiq-updates` branch after signed release publication; fallback to official latest release and historical test release list; do not bypass digest, APK identity or same-signer checks.
- [x] Keep downloaded verified APK across activity recreation; verify it again against release metadata before reuse; manual check reports pending installation instead of silently ignoring input.
- [x] Stage-specific SourceLab diagnostics: feed, latest release, selection, download, archive, installer; persist last platform installer status code.
- [x] Optional user-reviewed diagnostic reports; private developer-configured Cloudflare Worker and separate upload/admin secrets, no raw device logcat, no viewing history, no stream URLs or provider/account credentials, no unattended upload.
- [ ] Build/lint/unit tests and physical same-certificate OTA acceptance on next newer release. Diagnose precise previous OTA failure from device evidence.
- [ ] Deploy private report relay, test configuration and actual upload/read/delete/expiry; then certify on device.
- [ ] Retain Anikage reference playback and complete previous HORIZON II navigation, artwork, AniWorld and SourceLab device acceptance. All prior plans and original iOS requirement ledger retained.

## AURORA PARITY I (0.8.0) — iOS behavior, TV-native experience

See `PARITY_01_SWIFT_KOTLIN.md` for source-specific mapping against the supplied iOS TITAN 01Q snapshot, changed feature behavior and remaining tasks. This is an incremental parity checkpoint, not a complete port. Title Space, Spoiler Shield, episode filtering, same-episode scene memory, viewing insights, provider-backed category pages, home feature and source-owned shelf styling are implemented in source. Preserve existing HORIZON runtime, signed OTA and Cloudflare diagnostic infrastructure; no new manual configuration. AniWorld remains unresolved and does not block forward development. The original requirement ledger remains intact.

## AURORA PARITY II (0.8.1) — Signature Player personalization
See `PARITY_02_SIGNATURE_PLAYER.md` for source mapping and limits. Cumulative over PARITY I. Profile Quick Deck, persistent speed/aspect/quality, expanded subtitle appearance, bounded seek/undo, same-episode track restoration and playback information implemented in source. Remaining iOS player actions, simultaneous multilingual SubStudio, timing tools and complete device acceptance remain open. No runtime, signing, support relay or original 653-row ledger changes. Continue with PARITY III discovery and calendar, while keeping playback regressions prioritized.

## AURORA PARITY III (0.9.0) — TV discovery and layout
See `PARITY_03_TV_DISCOVERY.md`. Profile-specific Cinematic and Library wall, optional sidebar, approved Home provider shelves, provider backdrops, public AniList calendar/premieres/trending/genre browsing, exact-title favorite filters, explicit search handoff, and on-demand related anime/recommendations/YouTube trailer metadata. Existing playback and permanent signing infrastructure unchanged. Full Compose TV migration, remaining metadata/Compass/notification parity, cross-provider compatibility, NEXUS, MOTIONVERSE and IDENTITY REBORN remain open. No manual testing requirement beyond normal use and diagnostic reporting; CI remains mandatory before publication.

## AURORA PARITY IV (0.9.5) — Compatibility × Remote Input × Recovery
See `PARITY_04_COMPATIBILITY.md`. IME-independent TV keyboard for search and filters; expanded bounded catalogue shape recognition; explicit alternate-source search from title; same-episode mirror recovery (up to three attempts, opt-in) and session-only resolution evidence. Preserve working Anikage, user-approved providers, existing update feed and support protocol. AniWorld root cause and actual device keyboard/OTA are unresolved; continue forward development rather than block on one provider. Complete cross-provider verified identity switching and cinematic Compose TV migration remain open.

## AURORA OMEGA — 1.0.0 source candidate

Cumulative implementation based on PARITY IV. See `OMEGA_HANDOFF.md` for feature access, baseline, source changes and verification limits. Existing 653-reference ledger remains unchanged. This batch introduces an incremental Compose TV saved-library preview, native theme style profiles, reorganized settings, profile-local watch plans and Up next, a focusable player timeline, live-channel navigation, original launcher assets, memory improvements and a manual local Nexus snapshot. Full Android CI/device validation remains pending. Remaining P0: Universal Search keyboard verification, Anikage regression, AniWorld diagnosis, OTA installation; remaining programmes: full Compose TV migration, source recovery across verified providers, complete Live TV EPG, full theme layouts and Motionverse, continuous Nexus pairing/sync and final feature certification. No AI, manga or offline video downloads on TV.


## AURORA OMEGA OTA — 1.0.1 candidate

Cumulative over OMEGA 1.0.0. See `OMEGA_OTA_HANDOFF.md`. Fire OS 7 uses a foreground installer first, session fallback, per-app permission guidance, bounded download progress, restart-resistant private APK and verified stable metadata, exact identity checks on both routes, Android 9 signer metadata fallback, and allowlisted updater-stage persistence. Actual cause of reported OTA failure is not established; installation is not device-certified. Existing feed, workflow, signing identity, Developer Reports schema, module runtime and 653-row ledger remain unchanged.

## AURORA INFINITY I — 1.1.0 (Library × Discovery × TV Input)

Cumulative over published OMEGA OTA 1.0.1. INFINITY is a programme name, not a declaration of full iOS parity. New source candidate expands the Compose TV library, exact-source collections, iOS TITAN title ranking and private Viewing Insights. Structured discovery filters adapt the iOS Smart Discovery contract without adding AI. All text entry screens use Kinetiq's own remote keyboard; credential entry is masked and secure-window flagged. Existing runtime, provider approval, signer, OTA logic and report schema retained. See INFINITY_I_HANDOFF.md for validation and limitations. Full Compose migration, cloud Nexus pairing/sync, complete 14 visual experiences, AniWorld compatibility and hardware updater/keyboard acceptance remain open.

## INFINITY II — CINEMA 1.2.0 (source candidate)
- Direct Swift Home browse scope, 65 genre definitions and episode filter/season policies ported. TV source-first Home and Title Space restructured. See [handoff](INFINITY_II_CINEMA_HANDOFF.md).
- Android build, actual TV UI, OTA and source playback acceptance pending. Continue migrating iOS features and individual TV experiences; do not mark unresolved requirements as complete.

## CINEMATIC 01 — Kinetiq × Netflix TV presentation

1.2.1 candidate from 1.2.0: dark native TV shell, sidebar default for Kinetiq Original and Netflix-inspired themes (explicit choices preserved), focus-responsive module Home hero, bounded artwork transition, poster-native rails, cinematic Title Space and source-search fallback. Existing source IDs, playback, profiles, update importer and module approval unchanged. Independent metadata discovery remains available; no inferred genre availability. No new dependencies. Android CI and physical D-pad/device acceptance required before release. Follow-up: sticky hero, broader theme-specific redesigns, trailers and verified metadata-to-source discovery.

## CINEMATIC 02 — IMMERSION / 1.2.2 candidate

- Persistent, focus-responsive Home hero with independent scrolling rails on supported TV viewport sizes, compact fallback on smaller displays. Direct and module cards share one preview controller; profile/source/digest/scope changes invalidate old selections. Personal history, provider-owned shelves, source search and discovery remain distinct.
- Compact, focus-expandable sidebar over a fixed content viewport. D-pad return restores the previous content focus when possible; shelf-specific focus keys and guarded title/shelf return callbacks prevent incorrect focus restoration. Original and Netflix-inspired themes receive the new presentation, explicit layout/navigation choices and other themes remain supported.
- More compact Search/My List controls, visual Calendar rows and Settings focus/selection treatment; no new module contract, permission, signing or dependencies. Stale artwork completions invalidated on release/detach; severe memory pressure clears offscreen image references in addition to the RAM cache.
- Next: CINEMATIC 03 — verified metadata enrichment, title-space refinement, artwork priority/transition tuning, collection-specific visual environments and policy-compliant trailer previews. Do not equate metadata with source availability. Keep the 653-row reference ledger, no downloads/manga/AI, Signature player and current updater.
- Status: local portable regression suites and Kotlin syntax checks passed; Android compile/lint/physical device/actual UI acceptance pending for 1.2.2. See CINEMATIC_02_HANDOFF.md.

## CINEMATIC 03 — INFINITY VISION / 1.2.3 candidate

- Kinetiq Original and Netflix-inspired Home Explore now offer nine AniList metadata collections, independent of provider genres. Explicit selection loads one bounded page; provider catalogue rows remain separate. Genre verification, profile/epoch checks, safe image host filtering, and user-confirmed possible catalogue matches prevent misrepresenting source availability. Search can use alternate titles or the selected approved provider.
- Collection-specific preview palettes, actual banners or poster fallback, persistent hero integration, metadata card focus and scroll restoration after source search. Related/recommended title artwork rails, lazy spoiler-safe trailer metadata on explicit tab entry, watched progress and episode page bounds.
- Prior 1.2.2 Android CI passed; 1.2.3 portable policy and syntax validation passed. Android compile/lint, real provider responses, frame pacing, physical device and OTA acceptance remain open. No automatic external trailer launch, no inline autoplay, no TMDB movie/series collection integration yet. Existing 653-row reference ledger, signer, runtime and Signature player untouched. Next: CINEMATIC 04 — visual cohesion across remaining browsing surfaces, expanded metadata integration and performance acceptance.

## CINEMATIC 04 — VISUAL UNITY / 1.2.4 candidate

- Verified 1.2.3 GitHub source and CI baseline. Redesigned category destinations, direct-catalogue Title Space and episode pages, consistent Search/Settings/Update Center visual hierarchy, category-to-source search focus restoration and pagination fallback.
- Optional TMDB movie/TV metadata discovery with 9 movie and 8 TV collections, bounded user-initiated requests and safe image paths, strict-spoiler previews and explicit source search. Does not indicate provider availability. Existing AniList collections remain available without a TMDB token. Added About & credits with permanent TMDB attribution; network-loaded logo still needs device/offline acceptance.
- Local pure policy and syntax validation passed. Android compile/lint/CI and visual acceptance for this candidate remain pending. See [handoff](CINEMATIC_04_HANDOFF.md). Next: CINEMATIC 05 — MOTION & PERFORMANCE. No changes to player/runtime/update contracts, signer, persistence or the 653-row ledger.

## CINEMATIC 05 — MOTION & PERFORMANCE / 1.2.5 candidate

- 1.2.4 source fingerprint and successful Android CI verified. Shared motion budgets respect profile and system settings, interruptible focus transitions, bounded hero artwork replacement, route-entry and sidebar label fades. No per-frame sidebar width reflow; low-RAM mode uses reduced motion and smaller artwork budgets.
- Visible artwork work is priority-scheduled with reserved hero slots, flight deduplication, subscriber cancellation, stale callback rejection, bounded retries and offscreen cleanup. No new dependencies or source contracts. All 653 reference requirements retained.
- Portable tests and Kotlin syntax checks passed; Android compile/lint and physical TV measurements pending. See [handoff](CINEMATIC_05_HANDOFF.md). Next: CINEMATIC 06 — native TV interaction acceptance and remaining visual surfaces; inline trailer playback requires a supported authorized media contract.

## CINEMATIC 06 — EXPERIENCE ENGINE (1.2.6 candidate)
Extend modern TV presentation to all 14 existing theme IDs; add a native Appearance gallery, theme-aware presentation tokens and responsive Theme-native geometry, explicit layout preservation, ragged-grid focus correction, and an emulator-only UI smoke harness. Previous 1.2.5 Android CI passed; 1.2.6 portable/PSI validation passed, Android build and real UI checks pending. See `CINEMATIC_06_HANDOFF.md`. Next: actual emulator QA, richer distinct screen compositions, focus transitions and trailer playback feasibility.

## CINEMATIC 07 — TRANSCENDENCE × RELIABILITY / 1.2.7

Priority change: resolve Update Center lifecycle and permission recovery before further visual expansion. Session installer is the default on API 28+, with explicit standard content-URI fallback. Download & install is one explicit action, with download-only and optional background download retained. System permission and install confirmation remain required. Persist attempt metadata, recover abandoned sessions, verify installed build before reporting success, block concurrent updates/cleanup, and retain valid APKs for retry. The foreground owns system confirmation; the private receiver only records state and supplies an in-process confirmation intent. Cinematic collection cards and Update Center hierarchy refreshed. No new permissions, dependencies, signer, runtime or playback changes. Inline trailers, comprehensive independent theme compositions, physical OTA and frame benchmarks remain open.
