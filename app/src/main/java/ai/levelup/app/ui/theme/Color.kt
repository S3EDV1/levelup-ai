package ai.levelup.app.ui.theme

import androidx.compose.ui.graphics.Color

/*
 * Locked palette, graphite carbon.
 *
 *   base           #101014  behind everything
 *   containerLow   #17191B  sheets and panels
 *   card/field     #222528  cards, fields, bubbles
 *   outline        #34393E  hairlines between rows
 *   edge           #32363B  the 1px edge on a card
 *
 * Green is split, and the split is a rule:
 *   PrimaryFill #1B7A43  the forward action's fill only. 3.2:1 on graphite, so it
 *                        is never text, an icon colour or an outline label.
 *   LiveGreen   #2ECC71  live marks and the live row only. 8:1 on graphite.
 *
 * Warning #E66E77 is a label colour and an accent edge, never a filled button.
 */
val GraphiteBase = Color(0xFF101014)
val GraphiteContainerLow = Color(0xFF17191B)
val GraphiteSurface = Color(0xFF1B1D1F)
val GraphiteCard = Color(0xFF222528)
val GraphiteOutlineVariant = Color(0xFF34393E)
val GraphiteEdge = Color(0xFF32363B)

val OnGraphite = Color(0xFFF2F4F3)       // 15.3:1 on the card
val OnGraphiteMuted = Color(0xFFB7BDBC)  // 8.9:1
val OnGraphiteFaint = Color(0xFF8E9694)  // 5.6:1

val PrimaryFill = Color(0xFF1B7A43)
val OnPrimaryFill = Color(0xFFF4FBF7)    // 5.1:1 on the fill
val LiveGreen = Color(0xFF2ECC71)

val WarningLabel = Color(0xFFE66E77)
val WarningContainer = Color(0xFF3A1B1F)

val ErrorRed = Color(0xFFFFB4AB)
