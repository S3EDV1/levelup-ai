package ai.levelup.app

import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteEdge
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.OnPrimaryFill
import ai.levelup.app.ui.theme.PrimaryFill
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import ai.levelup.app.ui.theme.WarningLabel
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/**
 * The palette and the sizes are a locked system, not taste. These tests fail if a
 * token drifts, or if a colour is used where its contrast forbids it.
 */
class ThemeTokensTest {

    @Test
    fun graphiteSurfacesAreTheLockedValues() {
        assertEquals(Color(0xFF101014), GraphiteBase)
        assertEquals(Color(0xFF222528), GraphiteCard)
        assertEquals(Color(0xFF34393E), GraphiteOutlineVariant)
        assertEquals(Color(0xFF32363B), GraphiteEdge)
    }

    @Test
    fun greenIsSplitIntoALiveMarkAndAForwardFill() {
        assertEquals(Color(0xFF2ECC71), LiveGreen)
        assertEquals(Color(0xFF1B7A43), PrimaryFill)
        assertNotEquals("live green and the forward fill are two different jobs", LiveGreen, PrimaryFill)
    }

    @Test
    fun warningIsALabelColourNotAFill() {
        assertEquals(Color(0xFFE66E77), WarningLabel)
    }

    @Test
    fun liveGreenClearsBodyTextContrastOnGraphite() {
        assertTrue(contrast(LiveGreen, GraphiteBase) >= 7.0)
    }

    @Test
    fun theForwardFillCarriesItsOwnLabel() {
        assertTrue(contrast(OnPrimaryFill, PrimaryFill) >= 4.5)
    }

    @Test
    fun theForwardFillIsTooWeakForTextOnGraphite() {
        // The reason the fill is never used as a label colour.
        assertTrue(contrast(PrimaryFill, GraphiteBase) < 4.5)
    }

    @Test
    fun textTokensClearBodyTextContrast() {
        assertTrue(contrast(OnGraphite, GraphiteCard) >= 7.0)
        assertTrue(contrast(OnGraphiteMuted, GraphiteCard) >= 4.5)
    }

    @Test
    fun everyControlClearsTheMinimumTarget() {
        assertTrue(Sizes.minTarget >= 44.dp)
        assertTrue(Sizes.topBarVisual >= 44.dp)
        assertTrue(Sizes.topBarTarget >= 48.dp)
        assertTrue("the top-bar target must contain the visual", Sizes.topBarTarget >= Sizes.topBarVisual)
    }

    @Test
    fun theSpacingGridIsAFourPointGrid() {
        val gaps = listOf(Spacing.xs, Spacing.s, Spacing.m, Spacing.l, Spacing.xl, Spacing.xxl)
        gaps.forEach { gap ->
            assertEquals("$gap is off the 4dp grid", 0f, gap.value % 4f, 0.001f)
        }
        // The rhythm is 8: the small step is 8, not 4.
        assertEquals(8f, Spacing.s.value, 0.001f)
    }

    private fun contrast(a: Color, b: Color): Double {
        val la = luminance(a)
        val lb = luminance(b)
        return (max(la, lb) + 0.05) / (min(la, lb) + 0.05)
    }

    private fun luminance(c: Color): Double {
        fun channel(v: Float): Double {
            val s = v.toDouble()
            return if (s <= 0.03928) s / 12.92 else ((s + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(c.red) + 0.7152 * channel(c.green) + 0.0722 * channel(c.blue)
    }
}
