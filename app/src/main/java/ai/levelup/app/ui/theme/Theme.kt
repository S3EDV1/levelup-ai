package ai.levelup.app.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.view.WindowCompat

/*
 * Roles, not raw colours, everywhere above this file. The green split matters:
 * primary is the button fill, secondary is the live signal, and nothing else
 * reaches for either one directly.
 */
private val LevelUpColorScheme = darkColorScheme(
    primary = PrimaryFill,
    onPrimary = OnPrimaryFill,
    primaryContainer = GraphiteCard,
    onPrimaryContainer = OnGraphite,
    secondary = LiveGreen,
    onSecondary = GraphiteBase,
    secondaryContainer = GraphiteCard,
    onSecondaryContainer = OnGraphite,
    background = GraphiteBase,
    onBackground = OnGraphite,
    surface = GraphiteSurface,
    onSurface = OnGraphite,
    surfaceVariant = GraphiteCard,
    onSurfaceVariant = OnGraphiteMuted,
    surfaceContainerLowest = GraphiteBase,
    surfaceContainerLow = GraphiteContainerLow,
    surfaceContainer = GraphiteSurface,
    surfaceContainerHigh = GraphiteCard,
    surfaceContainerHighest = GraphiteCard,
    outline = OnGraphiteFaint,
    outlineVariant = GraphiteOutlineVariant,
    error = ErrorRed,
    onError = GraphiteBase
)

@Composable
fun LevelUpTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            // Not every host is an Activity (previews and screenshot tests are
            // not), so the window lookup is a safe cast, not an assertion.
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            // Dark theme only: the system bar glyphs stay light.
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }

    // Arabic first: this build ships Arabic only, so it runs RTL even on a phone
    // set to another language. When the other four languages land this becomes a
    // per-locale decision instead of a constant.
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = LevelUpColorScheme,
            typography = LevelUpTypography,
            content = content
        )
    }
}
