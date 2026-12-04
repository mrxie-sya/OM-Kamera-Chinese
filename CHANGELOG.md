# Changelog

**English** | [简体中文](CHANGELOG.zh-CN.md)

The project had no changelog; this file starts with the Chinese localization.

## 2026-12-04 · On-camera fixes (zh2)

### Fixed

* **Chinese rendered as boxes**: the camera's system font (Droid Sans) has no CJK glyphs, so
  anything drawn with `Typeface.DEFAULT` came out as tofu. The APK now ships a subset of
  Noto Sans SC (227 KB regular, 228 KB bold) covering the 628 characters actually used by
  `zh.tsv` and the sources, plus Latin, German umlauts and common punctuation.
  `Fonts.init()` loads it in `onCreate` before any view exists; all 33
  `Typeface.DEFAULT` / `Typeface.DEFAULT_BOLD` uses in `OverlayView` now use it, with the
  system font as fallback.
* **App appeared to quit after playback**: the `AppInfoReceive` broadcast lists `KEY_PLAY` in
  `pullingback_key`, so the playback button ends the app and hands control back to the camera.
  `resume_key` used to be empty, so leaving playback landed on the stock shooting screen and
  looked like a crash. `resume.play` now defaults to on and registers `KEY_PLAY`, so the
  camera reopens the app when playback is left with that key; the setting can still be
  switched back to "playback only".

### Changed

* Version `0.18.4-zh2` (versionCode 87); the APK grows from 1.92 MB to 2.21 MB.
* New `app/src/main/assets/fonts/omk_cjk.ttf` and `omk_cjk_bold.ttf` (OFL, see
  `third_party_licenses.txt`).

## 2026-12-02 · Chinese (zh-CN) display language

### Added

* **Chinese UI**: `app/src/main/assets/lang/zh.tsv`, 867 entries. All 720 entries of `en.tsv`
  retranslated, plus 148 whole sentences and fragments that `en.tsv` does not cover, and 25
  pattern entries for texts assembled with numbers.
* **Chinese MCP tool descriptions**: `app/src/main/assets/mcp_tools_zh.json`, descriptions for all
  21 tools and their parameters, so a Chinese-speaking assistant gets the intent of the German
  interface names (`einstellung_setzen`, `zeitraffer`, `objektiv`, …) right.
* **Chinese web pages**: `remote_zh.html` (browser remote control) and `debug_zh.html` (debug page),
  same layout and behaviour as the English ones.
* **Chinese docs**: `README.zh-CN.md` (full README translation) and this file.

### Changed

* `L.java`: the German/English switch became a language code (`de` / `en` / `zh`). `CHOICES` gains
  "中文", and a Chinese system language is picked automatically when set to "same as camera".
* `L.java`: new `L.asset(name)` chooses the page and tool file for the current language, replacing
  the scattered `L.english() ? "x_en.html" : "x.html"` ternaries.
* `L.java`: the missing-text collection (`/api/i18n`) now works for Chinese as well.
* `Ui.java`: the language index bound was a hardcoded 2; it now follows `CHOICES.length`, so adding
  a language cannot overflow it.
* `MainActivity.java` / `McpServer.java`: debug page, remote page and MCP tool list go through
  `L.asset()`; the log prints the language code.
* `README.md`: language note and the "Translation" chapter rewritten, including how to add a language.

### Fixed

Found by running the real string literals through the compiled `L.java`:

* **Over-greedy pattern**: in `Intervall 3/20 · nächste in 8 s · Film 45 Bilder`, `nächste in (.+)`
  swallowed ` · Film 45 Bilder`. The group is now `([\d.,]+ ?[a-z]+)`, number and unit only.
* **Missing leading space**: the ` min` entry lost its leading space, so
  `Pause bis Zeitfenster, 5 min` glued the number to the unit. Leading spaces are now kept.
* **Stray spaces before brackets**: fragments such as `（原因 ` and `（此前对焦：` kept the space of
  the English original, leaving a gap after a Chinese punctuation mark. Removed.
* **Broken encoding**: fragments like `kann … nicht ersetzen` produced U+FFFD replacement characters
  on write. Replaced by whole-sentence patterns (`re:^kann (.+) nicht ersetzen$`) and the two
  affected entries corrected.
* **Duplicate keys**: repeated entries for the same German key made the result depend on load order.
  Deduplicated (last one wins); no duplicates remain.
* **Wrong translations**: `ZR ` → "延时" (the delay item on the front dial) instead of a transliteration;
  `daneben (` → "偏差（"; half-sentence entries such as `Mitteltaste: Fokusfeld`,
  `App-Liste: nach dem Beenden` and `Auslöser-Steuerung steht auf` turned into sentences that read
  on their own.
* **Line endings**: new files are LF, matching `en.tsv` and `remote_en.html`, so the diff has no
  whole-file line-ending churn.

### Verified

* `L.java` compiled on its own against a minimal Android stub (`Context`, `AssetManager`, `Log`),
  then loaded `zh.tsv` for real and run over the string literals in the sources: all 169 menu labels
  translate, none fall through.
* Assembled texts: `Belichtungsreihe+ gestartet: 5 Bilder, Stufe 0.3 EV` → "包围曝光+ 已启动：5 张，步长 0.3 EV";
  `Selbstauslöser läuft, Aufnahme in 5 s (Fokus vorher: ok)` → "5 s 后自拍拍摄（此前对焦：ok）".
* All four language choices (same as camera / German / English / Chinese) smoke-tested; short entries
  such as `Aus` stay German when German is selected.
* Both Chinese HTML pages pass `node --check`; `<div>` and `<label>` tags are balanced.
* `mcp_tools_zh.json` parses and has the same key structure as `mcp_tools_en.json`.

### Known limitations

* Assembled texts still rely on fragment substitution; a few deep diagnostic messages may stay
  partly German (the English translation has the same behaviour). Texts that remain German are
  listed at `/api/i18n` on the camera; add them to `zh.tsv`.
* **Not verified on a camera**: no Android SDK on the build machine, so no APK was built. Chinese
  relies on the system DroidSansFallback font; it should work, but needs confirmation on real
  hardware.
