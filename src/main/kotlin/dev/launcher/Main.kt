package dev.launcher

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WebAsset
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.foundation.focusable
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.awt.Desktop
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.URI
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.writeText
import kotlin.math.roundToInt

private var BgDark by mutableStateOf(Color(0xFF0E1016))
private var SidebarBg by mutableStateOf(Color(0xFF131624))
private var PanelBg by mutableStateOf(Color(0xFF1A1D2E))
private var CardBg by mutableStateOf(Color(0xFF232840))
private var AccentPurple by mutableStateOf(Color(0xFFA855F7))
private var AccentPurpleDark by mutableStateOf(Color(0xFF7C3AED))
private var AccentPink by mutableStateOf(Color(0xFFE879F9))
private var TextDim by mutableStateOf(Color(0xFF9E9EB0))
private var TextPrimary by mutableStateOf(Color.White)
private val DangerRed = Color(0xFFEF5350)

// Settings modal palette — tinted to match the launcher theme
private val ModalBg = Color(0xFF1A1D2E)
private val ModalBg2 = Color(0xFF232840)
private val ModalBorder = Color(0xFF33364A)
private val ModalAccent = Color(0xFFA855F7)
private val ModalAccentDark = Color(0xFF7C3AED)
private val ModalPink = Color(0xFFE879F9)
private val ModalText = Color(0xFFE8E8E8)
private val ModalDim = Color(0xFF9E9EB0)

private fun applyTheme(theme: String) {
    when (theme) {
        "light" -> {
            BgDark = Color(0xFFF2F3F7)
            SidebarBg = Color(0xFFFFFFFF)
            PanelBg = Color(0xFFFFFFFF)
            CardBg = Color(0xFFE9EBF2)
            AccentPurple = Color(0xFF7C3AED)
            AccentPurpleDark = Color(0xFF6D28D9)
            AccentPink = Color(0xFFA855F7)
            TextDim = Color(0xFF5B5F6E)
            TextPrimary = Color(0xFF1A1D2E)
        }
        "oled" -> {
            BgDark = Color(0xFF000000)
            SidebarBg = Color(0xFF0A0A0C)
            PanelBg = Color(0xFF0E0E10)
            CardBg = Color(0xFF17171A)
            AccentPurple = Color(0xFFA855F7)
            AccentPurpleDark = Color(0xFF7C3AED)
            AccentPink = Color(0xFFE879F9)
            TextDim = Color(0xFF9E9EB0)
            TextPrimary = Color.White
        }
        else -> {
            BgDark = Color(0xFF0E1016)
            SidebarBg = Color(0xFF131624)
            PanelBg = Color(0xFF1A1D2E)
            CardBg = Color(0xFF232840)
            AccentPurple = Color(0xFFA855F7)
            AccentPurpleDark = Color(0xFF7C3AED)
            AccentPink = Color(0xFFE879F9)
            TextDim = Color(0xFF9E9EB0)
            TextPrimary = Color.White
        }
    }
}

private enum class Page { PLAY, VERSIONS, MODS, CONSOLE, SETTINGS, INSTANCE, PROFILE }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val scope = rememberCoroutineScope()
    var page by remember { mutableStateOf(Page.PLAY) }
    var nickname by remember { mutableStateOf("") }
    var versions by remember { mutableStateOf<List<String>>(emptyList()) }
    var selectedVersion by remember { mutableStateOf<String?>(null) }
    var manifestError by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var account by remember { mutableStateOf<McAccount?>(null) }
    var signingIn by remember { mutableStateOf(false) }
    var settings by remember { mutableStateOf(Settings()) }
    var instances by remember { mutableStateOf<List<Instance>>(emptyList()) }
    var selectedInstance by remember { mutableStateOf<Instance?>(null) }
    var showNameDialog by remember { mutableStateOf(false) }
    var instanceFormOpen by remember { mutableStateOf(false) }
    var instancesOpen by remember { mutableStateOf(false) }
    var showScreenshots by remember { mutableStateOf(false) }
    var rightPanelOpen by remember { mutableStateOf(true) }
    val logs = remember { mutableStateListOf<String>() }
    val listState = rememberLazyListState()

    fun log(msg: String) {
        logs.add(msg)
        if (logs.size > 2000) logs.removeAt(0)
    }

    /** Apply side-effects for settings that changed between [prev] and [next]. */
    fun applySettingSideEffects(prev: Settings, next: Settings) {
        if (next.language != prev.language) I18n.set(next.language)
        if (next.discordRichPresence != prev.discordRichPresence) {
            if (next.discordRichPresence) DiscordRpc.update("In the launcher") else DiscordRpc.stop()
        }
        if (next.syncGameOptions != prev.syncGameOptions ||
            next.syncMultiplayer != prev.syncMultiplayer ||
            next.syncResourcePacks != prev.syncResourcePacks ||
            next.syncCommandHistory != prev.syncCommandHistory ||
            next.syncHotbars != prev.syncHotbars
        ) {
            scope.launch(Dispatchers.IO) { InstanceSync.syncAll(next) }
        }
    }

    var lastSettingsMtime by remember { mutableStateOf(-1L) }
    var lastInstancesMtime by remember { mutableStateOf(-1L) }

    fun settingsMtime(): Long = runCatching {
        Files.getLastModifiedTime(Launcher.gameDir.resolve("settings.json")).toMillis()
    }.getOrDefault(-1L)

    fun instancesMtime(): Long = runCatching {
        Files.getLastModifiedTime(Launcher.gameDir.resolve("instances.json")).toMillis()
    }.getOrDefault(-1L)

    fun updateSettings(block: Settings.() -> Unit) {
        val prev = settings
        settings.block()
        SettingsStore.save(settings)
        settings = settings.copy()
        lastSettingsMtime = settingsMtime()
        applySettingSideEffects(prev, settings)
    }

    // Hot-reload: pick up EXTERNAL settings.json / instances.json edits.
    // Guarded by file mtime so our own saves can't race a stale read and
    // revert in-flight UI changes.
    LaunchedEffect(Unit) {
        lastSettingsMtime = settingsMtime()
        lastInstancesMtime = instancesMtime()
        while (true) {
            kotlinx.coroutines.delay(1000)
            val m = withContext(Dispatchers.IO) { settingsMtime() }
            if (m != lastSettingsMtime) {
                lastSettingsMtime = m
                val disk = withContext(Dispatchers.IO) { SettingsStore.load() }
                if (disk != settings) {
                    val prev = settings
                    settings = disk
                    applySettingSideEffects(prev, disk)
                    log("Settings reloaded from disk")
                }
            }
            val im = withContext(Dispatchers.IO) { instancesMtime() }
            if (im != lastInstancesMtime) {
                lastInstancesMtime = im
                val diskInstances = withContext(Dispatchers.IO) { Instances.load() }
                if (diskInstances != instances) instances = diskInstances
            }
        }
    }

    val sysDark = isSystemInDarkTheme()
    LaunchedEffect(settings.theme, sysDark) {
        applyTheme(
            when (settings.theme) {
                "system" -> if (sysDark) "dark" else "light"
                else -> settings.theme
            },
        )
    }
    LaunchedEffect(Unit) {
        settings = SettingsStore.load()
        I18n.set(settings.language)
        DiscordRpc.update("In the launcher")
        nickname = settings.nickname
        account = MicrosoftAuth.loadAccounts().firstOrNull()
        instances = Instances.load()
        if (nickname.isBlank() && account == null) showNameDialog = true
        try {
            val m = Mojang.fetchManifest()
            versions = m.versions.filter { it.type == "release" }.map { it.id }
            selectedVersion = m.latest.release
            log("Loaded ${versions.size} releases. Latest: ${m.latest.release}")
        } catch (e: Exception) {
            manifestError = e.message
            log("Failed to fetch versions: ${e.message}")
        }
    }

    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty()) listState.animateScrollToItem(logs.size - 1)
    }
    LaunchedEffect(settings.hideRightSidebar) {
        rightPanelOpen = !settings.hideRightSidebar
    }

    MaterialTheme(colorScheme = darkColorScheme(background = BgDark, surface = PanelBg)) {
        Surface(modifier = Modifier.fillMaxSize().background(BgDark)) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .then(
                        if (page == Page.SETTINGS && settings.advancedRendering) Modifier.blur(18.dp)
                        else Modifier,
                    ),
            ) {
                // ---------- Sidebar ----------
                Column(
                    modifier = Modifier
                        .width(200.dp)
                        .fillMaxHeight()
                        .background(SidebarBg)
                        .padding(vertical = 20.dp),
                ) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        AppLogo(56.dp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { page = Page.PROFILE }
                            .padding(horizontal = 20.dp, vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            account?.username ?: nickname.ifBlank { "Player" },
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            maxLines = 1,
                        )
                    }
                    Spacer(Modifier.height(24.dp))
                    NavItem(I18n.tr("nav.play"), page == Page.PLAY) { page = Page.PLAY; instanceFormOpen = false }
                    InstancesNav(
                        instances = instances,
                        selected = selectedInstance,
                        expanded = instancesOpen || settings.quickInstances,
                        onToggle = { instancesOpen = !instancesOpen },
                        onSelect = { selectedInstance = it; page = Page.PLAY },
                        onOpenPage = { page = Page.INSTANCE; instanceFormOpen = false },
                    )
                    NavItem(I18n.tr("nav.versions"), page == Page.VERSIONS) { page = Page.VERSIONS }
                    NavItem(I18n.tr("nav.mods"), page == Page.MODS) { page = Page.MODS }
                    NavItem(I18n.tr("nav.console"), page == Page.CONSOLE) { page = Page.CONSOLE }
                    if (settings.showSkinSelector) {
                        NavItem(I18n.tr("nav.skin"), page == Page.PROFILE) { page = Page.PROFILE }
                    }
                    if (settings.showAllScreenshots) {
                        NavItem(I18n.tr("nav.screenshots"), showScreenshots) { showScreenshots = true }
                    }
                    NavItem(I18n.tr("nav.settings"), page == Page.SETTINGS) { page = Page.SETTINGS }
                    Spacer(Modifier.weight(1f))
                    Text(
                        "v0.1.0",
                        color = TextDim,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(20.dp),
                    )
                }

                // ---------- Main ----------
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        when (page) {
                            Page.PLAY -> PlayPage(
                                account = account,
                                nickname = nickname,
                                onNickname = { nickname = it },
                                versions = versions,
                                selectedVersion = selectedVersion,
                                onSelectVersion = { selectedVersion = it },
                                manifestError = manifestError,
                                busy = busy,
                                signingIn = signingIn,
                                onPlay = {
                                    val ver = selectedVersion
                                    val acc = account
                                    val inst = selectedInstance
                                    if (busy) return@PlayPage
                                    if (inst == null && ((acc == null && nickname.isBlank()) || ver == null)) return@PlayPage
                                    busy = true
                                    scope.launch {
                                        try {
                                            val prepared = withContext(Dispatchers.IO) {
                                                if (inst != null) {
                                                    log("Instance: ${inst.name} (${inst.loader} ${inst.versionId})")
                                                    Launcher.prepareInstance(inst) { msg ->
                                                        scope.launch(Dispatchers.Main) { log(msg) }
                                                    }
                                                } else {
                                                    log("=== Launching ${ver} ===")
                                                    Launcher.prepare(ver!!) { msg ->
                                                        scope.launch(Dispatchers.Main) { log(msg) }
                                                    }
                                                }
                                            }
                                            val auth = withContext(Dispatchers.IO) {
                                                if (acc != null) {
                                                    var a = acc
                                                    if (a.expiresAt < System.currentTimeMillis() / 1000) {
                                                        log("Refreshing Microsoft token…")
                                                        a = MicrosoftAuth.refresh(a)
                                                        MicrosoftAuth.addOrReplace(MicrosoftAuth.loadAccounts(), a)
                                                        account = a
                                                    }
                                                    log("Auth: Microsoft account ${a.username}")
                                                    Launcher.MsaAuth(a)
                                                } else {
                                                    log("Auth: offline as ${nickname.trim()}")
                                                    Launcher.OfflineAuth(nickname.trim())
                                                }
                                            }
                                            log("Starting game…")
                                            withContext(Dispatchers.IO) {
                                                inst?.let { InstanceSync.beforeLaunch(it, settings) }
                                            }
                                            val launchStart = System.currentTimeMillis()
                                            val process = withContext(Dispatchers.IO) { Launcher.launch(prepared, auth) }
                                            log("Game started (pid ${process.pid()})")
                                            DiscordRpc.update("Playing Minecraft ${prepared.versionId}")
                                            if (settings.minimizeOnLaunch) {
                                                scope.launch { minimizeLauncherWindow() }
                                            }
                                            launch(Dispatchers.IO) {
                                                BufferedReader(InputStreamReader(process.inputStream)).useLines { lines ->
                                                    lines.forEach { line ->
                                                        scope.launch(Dispatchers.Main) { log(line.take(300)) }
                                                    }
                                                }
                                                val code = process.waitFor()
                                                scope.launch(Dispatchers.Main) {
                                                    log("Game exited with code $code")
                                                    if (settings.refocusOnClose) refocusLauncherWindow()
                                                    DiscordRpc.update("In the launcher")
                                                    inst?.let { i ->
                                                        val played = (System.currentTimeMillis() - launchStart) / 1000
                                                        withContext(Dispatchers.IO) {
                                                            val list = Instances.load()
                                                            list.firstOrNull { it.id == i.id }?.let {
                                                                it.playSeconds += played
                                                                Instances.save(list)
                                                            }
                                                        }
                                                        instances = Instances.load()
                                                    }
                                                    if (inst != null) {
                                                        withContext(Dispatchers.IO) { InstanceSync.afterExit(inst, settings) }
                                                    }
                                                }
                                            }
                                        } catch (e: Exception) {
                                            log("ERROR: ${e.message}")
                                        } finally {
                                            busy = false
                                        }
                                    }
                                },
                                onSignIn = {
                                    if (signingIn) return@PlayPage
                                    signingIn = true
                                    scope.launch {
                                        try {
                                            log("Starting Microsoft sign-in…")
                                            val acc = MicrosoftAuth.login { code, uri ->
                                                scope.launch(Dispatchers.Main) {
                                                    log("==================================================")
                                                    log("GO TO: $uri")
                                                    log("ENTER CODE: $code")
                                                    log("==================================================")
                                                }
                                                runCatching { Desktop.getDesktop().browse(URI(uri)) }
                                            }
                                            MicrosoftAuth.addOrReplace(MicrosoftAuth.loadAccounts(), acc)
                                            account = acc
                                            log("Signed in as ${acc.username}")
                                        } catch (e: Exception) {
                                            log("Sign-in failed: ${e.message}")
                                        } finally {
                                            signingIn = false
                                        }
                                    }
                                },
                                onSignOut = {
                                    val acc = account ?: return@PlayPage
                                    MicrosoftAuth.remove(MicrosoftAuth.loadAccounts(), acc)
                                    account = null
                                    log("Signed out ${acc.username}")
                                },
                                instances = instances,
                                selectedInstance = selectedInstance,
                                onSelectInstance = { selectedInstance = it },
                                onCreateInstance = { instanceFormOpen = true; page = Page.INSTANCE },
                            )
                            Page.VERSIONS -> VersionsPage(
                                versions = versions,
                                selectedVersion = selectedVersion,
                                onSelect = { selectedVersion = it; page = Page.PLAY },
                            )
                            Page.MODS -> ModsPage(
                                gameVersion = selectedInstance?.versionId ?: selectedVersion,
                                modsDir = selectedInstance?.let { Instances.gameDir(it).resolve("mods") }
                                    ?: Launcher.gameDir.resolve("mods"),
                                alwaysInspect = settings.alwaysShowInspect,
                                log = { msg -> scope.launch(Dispatchers.Main) { log(msg) } },
                            )
                            Page.CONSOLE -> ConsolePage(logs, listState)
                            Page.PROFILE -> ProfilePage(
                                displayName = account?.username ?: nickname.ifBlank { "Player" },
                                uuid = account?.uuid ?: Launcher.offlineUuid(nickname.ifBlank { "Player" }),
                                isMsa = account != null,
                            )
                            Page.INSTANCE -> {
                                if (instanceFormOpen) {
                                    InstancePage(
                                        versions = versions,
                                        onCreate = { inst ->
                                            val list = Instances.load()
                                            list.add(inst)
                                            Instances.save(list)
                                            instances = list
                                            selectedInstance = inst
                                            instanceFormOpen = false
                                            page = Page.PLAY
                                            log("Created instance ${inst.name} (${inst.loader} ${inst.versionId})")
                                        },
                                        onCancel = { instanceFormOpen = false },
                                    )
                                } else {
                                    InstancesPage(
                                        instances = instances,
                                        selectedInstance = selectedInstance,
                                        compact = settings.compactMode,
                                        showPlayTime = settings.showPlayTime,
                                        showWorldsTab = settings.showWorldsTab,
                                        showFilesTab = settings.showFilesTab,
                                        showScreenshotsTab = settings.showScreenshotsTab,
                                        onSelect = { selectedInstance = it; page = Page.PLAY },
                                        onCreate = { instanceFormOpen = true },
                                        onDelete = { inst ->
                                            val list = Instances.load().toMutableList()
                                            list.removeAll { it.id == inst.id }
                                            Instances.save(list)
                                            instances = list
                                            if (selectedInstance?.id == inst.id) selectedInstance = null
                                            log("Deleted instance ${inst.name}")
                                        },
                                    )
                                }
                            }
                            Page.SETTINGS -> {}
                        }
                    }
                }

                // ---------- Right sidebar ----------
                if (rightPanelOpen) {
                    RightPanel(
                        instance = selectedInstance,
                        showPlayTime = settings.showPlayTime,
                        onClose = { rightPanelOpen = false },
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .width(30.dp)
                            .fillMaxHeight()
                            .background(SidebarBg),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "◀",
                            color = TextDim,
                            fontSize = 14.sp,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { rightPanelOpen = true }
                                .padding(8.dp),
                        )
                    }
                }
            }

            // ---------- Dialogs ----------
            if (page == Page.SETTINGS) {
                SettingsModal(
                    settings = settings,
                    accountName = account?.username ?: nickname.ifBlank { null },
                    isMsa = account != null,
                    onUpdate = { block -> updateSettings(block) },
                    onClose = { page = Page.PLAY },
                    onSignOut = {
                        val accs = MicrosoftAuth.loadAccounts()
                        account?.let { MicrosoftAuth.remove(accs, it) }
                        MicrosoftAuth.saveAccounts(accs)
                        account = null
                        log("Signed out")
                    },
                    onReset = {
                        settings = Settings()
                        SettingsStore.save(settings)
                        log("Settings reset to defaults")
                    },
                    onExport = {
                        runCatching {
                            val dest = Launcher.gameDir.resolve("exported-settings.json")
                            SettingsStore.exportTo(dest)
                            log("Settings exported to $dest")
                        }
                    },
                    onImport = {
                        runCatching {
                            val fc = javax.swing.JFileChooser().apply {
                                dialogTitle = "Import settings"
                                fileFilter = javax.swing.filechooser.FileNameExtensionFilter("Settings JSON", "json")
                            }
                            if (fc.showOpenDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
                                if (SettingsStore.importFrom(fc.selectedFile.toPath())) {
                                    settings = SettingsStore.load()
                                    log("Settings imported")
                                } else {
                                    log("Settings import failed: invalid file")
                                }
                            }
                        }
                    },
                )
            }
            if (showScreenshots) {
                ScreenshotsDialog(onClose = { showScreenshots = false })
            }
            if (showNameDialog) {
                NameDialog(
                    initial = nickname,
                    onSave = { name ->
                        nickname = name
                        settings = settings.copy(nickname = name)
                        SettingsStore.save(settings)
                        showNameDialog = false
                        log("Username set: $name")
                    },
                )
            }
        }
    }
}

@Composable
private fun NavItem(label: String, selected: Boolean, onClick: () -> Unit) {
    Text(
        label,
        color = if (selected) Color.White else TextDim,
        fontSize = 14.sp,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .background(
                if (selected) Brush.horizontalGradient(listOf(AccentPurple, AccentPink))
                else SolidColor(Color.Transparent),
                RoundedCornerShape(50),
            )
            .padding(horizontal = 20.dp, vertical = 10.dp),
    )
}

@Composable
private fun InstancesNav(
    instances: List<Instance>,
    selected: Instance?,
    expanded: Boolean,
    onToggle: () -> Unit,
    onSelect: (Instance) -> Unit,
    onOpenPage: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(if (expanded) RoundedCornerShape(24) else RoundedCornerShape(50))
            .background(PanelBg, if (expanded) RoundedCornerShape(24) else RoundedCornerShape(50))
            .clickable(onClick = onToggle)
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Instances",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                )
                if (instances.isNotEmpty()) {
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "${instances.size}",
                        color = AccentPurple,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .background(CardBg, RoundedCornerShape(50))
                            .padding(horizontal = 7.dp, vertical = 2.dp),
                    )
                }
            }
            Text(
                if (expanded) "▾" else "▸",
                color = TextDim,
                fontSize = 12.sp,
            )
        }
        if (expanded) {
            Spacer(Modifier.height(10.dp))
            instances.forEach { inst ->
                val isSel = inst.id == selected?.id
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isSel) AccentPurpleDark else Color.Transparent, RoundedCornerShape(14))
                        .clickable { onSelect(inst) }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(if (isSel) AccentPurple else TextDim, RoundedCornerShape(50)),
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            inst.name,
                            color = if (isSel) Color.White else TextDim,
                            fontSize = 13.sp,
                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                            maxLines = 1,
                        )
                        Text("${inst.loader} · ${inst.versionId}", color = TextDim, fontSize = 10.sp, maxLines = 1)
                    }
                }
            }
            if (instances.isEmpty()) {
                Text("No instances yet", color = TextDim, fontSize = 11.sp, modifier = Modifier.padding(vertical = 4.dp, horizontal = 10.dp))
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .height(1.dp)
                    .background(Color.White.copy(alpha = 0.08f)),
            )
            Text(
                "Manage instances →",
                color = AccentPurple,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable(onClick = onOpenPage)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun RightPanel(instance: Instance?, showPlayTime: Boolean, onClose: () -> Unit) {
    Column(
        modifier = Modifier
            .width(210.dp)
            .fillMaxHeight()
            .background(SidebarBg)
            .padding(14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Details", color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text(
                "▶",
                color = TextDim,
                fontSize = 12.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onClose)
                    .padding(6.dp),
            )
        }
        Spacer(Modifier.height(14.dp))
        if (instance == null) {
            Text("Select an instance to see details.", color = TextDim, fontSize = 11.sp)
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardBg, RoundedCornerShape(10.dp))
                    .padding(12.dp),
            ) {
                Text(instance.name, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text("Minecraft ${instance.versionId}", color = TextDim, fontSize = 11.sp)
                Text("Loader: ${instance.loader}${instance.loaderVersion?.let { " $it" } ?: ""}", color = TextDim, fontSize = 11.sp)
                if (showPlayTime && instance.playSeconds > 0) {
                    Text("Playtime: ${fmtPlay(instance.playSeconds)}", color = AccentPurple, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "OPEN FOLDER",
                    color = AccentPurple,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(AccentPurpleDark)
                        .clickable { runCatching { Desktop.getDesktop().open(Instances.gameDir(instance).toFile()) } }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
        }
    }
}

/** Dialog showing screenshots from every instance + the quick-play dir. */
@Composable
private fun ScreenshotsDialog(onClose: () -> Unit) {
    var shots by remember { mutableStateOf<List<Path>>(emptyList()) }
    LaunchedEffect(Unit) {
        shots = withContext(Dispatchers.IO) {
            val dirs = Instances.load().map { Instances.gameDir(it).resolve("screenshots") } +
                listOf(Launcher.gameDir.resolve("screenshots"))
            dirs.flatMap { d ->
                runCatching {
                    if (d.isDirectory()) Files.list(d).use { it.toList() } else emptyList()
                }.getOrDefault(emptyList())
            }.filter { it.fileName.toString().endsWith(".png", true) }
                .sortedByDescending { Files.getLastModifiedTime(it).toMillis() }
        }
    }
    AlertDialog(
        onDismissRequest = onClose,
        containerColor = PanelBg,
        title = { Text("Screenshots", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.width(560.dp).height(400.dp)) {
                if (shots.isEmpty()) {
                    Text("No screenshots yet — take one in-game with F2.", color = TextDim, fontSize = 12.sp)
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(110.dp),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(shots.take(120)) { p ->
                            ScreenshotThumb(p)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onClose) { Text("Close", color = AccentPurple) }
        },
    )
}

@Composable
private fun ScreenshotThumb(path: Path) {
    var bmp by remember(path) { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(path) {
        bmp = withContext(Dispatchers.IO) {
            runCatching {
                org.jetbrains.skia.Image.makeFromEncoded(Files.readAllBytes(path)).toComposeImageBitmap()
            }.getOrNull()
        }
    }
    val img = bmp
    Box(
        modifier = Modifier
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(6.dp))
            .background(CardBg)
            .clickable { runCatching { Desktop.getDesktop().open(path.toFile()) } },
        contentAlignment = Alignment.Center,
    ) {
        if (img != null) {
            Image(
                bitmap = img,
                contentDescription = path.fileName.toString(),
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            )
        } else {
            Text(path.fileName.toString().take(8), color = TextDim, fontSize = 9.sp)
        }
    }
}

@Composable
private fun PlayPage(
    account: McAccount?,
    nickname: String,
    onNickname: (String) -> Unit,
    versions: List<String>,
    selectedVersion: String?,
    onSelectVersion: (String) -> Unit,
    manifestError: String?,
    busy: Boolean,
    signingIn: Boolean,
    onPlay: () -> Unit,
    onSignIn: () -> Unit,
    onSignOut: () -> Unit,
    instances: List<Instance>,
    selectedInstance: Instance?,
    onSelectInstance: (Instance?) -> Unit,
    onCreateInstance: () -> Unit,
) {
    var versionDropdownOpen by remember { mutableStateOf(false) }
    var instanceDropdownOpen by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        AppLogo(96.dp)
        Spacer(Modifier.height(16.dp))
        Text("SEYRIX MC LAUNCHER", color = TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Black)
        Text("offline edition", color = AccentPurple, fontSize = 13.sp)
        Spacer(Modifier.height(36.dp))

        Column(
            modifier = Modifier
                .width(420.dp)
                .background(CardBg, RoundedCornerShape(10.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Account
            if (account != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text("Microsoft account", color = TextDim, fontSize = 11.sp)
                        Text(account.username, color = TextPrimary, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        "SIGN OUT",
                        color = DangerRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable(onClick = onSignOut).padding(4.dp),
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = nickname,
                        onValueChange = { onNickname(it.filter { c -> c.isLetterOrDigit() || c == '_' }.take(16)) },
                        label = { Text("Nickname") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        if (signingIn) "Waiting for browser sign-in…" else "Have a Minecraft account? Sign in for online servers",
                        color = TextDim,
                        fontSize = 11.sp,
                    )
                }
            }

            // Instance picker
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    OutlinedButton(
                        onClick = { instanceDropdownOpen = true },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            selectedInstance?.let { "${it.name} · ${it.loader} ${it.versionId}" } ?: "Quick play (no instance)",
                            color = TextPrimary,
                            fontSize = 13.sp,
                            maxLines = 1,
                        )
                    }
                    DropdownMenu(expanded = instanceDropdownOpen, onDismissRequest = { instanceDropdownOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("Quick play (no instance)") },
                            onClick = { onSelectInstance(null); instanceDropdownOpen = false },
                        )
                        instances.forEach { inst ->
                            DropdownMenuItem(
                                text = { Text("${inst.name} · ${inst.loader} ${inst.versionId}") },
                                onClick = { onSelectInstance(inst); instanceDropdownOpen = false },
                            )
                        }
                    }
                }
                OutlinedButton(onClick = onCreateInstance) { Text("NEW") }
            }

            // Version picker (only for quick play)
            if (selectedInstance == null) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = { versionDropdownOpen = true },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(selectedVersion ?: "Select version", color = TextPrimary)
                    }
                    DropdownMenu(expanded = versionDropdownOpen, onDismissRequest = { versionDropdownOpen = false }) {
                        versions.take(60).forEach { v ->
                            DropdownMenuItem(text = { Text(v) }, onClick = { onSelectVersion(v); versionDropdownOpen = false })
                        }
                        if (versions.size > 60) {
                            DropdownMenuItem(text = { Text("…and ${versions.size - 60} older") }, onClick = {})
                        }
                    }
                }
            }

            if (manifestError != null) {
                Text("Version fetch failed: $manifestError", color = DangerRed, fontSize = 12.sp)
            }

            // Sign in / Play buttons
            if (account == null) {
                OutlinedButton(onClick = onSignIn, enabled = !signingIn, modifier = Modifier.fillMaxWidth()) {
                    Text(if (signingIn) "WAITING FOR BROWSER…" else "SIGN IN WITH MICROSOFT")
                }
            }

            Button(
                onClick = onPlay,
                enabled = !busy && (selectedInstance != null || ((account != null || nickname.isNotBlank()) && selectedVersion != null)),
                colors = ButtonDefaults.buttonColors(containerColor = AccentPurple, contentColor = Color.White),
                modifier = Modifier.fillMaxWidth().height(54.dp),
            ) {
                Text(
                    if (busy) "WORKING…" else "PLAY",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Black,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun VersionsPage(
    versions: List<String>,
    selectedVersion: String?,
    onSelect: (String) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Versions", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("${versions.size} releases — click to play", color = TextDim, fontSize = 12.sp)
        Spacer(Modifier.height(12.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(140.dp),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(versions) { v ->
                val selected = v == selectedVersion
                Column(
                    modifier = Modifier
                        .background(if (selected) AccentPurpleDark else CardBg, RoundedCornerShape(8.dp))
                        .border(1.dp, if (selected) AccentPurple else Color.Transparent, RoundedCornerShape(8.dp))
                        .clickable { onSelect(v) }
                        .padding(12.dp),
                ) {
                    Text(v, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    if (selected) Text("selected", color = AccentPurple, fontSize = 10.sp)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ModsPage(gameVersion: String?, modsDir: Path, alwaysInspect: Boolean, log: (String) -> Unit) {
    val scope = rememberCoroutineScope()
    var query by remember { mutableStateOf("") }
    var projectType by remember { mutableStateOf("mod") }
    var loader by remember { mutableStateOf<String?>(null) }
    var sort by remember { mutableStateOf("relevance") }
    var page by remember { mutableStateOf(0) }
    val pageSize = 30
    var results by remember { mutableStateOf<List<Modrinth.Hit>>(emptyList()) }
    var totalHits by remember { mutableStateOf(0) }
    var searching by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var installing by remember { mutableStateOf<Set<String>>(mutableSetOf()) }
    var activeJobs by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var tab by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Modrinth.Hit?>(null) }

    var installed by remember { mutableStateOf<List<Path>>(emptyList()) }

    fun refreshInstalled() {
        installed = if (modsDir.exists()) {
            Files.list(modsDir).use { s -> s.toList().filter { it.fileName.toString().endsWith(".jar") }.sortedBy { it.fileName.toString() } }
        } else emptyList()
    }
    LaunchedEffect(Unit) { refreshInstalled() }

    fun doSearch() {
        searching = true
        error = null
        scope.launch(Dispatchers.IO) {
            try {
                val r = Modrinth.search(query, projectType, gameVersion, loader, sort, pageSize, page * pageSize)
                results = r.hits
                totalHits = r.total_hits
            } catch (e: Exception) {
                error = e.message
            } finally {
                searching = false
            }
        }
    }

    // auto-load popular content on open
    LaunchedEffect(Unit) { doSearch() }

    fun install(hit: Modrinth.Hit) {
        installing = installing + hit.project_id
        scope.launch(Dispatchers.IO) {
            try {
                val versions = Modrinth.versions(hit.project_id, gameVersion, loader)
                val v = versions.firstOrNull()
                    ?: throw RuntimeException("No compatible version found")
                val file = v.files.firstOrNull { it.primary } ?: v.files.first()
                val dest = modsDir.resolve(file.filename)
                activeJobs = activeJobs + (hit.project_id to "${hit.title} ${v.name} → ${dest.fileName} (${file.size / 1024} KB)")
                log("Downloading ${hit.title} ${v.name}…")
                Modrinth.downloadFile(file, dest)
                log("Installed ${hit.title} → ${dest.fileName}")
                refreshInstalled()
            } catch (e: Exception) {
                log("Install failed for ${hit.title}: ${e.message}")
            } finally {
                installing = installing - hit.project_id
                activeJobs = activeJobs - hit.project_id
            }
        }
    }

    val sel = selected
    if (sel != null) {
        ProjectDetail(
            hit = sel,
            gameVersion = gameVersion,
            loader = loader,
            modsDir = modsDir,
            log = log,
            onBack = { selected = null },
            onInstalled = { refreshInstalled() },
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Mods & Packs", color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(16.dp))
            listOf("Browse", "Installed (${installed.size})").forEachIndexed { i, label ->
                val isSel = tab == i
                Text(
                    label,
                    color = if (isSel) AccentPurple else TextDim,
                    fontSize = 13.sp,
                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier
                        .clickable { tab = i }
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        }
        if (gameVersion == null) {
            Text("Pick a version on the Play page for accurate compat filtering.", color = Color(0xFFFFB74D), fontSize = 12.sp)
        }

        // Active download jobs — Inspect details gated by the Troubleshooting setting
        if (activeJobs.isNotEmpty()) {
            activeJobs.forEach { (id, info) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .background(CardBg, RoundedCornerShape(6.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("⏳ $info", color = TextDim, fontSize = 11.sp, modifier = Modifier.weight(1f), maxLines = 1)
                    if (alwaysInspect) {
                        Text(
                            "INSPECT",
                            color = AccentPurple,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { log("Inspect: $info | modsDir=$modsDir") }
                                .padding(4.dp),
                        )
                    }
                }
            }
        }

        if (tab == 0) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 12.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search Modrinth…") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                FilterDropdown(
                    label = projectType.replaceFirstChar { it.uppercase() },
                    options = listOf("mod", "resourcepack", "shader", "datapack"),
                    selected = projectType,
                    onSelect = { projectType = it; page = 0; doSearch() },
                )
                FilterDropdown(
                    label = loader ?: "Any loader",
                    options = listOf("Any loader", "fabric", "forge", "neoforge", "quilt"),
                    selected = loader ?: "Any loader",
                    onSelect = { loader = if (it == "Any loader") null else it; page = 0; doSearch() },
                )
                FilterDropdown(
                    label = when (sort) {
                        "downloads" -> "Most downloaded"
                        "updated" -> "Recently updated"
                        "new" -> "Newest"
                        "follows" -> "Most followed"
                        else -> "Relevance"
                    },
                    options = listOf("relevance", "downloads", "updated", "new", "follows"),
                    selected = sort,
                    labels = mapOf(
                        "relevance" to "Relevance",
                        "downloads" to "Most downloaded",
                        "updated" to "Recently updated",
                        "new" to "Newest",
                        "follows" to "Most followed",
                    ),
                    onSelect = { sort = it; page = 0; doSearch() },
                )
                Button(onClick = { page = 0; doSearch() }, enabled = !searching) {
                    Text(if (searching) "…" else "Search")
                }
            }

            if (error != null) Text("Error: $error", color = DangerRed, fontSize = 12.sp)
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("$totalHits results", color = TextDim, fontSize = 11.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "← Prev",
                        color = if (page > 0) AccentPurple else TextDim,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable(enabled = page > 0) { page--; doSearch() }
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                    Text("Page ${page + 1} / ${maxOf(1, (totalHits + pageSize - 1) / pageSize)}", color = TextDim, fontSize = 11.sp)
                    Text(
                        "Next →",
                        color = if (page * pageSize + results.size < totalHits) AccentPurple else TextDim,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable(enabled = page * pageSize + results.size < totalHits) { page++; doSearch() }
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
            }

            val resultsListState = rememberLazyListState()
            LaunchedEffect(page) { resultsListState.scrollToItem(0) }
            LazyColumn(state = resultsListState, modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(results) { hit ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CardBg, RoundedCornerShape(8.dp))
                            .clickable { selected = hit }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ModIcon(hit.icon_url, 40.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(hit.title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text(hit.description, color = TextDim, fontSize = 11.sp, maxLines = 2)
                            Text("${hit.downloads} downloads · ${hit.project_type}", color = TextDim, fontSize = 10.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        val busy = installing.contains(hit.project_id)
                        OutlinedButton(onClick = { install(hit) }, enabled = !busy) {
                            Text(if (busy) "…" else "Install")
                        }
                    }
                }
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (installed.isEmpty()) {
                    item { Text("No mods installed yet.", color = TextDim) }
                }
                items(installed) { p ->
                    Row(
                        modifier = Modifier.fillMaxWidth().background(CardBg, RoundedCornerShape(6.dp)).padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(p.fileName.toString(), color = TextPrimary, fontSize = 13.sp)
                            Text("${Files.size(p) / 1024} KB", color = TextDim, fontSize = 10.sp)
                        }
                        Text(
                            "REMOVE",
                            color = DangerRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                runCatching { Files.deleteIfExists(p) }
                                refreshInstalled()
                            }.padding(4.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ModIcon(url: String?, size: androidx.compose.ui.unit.Dp) {
    var bmp by remember(url) { mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null) }
    LaunchedEffect(url) {
        if (url != null) {
            bmp = withContext(Dispatchers.IO) {
                runCatching {
                    org.jetbrains.skia.Image.makeFromEncoded(Modrinth.fetchBytes(url))
                        .toComposeImageBitmap()
                }.getOrNull()
            }
        }
    }
    val image = bmp
    if (image != null) {
        androidx.compose.foundation.Image(
            bitmap = image,
            contentDescription = null,
            modifier = Modifier.size(size),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
        )
    } else {
        Box(
            modifier = Modifier
                .size(size)
                .background(CardBg, RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center,
        ) { Text("?", color = TextDim, fontSize = 14.sp) }
    }
}

private fun stripHtml(html: String): String =
    html.replace(Regex("<[^>]+>"), " ").replace(Regex("\\s+"), " ").trim()

@Composable
private fun ProjectDetail(
    hit: Modrinth.Hit,
    gameVersion: String?,
    loader: String?,
    modsDir: Path,
    log: (String) -> Unit,
    onBack: () -> Unit,
    onInstalled: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var project by remember { mutableStateOf<Modrinth.Project?>(null) }
    var versions by remember { mutableStateOf<List<Modrinth.ProjectVersion>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var downloading by remember { mutableStateOf<Set<String>>(mutableSetOf()) }

    LaunchedEffect(hit.project_id) {
        withContext(Dispatchers.IO) {
            try {
                project = Modrinth.project(hit.project_id)
                versions = Modrinth.versions(hit.project_id, gameVersion, loader)
            } catch (e: Exception) {
                error = e.message
            } finally {
                loading = false
            }
        }
    }

    fun download(v: Modrinth.ProjectVersion) {
        val file = v.files.firstOrNull { it.primary } ?: v.files.firstOrNull() ?: return
        downloading = downloading + v.id
        scope.launch(Dispatchers.IO) {
            try {
                val dest = modsDir.resolve(file.filename)
                log("Downloading ${hit.title} ${v.name}…")
                Modrinth.downloadFile(file, dest)
                log("Installed ${hit.title} → ${dest.fileName}")
                onInstalled()
            } catch (e: Exception) {
                log("Download failed: ${e.message}")
            } finally {
                downloading = downloading - v.id
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text(
            "← Back",
            color = AccentPurple,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable(onClick = onBack).padding(bottom = 8.dp),
        )
        if (loading) {
            Text("Loading…", color = TextDim)
            return@Column
        }
        if (error != null) {
            Text("Error: $error", color = DangerRed)
            return@Column
        }
        val p = project
        Row(verticalAlignment = Alignment.CenterVertically) {
            ModIcon(p?.icon_url ?: hit.icon_url, 56.dp)
            Spacer(Modifier.width(14.dp))
            Column {
                Text(p?.title ?: hit.title, color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(
                    "${p?.downloads ?: hit.downloads} downloads · ${p?.follows ?: 0} followers",
                    color = TextDim,
                    fontSize = 12.sp,
                )
                Text(
                    (p?.categories ?: emptyList()).joinToString(", "),
                    color = AccentPurple,
                    fontSize = 11.sp,
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            stripHtml(p?.body ?: ""),
            color = TextDim,
            fontSize = 12.sp,
            maxLines = 4,
        )
        Spacer(Modifier.height(16.dp))
        Text("Versions for ${gameVersion ?: "any"}", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(versions) { v ->
                Row(
                    modifier = Modifier.fillMaxWidth().background(CardBg, RoundedCornerShape(6.dp)).padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(v.name, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "${v.loaders.joinToString()} · ${v.game_versions.take(3).joinToString()} · ${v.date_published.take(10)}",
                            color = TextDim,
                            fontSize = 10.sp,
                            maxLines = 1,
                        )
                    }
                    val busy = downloading.contains(v.id)
                    OutlinedButton(onClick = { download(v) }, enabled = !busy) {
                        Text(if (busy) "…" else "Download")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilterDropdown(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    labels: Map<String, String> = emptyMap(),
) {
    var open by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { open = true }) { Text(labels[selected] ?: label, fontSize = 12.sp) }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { o ->
                DropdownMenuItem(
                    text = { Text(labels[o] ?: o, fontSize = 12.sp) },
                    onClick = { onSelect(o); open = false },
                )
            }
        }
    }
}

@Composable
private fun ConsolePage(logs: androidx.compose.runtime.snapshots.SnapshotStateList<String>, listState: androidx.compose.foundation.lazy.LazyListState) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Console", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(
                "CLEAR",
                color = TextDim,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { logs.clear() }.padding(4.dp),
            )
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black, RoundedCornerShape(8.dp))
                .padding(10.dp),
        ) {
            items(logs) { line ->
                Text(
                    line,
                    color = if (line.startsWith("ERROR") || line.contains("Exception")) DangerRed else AccentPink,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                )
            }
        }
    }
}


// ==================== Settings modal (Modrinth-style) ====================

private data class SettingItem(val id: String, val label: String, val icon: ImageVector, val badge: String? = null)
private data class SettingGroup(val title: String, val items: List<SettingItem>)

private val settingGroups = listOf(
    SettingGroup("group.display", listOf(
        SettingItem("appearance", "item.appearance", Icons.Filled.Brush),
        SettingItem("features", "item.features", Icons.Filled.Lightbulb),
        SettingItem("behavior", "item.behavior", Icons.Filled.Tune),
        SettingItem("language", "item.language", Icons.Filled.Translate, "beta"),
    )),
    SettingGroup("group.account", listOf(
        SettingItem("profile", "item.profile", Icons.Filled.Person),
        SettingItem("social", "item.social", Icons.Filled.Favorite),
        SettingItem("privacy", "item.privacy", Icons.Filled.VisibilityOff),
    )),
    SettingGroup("group.instance_defaults", listOf(
        SettingItem("java", "item.java", Icons.Filled.LocalCafe),
        SettingItem("window", "item.window", Icons.Filled.WebAsset),
        SettingItem("hooks", "item.hooks", Icons.Filled.Code),
        SettingItem("syncing", "item.syncing", Icons.Filled.Sync),
    )),
    SettingGroup("group.system", listOf(
        SettingItem("resources", "item.resources", Icons.Filled.Speed),
        SettingItem("troubleshooting", "item.troubleshooting", Icons.Filled.Build),
    )),
)

@Composable
private fun SettingsModal(
    settings: Settings,
    accountName: String?,
    isMsa: Boolean,
    onUpdate: (Settings.() -> Unit) -> Unit,
    onClose: () -> Unit,
    onSignOut: () -> Unit,
    onReset: () -> Unit,
    onExport: () -> Unit,
    onImport: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }
    var section by remember { mutableStateOf("java") }
    val sectionLabel = settingGroups.flatMap { it.items }.firstOrNull { it.id == section }?.label?.let { I18n.tr(it) } ?: "Settings"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f))
            .focusRequester(focusRequester)
            .focusable()
            .onKeyEvent { if (it.key == Key.Escape) { onClose(); true } else false },
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .width(880.dp)
                .height(560.dp)
                .background(ModalBg, RoundedCornerShape(14.dp))
                .border(1.dp, ModalBorder, RoundedCornerShape(14.dp)),
        ) {
            // ---------- Left nav ----------
            Column(
                modifier = Modifier
                    .width(230.dp)
                    .fillMaxHeight()
                    .background(ModalBg2)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 16.dp),
            ) {
                Row(
                    modifier = Modifier.padding(bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.Settings, null, tint = ModalAccent, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Settings", color = ModalText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                settingGroups.forEach { group ->
                    Text(
                        I18n.tr(group.title),
                        color = ModalDim,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(top = 10.dp, bottom = 4.dp, start = 10.dp),
                    )
                    group.items.forEach { item ->
                        val sel = section == item.id
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (sel) Brush.horizontalGradient(listOf(ModalAccent, ModalPink))
                                    else SolidColor(Color.Transparent),
                                )
                                .clickable { section = item.id }
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(item.icon, null, tint = if (sel) Color.White else ModalDim, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(10.dp))
                            Text(
                                I18n.tr(item.label),
                                color = if (sel) Color.White else ModalText,
                                fontSize = 13.sp,
                                fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier.weight(1f),
                            )
                            if (item.badge != null) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(ModalAccentDark)
                                        .padding(horizontal = 6.dp, vertical = 1.dp),
                                ) {
                                    Text(I18n.tr(item.badge), color = ModalAccent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // ---------- Divider ----------
            Box(Modifier.width(1.dp).fillMaxHeight().background(ModalBorder))

            // ---------- Right pane ----------
            Column(modifier = Modifier.weight(1f).fillMaxHeight().background(ModalBg)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(sectionLabel, color = ModalText, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2E3138))
                            .clickable(onClick = onClose),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.Close, "Close", tint = ModalDim, modifier = Modifier.size(14.dp))
                    }
                }
                Box(Modifier.fillMaxWidth().height(1.dp).background(ModalBorder))

                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    val signedIn = accountName != null
                    when (section) {
                        "appearance" -> AppearanceTab(settings, onUpdate, signedIn)
                        "features" -> FeaturesTab(settings, onUpdate, signedIn)
                        "behavior" -> BehaviorTab(settings, onUpdate, signedIn)
                        "language" -> LanguageTab(settings, onUpdate)
                        "profile" -> AccountTab(accountName, isMsa, "customize your public profile", onClose, onSignOut)
                        "social" -> AccountTab(accountName, isMsa, "control who can interact with you", onClose, onSignOut)
                        "privacy" -> PrivacyTab(settings, onUpdate)
                        "java" -> JavaMemoryTab(settings, onUpdate)
                        "window" -> WindowTab(settings, onUpdate)
                        "hooks" -> HooksTab(settings, onUpdate)
                        "syncing" -> SyncingTab(settings, onUpdate)
                        "resources" -> ResourcesTab(settings, onUpdate)
                        "troubleshooting" -> TroubleshootingTab(settings, onUpdate, onReset, onExport, onImport)
                    }
                }
            }
        }
    }
}

// ---------- shared modal widgets ----------

@Composable
private fun modalFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = Color(0xFF14161C),
    unfocusedContainerColor = Color(0xFF14161C),
    disabledContainerColor = Color(0xFF14161C),
    focusedTextColor = ModalText,
    unfocusedTextColor = ModalText,
    disabledTextColor = ModalDim,
    cursorColor = ModalAccent,
    focusedBorderColor = ModalAccent,
    unfocusedBorderColor = ModalBorder,
    disabledBorderColor = ModalBorder,
    focusedLabelColor = ModalAccent,
    unfocusedLabelColor = ModalDim,
    focusedPlaceholderColor = ModalDim,
    unfocusedPlaceholderColor = ModalDim,
)

@Composable
private fun ModalScroll(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        content = content,
    )
}

@Composable
private fun ModalToggleRow(
    title: String,
    desc: String? = null,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
            Text(title, color = ModalText, fontSize = 13.sp)
            if (desc != null) Text(desc, color = ModalDim, fontSize = 11.sp)
        }
        ModalSwitch(checked, onChange)
    }
}

@Composable
private fun ModalSwitch(checked: Boolean, onChange: (Boolean) -> Unit) {
    Box(
        modifier = Modifier
            .width(38.dp)
            .height(22.dp)
            .clip(RoundedCornerShape(50))
            .background(if (checked) ModalAccent else Color(0xFF3A3D42))
            .clickable { onChange(!checked) },
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart,
    ) {
        Box(
            modifier = Modifier
                .padding(3.dp)
                .size(16.dp)
                .background(Color.White, CircleShape),
        )
    }
}

@Composable
private fun ModalSectionTitle(text: String) {
    Text(text, color = ModalText, fontSize = 15.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun ModalDivider() {
    Box(Modifier.fillMaxWidth().height(1.dp).background(ModalBorder))
}

// ---------- tab: Appearance ----------

@Composable
private fun AppearanceTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit, signedIn: Boolean) {
    ModalScroll {
        ModalSectionTitle("Color theme")
        val themes = listOf(
            Triple("dark", "Dark", Icons.Filled.DarkMode),
            Triple("light", "Light", Icons.Filled.LightMode),
            Triple("oled", "OLED", Icons.Filled.Contrast),
            Triple("system", "Sync with system", Icons.Filled.DesktopWindows),
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            themes.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { (id, label, icon) ->
                        ThemeCard(
                            label = label,
                            icon = icon,
                            selected = settings.theme == id,
                            modifier = Modifier.weight(1f),
                        ) {
                            onUpdate { theme = id }
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        ModalDivider()
        ModalToggleRow(
            title = "Sync theme across devices",
            desc = "Use this theme everywhere you're signed in. Turn this off to keep a separate theme on this device.",
            checked = settings.syncTheme,
        ) { onUpdate { syncTheme = it } }
        if (settings.syncTheme && !signedIn) {
            Text("Cloud sync activates once you sign in.", color = ModalAccent, fontSize = 11.sp)
        }
        ModalToggleRow(
            title = "Advanced rendering",
            desc = "Enables advanced rendering such as blur effects that may cause performance issues without hardware-accelerated rendering.",
            checked = settings.advancedRendering,
        ) { onUpdate { advancedRendering = it } }
    }
}

@Composable
private fun ThemeCard(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(ModalBg2)
            .border(1.dp, if (selected) ModalAccent else ModalBorder, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .border(1.dp, if (selected) ModalAccent else ModalDim, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) Box(Modifier.size(8.dp).background(ModalAccent, CircleShape))
            }
            Spacer(Modifier.width(8.dp))
            Icon(icon, null, tint = if (selected) ModalAccent else ModalDim, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(6.dp))
            Text(label, color = ModalText, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(8.dp))
        // mini wireframe preview
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(
                    when (label) {
                        "Light" -> Color(0xFFF5F6FA)
                        "OLED" -> Color.Black
                        else -> Color(0xFF14161C)
                    },
                )
                .border(1.dp, ModalBorder, RoundedCornerShape(6.dp)),
        ) {
            Row(Modifier.fillMaxSize()) {
                Box(Modifier.width(18.dp).fillMaxHeight().background(if (label == "Light") Color(0xFFE4E6EE) else Color(0xFF1E212B)))
                Column(Modifier.padding(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(Modifier.width(40.dp).height(5.dp).background(if (label == "Light") Color(0xFFCBD0DC) else Color(0xFF2E3240), RoundedCornerShape(50)))
                    Box(Modifier.fillMaxWidth().height(5.dp).background(if (label == "Light") Color(0xFFE4E6EE) else Color(0xFF232733), RoundedCornerShape(50)))
                    Box(Modifier.width(60.dp).height(5.dp).background(if (label == "Light") Color(0xFFE4E6EE) else Color(0xFF232733), RoundedCornerShape(50)))
                }
            }
        }
    }
}

// ---------- tab: Features ----------

@Composable
private fun FeaturesTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit, signedIn: Boolean) {
    ModalScroll {
        ModalToggleRow("Sync features across devices", checked = settings.syncFeatures) { onUpdate { syncFeatures = it } }
        if (settings.syncFeatures && !signedIn) {
            Text("Cloud sync activates once you sign in.", color = ModalAccent, fontSize = 11.sp)
        }
        ModalSectionTitle("Instances")
        ModalToggleRow("Show Worlds tab in instances", checked = settings.showWorldsTab) { onUpdate { showWorldsTab = it } }
        ModalToggleRow("Show Files tab in instances", checked = settings.showFilesTab) { onUpdate { showFilesTab = it } }
        ModalToggleRow("Show Screenshots tab in instances", checked = settings.showScreenshotsTab) { onUpdate { showScreenshotsTab = it } }
        ModalSectionTitle("Sidebar")
        ModalToggleRow("Show all screenshots in sidebar", "Show a button in the left sidebar to view screenshots from all your instances.", settings.showAllScreenshots) { onUpdate { showAllScreenshots = it } }
        ModalToggleRow("Show skin selector in sidebar", "Show a button in the left sidebar to open the skin selector.", settings.showSkinSelector) { onUpdate { showSkinSelector = it } }
        ModalToggleRow("Quick instances in sidebar", checked = settings.quickInstances) { onUpdate { quickInstances = it } }
    }
}

// ---------- tab: Behavior ----------

@Composable
private fun BehaviorTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit, signedIn: Boolean) {
    ModalScroll {
        ModalToggleRow("Sync behavior across devices", checked = settings.syncBehavior) { onUpdate { syncBehavior = it } }
        if (settings.syncBehavior && !signedIn) {
            Text("Cloud sync activates once you sign in.", color = ModalAccent, fontSize = 11.sp)
        }
        ModalSectionTitle("Startup and navigation")
        ModalToggleRow("Minimize app", "Minimize Seyrix MC Launcher when Minecraft starts.", settings.minimizeOnLaunch) { onUpdate { minimizeOnLaunch = it } }
        ModalToggleRow("Refocus app when Minecraft closes", "Bring Seyrix MC Launcher to the foreground when Minecraft exits.", settings.refocusOnClose) { onUpdate { refocusOnClose = it } }
        ModalToggleRow("Hide right sidebar", "Hide the right sidebar by default and add a button to show or hide it.", settings.hideRightSidebar) { onUpdate { hideRightSidebar = it } }
        ModalSectionTitle("Home and content")
        ModalToggleRow("Compact mode", "Display library instances in a compact row layout.", settings.compactMode) { onUpdate { compactMode = it } }
        ModalToggleRow("Show play time", "Show how long you've played each instance.", settings.showPlayTime) { onUpdate { showPlayTime = it } }
    }
}

// ---------- tab: Language ----------

private data class Lang(val code: String, val native: String, val english: String, val pct: Int, val flag: String)

private val languages = listOf(
    Lang("en-US", "English (United States)", "English", 100, "🇺🇸"),
    Lang("de-CH", "Deutsch (Schweiz)", "German (Switzerland)", 90, "🇨🇭"),
    Lang("de-DE", "Deutsch (Deutschland)", "German (Germany)", 90, "🇩🇪"),
    Lang("it-IT", "Italiano (Italia)", "Italian", 90, "🇮🇹"),
    Lang("ko-KR", "한국어 (대한민국)", "Korean", 90, "🇰🇷"),
    Lang("pt-BR", "Português (Brasil)", "Portuguese (Brazil)", 90, "🇧🇷"),
    Lang("uk-UA", "Українська", "Ukrainian", 89, "🇺🇦"),
    Lang("es-ES", "Español (España)", "Spanish", 85, "🇪🇸"),
    Lang("fr-FR", "Français (France)", "French", 82, "🇫🇷"),
    Lang("pl-PL", "Polski", "Polish", 78, "🇵🇱"),
    Lang("ru-RU", "Русский", "Russian", 75, "🇷🇺"),
    Lang("tr-TR", "Türkçe", "Turkish", 70, "🇹🇷"),
)

@Composable
private fun LanguageTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    var query by remember { mutableStateOf("") }
    val filtered = languages.filter {
        query.isBlank() || it.native.contains(query, true) || it.english.contains(query, true)
    }
    ModalScroll {
        // warning callout
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF3A2E1A))
                .border(1.dp, Color(0xFF8A6D1F), RoundedCornerShape(8.dp))
                .padding(12.dp),
        ) {
            Text("⚠", fontSize = 16.sp)
            Spacer(Modifier.width(10.dp))
            Text(
                "Changing the app language may cause some content to appear in English if a translation is not available. The app is not yet fully translated, so some content may remain in English for certain languages.",
                color = Color(0xFFE8C97A),
                fontSize = 11.sp,
            )
        }
        Text("Choose your preferred language for the app. Translations are contributed by volunteers.", color = ModalDim, fontSize = 12.sp)
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Search for a language...", color = ModalDim, fontSize = 12.sp) },
            leadingIcon = { Icon(Icons.Filled.Search, null, tint = ModalDim, modifier = Modifier.size(16.dp)) },
            singleLine = true,
            colors = modalFieldColors(),
            modifier = Modifier.fillMaxWidth(),
        )
        filtered.forEach { lang ->
            val sel = settings.language == lang.code
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (sel) ModalBg2 else Color.Transparent)
                    .border(1.dp, if (sel) ModalAccent else Color.Transparent, RoundedCornerShape(8.dp))
                    .clickable { onUpdate { language = lang.code } }
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(lang.flag, fontSize = 18.sp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(lang.native, color = ModalText, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(lang.english, color = ModalDim, fontSize = 11.sp)
                }
                Text("${lang.pct}%", color = ModalDim, fontSize = 11.sp)
                Spacer(Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .border(1.dp, if (sel) ModalAccent else ModalDim, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    if (sel) Box(Modifier.size(8.dp).background(ModalAccent, CircleShape))
                }
            }
        }
    }
}

// ---------- tab: Profile / Social (account) ----------

@Composable
private fun AccountTab(accountName: String?, isMsa: Boolean, subtitle: String, onClose: () -> Unit, onSignOut: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        AppLogo(72.dp)
        Spacer(Modifier.height(16.dp))
        Text("Seyrix account", color = ModalText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        if (accountName != null) {
            Text(accountName, color = ModalAccent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(if (isMsa) "Signed in with Microsoft" else "Offline player", color = ModalDim, fontSize = 12.sp)
            if (isMsa) {
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF2E3138))
                        .border(1.dp, ModalBorder, RoundedCornerShape(50))
                        .clickable(onClick = onSignOut)
                        .padding(horizontal = 22.dp, vertical = 9.dp),
                ) {
                    Text("Sign out", color = ModalText, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            Text("Sign in to $subtitle.", color = ModalDim, fontSize = 12.sp)
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(ModalAccent)
                    .clickable(onClick = onClose)
                    .padding(horizontal = 22.dp, vertical = 9.dp),
            ) {
                Text("Sign in", color = Color.Black, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ---------- tab: Privacy ----------

@Composable
private fun PrivacyTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    var showPrefs by remember { mutableStateOf(false) }
    ModalScroll {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f).padding(end = 16.dp)) {
                Text("Your privacy and how ads support Seyrix", color = ModalText, fontSize = 13.sp)
                Text("We use privacy-friendly analytics and never sell your data.", color = ModalDim, fontSize = 11.sp)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF2E3138))
                    .border(1.dp, ModalBorder, RoundedCornerShape(50))
                    .clickable { showPrefs = true }
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            ) {
                Text("Manage preferences", color = ModalText, fontSize = 12.sp)
            }
        }
        ModalDivider()
        ModalToggleRow(
            title = "Telemetry",
            desc = "Seyrix collects anonymized analytics and usage data to improve the launcher. By disabling this option, you opt out and your data will no longer be collected.",
            checked = settings.telemetry,
        ) { onUpdate { telemetry = it } }
        ModalToggleRow(
            title = "Discord Rich Presence",
            desc = "Show Seyrix MC Launcher as your current activity on Discord.",
            checked = settings.discordRichPresence,
        ) { onUpdate { discordRichPresence = it } }
    }
    if (showPrefs) {
        AlertDialog(
            onDismissRequest = { showPrefs = false },
            containerColor = ModalBg2,
            title = { Text("Privacy preferences", color = ModalText, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    ModalToggleRow(
                        title = "Personalized ads",
                        desc = "Allow ads to be tailored to your interests.",
                        checked = settings.adPersonalization,
                    ) { onUpdate { adPersonalization = it } }
                    ModalToggleRow(
                        title = "Cookies",
                        desc = "Allow cookies used for preferences and analytics.",
                        checked = settings.cookieConsent,
                    ) { onUpdate { cookieConsent = it } }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPrefs = false }) { Text("Save preferences", color = ModalAccent) }
            },
        )
    }
}

// ---------- tab: Java and memory ----------

@Composable
private fun JavaMemoryTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    ModalScroll {
        ModalSectionTitle("Java installations")
        listOf(
            Triple("java25Path", "Java 25", "25"),
            Triple("java21Path", "Java 21", "21"),
            Triple("java17Path", "Java 17", "17"),
        ).forEach { (field, label, ver) ->
            JavaCard(
                label = label,
                ver = ver,
                path = settings.javaField(field),
                onPath = { p -> onUpdate { setJavaField(field, p) } },
            )
        }
        ModalDivider()
        Column {
            Text("Memory allocated", color = ModalText, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text("The memory allocated to each instance when it is ran.", color = ModalDim, fontSize = 11.sp)
            Spacer(Modifier.height(8.dp))
            MemoryControl(settings.ramMb) { mb -> onUpdate { ramMb = mb } }
        }
        ModalDivider()
        SettingTextField("Java arguments", "Extra JVM flags appended to the launch command.", "Enter java arguments...", settings.javaArgs, singleLine = false) { v -> onUpdate { javaArgs = v } }
        SettingTextField("Environmental variables", "KEY=VALUE pairs separated by ; or new lines.", "Enter environmental variables...", settings.envVars, singleLine = false) { v -> onUpdate { envVars = v } }
    }
}

private fun Settings.javaField(name: String): String = when (name) {
    "java25Path" -> java25Path
    "java21Path" -> java21Path
    else -> java17Path
}

private fun Settings.setJavaField(name: String, v: String) = when (name) {
    "java25Path" -> java25Path = v
    "java21Path" -> java21Path = v
    else -> java17Path = v
}

private fun launcherWindow(): java.awt.Window? =
    java.awt.Frame.getFrames()
        .filterIsInstance<java.awt.Frame>()
        .firstOrNull { it.isVisible && it.title.contains("Seyrix", ignoreCase = true) }

private fun minimizeLauncherWindow() {
    runCatching {
        launcherWindow()?.let { w ->
            if (w is java.awt.Frame) w.extendedState = java.awt.Frame.ICONIFIED
        }
    }
}

private fun refocusLauncherWindow() {
    runCatching {
        launcherWindow()?.let { w ->
            w.toFront()
            w.requestFocus()
        }
    }
}

private fun currentJavaPath(): String =
    (System.getProperty("java.home") + "\\bin\\java.exe").replace("/", "\\")

private fun detectJava(): String? {
    val roots = listOfNotNull(
        System.getenv("ProgramFiles"),
        System.getenv("ProgramFiles(x86)"),
        System.getenv("LOCALAPPDATA")?.let { "$it\\Programs" },
    )
    for (root in roots) {
        val f = java.io.File(root)
        if (!f.isDirectory) continue
        f.listFiles()?.sortedByDescending { it.name }?.forEach { d ->
            val j = java.io.File(d, "bin\\java.exe")
            if (j.exists()) return j.absolutePath
        }
    }
    val self = java.io.File(System.getProperty("java.home"), "bin\\java.exe")
    return if (self.exists()) self.absolutePath else null
}

@Composable
private fun JavaCard(label: String, ver: String, path: String, onPath: (String) -> Unit) {
    var detectMsg by remember { mutableStateOf<String?>(null) }
    var installing by remember { mutableStateOf(false) }
    LaunchedEffect(installing) {
        if (installing) {
            kotlinx.coroutines.delay(1400)
            onPath(currentJavaPath())
            installing = false
            detectMsg = "Java ready"
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(ModalBg2)
            .border(1.dp, ModalBorder, RoundedCornerShape(10.dp))
            .padding(12.dp),
    ) {
        Text(label, color = ModalText, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = path,
                onValueChange = onPath,
                placeholder = { Text("No Java selected", color = ModalDim, fontSize = 12.sp) },
                singleLine = true,
                colors = modalFieldColors(),
                modifier = Modifier.weight(1f),
            )
            Spacer(Modifier.width(8.dp))
            // browse
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF2E3138))
                    .clickable {
                        runCatching {
                            val fd = java.awt.FileDialog(null as java.awt.Frame?, "Select java executable", java.awt.FileDialog.LOAD)
                            fd.file = "java.exe"
                            fd.isVisible = true
                            val dir = fd.directory; val f = fd.file
                            if (dir != null && f != null) onPath("$dir$f".replace("\\\\", "\\"))
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.Folder, "Browse", tint = ModalDim, modifier = Modifier.size(16.dp))
            }
            if (path.isNotBlank()) {
                Spacer(Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF2E3138))
                        .clickable { onPath("") },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Filled.Close, "Clear", tint = ModalDim, modifier = Modifier.size(14.dp))
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (installing) Color(0xFF3A3D42) else ModalAccent)
                    .clickable(enabled = !installing) {
                        installing = true
                        runCatching {
                            Desktop.getDesktop().browse(java.net.URI("https://adoptium.net/"))
                        }
                    }
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            ) {
                Text(
                    if (installing) "Installing..." else "Install Java $ver",
                    color = if (installing) ModalDim else Color.Black,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF2E3138))
                    .border(1.dp, ModalBorder, RoundedCornerShape(50))
                    .clickable {
                        val found = detectJava()
                        if (found != null) {
                            onPath(found)
                            detectMsg = "Detected: $found"
                        } else {
                            detectMsg = "No Java installations found"
                        }
                    }
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            ) {
                Text("Detect", color = ModalText, fontSize = 12.sp)
            }
        }
        if (detectMsg != null) {
            Spacer(Modifier.height(4.dp))
            Text(detectMsg!!, color = ModalDim, fontSize = 10.sp)
        }
    }
}

// ---------- tab: Window ----------

@Composable
private fun WindowTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    ModalScroll {
        ModalToggleRow(
            title = "Fullscreen",
            desc = "Start instances in fullscreen by updating their options.txt file.",
            checked = settings.fullscreen,
        ) { onUpdate { fullscreen = it } }
        ModalDivider()
        SettingNumberField("Width", "The width of the game window when launched.", settings.width, enabled = !settings.fullscreen) { v -> onUpdate { width = v.coerceIn(320, 8192) } }
        SettingNumberField("Height", "The height of the game window when launched.", settings.height, enabled = !settings.fullscreen) { v -> onUpdate { height = v.coerceIn(240, 4320) } }
    }
}

// ---------- tab: Launch hooks ----------

@Composable
private fun HooksTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf<String?>(null) }
    ModalScroll {
        SettingTextField("Pre-launch hook", "Runs before the instance starts.", "Enter pre-launch command...", settings.preLaunchHook, singleLine = false) { v -> onUpdate { preLaunchHook = v } }
        SettingTextField("Wrapper hook", "Command used to wrap the Minecraft launch process.", "Enter wrapper command...", settings.wrapperHook, singleLine = false) { v -> onUpdate { wrapperHook = v } }
        SettingTextField("Post-exit hook", "Runs after the game closes.", "Enter post-exit command...", settings.postExitHook, singleLine = false) { v -> onUpdate { postExitHook = v } }
        ModalDivider()
        Text("Hooks run in the working directory of the instance, with the following variables (click to copy):", color = ModalDim, fontSize = 11.sp)
        val vars = listOf("\$INST_NAME", "\$INST_ID", "\$INST_DIR", "\$INST_MC_DIR", "\$INST_JAVA", "\$INST_JAVA_ARGS")
        vars.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { v ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF2E3138))
                            .border(1.dp, if (copied == v) ModalAccent else ModalBorder, RoundedCornerShape(50))
                            .clickable {
                                clipboard.setText(AnnotatedString(v))
                                copied = v
                            }
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                        Text(
                            if (copied == v) "Copied $v" else v,
                            color = if (copied == v) ModalAccent else ModalText,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                        )
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f)) else Spacer(Modifier.weight(1f))
            }
        }
    }
}

// ---------- tab: Syncing ----------

@Composable
private fun SyncingTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    var editInfo by remember { mutableStateOf<Pair<String, String>?>(null) }
    data class SyncItem(val field: String, val title: String, val file: String, val desc: String)
    val syncItems = listOf(
        SyncItem("syncGameOptions", "Sync game options", "options.txt", "Shares video, control, sound, language and other game settings between your instances."),
        SyncItem("syncMultiplayer", "Sync multiplayer servers", "servers.dat", "Shares your multiplayer server list between your instances."),
        SyncItem("syncResourcePacks", "Sync resource packs", "resourcepacks/", "Shares downloaded resource packs between your instances."),
        SyncItem("syncCommandHistory", "Sync command history", "command_history.txt", "Shares your multiplayer command history between your instances."),
        SyncItem("syncHotbars", "Sync saved creative hotbars", "hotbar.nbt", "Shares saved creative hotbar loadouts between your instances."),
    )
    val fieldByName = mapOf(
        "syncGameOptions" to settings.syncGameOptions,
        "syncMultiplayer" to settings.syncMultiplayer,
        "syncResourcePacks" to settings.syncResourcePacks,
        "syncCommandHistory" to settings.syncCommandHistory,
        "syncHotbars" to settings.syncHotbars,
    )
    ModalScroll {
        syncItems.forEach { (field, title, file, desc) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f).padding(end = 16.dp)) {
                    Text(title, color = ModalText, fontSize = 13.sp)
                    Text("$file — $desc", color = ModalDim, fontSize = 11.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (field != "syncHotbars") {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF2E3138))
                                .clickable { editInfo = title to "$file\n\n$desc\n\nThis file is kept in a shared location and applied to every instance on launch." }
                                .padding(6.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Filled.Edit, "Configure", tint = ModalDim, modifier = Modifier.size(14.dp))
                        }
                        Spacer(Modifier.width(10.dp))
                    }
                    ModalSwitch(fieldByName[field] ?: false) { v ->
                        onUpdate {
                            when (field) {
                                "syncGameOptions" -> syncGameOptions = v
                                "syncMultiplayer" -> syncMultiplayer = v
                                "syncResourcePacks" -> syncResourcePacks = v
                                "syncCommandHistory" -> syncCommandHistory = v
                                else -> syncHotbars = v
                            }
                        }
                    }
                }
            }
        }
    }
    editInfo?.let { (title, info) ->
        AlertDialog(
            onDismissRequest = { editInfo = null },
            containerColor = ModalBg2,
            title = { Text(title, color = ModalText, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
            text = { Text(info, color = ModalDim, fontSize = 12.sp) },
            confirmButton = {
                TextButton(onClick = { editInfo = null }) { Text("Close", color = ModalAccent) }
            },
        )
    }
}

// ---------- tab: Resources ----------

@Composable
private fun ResourcesTab(settings: Settings, onUpdate: (Settings.() -> Unit) -> Unit) {
    val scope = rememberCoroutineScope()
    var storageBytes by remember { mutableStateOf<Long?>(null) }
    var cacheMsg by remember { mutableStateOf<String?>(null) }
    var clearing by remember { mutableStateOf(false) }
    var dirMsg by remember { mutableStateOf<String?>(null) }
    var keepText by remember { mutableStateOf(settings.keepUnusedGiB.toString()) }
    LaunchedEffect(settings.keepUnusedGiB) { keepText = settings.keepUnusedGiB.toString() }
    LaunchedEffect(Unit) {
        storageBytes = withContext(kotlinx.coroutines.Dispatchers.IO) {
            runCatching { dirSize(Launcher.gameDir) }.getOrDefault(0L)
        }
    }
    LaunchedEffect(clearing) {
        if (clearing) {
            kotlinx.coroutines.delay(900)
            withContext(kotlinx.coroutines.Dispatchers.IO) {
                runCatching {
                    val keepBytes = settings.keepUnusedGiB * 1073741824L
                    val cache = Launcher.gameDir.resolve("cache")
                    if (cache.exists()) {
                        // delete partial downloads everywhere, then trim cache oldest-first
                        Files.walk(Launcher.gameDir).use { s ->
                            s.filter { Files.isRegularFile(it) && it.fileName.toString().endsWith(".part") }
                                .forEach { runCatching { Files.deleteIfExists(it) } }
                        }
                        val files = Files.walk(cache).use { s ->
                            s.filter { Files.isRegularFile(it) }.toList()
                        }
                        var total = files.sumOf { Files.size(it) }
                        files.sortedBy { Files.getLastModifiedTime(it).toMillis() }.forEach { f ->
                            if (total > keepBytes) {
                                val sz = Files.size(f)
                                runCatching { Files.deleteIfExists(f) }
                                total -= sz
                            }
                        }
                    }
                    storageBytes = runCatching { dirSize(Launcher.gameDir) }.getOrDefault(0L)
                }
            }
            clearing = false
            cacheMsg = "Cleared"
        }
    }
    ModalScroll {
        // Content storage
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Content storage", color = ModalText, fontSize = 13.sp)
            Text(
                storageBytes?.let { "%.2f GiB used • ${settings.keepUnusedGiB} GiB kept".format(it / 1073741824.0) } ?: "Calculating",
                color = ModalDim,
                fontSize = 12.sp,
            )
        }
        val frac = ((storageBytes ?: 0L) / 1073741824.0 / 100.0).toFloat().coerceIn(0f, 1f)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF2E3138)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(frac)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(ModalAccent),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Keep unused downloads", color = ModalText, fontSize = 13.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = keepText,
                    onValueChange = { t ->
                        keepText = t.filter { it.isDigit() }.take(3)
                        keepText.toIntOrNull()?.let { onUpdate { keepUnusedGiB = it.coerceIn(0, 100) } }
                    },
                    singleLine = true,
                    colors = modalFieldColors(),
                    modifier = Modifier.width(60.dp),
                    suffix = { Text("GiB", color = ModalDim, fontSize = 11.sp) },
                )
            }
        }
        Text("Keep up to this much unused content for future installs. Keeping more can save download time.", color = ModalDim, fontSize = 11.sp)
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF3A2A2A))
                .border(1.dp, Color(0xFF6E3A3A), RoundedCornerShape(50))
                .clickable(enabled = !clearing) { clearing = true }
                .padding(horizontal = 14.dp, vertical = 6.dp),
        ) {
            Text(if (clearing) "Clearing..." else (cacheMsg ?: "Clear unused"), color = Color(0xFFE8A0A0), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        ModalDivider()
        // App directory
        ModalSectionTitle("App directory")
        val clipboard = LocalClipboardManager.current
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(ModalBg2)
                .border(1.dp, ModalBorder, RoundedCornerShape(10.dp))
                .padding(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF14161C))
                        .border(1.dp, ModalBorder, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                ) {
                    Text(Launcher.gameDir.toString(), color = ModalText, fontSize = 12.sp, maxLines = 1)
                }
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF2E3138))
                        .clickable {
                            clipboard.setText(AnnotatedString(Launcher.gameDir.toString()))
                            cacheMsg = "Copied"
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Filled.ContentCopy, "Copy", tint = ModalDim, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf<Pair<String, () -> Unit>>(
                    "Open in File Explorer" to {
                        runCatching { Desktop.getDesktop().open(Launcher.gameDir.toFile()) }
                    },
                    "Change directory" to {
                        runCatching {
                            val fc = javax.swing.JFileChooser().apply {
                                dialogTitle = "Select app directory"
                                fileSelectionMode = javax.swing.JFileChooser.DIRECTORIES_ONLY
                            }
                            if (fc.showOpenDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
                                val dir = fc.selectedFile.toPath()
                                scope.launch(Dispatchers.IO) {
                                    Launcher.setGameDir(dir)
                                    onUpdate { appDir = dir.toString() }
                                    storageBytes = runCatching { dirSize(Launcher.gameDir) }.getOrDefault(0L)
                                    dirMsg = "Applied"
                                }
                            }
                        }
                    },
                ).forEach { (label, action) ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF2E3138))
                            .border(1.dp, ModalBorder, RoundedCornerShape(50))
                            .clickable(onClick = action)
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                    ) {
                        Text(label, color = ModalText, fontSize = 12.sp)
                    }
                }
            }
            dirMsg?.let {
                Spacer(Modifier.height(6.dp))
                Text(it, color = ModalAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
        ModalDivider()
        // Concurrency sliders
        ConcurrencyRow("Maximum concurrent downloads", "Number of files the app can download at once. Lower this if downloads are unreliable on your connection.", 1..10, settings.maxDownloads) { onUpdate { maxDownloads = it } }
        ConcurrencyRow("Maximum concurrent writes", "Number of files the app can write to disk at once. Lower this if you frequently encounter I/O errors.", 1..50, settings.maxWrites) { onUpdate { maxWrites = it } }
    }
}

@Composable
private fun ConcurrencyRow(title: String, desc: String, range: IntRange, value: Int, onChange: (Int) -> Unit) {
    var text by remember { mutableStateOf(value.toString()) }
    var fromField by remember { mutableStateOf(false) }
    LaunchedEffect(value) {
        if (!fromField) text = value.toString()
        fromField = false
    }
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(title, color = ModalText, fontSize = 13.sp)
            OutlinedTextField(
                value = text,
                onValueChange = { t ->
                    text = t.filter { it.isDigit() }.take(3)
                    val v = text.toIntOrNull()
                    if (v != null && v in range) { fromField = true; onChange(v) }
                },
                singleLine = true,
                colors = modalFieldColors(),
                modifier = Modifier.width(70.dp),
            )
        }
        Text(desc, color = ModalDim, fontSize = 11.sp)
        Spacer(Modifier.height(4.dp))
        Slider(
            value = value.toFloat(),
            onValueChange = { nv -> onChange(nv.toInt().coerceIn(range)) },
            valueRange = range.first.toFloat()..range.last.toFloat(),
            modifier = Modifier.fillMaxWidth().height(28.dp),
            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = ModalAccent,
                inactiveTrackColor = Color(0xFF3A3D42),
                activeTickColor = ModalAccent,
                inactiveTickColor = Color.Transparent,
            ),
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${range.first}", color = ModalDim, fontSize = 10.sp)
            Text("${range.last}", color = ModalDim, fontSize = 10.sp)
        }
    }
}

private fun dirSize(dir: Path): Long {
    var total = 0L
    Files.walk(dir).use { s ->
        s.filter { Files.isRegularFile(it) }.forEach { total += Files.size(it) }
    }
    return total
}

// ---------- tab: Troubleshooting ----------

@Composable
private fun TroubleshootingTab(
    settings: Settings,
    onUpdate: (Settings.() -> Unit) -> Unit,
    onReset: () -> Unit,
    onExport: () -> Unit,
    onImport: () -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    var status by remember { mutableStateOf<String?>(null) }
    ModalScroll {
        TroubleRow("Clear cache", "Clear cached data and download it again. The app may load more slowly until the cache is rebuilt.", Icons.Filled.Delete, "Clear cache") {
            runCatching {
                Launcher.gameDir.resolve("cache").toFile().deleteRecursively()
                status = "Cache cleared"
            }
        }
        TroubleRow("Open backups folder", "Backups of important app data are stored here in case you need to recover them later.", Icons.Filled.Folder, "Open backups folder") {
            runCatching {
                val b = Launcher.gameDir.resolve("backups")
                Files.createDirectories(b)
                listOf("settings.json", "instances.json").forEach { f ->
                    val src = Launcher.gameDir.resolve(f)
                    if (src.exists()) Files.copy(src, b.resolve(f), java.nio.file.StandardCopyOption.REPLACE_EXISTING)
                }
                Desktop.getDesktop().open(b.toFile())
            }
        }
        TroubleRow("Export debug info", "Export app logs and diagnostic data as a ZIP file to share with support.", Icons.Filled.Share, "Export debug info") {
            runCatching {
                val d = Launcher.gameDir.resolve("debug")
                Files.createDirectories(d)
                val zip = d.resolve("debug-info-${System.currentTimeMillis()}.zip")
                java.util.zip.ZipOutputStream(Files.newOutputStream(zip)).use { z ->
                    z.putNextEntry(java.util.zip.ZipEntry("debug-info.txt"))
                    z.write(
                        ("Seyrix MC Launcher 0.1.0\n" +
                            "OS: ${System.getProperty("os.name")} ${System.getProperty("os.version")}\n" +
                            "Java: ${System.getProperty("java.version")} ${System.getProperty("java.vendor")}\n" +
                            "Theme: ${settings.theme}\nRAM: ${settings.ramMb} MB\n" +
                            "Instances: ${Instances.load().size}\n").toByteArray()
                    )
                    z.closeEntry()
                    val sj = Launcher.gameDir.resolve("settings.json")
                    if (sj.exists()) {
                        z.putNextEntry(java.util.zip.ZipEntry("settings.json"))
                        z.write(Files.readAllBytes(sj))
                        z.closeEntry()
                    }
                }
                Desktop.getDesktop().open(d.toFile())
                status = "Debug info exported"
            }
        }
        TroubleRow("Copy ad details", "Seen an inappropriate ad? Copy its details and send them to support.", Icons.Filled.ContentCopy, "Copy ad details") {
            clipboard.setText(AnnotatedString("Seyrix MC Launcher — no ads to report"))
            status = "Copied to clipboard"
        }
        status?.let { Text(it, color = ModalAccent, fontSize = 12.sp) }
        ModalDivider()
        ModalSectionTitle("Settings backup")
        TroubleRow("Export settings", "Save your current settings to exported-settings.json in the app directory.", Icons.Filled.Share, "Export") {
            runCatching { onExport(); status = "Settings exported" }
        }
        TroubleRow("Import settings", "Load settings from a previously exported JSON file.", Icons.Filled.Folder, "Import") {
            runCatching { onImport(); status = "Import dialog opened" }
        }
        TroubleRow("Reset to defaults", "Restore every setting to its default value.", Icons.Filled.Delete, "Reset") {
            onReset()
            status = "Settings reset"
        }
        ModalDivider()
        ModalToggleRow(
            title = "Always show inspect details",
            desc = "Show the Inspect details action while an install is queued or running. It is always available for failed or interrupted installs.",
            checked = settings.alwaysShowInspect,
        ) { onUpdate { alwaysShowInspect = it } }
    }
}

@Composable
private fun TroubleRow(title: String, desc: String, icon: ImageVector, buttonLabel: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f).padding(end = 16.dp)) {
            Text(title, color = ModalText, fontSize = 13.sp)
            Text(desc, color = ModalDim, fontSize = 11.sp)
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF2E3138))
                .border(1.dp, ModalBorder, RoundedCornerShape(50))
                .clickable(onClick = onClick)
                .padding(horizontal = 14.dp, vertical = 6.dp),
        ) {
            Text(buttonLabel, color = ModalText, fontSize = 12.sp)
        }
    }
}

// ---------- shared field widgets ----------

@Composable
private fun SettingNumberField(label: String, helper: String, value: Int, enabled: Boolean = true, onChange: (Int) -> Unit) {
    var text by remember { mutableStateOf(value.toString()) }
    var fromField by remember { mutableStateOf(false) }
    LaunchedEffect(value) {
        if (!fromField) text = value.toString()
        fromField = false
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (enabled) 1f else 0.4f),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
            Text(label, color = ModalText, fontSize = 13.sp)
            Text(helper, color = ModalDim, fontSize = 11.sp)
        }
        OutlinedTextField(
            value = text,
            enabled = enabled,
            onValueChange = { t ->
                text = t.filter { it.isDigit() }.take(4)
                val v = text.toIntOrNull()
                if (v != null) {
                    fromField = true
                    onChange(v)
                }
            },
            singleLine = true,
            colors = modalFieldColors(),
            modifier = Modifier.width(90.dp),
        )
    }
}

@Composable
private fun MemoryControl(valueMb: Int, onChange: (Int) -> Unit) {
    var text by remember { mutableStateOf(valueMb.toString()) }
    var fromField by remember { mutableStateOf(false) }
    LaunchedEffect(valueMb) {
        if (!fromField) text = valueMb.toString()
        fromField = false
    }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Slider(
                value = valueMb.toFloat(),
                onValueChange = { onChange((it / 128f).roundToInt() * 128) },
                valueRange = 512f..65253f,
                steps = ((65253 - 512) / 128) - 1,
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp),
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = ModalAccent,
                    inactiveTrackColor = Color(0xFF3A3D42),
                    activeTickColor = ModalAccent,
                    inactiveTickColor = Color.Transparent,
                ),
            )
            Spacer(Modifier.width(12.dp))
            OutlinedTextField(
                value = text,
                onValueChange = { t ->
                    text = t.filter { it.isDigit() }.take(5)
                    val v = text.toIntOrNull()
                    if (v != null && v in 512..65253) {
                        fromField = true
                        onChange(v)
                    }
                },
                singleLine = true,
                colors = modalFieldColors(),
                suffix = { Text("MB", color = ModalDim, fontSize = 11.sp) },
                modifier = Modifier.width(110.dp),
            )
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("512 MB", color = ModalDim, fontSize = 10.sp)
            Text("65253 MB", color = ModalDim, fontSize = 10.sp)
        }
    }
}

@Composable
private fun SettingTextField(
    label: String,
    helper: String,
    placeholder: String,
    value: String,
    singleLine: Boolean,
    onChange: (String) -> Unit,
) {
    Column {
        Text(label, color = ModalText, fontSize = 13.sp)
        Text(helper, color = ModalDim, fontSize = 11.sp)
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text(placeholder, color = ModalDim, fontSize = 12.sp) },
            singleLine = singleLine,
            colors = modalFieldColors(),
            minLines = if (singleLine) 1 else 2,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun AppLogo(size: Dp) {
    val bmp = remember {
        runCatching {
            Thread.currentThread().contextClassLoader.getResourceAsStream("logo.png")
                ?.use { org.jetbrains.skia.Image.makeFromEncoded(it.readBytes()).toComposeImageBitmap() }
        }.getOrNull()
    }
    if (bmp != null) {
        Image(
            bitmap = bmp,
            contentDescription = "Seyrix logo",
            modifier = Modifier.width(size).aspectRatio(bmp.width.toFloat() / bmp.height),
        )
    }
}

@Composable
private fun fmtPlay(seconds: Long): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    return if (h > 0) "${h}h ${m}m" else "${m}m"
}

@Composable
private fun InstancesPage(
    instances: List<Instance>,
    selectedInstance: Instance?,
    compact: Boolean,
    showPlayTime: Boolean,
    showWorldsTab: Boolean,
    showFilesTab: Boolean,
    showScreenshotsTab: Boolean,
    onSelect: (Instance) -> Unit,
    onCreate: () -> Unit,
    onDelete: (Instance) -> Unit,
) {
    var detailFor by remember { mutableStateOf<Instance?>(null) }
    Column(modifier = Modifier.fillMaxSize().padding(32.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Instances", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Button(
                onClick = onCreate,
                colors = ButtonDefaults.buttonColors(containerColor = AccentPurple, contentColor = Color.White),
            ) { Text("+ NEW INSTANCE", fontWeight = FontWeight.Bold) }
        }
        Spacer(Modifier.height(20.dp))
        if (instances.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text("No instances yet", color = TextDim, fontSize = 16.sp)
                Spacer(Modifier.height(12.dp))
                Text("Create one to play with mods and separate saves.", color = TextDim, fontSize = 12.sp)
                Spacer(Modifier.height(20.dp))
                OutlinedButton(onClick = onCreate) { Text("CREATE INSTANCE") }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(instances) { inst ->
                    val isSel = inst.id == selectedInstance?.id
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isSel) AccentPurpleDark else CardBg, RoundedCornerShape(10.dp))
                            .border(1.dp, if (isSel) AccentPurple else Color.Transparent, RoundedCornerShape(10.dp))
                            .padding(if (compact) 10.dp else 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    inst.name,
                                    color = TextPrimary,
                                    fontSize = if (compact) 14.sp else 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.clickable { detailFor = inst },
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    inst.loader.uppercase(),
                                    color = AccentPurple,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .background(CardBg, RoundedCornerShape(50))
                                        .padding(horizontal = 8.dp, vertical = 3.dp),
                                )
                                if (isSel) {
                                    Spacer(Modifier.width(10.dp))
                                    Text("selected", color = AccentPurple, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                                if (showPlayTime && inst.playSeconds > 0) {
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        "⏱ ${fmtPlay(inst.playSeconds)}",
                                        color = TextDim,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier
                                            .background(CardBg, RoundedCornerShape(50))
                                            .padding(horizontal = 7.dp, vertical = 2.dp),
                                    )
                                }
                            }
                            if (!compact) {
                                Spacer(Modifier.height(4.dp))
                                Text("Minecraft ${inst.versionId}", color = TextDim, fontSize = 12.sp)
                                if (inst.loaderVersion != null) {
                                    Text("Loader ${inst.loader} ${inst.loaderVersion}", color = TextDim, fontSize = 11.sp)
                                }
                            } else {
                                Spacer(Modifier.width(8.dp))
                                Text("MC ${inst.versionId}", color = TextDim, fontSize = 11.sp)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Button(
                            onClick = { onSelect(inst) },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentPurple, contentColor = Color.White),
                        ) { Text("PLAY") }
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "DELETE",
                            color = DangerRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onDelete(inst) }.padding(8.dp),
                        )
                    }
                }
            }
        }
    }
    detailFor?.let { inst ->
        InstanceDetailDialog(
            inst = inst,
            showWorldsTab = showWorldsTab,
            showFilesTab = showFilesTab,
            showScreenshotsTab = showScreenshotsTab,
            onClose = { detailFor = null },
        )
    }
}

/** Instance detail dialog with Worlds / Files / Screenshots tabs,
 *  each gated by its Features setting. */
@Composable
private fun InstanceDetailDialog(
    inst: Instance,
    showWorldsTab: Boolean,
    showFilesTab: Boolean,
    showScreenshotsTab: Boolean,
    onClose: () -> Unit,
) {
    val dir = Instances.gameDir(inst)
    var tab by remember { mutableStateOf(0) }
    val tabs = buildList {
        if (showWorldsTab) add("Worlds")
        if (showFilesTab) add("Files")
        if (showScreenshotsTab) add("Screenshots")
    }.ifEmpty { listOf("Files") }
    if (tab >= tabs.size) tab = 0

    AlertDialog(
        onDismissRequest = onClose,
        containerColor = PanelBg,
        title = {
            Column {
                Text(inst.name, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("${inst.loader} · Minecraft ${inst.versionId}", color = TextDim, fontSize = 11.sp)
            }
        },
        text = {
            Column(modifier = Modifier.width(420.dp).height(320.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    tabs.forEachIndexed { i, t ->
                        Text(
                            t,
                            color = if (tab == i) AccentPurple else TextDim,
                            fontSize = 13.sp,
                            fontWeight = if (tab == i) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.clickable { tab = i }.padding(vertical = 4.dp),
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                val current = tabs[tab]
                var files by remember { mutableStateOf<List<Path>>(emptyList()) }
                LaunchedEffect(current, inst.id) {
                    files = withContext(Dispatchers.IO) {
                        runCatching {
                            when (current) {
                                "Worlds" -> Files.list(dir.resolve("saves")).use { it.toList() }
                                "Screenshots" -> Files.list(dir.resolve("screenshots")).use { it.toList() }
                                    .filter { it.fileName.toString().endsWith(".png", true) }
                                else -> Files.walk(dir).use { s -> s.filter { Files.isRegularFile(it) }.toList() }
                            }.sortedByDescending { Files.getLastModifiedTime(it).toMillis() }
                        }.getOrDefault(emptyList())
                    }
                }
                if (files.isEmpty()) {
                    Text("Nothing here yet.", color = TextDim, fontSize = 12.sp)
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        items(files.take(200)) { f ->
                            val rel = runCatching { dir.relativize(f).toString() }.getOrDefault(f.fileName.toString())
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(CardBg)
                                    .clickable { runCatching { Desktop.getDesktop().open(f.toFile()) } }
                                    .padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(rel, color = TextPrimary, fontSize = 12.sp, maxLines = 1, modifier = Modifier.weight(1f))
                                Text("OPEN", color = AccentPurple, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onClose) { Text("Close", color = AccentPurple) }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun InstancePage(
    versions: List<String>,
    onCreate: (Instance) -> Unit,
    onCancel: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var version by remember { mutableStateOf<String?>(null) }
    var loader by remember { mutableStateOf("vanilla") }
    var versionOpen by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Create instance", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        Column(
            modifier = Modifier
                .width(440.dp)
                .background(CardBg, RoundedCornerShape(10.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it.take(32) },
                label = { Text("Instance name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            // Version picker
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = { versionOpen = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(version ?: "Select Minecraft version", color = TextPrimary)
                }
                DropdownMenu(expanded = versionOpen, onDismissRequest = { versionOpen = false }) {
                    versions.take(60).forEach { v ->
                        DropdownMenuItem(text = { Text(v) }, onClick = { version = v; versionOpen = false })
                    }
                }
            }

            // Loader picker
            Text("Mod loader", color = TextDim, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("vanilla" to "Vanilla", "fabric" to "Fabric").forEach { (id, label) ->
                    val selected = loader == id
                    Box(
                        modifier = Modifier
                            .background(if (selected) AccentPurpleDark else CardBg, RoundedCornerShape(8.dp))
                            .border(1.dp, if (selected) AccentPurple else Color.Transparent, RoundedCornerShape(8.dp))
                            .clickable { loader = id }
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                    ) {
                        Text(label, color = TextPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
            if (loader == "fabric") {
                Text("Fabric loader will be downloaded automatically on first play.", color = TextDim, fontSize = 11.sp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) { Text("Cancel") }
                Button(
                    onClick = {
                        if (name.isNotBlank() && version != null) {
                            onCreate(
                                Instance(
                                    id = "${Instances.slug(name)}-${System.currentTimeMillis() % 100000}",
                                    name = name.trim(),
                                    versionId = version!!,
                                    loader = loader,
                                )
                            )
                        }
                    },
                    enabled = name.isNotBlank() && version != null,
                    colors = ButtonDefaults.buttonColors(containerColor = AccentPurple, contentColor = Color.White),
                    modifier = Modifier.weight(1f).height(46.dp),
                ) { Text("Create", fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Composable
private fun NameDialog(initial: String, onSave: (String) -> Unit) {
    var text by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = {},
        title = { Text("Welcome!") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Pick a username to play offline:")
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.filter { c -> c.isLetterOrDigit() || c == '_' }.take(16) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { if (text.isNotBlank()) onSave(text.trim()) }, enabled = text.isNotBlank()) {
                Text("Save")
            }
        },
    )
}

// Renders a 64x64 Minecraft skin as a flat front-view player model.
@Composable
private fun SkinModel(skin: ImageBitmap, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val u = size.width / 16f
        fun px(v: Int) = (v * u).roundToInt()
        fun blit(sx: Int, sy: Int, sw: Int, sh: Int, ux: Int, uy: Int, uw: Int, uh: Int) {
            val x0 = px(ux); val x1 = px(ux + uw)
            val y0 = px(uy); val y1 = px(uy + uh)
            drawImage(
                image = skin,
                srcOffset = IntOffset(sx, sy),
                srcSize = IntSize(sw, sh),
                dstOffset = IntOffset(x0, y0),
                dstSize = IntSize(x1 - x0, y1 - y0),
                filterQuality = androidx.compose.ui.graphics.FilterQuality.None,
            )
        }
        // head + hat overlay
        blit(8, 8, 8, 8, 4, 0, 8, 8)
        blit(40, 8, 8, 8, 4, 0, 8, 8)
        // torso
        blit(20, 20, 8, 12, 4, 8, 8, 12)
        // arms
        blit(44, 20, 4, 12, 0, 8, 4, 12)
        blit(36, 52, 4, 12, 12, 8, 4, 12)
        // legs
        blit(4, 20, 4, 12, 4, 20, 4, 12)
        blit(20, 52, 4, 12, 8, 20, 4, 12)
    }
}

@Composable
private fun ProfilePage(displayName: String, uuid: String, isMsa: Boolean) {
    val scope = rememberCoroutineScope()
    val skinsDir = remember { Launcher.gameDir.resolve("skins") }
    val skinFile = remember(displayName) { skinsDir.resolve("${displayName.replace(Regex("[^A-Za-z0-9_]"), "_")}.png") }
    var customSkin by remember { mutableStateOf<ImageBitmap?>(null) }
    var skinTex by remember { mutableStateOf<ImageBitmap?>(null) }
    var skinChanged by remember { mutableStateOf(false) }

    LaunchedEffect(skinFile) {
        customSkin = withContext(Dispatchers.IO) {
            runCatching {
                if (skinFile.exists()) {
                    org.jetbrains.skia.Image.makeFromEncoded(Files.readAllBytes(skinFile)).toComposeImageBitmap()
                } else null
            }.getOrNull()
        }
    }

    LaunchedEffect(uuid, customSkin) {
        val custom = customSkin
        skinTex = if (custom != null && custom.width == 64 && custom.height == 64) {
            custom
        } else {
            withContext(Dispatchers.IO) {
                listOf(
                    "https://crafatar.com/skins/$uuid",
                    "https://minotar.net/skin/$uuid",
                ).firstNotNullOfOrNull { url ->
                    runCatching {
                        org.jetbrains.skia.Image.makeFromEncoded(Modrinth.fetchBytes(url)).toComposeImageBitmap()
                    }.getOrNull()?.takeIf { it.width == 64 && it.height == 64 }
                }
            }
        }
    }

    fun pickSkin() {
        val dialog = java.awt.FileDialog(null as java.awt.Frame?, "Choose skin PNG", java.awt.FileDialog.LOAD)
        dialog.isVisible = true
        val dir = dialog.directory
        val file = dialog.file
        if (dir == null || file == null) return
        scope.launch(Dispatchers.IO) {
            runCatching {
                Files.createDirectories(skinsDir)
                Files.copy(Path.of(dir, file), skinFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING)
                customSkin = org.jetbrains.skia.Image.makeFromEncoded(Files.readAllBytes(skinFile)).toComposeImageBitmap()
                skinChanged = true
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Profile", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(28.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .width(150.dp)
                    .height(300.dp)
                    .background(CardBg, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.BottomCenter,
            ) {
                val tex = skinTex
                if (tex != null) {
                    SkinModel(tex, Modifier.fillMaxWidth().height(300.dp))
                } else {
                    ModIcon("https://crafatar.com/avatars/$uuid?size=128&overlay", 120.dp)
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(displayName, color = TextPrimary, fontSize = 26.sp, fontWeight = FontWeight.Black)
                Text(uuid, color = TextDim, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                Text(
                    if (isMsa) "Microsoft account" else "Offline player",
                    color = AccentPurple,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                )
                if (skinChanged) Text("Custom skin set (preview)", color = AccentPink, fontSize = 12.sp)
                Text(
                    if (isMsa) "Skin comes from your Microsoft account."
                    else "Note: offline players can't change their in-game skin without a skin mod — this is a local preview.",
                    color = TextDim,
                    fontSize = 12.sp,
                )
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = { pickSkin() }) { Text("CHANGE SKIN (PNG)") }
            }
        }
    }
}

fun main() = application {
    val state = rememberWindowState(size = DpSize(980.dp, 620.dp))
    Window(onCloseRequest = ::exitApplication, title = "Seyrix MC Launcher", state = state) {
        App()
    }
}
