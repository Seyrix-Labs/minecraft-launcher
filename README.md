# Seyrix MC Launcher

A Minecraft launcher for Windows. Clean, fast, and built with Kotlin + Jetpack Compose Desktop.

## Download

Grab the latest installer from [Releases](https://github.com/Seyrix-Labs/minecraft-launcher/releases/latest):

- `SeyrixMCLauncherSetup-*.exe` — Windows x64 installer (Inno Setup, per-user install, no admin needed)

## Features

- Microsoft / Mojang account sign-in
- Instance management with per-instance game dirs
- Fabric modpack support, Modrinth integration, `.jar` mod installs
- Java runtime detection and management
- Server list, screenshots, console log viewer
- Discord Rich Presence
- i18n support

## Build from source

Requires JDK 17+ and Gradle (wrapper included).

```powershell
.\gradlew.bat packageExe
```

Installer output: `build\compose\binaries\main\exe\`

> Note: `packageReleaseExe` currently fails at the ProGuard step; use `packageExe` for now.

## Project layout

- `src/main/kotlin/dev/launcher/` — launcher source
  - `Main.kt`, `Launcher.kt` — app entry + UI
  - `MicrosoftAuth.kt`, `Mojang.kt` — auth
  - `Instances.kt`, `InstanceSync.kt`, `Fabric.kt`, `Modrinth.kt` — instances/mods
  - `JavaRuntimes.kt`, `LaunchCheck.kt`, `NetLimits.kt` — launch pipeline
  - `Settings.kt`, `I18n.kt`, `DiscordRpc.kt` — settings/l10n/Discord
- `src/main/resources/logo.png` — app icon
