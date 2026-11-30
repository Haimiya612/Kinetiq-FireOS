# QUANTUM 0.6.0 — Build and acceptance

Baseline: Kinetiq 0.5.1, confirmed published as stable build 101001. 0.5.0 and 0.5.1 release metadata report matching certificate SHA-256 `6322d902b7dc43c56fdaec6fbf92d6d43737e8977e3f4a565a5e16b80689b6f2`. No secret/key rotation.

1. Replace `.github/workflows/aurora-import-build.yml` with the separately provided workflow on main (commit first; this file change alone does not trigger the ZIP importer).
2. Upload full `Kinetiq-FireOS-update.zip` to repository root and commit. Source ZIP excludes workflows, build outputs, key material, external APKs and third-party source.
3. Wait for successful unit tests, lint, build and certificate/ABI checks. On installed stable 0.5.1, use Update Center to install 0.6.0; do not uninstall. The new session installer is in 0.6.0, so its physical update path requires another release after 0.6.0.
4. Open Settings → Kinetiq Modules and enable a reviewed package again. Newly installed packages can use Install and enable. The v2 approval namespace intentionally requires one-time approval of the expanded network scope without erasing cache, profiles or history.
5. Run isolated runtime diagnostic (async/await), search one source, then all sources. Report fixed diagnostic category when failures happen. Select results, open episodes and play supported direct video. Test safe public CDN playback and subtitles. Test provider discovery and Live TV with a compatible source only.
6. Test profile switching, history retention, theme/RGB, navigation and memory on Fire OS 7.

This source candidate is not a certified APK. No full Android compilation or actual QuickJS JNI execution occurred locally. Runtime V2 limits: 256 KiB script, 128 KiB result, 256 KiB network response (350,000 serialized-character cap), 12 requests, up to 6 seconds per request, approximately 27 seconds invocation budget, IPv4 public DNS resolution only. Native host jobs serialized; no WebView/DOM, crypto API, persistent cookies across invocations, credentials, protected media or silent updates. Some modules will still need more compatibility work.
