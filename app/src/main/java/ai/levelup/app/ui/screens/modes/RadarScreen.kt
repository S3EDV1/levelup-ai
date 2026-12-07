package ai.levelup.app.ui.screens.modes

import ai.levelup.app.R
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpCard
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.LiveRow
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.components.PrimaryButton
import ai.levelup.app.ui.components.TonalButton
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Screen 3: the radar mode. One sharp circle over a blurred field. */
@Composable
fun RadarScreen(
    modes: List<ModeItem>,
    onOpen: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        CaptureBackdrop()
        Spotlight()

        Column(Modifier.fillMaxSize()) {
            LevelUpHeader(
                title = stringResource(R.string.brand_wordmark),
                onClose = onClose,
                mode = stringResource(R.string.mode_radar),
                modeIcon = R.drawable.ic_radar,
                modes = modes,
                onModeSelected = { onOpen(it.key) },
                wordmark = true
            )
        }

        // The read-out sits on the frame's bottom edge and never runs off it.
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = Spacing.l)
                .padding(bottom = Spacing.l)
        ) {
            GuidanceCaption(text = stringResource(R.string.guidance_caption))
            Spacer(Modifier.height(Spacing.s))
            LevelUpCard {
                Column(Modifier.padding(Spacing.l)) {
                    LiveRow(text = stringResource(R.string.live_read))
                    Spacer(Modifier.height(Spacing.s))
                    Text(
                        text = stringResource(R.string.radar_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = OnGraphite,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(Spacing.xs))
                    Text(
                        text = stringResource(R.string.radar_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnGraphiteMuted,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(Spacing.l))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.s)
                    ) {
                        PrimaryButton(
                            text = stringResource(R.string.radar_pin),
                            onClick = {},
                            modifier = Modifier.weight(1f)
                        )
                        TonalButton(
                            text = stringResource(R.string.radar_stop),
                            onClick = {},
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        MarkerLabels()
    }
}

/** The spotlight: everything outside the circle drops into the dark. */
@Composable
private fun Spotlight() {
    Canvas(Modifier.fillMaxSize()) {
        val radius = size.width * 0.44f
        val center = Offset(size.width * 0.5f, size.height * 0.44f)
        drawCircle(
            brush = Brush.radialGradient(
                colorStops = arrayOf(
                    0.0f to Color.Transparent,
                    0.78f to Color.Transparent,
                    0.86f to Color(0xE6101014),
                    1.0f to Color(0xFF101014)
                ),
                center = center,
                radius = radius * 2.4f
            ),
            radius = radius * 2.4f,
            center = center
        )
        drawCircle(
            color = LiveGreen,
            radius = radius,
            center = center,
            style = Stroke(width = 3f)
        )
        // The sweep.
        drawArc(
            color = Color(0x332ECC71),
            startAngle = -35f,
            sweepAngle = 70f,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2)
        )
    }
}

@Composable
private fun MarkerLabels() {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val labelShape = RoundedCornerShape(Radii.pill)
        Box(
            Modifier
                .offset(x = maxWidth * 0.55f, y = maxHeight * 0.24f)
                .clip(labelShape)
                .background(GraphiteBase.copy(alpha = 0.85f))
                .border(1.dp, Color(0xFF34393E), labelShape)
                .padding(horizontal = Spacing.m, vertical = Spacing.s)
        ) {
            Text(
                text = stringResource(R.string.radar_zone),
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphite
            )
        }
        Box(
            Modifier
                .offset(x = maxWidth * 0.06f, y = maxHeight * 0.50f)
                .clip(labelShape)
                .background(GraphiteBase.copy(alpha = 0.85f))
                .border(1.dp, Color(0xFF34393E), labelShape)
                .padding(horizontal = Spacing.m, vertical = Spacing.s)
        ) {
            Text(
                text = stringResource(R.string.radar_pickup),
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphite
            )
        }
    }
}
