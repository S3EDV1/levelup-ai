package ai.levelup.app.ui.screens.chat

import ai.levelup.app.R
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpChip
import ai.levelup.app.ui.components.LevelUpComposer
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.LiveStatus
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.components.StepsCard
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.dp

/** Screen 1: the main chat. */
@Composable
fun ChatScreen(
    modes: List<ModeItem>,
    onOpen: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var input by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(132.dp)
        ) {
            CaptureBackdrop()
            LevelUpHeader(
                title = stringResource(R.string.brand_wordmark),
                onClose = onClose,
                mode = stringResource(R.string.mode_assistant),
                modeIcon = R.drawable.ic_chat,
                modes = modes,
                onModeSelected = { onOpen(it.key) },
                wordmark = true
            )
        }

        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(topStart = Radii.sheet, topEnd = Radii.sheet))
                .background(GraphiteContainerLow)
                .padding(horizontal = Spacing.l)
        ) {
            Spacer(Modifier.height(Spacing.l))
            LiveStatus(
                text = stringResource(R.string.chat_status_live),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.m))

            AssistantBubble()
            Spacer(Modifier.height(Spacing.m))
            SuggestionRow(onPick = { input = it })
            Spacer(Modifier.height(Spacing.l))
            StepsCard(
                label = stringResource(R.string.chat_steps_label),
                title = stringResource(R.string.chat_steps_title),
                steps = listOf(
                    stringResource(R.string.chat_step_1),
                    stringResource(R.string.chat_step_2),
                    stringResource(R.string.chat_step_3)
                )
            )
            Spacer(Modifier.weight(1f))
            GuidanceCaption(text = stringResource(R.string.guidance_caption))
            Spacer(Modifier.height(Spacing.s))
            LevelUpComposer(
                value = input,
                onValueChange = { input = it },
                placeholder = stringResource(R.string.composer_placeholder),
                onVoice = {},
                onSend = { input = "" }
            )
            Spacer(Modifier.height(Spacing.l))
        }
    }
}

@Composable
private fun AssistantBubble() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Surface(
            color = GraphiteCard,
            shape = RoundedCornerShape(
                topStart = Radii.bubbleTail,
                topEnd = Radii.bubble,
                bottomStart = Radii.bubble,
                bottomEnd = Radii.bubble
            ),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Text(
                text = stringResource(R.string.chat_greeting),
                style = MaterialTheme.typography.bodyMedium,
                color = OnGraphite,
                modifier = Modifier.padding(horizontal = Spacing.l, vertical = Spacing.m)
            )
        }
    }
}

@Composable
private fun SuggestionRow(onPick: (String) -> Unit) {
    val suggestions = listOf(
        stringResource(R.string.chat_chip_quick),
        stringResource(R.string.chat_chip_steps),
        stringResource(R.string.chat_chip_explain)
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(Spacing.s)
    ) {
        suggestions.forEach { suggestion ->
            LevelUpChip(text = suggestion, onClick = { onPick(suggestion) })
        }
    }
}
