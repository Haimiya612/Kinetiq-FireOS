# AURORA device acceptance (0.1.0 launch confirmed; detailed tests pending)

Record exact commit, APK SHA-256, versionCode and Fire OS version. Test on Fire TV Stick Gen 3 before releasing.

- Launch from Fire TV launcher and check overscan/remote focus, Back, Home, D-pad, Play/Pause, FF/RW. Verify profile create, rename, delete, language switching, maximum 8 and restart persistence. Test two distinct profiles with independent My List/progress/preferences.
- Play demo MP4, seek, exit, resume. Add sample catalogue, then use authorized HLS and DASH fixtures and a multi-episode fixture. Verify correct episode/source identity, track selection, VTT/SRT/ASS where supported, quality selection, Fit/Fill, resume, autoplay next, manual server selection and Undo. Test live playback without resume/autoplay. Exercise network loss, 401/403, 429 with/without Retry-After and 503 with Retry-After, other-host independence, no global pacing. Verify stream headers not forwarded because unsupported in 01A.
- Test remote navigation in long rails and list pages, rapid profile switching, empty source/catalogue, search, remove catalogue, art failure, app background/resume. Test 30 minutes continuous playback and check frame drops and Android memory (adb shell dumpsys meminfo com.kinetiq.player.fireos). Measure APK size and installed storage; goal under 50 MB APK, not yet measured. Verify signing/update retains profile data before accepting repeated installs.
- Confirm no Manga, offline download button or hidden background offline jobs. Verify no source script executes. Record PASS/FAIL per case, not blanket compatibility.

For 0.2.0 add the default repository, package review and custom dialog cases from `AURORA_01B1_HANDOFF.md`.

## 0.3.0 additions
- Check Signature logo/header, original cyan, all 14 palette options and independent profile selection; fixed-brand toggle.
- Confirm demo playtest removed from Home and Settings.
- Settings → Update Center: installed version/build, check for updates, offline and no stable release states.
- Using a persistent key, publish a newer version; verify direct download, permission and confirmation, retained profiles, favorites and progress, cache cleanup. Reject wrong certificate; cancel installer without deleting app data.
