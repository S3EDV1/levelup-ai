package ai.levelup.app.ui.screens.modes

import ai.levelup.app.R
import ai.levelup.app.ui.components.AnswerCard
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.CloseControl
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpComposer
import ai.levelup.app.ui.components.ModeChip
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

/** Screen 5: the side panel, conversation on the start edge, game still visible. */
@Composable
fun SidePanelScreen(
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

        Row(Modifier.fillMaxSize()) {
            val shape = RoundedCornerShape(
                topStart = Radii.panel,
                bottomStart = Radii.panel,
                topEnd = 0.dp,
                bottomEnd = 0.dp
            )
            Column(
                Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.84f)
                    .clip(shape)
                    .background(GraphiteContainerLow.copy(alpha = 0.97f))
                    .border(1.dp, GraphiteOutlineVariant, shape)
                    .statusBarsPadding()
                    .padding(horizontal = Spacing.l, vertical = Spacing.s)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CloseControl(onClose = onClose)
                    Spacer(Modifier.weight(1f))
                    ModeChip(
                        label = stringResource(R.string.mode_side_panel),
                        icon = R.drawable.ic_panel,
                        items = modes,
                        onSelected = { onOpen(it.key) }
                    )
                }

                Column(
                    Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(Spacing.m))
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
                        label = stringResource(R.string.card_summary),
                        body = stringResource(R.string.card_summary_body)
                    )
                    Spacer(Modifier.height(Spacing.s))
                    AnswerCard(
                        label = stringResource(R.string.card_answer),
                        body = stringResource(R.string.card_answer_body)
                    )
                    Spacer(Modifier.height(Spacing.s))
                    AnswerCard(
                        label = stringResource(R.string.card_step),
                        body = stringResource(R.string.card_step_body)
                    )
                    Spacer(Modifier.height(Spacing.s))
                    AnswerCard(
                        label = stringResource(R.string.card_warning),
                        body = stringResource(R.string.card_warning_body),
                        warning = true
                    )
                    Spacer(Modifier.height(Spacing.m))
                }

                GuidanceCaption(text = stringResource(R.string.guidance_caption))
                Spacer(Modifier.height(Spacing.s))
                LevelUpComposer(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = stringResource(R.string.composer_placeholder),
                    onVoice = {},
                    voiceFirst = true
                )
                Spacer(Modifier.height(Spacing.s))
            }

            Box(Modifier.weight(1f))
        }
    }
}
