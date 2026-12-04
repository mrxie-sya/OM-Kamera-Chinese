[English](README.md) | **简体中文**

# OM Kamera

_（中文化由 AI 完成，已在实机测试；0.18.4-zh2 修复了中文显示方框、以及退出相册后回不到应用的问题，详见 [Releases](../../releases)。）_

为**搭载 PlayMemories Camera Apps 的索尼相机**开发的开源相机软件 —— 覆盖 2012 至 2016 年的 28 款机型，
从 NEX-5R 到 a6500 和 RX100 V。OM Kamera 完整替换拍摄界面 —— 实时取景、菜单、Fn 菜单、连拍流程 —— 且**无需刷机**：
它以应用形式运行在索尼未改动的固件之上，基于 [OpenMemories](https://github.com/ma1co/OpenMemories-Framework) 构建。

亮点：仿索尼新机型的菜单、圣杯延时摄影、机内 RAW 合成、浏览器遥控，以及一套 **MCP 接口** ——
这个开放标准让 Claude 等 AI 助手能够调用工具，你可以用日常语言提出要求，由助手来操作相机。

已在 a6000 与 a7II 上测试；理论上所有 PlayMemories 机型都能运行 —— 见[支持机型](#支持机型)，
欢迎反馈。

界面支持**德语、英语和中文**（设置 → Sprache / Language）。中文界面不依赖相机自带字体：
APK 内置思源黑体（Noto Sans SC）子集，覆盖词表中用到的全部汉字与标点，见 `app/src/main/assets/fonts/`。

按相机回放键会进入索尼相册；默认再用回放键退出相册时，相机会重新打开 OM Kamera 而不是停在原版界面。
如只想单纯回放，可在设置里把「回放键」改为「仅回放」。

> 状态：个人项目，在作者手上的相机运行良好。请自行承担风险 ——
> 本应用调用的是索尼未公开的接口。

## 截图

![总览：实时取景、斑马纹与对焦峰值、对焦放大、圣杯延时](docs/screenshots/00-overview.jpg)

| 斑马纹与对焦峰值 | 对焦放大 |
|---|---|
| ![斑马纹与对焦峰值](docs/screenshots/11-zebra-focus-peaking.png) | ![对焦放大](docs/screenshots/12-focus-magnifier.png) |

| BULB 延时摄影（LRT） | 每日时间窗与星期 |
|---|---|
| ![延时摄影](docs/screenshots/13-time-lapse.png) | ![时间窗](docs/screenshots/14-time-lapse-window.png) |

| 圣杯曝光渐变 | 机内 RAW 处理 |
|---|---|
| ![圣杯](docs/screenshots/15-holy-grail.png) | ![RAW 处理](docs/screenshots/16-raw-processing.png) |

| 带状态行与 RGB 直方图的实时取景 | Fn 菜单 |
|---|---|
| ![实时取景](docs/screenshots/01-live-view.png) | ![Fn 菜单](docs/screenshots/02-fn-menu.png) |

| 主菜单 | 拍摄 |
|---|---|
| ![菜单 主](docs/screenshots/03-menu-main.png) | ![菜单 拍摄](docs/screenshots/04-menu-shooting.png) |

| 曝光/色彩（自动 ISO 与最低快门速度） | 对焦 |
|---|---|
| ![菜单 曝光](docs/screenshots/05-menu-exposure.png) | ![菜单 对焦](docs/screenshots/06-menu-focus.png) |

| 设置：时钟（NTP 校正） | 设置：操作、语言、直接启动 |
|---|---|
| ![菜单 设置 时钟](docs/screenshots/07-menu-setup-clock.png) | ![菜单 设置 操作](docs/screenshots/08-menu-setup-operation.png) |

**浏览器遥控** —— 实时取景画面带相机界面、曝光、相机按键和全部设置：

![遥控](docs/screenshots/09-remote-control.jpg)

<img src="docs/screenshots/10-remote-settings.png" alt="遥控设置面板" width="320">

## 功能

**拍摄**
* 当前焦距，变焦过程中实时更新，括号内为 35 mm 等效值 —— APS-C 机身以及 a7 系列的 APS-C 模式下显示
  「28 mm (42)」；索尼自身的界面不显示这一信息
* 实时取景含曝光标尺、直方图、构图网格（3×3、黄金分割、方形、对角线）、水平仪、斑马纹与对焦峰值，
  以及警告提示（手抖、高光溢出、电量、存储卡）
* Fn 菜单最多 18 个可自由指定的槽位，带标签页的菜单与「My Menu」，自定义按键可自由指派
* 自动 ISO 可设最低快门速度（按焦距或固定值）
* 30″ 以上的长时间曝光：自建时间列表（如 40″、90″、5′），用 BULB 曝光并由应用计时；
  BULB 定时器
* 水平仪（电子水准器）—— 仅在相机向应用提供传感器数据时可用（a7 系列；a6000 不支持）

**较新机身的额外功能**（仅在相机上报支持时显示，例如 a7II）
* 未压缩 RAW（14 位）
* 手动镜头：把名称、焦距和光圈写入每张照片的 EXIF，SteadyShot 设为该焦距，在状态行显示并用于自动 ISO
  —— 可在相机上设置，也可通过 MCP 设置（「我装的是 Helios 44-2，58 mm，F2，现在设在 F4」）
* 扩展 ISO 50–80

**序列拍摄**
* 间隔拍摄与延时摄影（LRT），支持启动延迟、指定时刻开始、每日时间窗和星期选择
* BULB 延时摄影、用于日出日落的「圣杯」曝光渐变、间隔渐变
* 每次运行生成预览视频（MJPEG AVI）和日志文件
* 包围曝光+、焦点包围（相机允许控制对焦时）

**机内 RAW 处理**
* 合成最近的 N 张 RAW：平均（降噪）、相加、最大值（星轨、光轨）、焦点堆叠
* 导出为 DNG、16 位 TIFF、PNG；HEIC/AVIF（实验性）
* 原生 ARW 解码器（多线程 C，ARM 模式）

**连接性**
* 浏览器遥控（实时取景、设置、快门），带访问代码
* 面向 AI 助手的 MCP 接口（令牌保护），桥接程序在 `tools/mcp-bridge`
* 新照片上传到 NAS 或 Windows 共享（SMB 2.0 至 3.1.1，支持签名与加密，自研纯 Java 客户端）
  或上传到 FTP 服务器 —— 在遥控页面配置，进度显示在状态行
* 更新提示：遥控页面会检查 GitHub 上的新版本；`tools/omk-update.ps1` 通过 USB 安装
* 通过 NTP 校正时钟（a6000 不允许应用设置其时钟；应用会记住偏差）
* 以 root 权限执行只读系统诊断（固定查询，不接受任意命令）

**集成**
* 直接启动：索尼菜单中的「应用程序」直接打开 OM Kamera（可选）；
  关闭应用后 20 秒内打开「应用程序」可看到正常的应用列表

## 支持机型

索尼在 28 款机型上提供过 PlayMemories Camera Apps，从 NEX-5R（2012）到 a6500 和 RX100 V（2016）；
应用商店已于 2025 年 8 月 31 日关闭。OM Kamera 无需商店即可安装。这些机型共用同一平台，
因此 OM Kamera 理论上都能运行；它会自适应传感器尺寸和各机身上报的功能。目前测试过两台：

| 状态 | 机型 |
|---|---|
| 已测试 | ILCE-6000（a6000）固件 3.21 · ILCE-7M2（a7II）固件 4.01 |
| 可换镜头，应可运行 | ILCE-5000、ILCE-5100、ILCE-6300、ILCE-6500、ILCE-7、ILCE-7R、ILCE-7RM2、ILCE-7S、ILCE-7SM2、NEX-5R、NEX-5T、NEX-6 |
| 便携机型，应可运行 | DSC-RX100M3、RX100M4、RX100M5、RX10M2、RX10M3、RX1RM2、HX60(V)、HX80、HX90(V)、HX400(V)、WX500 |

**欢迎反馈：** 在其他机型上试过？请开一个 [issue](../../issues)，写明机型、固件以及哪些功能可用、哪些不可用
—— 每一条反馈都会让这张表更完整。

## 分支与补丁

为了重新让工具链跑起来而做的额外工作：

* [rony-x2/fwtool.py](https://github.com/rony-x2/fwtool.py) —— 解包索尼固件更新；支持重新打包的更新程序
  和当前版本的 Python，已向上游提交 [ma1co/fwtool.py#57](https://github.com/ma1co/fwtool.py/pull/57)
* [rony-x2/OpenMemories-Framework](https://github.com/rony-x2/OpenMemories-Framework) —— 改用 Gradle 8 构建
  （分支 `modernize-build`）
* [rony-x2/OpenMemories-Tweak](https://github.com/rony-x2/OpenMemories-Tweak) —— 改用 Android Gradle 插件 8，
  原生部分改用相机所期望的 C++ 字符串 ABI（分支 `modernize-build`）

## 安装

从 [releases](../../releases) 下载 APK，用 [Sony-PMCA-RE](https://github.com/ma1co/Sony-PMCA-RE) 安装：

    pmca-console install -f OM-Kamera-<version>.apk

### 更新

浏览器中的遥控页面会检查 GitHub 上是否有新版本（最多每 12 小时一次），并显示「更新」标签；
随后相机会在「设置 → 应用版本」中列出新版本。相机本身无法访问 GitHub —— 它的 Android 太旧，
不支持当前的 HTTPS —— 而应用只能通过 USB 安装，所以更新在电脑上完成：

    .\tools\omk-update.ps1 -Pmca C:\path\to\pmca-console.exe

它会下载最新的 APK 并安装到通过 USB 连接的相机上。配合 MCP 桥接，助手也能用
`update_pruefen` 和 `update_installieren` 两个工具完成同样的事。
更新提示可在「设置 → 更新提示」中关闭。

## 构建

需要 Android SDK（platform 10 即可），原生部分还需要 NDK r14b。
索尼 API 桩和 [OpenMemories-Framework](https://github.com/ma1co/OpenMemories-Framework) 的框架封装位于 `app/libs`。

    ./gradlew assembleDebug

原生库已预编译在 `app/src/main/jniLibs/armeabi`；如需重新编译，在 `native/` 下运行 `ndk-build`
（HEIC/AVIF 编码器见 `native/THIRD_PARTY.md`）。

## 翻译

应用以德语编写；其他语言在绘制文字时套用，词表位于 `app/src/main/assets/lang/<code>.tsv`
（德文，制表符，译文）：`en.tsv` 为英文，`zh.tsv` 为中文。
在某种语言下仍显示德文的条目，应用会在 `/api/i18n` 列出（需要遥控代码）。

一行可以是一整句完整文本、一段在运行时拼接的片段（例如 `"nach 10 min"`，前后空格敏感），
或是一条用于含数字文本的正则，写作 `re:` 后接 Java 正则表达式（右侧用 `$1` … 引用分组）。

新增一门语言：把 `en.tsv` 复制为 `<code>.tsv`，翻译右列，在 `L.java` 的 `CODES` 和 `CHOICES` 中加上该语言，
并为浏览器页面和 MCP 接口补上对应的 `remote_<code>.html`、`debug_<code>.html` 和 `mcp_tools_<code>.json`。

## 变更日志

见 [CHANGELOG.zh-CN.md](CHANGELOG.zh-CN.md)（也有[英文版](CHANGELOG.md)）。

## 许可证

MIT，见 [LICENSE](LICENSE)。第三方组件保留各自的许可证
（OpenMemories、Kvazaar、libaom）。
