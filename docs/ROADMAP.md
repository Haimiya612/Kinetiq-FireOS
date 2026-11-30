# AURORA — Fire OS roadmap

Baseline: Kinetiq-iOS-main 12.zip, commit 2953b077dc90adf9ed0acb8748443a74828a501e, 1.2.5 / project build 13. The iOS project remains independent and unchanged. Reference copies and 653-row crosswalk are included; mixed requirements need item-level disposition before declaring parity.

Owner decisions: Fire OS first, Netflix-inspired interface, separate profiles, no manga, no offline media downloads. Maintain original Kinetiq brand and a single Signature player direction. TV navigation replaces iOS's four tabs; no iOS tab rule applies to this branch. Fire OS 7 / API 28 primary; other Fire OS versions and Android TV are not certified. Use Kotlin/native views for first-generation performance; no Google Play Services requirement.

| Batch | Scope | State |
| --- | --- | --- |
| 01A | Native TV shell, profiles, profile-scoped persistence, declarative HTTPS catalogues, player, remote controls, CI | Source candidate; Android compilation and hardware validation pending |
| 01B | Existing video module contracts, secure JavaScript sandbox, package integrity/trust, version manager, approved provider fixtures, all-source live search/pagination | Pending; highest priority |
| 01C | Signature player polish, safe automatic same-episode recovery, server health, subtitle styling, media keys, seek controls, verified skip markers | Pending |
| 01D | Netflix-inspired cinematic discovery, responsive focus, metadata and episode artwork, trailers, genre browsing, recommendations | Partial initial rails; pending polish |
| 01E | Personal media server integrations, authorized Live TV, EPG, source filters, title passport; separate local and module namespaces | Pending except declarative live stream category |
| 01F | Profile avatars, language completeness, PIN/parental features, accessibility, watch history management, per-profile recommendations | Partial profile foundation |
| 01G | App themes / RGB Studio / legacy themes and Motionverse performance gates | Pending; Netflix-inspired layout is default |
| 01H | Universal compatibility, health, cooldown and recovery diagnostics, app updates | Partial reactive rate policy |
| 01I | Explicit consent cross-platform sync, Kinetiq AI cloud assistant, official supported Discord integration where feasible, backup/restore | Pending |
| 01J | Family acceptance, memory and storage budgets, performance measurements, security and stable signed distribution | Pending |

## Existing module migration contract

The iOS RuntimeManifest requires video content, local JS mode, entry script, HTTPS base URL and bounded caps (response bytes, timeout, concurrency, home results). Runtime exports include searchResults, extractDetails, extractEpisodes, extractStreamUrl and optionally liveHome. The bridge provides fetchv2, timer scheduling/cancel, Promise completion and native network policy. Preserve approved package identity/hash, reviewed trust, source-scoped request cookies, default/stream headers, explicit content type and known result wrappers/aliases. Do not execute arbitrary scripts in the main UI process or expose native interfaces, credentials or filesystem. Establish an isolated runtime, bounded resource limits, host restrictions and package validation before enabling execution. The initial AURORA JSON v1 catalogue is a separate declarative adapter, not compatible with legacy JS packages. No built-in unlicensed streaming sources.

## Explicit scope exclusions

Manga, reader UI/continuity, Manga RPC, offline media downloads, Hyperdrive offline queues and Quality Forge compression, Travel Vault offline storage, iOS-specific signing, iOS PiP bridge and touch-only interactions. TV-appropriate alternatives to mixed features remain pending. No silent deletion of reference records: the original ledger remains unchanged and ambiguous items are pending review. No claims of universal TV or source compatibility.
