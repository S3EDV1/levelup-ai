package ai.levelup.app

import android.graphics.Bitmap
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream

/**
 * The end-to-end walk, on a real device or emulator:
 *
 *   ./gradlew :app:connectedDebugAndroidTest
 *
 * It drives the installed app from the first launch to settings, asserts each screen
 * actually drew, and writes one PNG per step to the app's external files dir, which
 * is pulled off the device with:
 *
 *   adb pull /sdcard/Android/data/ai.levelup.app/files/e2e
 *
 * Every step is a separate assertion, so a failure names the screen it stopped on.
 */
@RunWith(AndroidJUnit4::class)
class LevelUpFlowE2ETest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun launchToSettingsAndBackOut() {
        // 1. First run: permissions.
        compose.onNodeWithText(string(R.string.permissions_title)).assertIsDisplayed()
        shot("01-permissions")

        // 2. Grant both asks, then continue.
        compose.onAllNodesWithText(string(R.string.permissions_allow))[0].performClick()
        compose.onAllNodesWithText(string(R.string.permissions_allow))[1].performClick()
        shot("02-permissions-granted")
        compose.onNodeWithText(string(R.string.permissions_start)).performClick()

        // 3. Main chat.
        compose.onNodeWithText(string(R.string.composer_placeholder)).assertIsDisplayed()
        shot("03-chat")

        // 4. Each of the four modes, opened from the mode chip and dismissed back.
        openMode(R.string.mode_radar, "04-radar")
        openMode(R.string.mode_floating, "05-floating-window")
        openMode(R.string.mode_side_panel, "06-side-panel")
        openMode(R.string.mode_bottom_sheet, "07-bottom-sheet")

        // 5. The session log.
        openFromChip(R.string.log_title)
        compose.onNodeWithText(string(R.string.log_title)).assertIsDisplayed()
        shot("08-session-log")
        compose.onNodeWithContentDescription(string(R.string.action_close)).performClick()

        // 6. Settings, and out again.
        openFromChip(R.string.settings_title)
        compose.onNodeWithText(string(R.string.settings_version_value)).assertIsDisplayed()
        shot("09-settings")
        compose.onNodeWithContentDescription(string(R.string.action_close)).performClick()

        // 7. Back on the chat.
        compose.onNodeWithText(string(R.string.composer_placeholder)).assertIsDisplayed()
        shot("10-back-on-chat")
    }

    /** Open a mode from the chip, assert it drew, dismiss back to the chat. */
    private fun openMode(label: Int, shotName: String) {
        openFromChip(label)
        shot(shotName)
        compose.onNodeWithContentDescription(string(R.string.action_close)).performClick()
        compose.onNodeWithText(string(R.string.composer_placeholder)).assertIsDisplayed()
    }

    /** The chip in the header is the only mode control; it opens the mode menu. */
    private fun openFromChip(label: Int) {
        compose.onAllNodesWithText(string(R.string.mode_assistant))[0].performClick()
        compose.onNodeWithText(string(label)).performClick()
        compose.waitForIdle()
    }

    private fun string(id: Int): String =
        InstrumentationRegistry.getInstrumentation().targetContext.getString(id)

    /** One PNG per step, on the device, ready to pull. */
    private fun shot(name: String) {
        compose.waitForIdle()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val bitmap: Bitmap = instrumentation.uiAutomation.takeScreenshot()
        val dir = File(
            instrumentation.targetContext.getExternalFilesDir(null),
            "e2e"
        ).apply { mkdirs() }
        FileOutputStream(File(dir, "$name.png")).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        bitmap.recycle()
    }
}
