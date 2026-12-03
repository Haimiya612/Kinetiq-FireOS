# AURORA device acceptance (0.1.0 launch confirmed; detailed tests pending)

Record exact commit, APK SHA-256, versionCode and Fire OS version. Test on Fire TV Stick Gen 3 before releasing.

- Launch from Fire TV launcher and check overscan/remote focus, Back, Home, D-pad, Play/Pause, FF/RW. Verify profile create, rename, delete, language switching, maximum 8 and restart persistence. Test two distinct profiles with independent My List/progress/preferences.
- Historical 0.1.0 demo MP4 test is retired; use authorized direct fixtures to seek, exit and resume. Add sample catalogue, then use authorized HLS and DASH fixtures and a multi-episode fixture. Verify correct episode/source identity, track selection, VTT/SRT/ASS where supported, quality selection, Fit/Fill, resume, autoplay next, manual server selection and Undo. Test live playback without resume/autoplay. Exercise network loss, 401/403, 429 with/without Retry-After and 503 with Retry-After, other-host independence, no global pacing. Verify stream headers not forwarded because unsupported in 01A.
- Test remote navigation in long rails and list pages, rapid profile switching, empty source/catalogue, search, remove catalogue, art failure, app background/resume. Test 30 minutes continuous playback and check frame drops and Android memory (adb shell dumpsys meminfo com.kinetiq.player.fireos). Measure APK size and installed storage; goal under 50 MB APK, not yet measured. Verify signing/update retains profile data before accepting repeated installs.
- Confirm no Manga, offline download button or hidden background offline jobs. For historical 0.1.0 verify no source script executes; from 0.5.0 verify no unapproved package executes. Record PASS/FAIL per case, not blanket compatibility.

For 0.2.0 add the default repository, package review and custom dialog cases from `AURORA_01B1_HANDOFF.md`.

## 0.3.0 additions
- Check Signature logo/header, original cyan, all 14 palette options and independent profile selection; fixed-brand toggle.
- Confirm demo playtest removed from Home and Settings.
- Settings → Update Center: installed version/build, check for updates, offline and no stable release states.
- Using a persistent key, publish a newer version; verify direct download, permission and confirmation, retained profiles, favorites and progress, cache cleanup. Reject wrong certificate; cancel installer without deleting app data.

## ASCENSION II (0.5.0) device gate
- On installed permanent-signed 0.4.1 check Update Center; 0.5.0 must be offered only if the release certificate matches. Verify download and native permission/confirmation; preserve both profiles, favorites, and progress. Repeat check on 0.5.0; optional auto-download is off by default.
- Default repository refresh, verify and approve a trusted version, then search selected and all approved sources. Record package/version and handler failure, not blanket compatibility. Disable/clear approval; confirm changed digest is not automatically executed. Use an authorized same-origin fixture for details/episodes/direct MP4, HLS, DASH and captions. Cancel mid-search and switch profile.
- Confirm source title mismatch warning; no unapproved host requests or private network access. Check source-scoped favorites and resume after reboot. Incognito must not write new progress; clearing history clears module resume pointers.
- Exact AniList match for an anime with known unique title; ambiguous seasons must fall back. No streaming identity change.
- Separate seek intervals, language preferences, Binge Guard on direct multi-episode catalogues, audio/subtitles and remote controls. Run memory stress tests on 1 GB Fire TV.
- Nexus reducer tests are offline prototype only; cloud deployment, iOS adapter and ongoing sync remain pending.

## HORIZON 0.7.0 — mandatory playback gate
- Update 0.6.0 in place; keep the same certificate and profile data. Check version/build after installation.
- Settings: offline isolated runtime diagnostic, HTTPS broker diagnostic, MP4 and HLS public sample playback. Check logs/messages if any stage fails. No provider compatibility claim until real playback passes.
- Test one trusted exact-version module, then all sources. Verify cancellation of search, focus preservation, large script/response IPC, source report, title details, episode ID fallback, Sub/Dub, nested stream alternatives, subtitles and same-episode server recovery.
- Verify previous/next and autoplay with two consecutive actual episodes; ensure Binge Guard and incognito work. The activity transition is not seamless; keep this item open.
- Test Live channel catalogues, favorites and channel resolution. Confirm no fabricated EPG.
- AniList exact match, optional TMDB token + explicit season, no identity rewrites. Exercise low-storage and low-RAM constraints.

## CINEMATIC 05 motion and artwork acceptance (not run locally)
- Use both Kinetiq Original and Netflix-inspired themes, then an alternate theme; exercise rapid directional presses across several shelves, repeated Home / category / detail transitions, and enter/leave the sidebar. Verify the currently focused item stays actionable, correct title/art appears, old art disappears, and no blank or overlapping controls remain.
- Toggle profile Reduce Motion, then system animator duration scale off, verifying no new motion except static focus feedback. Repeat in low-RAM mode and with slow/missing image URLs. Confirm pending image transfers cancel on leaving the screen and priority preview loads before queued posters. Do not equate queue policy with observed network ordering.
- Measure before and after against the same catalogue/device using `adb shell dumpsys meminfo com.kinetiq.player.fireos` and `adb shell dumpsys gfxinfo com.kinetiq.player.fireos framestats`. Record build, device, memory class, frame time, slow frames and peak memory after at least 10 minutes of repeated remote browsing. No measurement or certification is claimed by this candidate.
