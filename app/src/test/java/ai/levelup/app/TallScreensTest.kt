package ai.levelup.app

import ai.levelup.app.ui.screens.settings.SettingsScreen
import ai.levelup.app.ui.theme.LevelUpTheme
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import org.junit.Rule
import org.junit.Test

/**
 * Settings on a screen tall enough to hold the whole column. The phone-sized render
 * shows the top of a scrolling list; this one shows the end of it, so the about
 * block and the clear-chats card are visibly there and not cut off by the layout.
 */
class TallScreensTest {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_6.copy(softButtons = false, screenHeight = 2000),
        theme = "android:Theme.Material.NoActionBar",
        showSystemUi = false
    )

    @Test
    fun settingsToTheEnd() {
        paparazzi.snapshot("08-settings-full") {
            LevelUpTheme { SettingsScreen(onClose = {}) }
        }
    }
}
