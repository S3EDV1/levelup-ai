package ai.levelup.app.navigation

import ai.levelup.app.R
import ai.levelup.app.data.EncryptedLiveCredentialStore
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/**
 * The mode menu: the one control that moves between screens.
 *
 * It lists the four floating modes, then the log and what hangs off it. The chat is
 * the root, and the first-run permissions screen is where a fresh install lands.
 */
@Composable
fun levelUpModes(): List<ModeItem> = listOf(
    ModeItem(Routes.CHAT, stringResource(R.string.mode_assistant), R.drawable.ic_chat),
    ModeItem(Routes.RADAR, stringResource(R.string.mode_radar), R.drawable.ic_radar),
    ModeItem(Routes.FLOATING_WINDOW, stringResource(R.string.mode_floating), R.drawable.ic_window),
    ModeItem(Routes.SIDE_PANEL, stringResource(R.string.mode_side_panel), R.drawable.ic_panel),
    ModeItem(Routes.BOTTOM_SHEET, stringResource(R.string.mode_bottom_sheet), R.drawable.ic_sheet),
    ModeItem(Routes.READ_STATE, stringResource(R.string.read_state_title), R.drawable.ic_screen),
    ModeItem(Routes.SESSION_LOG, stringResource(R.string.log_title), R.drawable.ic_screen),
    ModeItem(Routes.MARKERS, stringResource(R.string.markers_title), R.drawable.ic_marker),
    ModeItem(Routes.SETTINGS, stringResource(R.string.settings_title), R.drawable.ic_tune),
    ModeItem(Routes.VOICE, stringResource(R.string.voice_title), R.drawable.ic_mic)
)

/**
 * One continuous flow, in the order the screens were designed:
 *
 * permissions on first run, then the chat, the four modes off the chat, the log,
 * then settings and the two screens that hang off settings.
 *
 * The mode chip changes mode from any screen that wears one; the dismiss control
 * always comes back to the chat.
 */
@Composable
fun LevelUpApp() {
    val navController = rememberNavController()
    val modes = levelUpModes()
    // The one store the app runs on: encrypted on disk, not in memory.
    val context = LocalContext.current
    val credential = remember(context) { EncryptedLiveCredentialStore(context) }

    NavHost(
        navController = navController,
        startDestination = Routes.PERMISSIONS
    ) {
        composable(Routes.PERMISSIONS) {
            PermissionsScreen(
                onStart = { navController.finishOnboarding() },
                onSkip = { navController.finishOnboarding() }
            )
        }
        composable(Routes.CHAT) {
            ChatScreen(
                modes = modes,
                onOpen = navController::open,
                onClose = {}
            )
        }
        composable(Routes.RADAR) {
            RadarScreen(
                modes = modes,
                onOpen = navController::open,
                onClose = { navController.toChat() }
            )
        }
        composable(Routes.FLOATING_WINDOW) {
            FloatingWindowScreen(
                modes = modes,
                onOpen = navController::open,
                onClose = { navController.toChat() }
            )
        }
        composable(Routes.SIDE_PANEL) {
            SidePanelScreen(
                modes = modes,
                onOpen = navController::open,
                onClose = { navController.toChat() }
            )
        }
        composable(Routes.BOTTOM_SHEET) {
            BottomSheetScreen(
                modes = modes,
                onOpen = navController::open,
                onClose = { navController.toChat() }
            )
        }
        composable(Routes.SESSION_LOG) {
            SessionLogScreen(onClose = { navController.toChat() })
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(onClose = navController::back, credential = credential)
        }
        composable(Routes.MARKERS) {
            MarkersScreen(onClose = navController::back)
        }
        composable(Routes.VOICE) {
            VoiceModeScreen(onClose = { navController.toChat() })
        }
        composable(Routes.READ_STATE) {
            ReadStateScreen(onClose = navController::back)
        }
    }
}

private fun NavHostController.open(route: String) {
    if (currentDestination?.route != route) {
        navigate(route) { launchSingleTop = true }
    }
}

/** Back to the chat, dropping whatever mode stack was opened over it. */
private fun NavHostController.toChat() {
    navigate(Routes.CHAT) {
        popUpTo(Routes.CHAT) { inclusive = false }
        launchSingleTop = true
    }
}

/** The first-run screen is not something to come back to. */
private fun NavHostController.finishOnboarding() {
    navigate(Routes.CHAT) {
        popUpTo(Routes.PERMISSIONS) { inclusive = true }
    }
}

private fun NavHostController.back() {
    if (previousBackStackEntry != null) {
        popBackStack()
    } else {
        toChat()
    }
}
