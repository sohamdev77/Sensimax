<p align="center">
  <img src="docs/images/sensimax-banner.jpg" alt="Sensimax Banner" width="760" />
</p>

<h1 align="center">Sensimax</h1>

<p align="center">
  <strong>Precision Sensitivity Studio, DPI Scaler &amp; Non-Root Shizuku Companion for Mobile Gaming</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-00E676?style=for-the-badge&logo=android&logoColor=white" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-00E5FF?style=for-the-badge&logo=jetpackcompose&logoColor=black" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/License-MIT-FFB300?style=for-the-badge" alt="MIT License" />
</p>

---

## Introduction

**Sensimax** is an Android sensitivity tuning studio and game-profile companion built for competitive mobile shooter players. It provides fine-grained camera and scope sensitivity sliders, gyroscope scaling, recommended Smallest Width (DPI) tuning, live display telemetry (resolution, native DPI, refresh rate), and a non-root Shizuku & permissions diagnostic center—wrapped in a dark obsidian and electric-cyan gaming UI.

---

## Screenshots

| Splash Screen | Sensitivity Studio | Supported Games & Presets |
| :---: | :---: | :---: |
| <img src="docs/images/01-splash.png" alt="Splash Screen" width="240" /> | <img src="docs/images/02-studio.png" alt="Sensitivity Studio" width="240" /> | <img src="docs/images/03-games.png" alt="Supported Games" width="240" /> |

| Shizuku & Permissions | Settings | About Sensimax |
| :---: | :---: | :---: |
| <img src="docs/images/04-shizuku.png" alt="Shizuku & Permissions" width="240" /> | <img src="docs/images/05-settings.png" alt="Settings" width="240" /> | <img src="docs/images/06-about.png" alt="About Sensimax" width="240" /> |

---

## Features

- **Sensitivity Studio**: Interactive sliders for **General / Camera**, **Red Dot / Holo**, **2x Scope**, **4x Scope**, **Sniper / AWM Scope**, and **Free Look**.
- **Gyroscope & DPI Scaling**: Toggle gyroscope tuning (`50%–300%`), adjust recommended **Smallest Width (DPI)** (`320–720 dpi`), and fine-tune the **Touch Response Curve**.
- **Responsiveness Index**: Real-time eDPI-style responsiveness score (`1–100`) calculated against your device's native display density.
- **Curated Pro Presets**: One-tap tournament-style presets tailored by playstyle (*One-Tap Headshot*, *Clash Squad Pro*, *Zero-Recoil Gyro*, *Bolt-Action Precision*, *Ranked Hardpoint*, *Crosshair Placement*, *Troi All-Rounder*).
- **Clipboard Export**: Copy your complete sensitivity configuration as a formatted summary with one tap.
- **Shizuku & Permissions Center**: Live inspection of Shizuku availability, Usage Access permission, installed supported games, and display refresh rate (`Hz`)—with a graceful standard mode when Shizuku is not installed.
- **Persistent Preferences**: All per-game profiles and studio settings are saved locally using Jetpack DataStore.

---

## Supported Games

| Game | Package ID(s) | Category |
| :--- | :--- | :--- |
| **Free Fire / Free Fire MAX** | `com.dts.freefireth`, `com.dts.freefiremax` | Battle Royale |
| **BGMI / PUBG Mobile** | `com.pubg.imobile`, `com.tencent.ig` | Battle Royale |
| **Call of Duty: Mobile** | `com.activision.callofduty.shooter` | FPS / BR |
| **Standoff 2** | `com.axlebolt.standoff2` | Tactical FPS |
| **New State Mobile** | `com.pubg.newstate` | Battle Royale |

---

## Technologies Used

- **Language**: Kotlin `2.0.21`
- **UI Toolkit**: Jetpack Compose + Material 3 (`Compose BOM 2024.10.01`)
- **Architecture**: MVVM (`AndroidViewModel` + `StateFlow`)
- **Persistence**: AndroidX DataStore Preferences + `kotlinx-serialization-json`
- **Build System**: Gradle `8.7` (Kotlin DSL + Version Catalog `libs.versions.toml`), AGP `8.5.2`
- **Min / Target SDK**: Android 8.0 (`minSdk = 26`) → Android 14 (`targetSdk = 34`)

---

## Android Installation Instructions

1. Build the APK from source (see **Build Instructions** below) or install a release APK on an Android 8.0+ device.
2. Enable **Install from Unknown Sources** if sideloading the APK.
3. Launch **Sensimax**, pick your game in **Sensitivity Studio** or **Games**, and customize your profile.

---

## Build Instructions

### Prerequisites

- **JDK 17**
- **Android Studio** (Koala / Ladybug or newer) or **Android SDK** with `compileSdk = 34` (`platforms;android-34` and `build-tools;34.0.0`)

### Clone & Build

```bash
git clone https://github.com/sohamdev77/Sensimax.git
cd Sensimax
```

Create `local.properties` in the project root pointing to your Android SDK (this file is gitignored):

```properties
sdk.dir=/path/to/Android/Sdk
```

Run unit tests and build the debug APK:

```bash
./gradlew testDebugUnitTest assembleDebug
```

The generated debug APK will be located at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## Permissions & Shizuku Setup

Sensimax works out of the box without root or Shizuku. Optional system integrations can be configured from the **Shizuku** tab:

1. **Usage Access (`PACKAGE_USAGE_STATS`)** *(Optional)*: Allows Sensimax to detect when a supported game is running in the foreground. Enable via **Shizuku → Configure Usage Access**.
2. **Shizuku Setup (No Root)**:
   - Install **Shizuku** from [GitHub Releases](https://github.com/RikkaApps/Shizuku/releases) or Google Play.
   - Enable **Developer Options → Wireless Debugging** on your Android device.
   - Pair Shizuku with the 6-digit Wireless Debugging pairing code and tap **Start**.
   - Alternatively, start Shizuku via USB ADB:
     ```bash
     adb shell sh /sdcard/Android/data/moe.shizuku.privileged.api/start.sh
     ```

---

## Known Limitations

- In-game sensitivity values inside third-party games cannot be written directly without root or game-specific config access; Sensimax provides tuned values, DPI recommendations, and one-tap clipboard export so you can apply them cleanly.
- Shizuku integration currently performs package/standby detection and guides Wireless Debugging/ADB setup; direct privileged `wm density` execution via Shizuku AIDL binder is planned for an upcoming release.

---

## Roadmap

- [ ] Direct Shizuku AIDL binder integration for one-tap `wm density` DPI switching
- [ ] Floating overlay quick-panel for mid-match sensitivity reference
- [ ] Profile import/export via JSON share links
- [ ] Expanded game catalog (Arena Breakout, Warzone Mobile, Blood Strike)

---

## Developer Credits

**Designed & Developed by Soham Das**

- **GitHub**: [@sohamdev77](https://github.com/sohamdev77)
- **Repository**: [https://github.com/sohamdev77/Sensimax](https://github.com/sohamdev77/Sensimax)
- **License**: [MIT License](LICENSE)

Made with passion by Soham Das ([@sohamdev77](https://github.com/sohamdev77)).
