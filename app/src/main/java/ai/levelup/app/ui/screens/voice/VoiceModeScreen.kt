package ai.levelup.app.ui.screens.voice

import ai.levelup.app.R
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.CloseControl
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpChip
import ai.levelup.app.ui.components.SheetHandle
import ai.levelup.app.ui.components.TonalButton
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteFaint
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Voice mode: the full-height sheet the composer's 64dp mic opens.
 *
 * One state on screen at a time. While listening, the waveform is the only green on
 * the screen; the ring holds the state and the label states it once.
 */
@Composable
fun VoiceModeScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        CaptureBackdrop()

        val shape = RoundedCornerShape(topStart = Radii.sheet, topEnd = Radii.sheet)
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxSize(0.92f)
                .clip(shape)
                .background(GraphiteContainerLow)
                .border(1.dp, GraphiteOutlineVariant, shape)
                .padding(horizontal = Spacing.l)
        ) {
            SheetHandle(Modifier.fillMaxWidth())
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CloseControl(onClose = onClose)
                Text(
                    text = stringResource(R.string.voice_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = OnGraphite,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = Spacing.s)
                )
            }

            Spacer(Modifier.weight(0.6f))

            // The listening ring: green, because listening is the live state.
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .size(196.dp)
                    .clip(CircleShape)
                    .background(LiveGreen.copy(alpha = 0.10f))
                    .border(2.dp, LiveGreen, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(LiveGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_mic),
                        contentDescription = stringResource(R.string.voice_listening),
                        tint = GraphiteBase,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(Modifier.height(Spacing.l))
            Text(
                text = stringResource(R.string.voice_elapsed),
                style = MaterialTheme.typography.titleLarge,
                color = OnGraphite,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.xs))
            Text(
                text = stringResource(R.string.voice_listening),
                style = MaterialTheme.typography.bodyMedium,
                color = LiveGreen,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(Spacing.xl))
            Waveform()

            Spacer(Modifier.weight(0.5f))

            // The transcript row: what was heard, editable before it is sent.
            Text(
                text = stringResource(R.string.voice_transcript_label),
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphiteFaint,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.xs))
            Text(
                text = stringResource(R.string.voice_transcript),
                style = MaterialTheme.typography.bodyLarge,
                color = OnGraphite,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.s))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.s, Alignment.Start)) {
                LevelUpChip(text = stringResource(R.string.voice_retry), onClick = {})
                LevelUpChip(text = stringResource(R.string.voice_copy), onClick = {})
            }

            Spacer(Modifier.weight(0.4f))
            GuidanceCaption(text = stringResource(R.string.guidance_caption))
            Spacer(Modifier.height(Spacing.s))
            TonalButton(
                text = stringResource(R.string.voice_stop),
                onClick = onClose,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.l))
        }
    }
}

/** The bars that carry the level. The only green while listening. */
@Composable
private fun Waveform() {
    val heights = listOf(12, 26, 40, 56, 34, 62, 44, 22, 38, 50, 28, 16)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        heights.forEach { h ->
            Box(
                modifier = Modifier
                    .size(width = 4.dp, height = h.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(LiveGreen)
            )
        }
    }
}
