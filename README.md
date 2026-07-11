<!--
╔══════════════════════════════════════════════════════════════╗
║                    DayMark  v1.1.0                          ║
║         Apple-Designed Habit Tracker                        ║
║      HTML Prototype  +  Native Android (Kotlin)            ║
╚══════════════════════════════════════════════════════════════╝
-->

<p align="center">
  <img src="https://img.shields.io/badge/version-1.1.0-blue?style=flat-square" alt="Version">
  <img src="https://img.shields.io/badge/platform-Android%20%7C%20Web-brightgreen?style=flat-square" alt="Platform">
  <img src="https://img.shields.io/badge/language-Kotlin%20%7C%20HTML%2FCSS%2FJS-purple?style=flat-square" alt="Language">
  <img src="https://img.shields.io/badge/license-MIT-green?style=flat-square" alt="License">
  <img src="https://img.shields.io/badge/minSdk-26-orange?style=flat-square" alt="Min SDK">
  <img src="https://img.shields.io/badge/design-Apple%20VisionOS%20Style-lightgrey?style=flat-square" alt="Design">
</p>

<h1 align="center">🌅 DayMark</h1>
<h3 align="center">每日习惯追踪 · 优雅的打卡体验<br><sub>Daily Habit Tracker · Elegant Check-in Experience</sub></h3>

---

## ✨ 概述 | Overview

**DayMark** 是一个以 Apple VisionOS 设计语言驱动的习惯追踪应用。从高保真 HTML 原型出发，演进为原生 Kotlin Android App。液态玻璃效果、Feather 图标和流畅动画，让打卡变成一种享受。

**DayMark** is a habit tracker powered by Apple VisionOS design language — born as a high-fidelity HTML prototype, evolved into a native Kotlin Android app. Liquid glass effects, Feather icons, and fluid animations make daily check-in a delight.

> 🎯 **Built by a high school student** — proving that great design and solid engineering can come from anywhere.
>
> 🎯 **高中生独立开发** — 证明好设计与扎实工程可以来自任何地方。

---

## 🖼️ 预览 | Preview

```
┌──────────────────────────────────────┐
│              AlexDM                   │
│  ┌────────────────────────────────┐  │
│  │         星期三                   │  │
│  │      2026年7月11日              │  │
│  │    今天完成了几个习惯？          │  │
│  └────────────────────────────────┘  │
│  ┌────────────────────────────────┐  │
│  │ 📖  阅读 30 分钟       ◯       │  │
│  │     点击打卡 · 连续 5 天       │  │
│  └────────────────────────────────┘  │
│  ┌────────────────────────────────┐  │
│  │ 💪  运动 20 分钟       ◯       │  │
│  │     点击打卡                   │  │
│  └────────────────────────────────┘  │
│                                      │
│  ┌─── 首页 ─── 统计 ─── 管理 ───┐  │
│  └────────────────────────────────┘  │
└──────────────────────────────────────┘
```

---

## 🏗️ 架构 | Architecture

```
daymark/
├── index.html                 ← 🔧 HTML 测试原型 (1412行)
│                                Apple 设计系统 + localStorage
│
├── android/                   ← 📱 Kotlin 原生 App (24文件)
│   ├── app/src/main/java/com/daymark/
│   │   ├── data/              ← Room 数据库层
│   │   │   ├── model/          Entity: Habit, DailyCheck
│   │   │   ├── local/          DAO + AppDatabase
│   │   │   └── repository/     HabitRepository
│   │   ├── ui/                ← Jetpack Compose UI
│   │   │   ├── theme/          Apple 设计令牌 (56色 + 9字阶)
│   │   │   ├── home/           MVVM: HomeScreen + ViewModel
│   │   │   ├── stats/          MVVM: StatsScreen + ViewModel
│   │   │   ├── manage/         MVVM: ManageScreen + ViewModel
│   │   │   ├── components/     TabBar, HabitIcons, Confetti
│   │   │   └── navigation/     Compose Navigation
│   │   ├── worker/             ReminderReceiver (推送)
│   │   └── util/               DateUtils
│   └── ...
│
└── DayMark-v1.1.0-debug.apk   ← 📦 可安装 APK
```

### 技术栈 | Tech Stack

| Layer | Web (HTML) | Android (Kotlin) |
|-------|-----------|-----------------|
| **UI** | CSS 自定义属性 + 液态玻璃 | Jetpack Compose + Material 3 |
| **State** | DOM + Event Listeners | ViewModel + StateFlow |
| **Data** | localStorage | Room + Coroutines + Flow |
| **Nav** | Manual tab switching | Compose Navigation |
| **Design** | Apple CSS tokens (56) | Apple Compose tokens (56) |
| **Icons** | Inline SVG (Feather style) | Material Icons (12 habit icons) |
| **Anim** | CSS keyframes | Compose Animation API + Canvas |
| **Dark Mode** | Manual CSS vars | `isSystemInDarkTheme()` auto |
| **Export** | JSON Blob download | Gson serialization |

---

## 🎯 功能 | Features

### ✅ 已完成 | Completed

| # | 功能 Feature | HTML | Android |
|---|-------------|------|---------|
| 1 | 首页打卡 Check-in | ✅ | ✅ |
| 2 | 打卡粒子动画 Confetti | ✅ | ✅ |
| 3 | 连续天数徽章 Streak Badge | ✅ | 🚧 |
| 4 | 周统计图表 Weekly Chart | ✅ | ✅ |
| 5 | 趋势箭头 Trend Arrow | ✅ | ✅ |
| 6 | 习惯 CRUD | ✅ | ✅ |
| 7 | 12 图标选择器 Icon Picker | ✅ | ✅ |
| 8 | 数据导出导入 Export/Import | ✅ | 🚧 |
| 9 | 撤销删除 Undo Delete | ✅ | 🚧 |
| 10 | 液态玻璃效果 Glass Morphism | ✅ | ✅ |
| 11 | 深色模式 Dark Mode | ❌ | ✅ |
| 12 | 推送提醒 Push Notification | ❌ | ✅ |
| 13 | Room 数据库 SQLite | ❌ | ✅ |
| 14 | 响应式布局 Responsive | ✅ | ✅ |
| 15 | 可访问性 Accessibility | ✅ | ✅ |
| 16 | App 图标 Adaptive Icon | — | ✅ |

### 🚧 计划中 | Planned

- [ ] 习惯目标值（如"喝水 8 杯"的 8/8 进度）
- [ ] 桌面小组件 App Widget
- [ ] iCloud/WebDAV 云同步
- [ ] 更多统计图表（月视图、热力图）
- [ ] 习惯提醒时间自定义
- [ ] Google Play 上架

---

## 🚀 快速开始 | Quick Start

### 网页测试 | Web Test

```bash
# 浏览器直接打开
open index.html

# 或部署到 Vercel / Netlify
npx vercel --prod
```

### Android 安装 | Android Install

```bash
# 方式一：ADB 安装
adb install DayMark-v1.1.0-debug.apk

# 方式二：传到手机直接点击安装
# 设置 → 安全 → 允许"未知来源"安装
```

### Android 开发 | Android Dev

```bash
# 1. 安装 Android Studio
# 2. 打开 android/ 目录
# 3. 等待 Gradle Sync
# 4. Run → 选择设备

# 命令行编译
cd android/
export ANDROID_HOME=~/Android/Sdk
./gradlew assembleDebug
# APK 在: app/build/outputs/apk/debug/app-debug.apk
```

---

## 📝 版本历史 | Changelog

### v1.1.0 (2026-07-11) 🆕

- ✨ 新增深色模式，跟随系统自动切换
- ✨ 打卡 Confetti 粒子庆祝动效
- 🎨 全部 emoji 替换为 Material 矢量图标
- 🎨 12 种习惯图标统一 `HabitIcons` 管理
- 🏗️ 新增 `ConfettiOverlay` Canvas 组件

### v1.0.0 (2026-07-10)

- 🎉 首次发布
- ✅ 三页导航：首页 + 统计 + 管理
- ✅ Room 数据库持久化
- ✅ Apple 设计系统（56 色 + 液态玻璃）
- ✅ 周统计图表 + 趋势分析
- ✅ 推送提醒框架
- 🔧 HTML 增强：Toast 通知、撤销删除、导出导入、错误处理

### HTML Prototype (OD Design)

- 🎨 Open Design 高保真原型
- 💎 液态玻璃 3 档 + radial-gradient 折射基底
- 🎯 12 种 Feather SVG + 6 色 tint
- 📱 5 断点响应式（400/600/768/1024/1280px）

---

## 🎨 设计语言 | Design Language

DayMark 遵循 Apple VisionOS 设计规范：

| 元素 | 规范 |
|------|------|
| **玻璃效果** | 3 档 blur (12/24/32px) + saturate (160-210%) + 内高光 |
| **圆角** | 卡片 18px · 按钮 16px · Tab 980px (大药丸) |
| **字体** | SF Pro Display / SF Pro Text · 9 级字阶 |
| **间距** | 4-8-12-16-20-24-32-48px 系统 |
| **动效** | Spring 弹性 + Standard 缓动 · 尊重 `prefers-reduced-motion` |
| **图标** | Feather 风格 24×24 viewBox · 1.8-2.5px stroke |
| **颜色** | 56 个 CSS/Compose 令牌 · WCAG AA 对比度 |

---

## 👤 作者 | Author

**zxiangming221-byte** — 2026 届高中生 · AI 开发爱好者

- 🏫 洪湖市高二学生
- 🤖 兴趣：AI 自动化工程 · AI Agent · AI 硬件
- 🚀 目标：一人公司 / 独立开发者

---

## 📄 许可证 | License

MIT © 2026 zxiangming221-byte

---

<p align="center">
  <sub>Built with ❤️ and lots of ☕ | 用心打造，用咖啡续航</sub>
</p>
