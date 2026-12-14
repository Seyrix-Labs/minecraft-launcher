package dev.launcher

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Minimal i18n provider. Strings are keyed; untranslated keys fall back to
 * English. The active locale is Compose state, so changing it in Settings
 * re-renders all subscribed UI instantly.
 */
object I18n {
    var lang by mutableStateOf("en-US")
        private set

    fun set(code: String) {
        lang = code
        // persist through settings
        runCatching {
            val s = SettingsStore.load()
            if (s.language != code) {
                s.language = code
                SettingsStore.save(s)
            }
        }
    }

    fun tr(key: String): String =
        strings[lang]?.get(key) ?: strings["en-US"]?.get(key) ?: key

    private val strings: Map<String, Map<String, String>> = mapOf(
        "en-US" to mapOf(
            "nav.play" to "Play", "nav.versions" to "Versions", "nav.mods" to "Mods",
            "nav.console" to "Console", "nav.settings" to "Settings", "nav.profile" to "Profile",
            "nav.skin" to "Skin", "nav.screenshots" to "Screenshots",
            "group.display" to "DISPLAY", "group.account" to "ACCOUNT",
            "group.instance_defaults" to "INSTANCE DEFAULTS", "group.system" to "SYSTEM",
            "item.appearance" to "Appearance", "item.features" to "Features",
            "item.behavior" to "Behavior", "item.language" to "Language",
            "item.profile" to "Profile", "item.social" to "Social", "item.privacy" to "Privacy",
            "item.java" to "Java and memory", "item.window" to "Window",
            "item.hooks" to "Launch hooks", "item.syncing" to "Syncing",
            "item.resources" to "Resources", "item.troubleshooting" to "Troubleshooting",
            "beta" to "Beta",
        ),
        "de-DE" to mapOf(
            "nav.play" to "Spielen", "nav.versions" to "Versionen", "nav.mods" to "Mods",
            "nav.console" to "Konsole", "nav.settings" to "Einstellungen", "nav.profile" to "Profil",
            "nav.skin" to "Skin", "nav.screenshots" to "Screenshots",
            "group.display" to "ANZEIGE", "group.account" to "KONTO",
            "group.instance_defaults" to "INSTANZ-STANDARDS", "group.system" to "SYSTEM",
            "item.appearance" to "Darstellung", "item.features" to "Funktionen",
            "item.behavior" to "Verhalten", "item.language" to "Sprache",
            "item.profile" to "Profil", "item.social" to "Soziales", "item.privacy" to "Datenschutz",
            "item.java" to "Java und Speicher", "item.window" to "Fenster",
            "item.hooks" to "Start-Hooks", "item.syncing" to "Synchronisation",
            "item.resources" to "Ressourcen", "item.troubleshooting" to "Fehlerbehebung",
            "beta" to "Beta",
        ),
        "de-CH" to mapOf(
            "nav.play" to "Spiele", "nav.versions" to "Versione", "nav.mods" to "Mods",
            "nav.console" to "Konsole", "nav.settings" to "Ystellige", "nav.profile" to "Profil",
            "nav.skin" to "Skin", "nav.screenshots" to "Screenshots",
            "group.display" to "AAZEIG", "group.account" to "KONTO",
            "group.instance_defaults" to "INSTANZ-STANDARD", "group.system" to "SYSTEM",
            "item.appearance" to "Ussehn", "item.features" to "Funktione",
            "item.behavior" to "Verhaale", "item.language" to "Sprooch",
            "item.profile" to "Profil", "item.social" to "Soziales", "item.privacy" to "Datenschutz",
            "item.java" to "Java und Speicher", "item.window" to "Fänschter",
            "item.hooks" to "Start-Hooks", "item.syncing" to "Synchronisierig",
            "item.resources" to "Ressurge", "item.troubleshooting" to "Feelerbehebig",
            "beta" to "Beta",
        ),
        "it-IT" to mapOf(
            "nav.play" to "Gioca", "nav.versions" to "Versioni", "nav.mods" to "Mod",
            "nav.console" to "Console", "nav.settings" to "Impostazioni", "nav.profile" to "Profilo",
            "nav.skin" to "Skin", "nav.screenshots" to "Screenshot",
            "group.display" to "VISUALIZZAZIONE", "group.account" to "ACCOUNT",
            "group.instance_defaults" to "PREDEFINITI ISTANZA", "group.system" to "SISTEMA",
            "item.appearance" to "Aspetto", "item.features" to "Funzionalità",
            "item.behavior" to "Comportamento", "item.language" to "Lingua",
            "item.profile" to "Profilo", "item.social" to "Social", "item.privacy" to "Privacy",
            "item.java" to "Java e memoria", "item.window" to "Finestra",
            "item.hooks" to "Hook di avvio", "item.syncing" to "Sincronizzazione",
            "item.resources" to "Risorse", "item.troubleshooting" to "Risoluzione problemi",
            "beta" to "Beta",
        ),
        "ko-KR" to mapOf(
            "nav.play" to "플레이", "nav.versions" to "버전", "nav.mods" to "모드",
            "nav.console" to "콘솔", "nav.settings" to "설정", "nav.profile" to "프로필",
            "nav.skin" to "스킨", "nav.screenshots" to "스크린샷",
            "group.display" to "디스플레이", "group.account" to "계정",
            "group.instance_defaults" to "인스턴스 기본값", "group.system" to "시스템",
            "item.appearance" to "외관", "item.features" to "기능",
            "item.behavior" to "동작", "item.language" to "언어",
            "item.profile" to "프로필", "item.social" to "소셜", "item.privacy" to "개인정보",
            "item.java" to "Java 및 메모리", "item.window" to "창",
            "item.hooks" to "실행 후크", "item.syncing" to "동기화",
            "item.resources" to "리소스", "item.troubleshooting" to "문제 해결",
            "beta" to "베타",
        ),
        "pt-BR" to mapOf(
            "nav.play" to "Jogar", "nav.versions" to "Versões", "nav.mods" to "Mods",
            "nav.console" to "Console", "nav.settings" to "Configurações", "nav.profile" to "Perfil",
            "nav.skin" to "Skin", "nav.screenshots" to "Capturas de tela",
            "group.display" to "EXIBIÇÃO", "group.account" to "CONTA",
            "group.instance_defaults" to "PADRÕES DA INSTÂNCIA", "group.system" to "SISTEMA",
            "item.appearance" to "Aparência", "item.features" to "Recursos",
            "item.behavior" to "Comportamento", "item.language" to "Idioma",
            "item.profile" to "Perfil", "item.social" to "Social", "item.privacy" to "Privacidade",
            "item.java" to "Java e memória", "item.window" to "Janela",
            "item.hooks" to "Ganchos de inicialização", "item.syncing" to "Sincronização",
            "item.resources" to "Recursos", "item.troubleshooting" to "Solução de problemas",
            "beta" to "Beta",
        ),
        "uk-UA" to mapOf(
            "nav.play" to "Грати", "nav.versions" to "Версії", "nav.mods" to "Моди",
            "nav.console" to "Консоль", "nav.settings" to "Налаштування", "nav.profile" to "Профіль",
            "nav.skin" to "Скін", "nav.screenshots" to "Скріншоти",
            "group.display" to "ВІДОБРАЖЕННЯ", "group.account" to "ОБЛІКОВИЙ ЗАПИС",
            "group.instance_defaults" to "СТАНДАРТИ ЕКЗЕМПЛЯРА", "group.system" to "СИСТЕМА",
            "item.appearance" to "Вигляд", "item.features" to "Можливості",
            "item.behavior" to "Поведінка", "item.language" to "Мова",
            "item.profile" to "Профіль", "item.social" to "Соцмережі", "item.privacy" to "Конфіденційність",
            "item.java" to "Java та пам'ять", "item.window" to "Вікно",
            "item.hooks" to "Хуки запуску", "item.syncing" to "Синхронізація",
            "item.resources" to "Ресурси", "item.troubleshooting" to "Усунення несправностей",
            "beta" to "Бета",
        ),
        "es-ES" to mapOf(
            "nav.play" to "Jugar", "nav.versions" to "Versiones", "nav.mods" to "Mods",
            "nav.console" to "Consola", "nav.settings" to "Ajustes", "nav.profile" to "Perfil",
            "nav.skin" to "Skin", "nav.screenshots" to "Capturas",
            "group.display" to "PANTALLA", "group.account" to "CUENTA",
            "group.instance_defaults" to "AJUSTES DE INSTANCIA", "group.system" to "SISTEMA",
            "item.appearance" to "Apariencia", "item.features" to "Funciones",
            "item.behavior" to "Comportamiento", "item.language" to "Idioma",
            "item.profile" to "Perfil", "item.social" to "Social", "item.privacy" to "Privacidad",
            "item.java" to "Java y memoria", "item.window" to "Ventana",
            "item.hooks" to "Ganchos de inicio", "item.syncing" to "Sincronización",
            "item.resources" to "Recursos", "item.troubleshooting" to "Solución de problemas",
            "beta" to "Beta",
        ),
        "fr-FR" to mapOf(
            "nav.play" to "Jouer", "nav.versions" to "Versions", "nav.mods" to "Mods",
            "nav.console" to "Console", "nav.settings" to "Paramètres", "nav.profile" to "Profil",
            "nav.skin" to "Skin", "nav.screenshots" to "Captures d'écran",
            "group.display" to "AFFICHAGE", "group.account" to "COMPTE",
            "group.instance_defaults" to "VALEURS D'INSTANCE", "group.system" to "SYSTÈME",
            "item.appearance" to "Apparence", "item.features" to "Fonctionnalités",
            "item.behavior" to "Comportement", "item.language" to "Langue",
            "item.profile" to "Profil", "item.social" to "Réseaux", "item.privacy" to "Confidentialité",
            "item.java" to "Java et mémoire", "item.window" to "Fenêtre",
            "item.hooks" to "Crochets de lancement", "item.syncing" to "Synchronisation",
            "item.resources" to "Ressources", "item.troubleshooting" to "Dépannage",
            "beta" to "Bêta",
        ),
        "pl-PL" to mapOf(
            "nav.play" to "Graj", "nav.versions" to "Wersje", "nav.mods" to "Mody",
            "nav.console" to "Konsola", "nav.settings" to "Ustawienia", "nav.profile" to "Profil",
            "nav.skin" to "Skin", "nav.screenshots" to "Zrzuty ekranu",
            "group.display" to "WYŚWIETLANIE", "group.account" to "KONTO",
            "group.instance_defaults" to "DOMYŚLNE INSTANCJI", "group.system" to "SYSTEM",
            "item.appearance" to "Wygląd", "item.features" to "Funkcje",
            "item.behavior" to "Zachowanie", "item.language" to "Język",
            "item.profile" to "Profil", "item.social" to "Społeczność", "item.privacy" to "Prywatność",
            "item.java" to "Java i pamięć", "item.window" to "Okno",
            "item.hooks" to "Hooki uruchamiania", "item.syncing" to "Synchronizacja",
            "item.resources" to "Zasoby", "item.troubleshooting" to "Rozwiązywanie problemów",
            "beta" to "Beta",
        ),
        "ru-RU" to mapOf(
            "nav.play" to "Играть", "nav.versions" to "Версии", "nav.mods" to "Моды",
            "nav.console" to "Консоль", "nav.settings" to "Настройки", "nav.profile" to "Профиль",
            "nav.skin" to "Скин", "nav.screenshots" to "Скриншоты",
            "group.display" to "ОТОБРАЖЕНИЕ", "group.account" to "АККАУНТ",
            "group.instance_defaults" to "ПАРАМЕТРЫ ЭКЗЕМПЛЯРА", "group.system" to "СИСТЕМА",
            "item.appearance" to "Оформление", "item.features" to "Функции",
            "item.behavior" to "Поведение", "item.language" to "Язык",
            "item.profile" to "Профиль", "item.social" to "Соцсети", "item.privacy" to "Конфиденциальность",
            "item.java" to "Java и память", "item.window" to "Окно",
            "item.hooks" to "Хуки запуска", "item.syncing" to "Синхронизация",
            "item.resources" to "Ресурсы", "item.troubleshooting" to "Устранение неполадок",
            "beta" to "Бета",
        ),
        "tr-TR" to mapOf(
            "nav.play" to "Oyna", "nav.versions" to "Sürümler", "nav.mods" to "Modlar",
            "nav.console" to "Konsol", "nav.settings" to "Ayarlar", "nav.profile" to "Profil",
            "nav.skin" to "Skin", "nav.screenshots" to "Ekran Görüntüleri",
            "group.display" to "GÖRÜNÜM", "group.account" to "HESAP",
            "group.instance_defaults" to "ÖRNEK VARSAYILANLARI", "group.system" to "SİSTEM",
            "item.appearance" to "Görünüm", "item.features" to "Özellikler",
            "item.behavior" to "Davranış", "item.language" to "Dil",
            "item.profile" to "Profil", "item.social" to "Sosyal", "item.privacy" to "Gizlilik",
            "item.java" to "Java ve bellek", "item.window" to "Pencere",
            "item.hooks" to "Başlatma kancaları", "item.syncing" to "Senkronizasyon",
            "item.resources" to "Kaynaklar", "item.troubleshooting" to "Sorun Giderme",
            "beta" to "Beta",
        ),
    )
}
