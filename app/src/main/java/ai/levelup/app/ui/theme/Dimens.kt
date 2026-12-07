package ai.levelup.app.ui.theme

import androidx.compose.ui.unit.dp

/** 8dp grid. Every gap is a multiple of 4, the rhythm is 8. */
object Spacing {
    val xxs = 2.dp
    val xs = 4.dp
    val s = 8.dp
    val m = 12.dp
    val l = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
}

object Sizes {
    /** Every control clears 44dp; the top-bar controls sit inside a 48dp target. */
    val minTarget = 44.dp
    val topBarTarget = 48.dp
    val topBarVisual = 44.dp

    val sheetHandleWidth = 32.dp
    val sheetHandleHeight = 4.dp
    val composerHeight = 56.dp
    val fieldHeight = 52.dp
    val actionHeight = 52.dp
    val navBarHeight = 64.dp
    val liveDot = 7.dp
    val icon = 20.dp
    val iconSmall = 16.dp
    val marker = 64.dp
    val edge = 3.dp
}

object Radii {
    val sheet = 22.dp
    val panel = 20.dp
    val card = 16.dp
    val control = 14.dp
    val bubble = 18.dp
    val bubbleTail = 6.dp
    val pill = 100.dp
}
