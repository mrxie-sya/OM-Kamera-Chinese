# 变更日志

[English](CHANGELOG.md) | **简体中文**

本文件记录 OM Kamera 的改动。原项目未维护变更日志，此文件从加入中文支持开始记录。

## 2026-12-04 · 实机问题修复（zh2）

### 修复

* **中文显示成方框**：相机系统字体（Droid Sans）没有 CJK 字形，`Typeface.DEFAULT` 渲染中文
  只能画出方框。现随 APK 内置思源黑体（Noto Sans SC）子集：常规 227 KB、粗体 228 KB，
  覆盖 `zh.tsv` 与源码里实际出现的 628 个字符（汉字 541 个）以及拉丁字母、德文变音和常用标点。
  `Fonts.init()` 在 `onCreate` 创建任何控件之前加载；`OverlayView` 中 33 处
  `Typeface.DEFAULT` / `Typeface.DEFAULT_BOLD` 改为内置字体，加载失败时回退系统字体
* **打开相册后回不到应用**：`AppInfoReceive` 广播的 `pullingback_key` 含 `KEY_PLAY`，
  按回放键会结束本应用、把控制权交还相机；原先 `resume_key` 默认为空，从相册退出后停在
  原版拍摄界面，看起来像应用被关掉了。现在 `resume.play` 默认开启，`resume_key` 注册
  `KEY_PLAY`，用回放键离开相册时由相机重新拉起本应用；设置里仍可切回「仅回放」

### 变更

* 版本 `0.18.4-zh2`（versionCode 87），APK 由 1.92 MB 增至 2.21 MB
* 新增 `app/src/main/assets/fonts/omk_cjk.ttf` 与 `omk_cjk_bold.ttf`（OFL 许可，见 `third_party_licenses.txt`）

## 2026-12-02 · 中文支持（zh-CN）

### 新增

* **中文界面**：`app/src/main/assets/lang/zh.tsv`，867 条词条。英文表 `en.tsv` 的 720 条全部重译为中文，
  另补 148 条英文表未覆盖的整句与片段，以及 25 条正则词条（用于含数字的拼接文本）
* **中文 MCP 工具描述**：`app/src/main/assets/mcp_tools_zh.json`，21 个工具及其全部参数的中文说明。
  中文 AI 助手据此理解 `einstellung_setzen`、`zeitraffer`、`objektiv` 等德文接口名的意图
* **中文网页**：`remote_zh.html`（浏览器遥控）与 `debug_zh.html`（调试页），版式与行为同英文版
* **中文文档**：`README.zh-CN.md`（README 全文翻译）与本文件

### 修改

* `L.java`：语言模型由「德/英二元开关」改为语言代码（`de` / `en` / `zh`）。`CHOICES` 增加「中文」；
  选项为「同相机」且系统语言是中文时自动选用中文
* `L.java`：新增 `L.asset(name)`，按当前语言挑选页面与工具表，取代原先散落的
  `L.english() ? "x_en.html" : "x.html"` 三元表达式
* `L.java`：未翻译条目的收集（`/api/i18n`）对中文同样生效
* `Ui.java`：语言选项的索引上限由硬编码的 2 改为按 `CHOICES.length` 计算，避免加语言后越界
* `MainActivity.java` / `McpServer.java`：调试页、遥控页和 MCP 工具表改由 `L.asset()` 选取；日志打印语言代码
* `README.md`：语言说明与「Translation」章节重写，补充「再新增一门语言」的步骤

### 修复

翻译过程中通过逐条跑真实字符串发现并修正的问题：

* **正则过度贪婪**：`Intervall 3/20 · nächste in 8 s · Film 45 Bilder` 中，
  `nächste in (.+)` 会吞掉 ` · Film 45 Bilder`，导致「下次 8 s · Film 45 Bilder」整体错位。
  分组改为 `([\d.,]+ ?[a-z]+)`，只吃数字加单位
* **单位缺前导空格**：` min` 词条漏写前导空格，使「Pause bis Zeitfenster, 5 min」译成「5分钟」时与前面的
  数字粘连；中文前导空格统一改为半角空格
* **括号片段多余空格**：`（原因 `、`（此前对焦：` 等片段保留了英文原文的空格，中文标点后出现空档，已去掉
* **编码损坏**：`kann … nicht ersetzen` 一类片段写入时产生 U+FFFD 替换字符。改为整句式正则
  （`re:^kann (.+) nicht ersetzen$`）绕开片段拼接，并修正受影响的两条词条
* **重复键**：词表在追加过程中出现同一德文键多次出现，加载时后者覆盖前者，行为不确定。
  已按「后写覆盖先写」去重，最终 0 重复
* **词条误译**：`ZR ` → 由音译改为「延时」（指前拨轮控制的延时项）；`daneben (` → 「偏差（」而非「偏离（」；
  `Mitteltaste: Fokusfeld`、`App-Liste: nach dem Beenden`、`Auslöser-Steuerung steht auf` 等
  由半句直译改为可独立阅读的完整句
* **换行符**：新增文件统一为 LF，与上游 `en.tsv`、`remote_en.html` 一致，避免 PR 出现整文件换行符翻新

### 验证

* 把 `L.java` 单独抽出，配最小 Android 桩（`Context` / `AssetManager` / `Log`）用 `javac` 编译，
  真实加载 `zh.tsv` 并跑源码中的字符串常量：菜单 169 个标签全部命中，无遗漏
* 拼接文本实测：`Belichtungsreihe+ gestartet: 5 Bilder, Stufe 0.3 EV` → 「包围曝光+ 已启动：5 张，步长 0.3 EV」；
  `Selbstauslöser läuft, Aufnahme in 5 s (Fokus vorher: ok)` → 「5 s 后自拍拍摄（此前对焦：ok）」；
  `Intervall 3/20 · nächste in 8 s · Film 45 Bilder` → 「间隔 3/20 · 下次 8 s · Film 45 Bilder」
* 四种语言选项（同相机 / 德语 / 英语 / 中文）冒烟通过；`Aus` → 「关」等短词条在德语下仍保持原文
* 两个中文 HTML 的脚本过 `node --check`，`<div>` / `<label>` 标签闭合数量一致
* `mcp_tools_zh.json` 经 `json.load` 校验，键结构与 `mcp_tools_en.json` 完全一致

### 已知限制

* 组合文本靠片段拼接，个别深层诊断信息仍可能德中混排（原项目英文版存在同样现象）。
  在相机上访问 `/api/i18n` 可看到当前仍为德文的条目，补进 `zh.tsv` 即可
* **未在真机验证**：本机无 Android SDK，未打包 APK 实测。相机为老版 Android，中文依赖系统
  DroidSansFallback 字体回退，理论上正常，但需真机确认
* 相机固件内没有中文字体，界面字体沿用系统默认；若某机型缺少中文回退字体，需另行打包字体
