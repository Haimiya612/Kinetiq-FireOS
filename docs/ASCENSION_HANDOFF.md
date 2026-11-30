# ASCENSION 0.4.0 acceptance

1. CI must pass Kotlin/Android compilation, lint, unit tests and APK verification. Android SDK unavailable in local environment; only Kotlin PSI syntax and portable JVM tests ran. Rhino 1.7.14 installed locally, Gradle pins 1.7.15. CI verifies the pinned dependency.
2. Install via stable same-signer APK or Downloader test release. Verify Update Center reports 0.4.0 and actual CI build. No signer change or data reset.
3. Existing profiles, favorites, watch progress, module review and sources remain present. Profile A RGB/theme must not affect profile B; yes/no theme prompt retains or clears RGB appropriately. Signature header override remains independent. Reduce motion removes focus scaling.
4. Test authorized direct catalogues: browse/search source/type filters; verify landscape and poster rails, D-pad focus and scroll. No demo video.
5. Play authorized VOD: custom control overlay, hidden while playing, D-pad reveals it, media keys, play/pause, +/-10s, timeline, audio/subs, SubStudio size/background, speed, quality. Check resume and autoplay. Opt-in recovery on exact episode alternatives only, undo and access-denial/cooldown behavior. Live streams are not resumable.
6. Settings runtime diagnostic should return success; reviewed module offline probe can fail on missing async/browser/network features. Do not treat either diagnostic as playable modules. Confirm unreviewed packages are not executed and no network bridge exists.
7. Nexus local status is not cloud sync. Verify history reset only affects selected profile. Next cloud phase requires deployment and simultaneous iOS work.
