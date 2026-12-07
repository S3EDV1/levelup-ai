package ai.levelup.app.ui.screens.markers

import ai.levelup.app.R
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.LevelUpCard
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.PrimaryButton
import ai.levelup.app.ui.components.Segmented
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Screen 9: what a marker looks like on the frame, and how much detail it carries. */
@Composable
fun MarkersScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var detail by remember { mutableStateOf(1) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        CaptureBackdrop()
        MarkerLayer()

        Column(Modifier.fillMaxSize()) {
            LevelUpHeader(
                title = stringResource(R.string.markers_title),
                onClose = onClose
            )
            Spacer(Modifier.weight(1f))

            Column(Modifier.padding(horizontal = Spacing.l)) {
                LevelUpCard {
                    Column(Modifier.padding(Spacing.l)) {
                        Text(
                            text = stringResource(R.string.markers_card_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = OnGraphite,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(Spacing.s))
                        Text(
                            text = stringResource(R.string.guidance_caption),
                            style = MaterialTheme.typography.labelMedium,
                            color = ai.levelup.app.ui.theme.OnGraphiteFaint,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(Spacing.l))
                        Segmented(
                            options = listOf(
                                stringResource(R.string.settings_detail_brief),
                                stringResource(R.string.settings_detail_full)
                            ),
                            selected = detail,
                            onSelect = { detail = it },
                            modifier = Modifier.fillMaxWidth(),
                            fillWidth = true
                        )
                        Spacer(Modifier.height(Spacing.l))
                        PrimaryButton(
                            text = stringResource(R.string.action_done),
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Spacer(Modifier.height(Spacing.l))
            }
        }

        // The label the marker carries.
        Box(
            Modifier
                .align(Alignment.Center)
                .offset(y = (-120).dp)
                .clip(RoundedCornerShape(Radii.pill))
                .background(GraphiteBase.copy(alpha = 0.85f))
                .border(1.dp, GraphiteOutlineVariant, RoundedCornerShape(Radii.pill))
                .padding(horizontal = Spacing.m, vertical = Spacing.s)
        ) {
            Text(
                text = stringResource(R.string.markers_label),
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphite
            )
        }
    }
}

/** Two rings, each with its dot, the way a marker reads on the frame. */
@Composable
private fun MarkerLayer() {
    Canvas(Modifier.fillMaxSize()) {
        val big = Offset(size.width * 0.30f, size.height * 0.40f)
        val small = Offset(size.width * 0.52f, size.height * 0.46f)

        drawCircle(LiveGreen, radius = 46f, center = big, style = Stroke(width = 3f))
        drawCircle(LiveGreen, radius = 12f, center = big)
        drawCircle(LiveGreen, radius = 26f, center = small, style = Stroke(width = 3f))
        drawCircle(LiveGreen, radius = 8f, center = small)
    }
}
