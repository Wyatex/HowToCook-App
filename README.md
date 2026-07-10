<div align="center">

# 🍳 做饭指南 (HowToCook)

*程序员的“逃生”做饭指南，现在有了它最美的全平台客户端！*

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin Multiplatform" />
  <img src="https://img.shields.io/badge/Compose-Multiplatform-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Compose Multiplatform" />
  <img src="https://img.shields.io/badge/Platform-Android%20%7C%20Windows%20%7C%20Web-success?style=for-the-badge" alt="Platforms" />
  <img src="https://img.shields.io/badge/UI-Material%203-FF4081?style=for-the-badge" alt="Material 3" />
</p>

[✨ 功能特性](#-功能特性) • [🛠️ 编译运行](#️-编译运行) • [📚 技术栈](#-核心技术栈) • [🎨 设计灵感](#-设计理念)

</div>

---

## 🌟 简介

**做饭指南 (HowToCook)** 是一款基于 [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) 和 [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/) 打造的现代化跨平台应用。它不仅仅是一本食谱，更是一场视觉与味觉的盛宴！

应用融合了**二次元、可爱、清新**的设计风格，采用樱花粉、天空蓝与柔和黄的温暖配色，配合极致丝滑的顶级流体动效，让每一次查阅菜谱都变成一种身心愉悦的享受。

<br>

## ✨ 功能特性

### 🎨 **绝美视觉体验**
- **元气配色系统**：精心调配的马卡龙色系（樱花粉、天空蓝、元气黄），彻底告别枯燥的程序员冷色调。
- **动态胶囊搜索栏**：带有果冻半透明质感的圆润搜索栏，输入流畅，美观加倍。
- **原生深色模式**：全局自适应暗黑模式，Desktop 端的原生窗口标题栏也能完美跟随深色主题，让你的深夜食堂不再刺眼。

### 🚀 **丝滑交互动效**
- **顶级空间转换 (Shared Element Transition)**：点击菜谱卡片的瞬间，卡片会像有了生命般**平滑展开**铺满整个屏幕；按下返回，详情页又会极其流畅地“收回”到瀑布流中。
- **沉浸式折叠标题栏 (Collapsing TopAppBar)**：伴随着你的上下滑动，页面的大标题会丝滑地缩小并自动固定在顶部导航栏上，带来纯正的现代化应用体验。
- **全局缩放转场**：对于没有绑定共享元素的页面（如设置页），统一采用 iOS / Android 平台最新规范的“中心弹扩”转场动效。

### 📖 **沉浸式图文阅读**
- **瀑布流卡片列表**：菜品自动错落有致地排布，上半部分展示诱人美食，下半部分展示菜名，信息层级一目了然。
- **原生 Markdown 渲染**：利用深度定制的 Markdown 解析引擎，图文并茂地解析每一道菜品的灵魂。
- **自动路径解析器**：能够智能识别本地的相对路径并渲染所有隐藏的超清菜品大图。

<br>

## 📚 核心技术栈

本项目是一次对 Compose Multiplatform 极致能力的大阅兵：

- **核心框架**: [Kotlin Multiplatform (KMP)](https://kotlinlang.org/docs/multiplatform.html)
- **UI 引擎**: [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform) `1.12.0-alpha02`
- **路由导航**: JetBrains Compose Navigation `2.8.0-alpha08`
- **Markdown 引擎**: [multiplatform-markdown-renderer](https://github.com/mikepenz/multiplatform-markdown-renderer) `0.26.0`
- **动画引擎**: `@OptIn(ExperimentalSharedTransitionApi::class)` `SharedTransitionLayout`

<br>

## 🛠️ 编译运行

本项目通过 Gradle 构建，完美支持一套代码编译至多个终端。你可以使用 IDE（如 Android Studio / IntelliJ IDEA）的自带运行配置，也可以使用以下命令：

### 📱 Android 平台
```bash
# 编译并安装到已连接的手机或模拟器
./gradlew :androidApp:installDebug
```
> **注**：如果遇到设备弹窗“用户拒绝安装权限”，请保持手机屏幕常亮，并在运行该命令后及时在手机屏幕上点击“允许通过 USB 安装”。

### 💻 Desktop 平台 (Windows / macOS / Linux)
```bash
# 标准启动
./gradlew :desktopApp:run

# 开启热重载（Hot Reload）模式运行
./gradlew :desktopApp:hotRun --auto
```

### 🌐 Web 平台 (Wasm / JS)
```bash
# 编译为极致性能的 WebAssembly 并运行在浏览器中 (推荐)
./gradlew :webApp:wasmJsBrowserDevelopmentRun

# 编译为标准 JS 运行 (兼容旧版本浏览器)
./gradlew :webApp:jsBrowserDevelopmentRun
```

<br>

## 📸 界面预览

<p align="center">
  <img src="./assets/Screenshot1.jpg" width="30%" />
  <img src="./assets/Screenshot2.jpg" width="30%" />
  <img src="./assets/Screenshot3.jpg" width="30%" />
</p>

<br>

## 📝 目录结构

```text
├── androidApp/          # Android 原生宿主与配置
├── desktopApp/          # 桌面端 (JVM) 宿主与窗口配置
├── webApp/              # 网页端 (Wasm/JS) 宿主与入口
├── shared/              # ✨ 最核心的跨平台业务逻辑 & UI 库
│   ├── build/generated/ # Gradle 自动构建生成的资源索引表 (Index)
│   └── src/commonMain/  # 所有平台共享的 Compose UI 与 Kotlin 逻辑
└── gradle/              # Gradle 构建脚本及版本依赖统一管理 (libs.versions.toml)
```

<br>

## 🤝 鸣谢与素材来源

本项目展示的菜谱文本与图片素材，均来源于 GitHub 知名开源项目 **[程序员做饭指南 (HowToCook)](https://github.com/Anduin2017/HowToCook)**。感谢原作者及其庞大的贡献者群体为广大程序员在厨房中指点迷津！

<br>

<div align="center">
  <i>Made with ❤️ by JetBrains Compose & Antigravity Cli.</i>
</div>