package ai.levelup.app.ui.screens.modes

import ai.levelup.app.R
import ai.levelup.app.ui.components.AnswerCard
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpChip
import ai.levelup.app.ui.components.LevelUpComposer
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.LiveRow
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.components.SheetHandle
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Screen 6: the bottom sheet, the chat pulled up from the bottom edge. */
@Composable
fun BottomSheetScreen(
    modes: List<ModeItem>,
    onOpen: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var input by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        CaptureBackdrop()

        Column(Modifier.fillMaxSize()) {
            LevelUpHeader(
                title = "",
                onClose = onClose,
                mode = stringResource(R.string.mode_bottom_sheet),
                modeIcon = R.drawable.ic_sheet,
                modes = modes,
                onModeSelected = { onOpen(it.key) },
                wordmark = true
            )
            Spacer(Modifier.weight(1f))

            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = Radii.sheet, topEnd = Radii.sheet))
                    .background(GraphiteContainerLow)
                    .padding(horizontal = Spacing.l)
            ) {
                SheetHandle(Modifier.fillMaxWidth())
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                    Box(
                        Modifier
                            .clip(RoundedCornerShape(Radii.bubble))
                            .background(GraphiteCard)
                            .padding(horizontal = Spacing.l, vertical = Spacing.m)
                    ) {
                        Text(
                            text = stringResource(R.string.user_question),
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnGraphite
                        )
                    }
                }
                Spacer(Modifier.height(Spacing.m))
                AnswerCard(
                    label = stringResource(R.string.card_step),
                    body = stringResource(R.string.sheet_step_body)
                )
                Spacer(Modifier.height(Spacing.m))
                LiveRow(text = stringResource(R.string.live_read))
                Spacer(Modifier.height(Spacing.xs))
                Text(
                    text = stringResource(R.string.sheet_live_line),
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnGraphite,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(Spacing.m))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.s, Alignment.Start)
                ) {
                    LevelUpChip(text = stringResource(R.string.chat_chip_steps), onClick = {})
                    LevelUpChip(text = stringResource(R.string.chip_why), onClick = {})
                }
                Spacer(Modifier.height(Spacing.m))
                GuidanceCaption(text = stringResource(R.string.guidance_caption))
                Spacer(Modifier.height(Spacing.s))
                LevelUpComposer(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = stringResource(R.string.composer_placeholder),
                    onVoice = {},
                    voiceFirst = true
                )
                Spacer(Modifier.height(Spacing.l))
            }
        }

    }
}
