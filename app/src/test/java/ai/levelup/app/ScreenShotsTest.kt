package ai.levelup.app

import ai.levelup.app.navigation.Routes
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.screens.chat.ChatScreen
import ai.levelup.app.ui.screens.markers.MarkersScreen
import ai.levelup.app.ui.screens.modes.BottomSheetScreen
import ai.levelup.app.ui.screens.modes.FloatingWindowScreen
import ai.levelup.app.ui.screens.modes.RadarScreen
import ai.levelup.app.ui.screens.modes.SidePanelScreen
import ai.levelup.app.ui.screens.permissions.PermissionsScreen
import ai.levelup.app.ui.screens.readstate.ReadStateScreen
import ai.levelup.app.ui.screens.sessionlog.SessionLogScreen
import ai.levelup.app.ui.screens.settings.SettingsScreen
import ai.levelup.app.ui.screens.voice.VoiceModeScreen
import ai.levelup.app.ui.theme.LevelUpTheme
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import org.junit.Rule
import org.junit.Test

class ScreenShotsTest {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_6.copy(softButtons = false),
        theme = "android:Theme.Material.NoActionBar",
        showSystemUi = false
    )

    private val modes = listOf(
        ModeItem(Routes.CHAT, "المساعد", R.drawable.ic_chat),
        ModeItem(Routes.RADAR, "الرادار", R.drawable.ic_radar),
        ModeItem(Routes.FLOATING_WINDOW, "النافذة العائمة", R.drawable.ic_window),
        ModeItem(Routes.SIDE_PANEL, "اللوحة الجانبية", R.drawable.ic_panel),
        ModeItem(Routes.BOTTOM_SHEET, "الورقة السفلية", R.drawable.ic_sheet),
        ModeItem(Routes.SESSION_LOG, "سجل الجلسة", R.drawable.ic_screen),
        ModeItem(Routes.MARKERS, "شكل العلامات", R.drawable.ic_marker),
        ModeItem(Routes.SETTINGS, "الإعدادات", R.drawable.ic_tune)
    )

    @Test
    fun screen01Chat() {
        paparazzi.snapshot("01-chat") {
            LevelUpTheme { ChatScreen(modes = modes, onOpen = {}, onClose = {}) }
        }
    }

    @Test
    fun screen02ReadState() {
        paparazzi.snapshot("02-read-state") {
            LevelUpTheme { ReadStateScreen(onClose = {}) }
        }
    }

    @Test
    fun screen03Radar() {
        paparazzi.snapshot("03-radar") {
            LevelUpTheme { RadarScreen(modes = modes, onOpen = {}, onClose = {}) }
        }
    }

    @Test
    fun screen04FloatingWindow() {
        paparazzi.snapshot("04-floating-window") {
            LevelUpTheme { FloatingWindowScreen(modes = modes, onOpen = {}, onClose = {}) }
        }
    }

    @Test
    fun screen05SidePanel() {
        paparazzi.snapshot("05-side-panel") {
            LevelUpTheme { SidePanelScreen(modes = modes, onOpen = {}, onClose = {}) }
        }
    }

    @Test
    fun screen06BottomSheet() {
        paparazzi.snapshot("06-bottom-sheet") {
            LevelUpTheme { BottomSheetScreen(modes = modes, onOpen = {}, onClose = {}) }
        }
    }

    @Test
    fun screen07SessionLog() {
        paparazzi.snapshot("07-session-log") {
            LevelUpTheme { SessionLogScreen(onClose = {}) }
        }
    }

    @Test
    fun screen08Settings() {
        paparazzi.snapshot("08-settings") {
            LevelUpTheme { SettingsScreen(onClose = {}) }
        }
    }

    @Test
    fun screen09Markers() {
        paparazzi.snapshot("09-markers") {
            LevelUpTheme { MarkersScreen(onClose = {}) }
        }
    }

    @Test
    fun screen11VoiceMode() {
        paparazzi.snapshot("11-voice-mode") {
            LevelUpTheme { VoiceModeScreen(onClose = {}) }
        }
    }

    @Test
    fun screen10Permissions() {
        paparazzi.snapshot("10-permissions") {
            LevelUpTheme { PermissionsScreen() }
        }
    }
}
