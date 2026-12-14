package dev.launcher

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText

@Serializable
data class Settings(
    var nickname: String = "",
    var ramMb: Int = 4096,
    var width: Int = 854,
    var height: Int = 480,
    var javaArgs: String = "",
    var envVars: String = "",

    // Display
    var theme: String = "dark",
    var syncTheme: Boolean = false,
    var advancedRendering: Boolean = true,

    // Features
    var syncFeatures: Boolean = false,
    var showWorldsTab: Boolean = true,
    var showFilesTab: Boolean = true,
    var showScreenshotsTab: Boolean = false,
    var showAllScreenshots: Boolean = true,
    var showSkinSelector: Boolean = true,
    var quickInstances: Boolean = false,

    // Behavior
    var syncBehavior: Boolean = false,
    var minimizeOnLaunch: Boolean = false,
    var refocusOnClose: Boolean = false,
    var hideRightSidebar: Boolean = false,
    var compactMode: Boolean = false,
    var showPlayTime: Boolean = true,

    // Account / privacy
    var language: String = "en-US",
    var telemetry: Boolean = true,
    var discordRichPresence: Boolean = true,

    // Instance defaults
    var java25Path: String = "",
    var java21Path: String = "",
    var java17Path: String = "",
    var fullscreen: Boolean = false,
    var preLaunchHook: String = "",
    var wrapperHook: String = "",
    var postExitHook: String = "",
    var syncGameOptions: Boolean = true,
    var syncMultiplayer: Boolean = true,
    var syncResourcePacks: Boolean = false,
    var syncCommandHistory: Boolean = true,
    var syncHotbars: Boolean = true,

    // System / resources
    var keepUnusedGiB: Int = 5,
    var maxDownloads: Int = 10,
    var maxWrites: Int = 10,
    var alwaysShowInspect: Boolean = false,

    // Misc
    var appDir: String = "",
    var adPersonalization: Boolean = true,
    var cookieConsent: Boolean = true,
)

object SettingsStore {
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
    private val file: Path get() = Launcher.gameDir.resolve("settings.json")

    fun load(): Settings {
        if (!file.exists()) return Settings()
        return runCatching { json.decodeFromString<Settings>(file.readText()) }.getOrDefault(Settings())
    }

    fun save(s: Settings) {
        Files.createDirectories(file.parent)
        file.writeText(json.encodeToString(s))
    }

    fun exportTo(dest: Path) {
        Files.createDirectories(dest.parent)
        Files.copy(file, dest, java.nio.file.StandardCopyOption.REPLACE_EXISTING)
    }

    fun importFrom(src: Path): Boolean {
        return runCatching {
            json.decodeFromString<Settings>(src.readText())
            Files.copy(src, file, java.nio.file.StandardCopyOption.REPLACE_EXISTING)
            true
        }.getOrDefault(false)
    }
}
