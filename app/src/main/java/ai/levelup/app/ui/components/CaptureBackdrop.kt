package ai.levelup.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

/**
 * A stand-in for the live capture.
 *
 * At runtime this whole surface is replaced by the user's own screen capture. It
 * is drawn here, not bundled as art, because game footage can never ship as an
 * asset: a night road, a skyline, and the pickup orb the assistant points at.
 */
@Composable
fun CaptureBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                listOf(Color(0xFF0B1622), Color(0xFF16232F), Color(0xFF0D1216))
            )
        )

        // Horizon glow behind the skyline.
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x33FFB37A), Color.Transparent),
                center = Offset(w * 0.5f, h * 0.30f),
                radius = w * 0.55f
            ),
            radius = w * 0.55f,
            center = Offset(w * 0.5f, h * 0.30f)
        )

        // Skyline: fixed blocks, lit windows.
        val blocks = listOf(
            0.02f to 0.20f, 0.10f to 0.14f, 0.17f to 0.26f, 0.26f to 0.18f,
            0.34f to 0.30f, 0.45f to 0.22f, 0.55f to 0.34f, 0.65f to 0.20f,
            0.74f to 0.28f, 0.84f to 0.16f, 0.91f to 0.24f
        )
        blocks.forEachIndexed { index, (x, top) ->
            val left = w * x
            val width = w * 0.09f
            val topY = h * top
            drawRect(
                color = Color(0xFF121A22),
                topLeft = Offset(left, topY),
                size = Size(width, h * 0.42f - topY)
            )
            val rows = 6
            for (r in 0 until rows) {
                if ((r + index) % 3 == 0) continue
                val wy = topY + 10f + r * 22f
                if (wy > h * 0.40f) continue
                drawRect(
                    color = Color(0x55FFD9A0),
                    topLeft = Offset(left + width * 0.25f, wy),
                    size = Size(width * 0.18f, 7f)
                )
                drawRect(
                    color = Color(0x33FFD9A0),
                    topLeft = Offset(left + width * 0.60f, wy),
                    size = Size(width * 0.18f, 7f)
                )
            }
        }

        // Road, in perspective.
        val road = Path().apply {
            moveTo(w * 0.06f, h)
            lineTo(w * 0.44f, h * 0.42f)
            lineTo(w * 0.56f, h * 0.42f)
            lineTo(w * 0.94f, h)
            close()
        }
        drawPath(road, Color(0xFF1A1D20))

        // Dashes down the middle, shrinking with distance.
        var t = 0.06f
        var dash = 0.055f
        while (t < 0.98f) {
            val y1 = h * 0.42f + (h - h * 0.42f) * t
            val y2 = h * 0.42f + (h - h * 0.42f) * (t + dash)
            val cx = w * 0.5f
            val halfTop = 2f + 16f * t
            drawPath(
                Path().apply {
                    moveTo(cx - halfTop, y1)
                    lineTo(cx + halfTop, y1)
                    lineTo(cx + halfTop + 6f, y2)
                    lineTo(cx - halfTop - 6f, y2)
                    close()
                },
                Color(0xCCE8E8E0)
            )
            t += dash * 2.2f
            dash *= 1.25f
        }

        // Edge lines.
        drawPath(
            Path().apply {
                moveTo(w * 0.20f, h)
                lineTo(w * 0.455f, h * 0.42f)
            },
            Color(0x88E8E8E0),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 6f)
        )
        drawPath(
            Path().apply {
                moveTo(w * 0.80f, h)
                lineTo(w * 0.545f, h * 0.42f)
            },
            Color(0x88E8E8E0),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 6f)
        )

        // The pickup orb the assistant keeps pointing at.
        val orb = Offset(w * 0.34f, h * 0.60f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xCC1F6E6B), Color(0x77124444), Color.Transparent),
                center = orb,
                radius = w * 0.13f
            ),
            radius = w * 0.13f,
            center = orb
        )
    }
}
