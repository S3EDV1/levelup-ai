package ai.levelup.app.ui.screens.modes

import ai.levelup.app.R
import ai.levelup.app.ui.components.CaptureBackdrop
import ai.levelup.app.ui.components.CloseControl
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.LevelUpChip
import ai.levelup.app.ui.components.LevelUpComposer
import ai.levelup.app.ui.components.ModeChip
import ai.levelup.app.ui.components.ModeItem
import ai.levelup.app.ui.components.SheetHandle
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Screen 4: the floating window, a movable panel over a sharp game frame. */
@Composable
fun FloatingWindowScreen(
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

        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = Spacing.s)
        ) {
            // The panel sits a little below the top bar rather than hugging it, so
            // the frame reads as the screen and the panel as a thing on top of it.
            Spacer(Modifier.weight(1f))

            val shape = RoundedCornerShape(Radii.panel)
            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(GraphiteContainerLow.copy(alpha = 0.97f))
                    .border(1.dp, GraphiteOutlineVariant, shape)
                    .padding(horizontal = Spacing.l, vertical = Spacing.m)
            ) {
                SheetHandle(Modifier.fillMaxWidth())

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CloseControl(onClose = onClose)
                    Box(
                        modifier = Modifier
                            .size(Sizes.topBarTarget)
                            .clip(CircleShape)
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_minus),
                            contentDescription = stringResource(R.string.action_minimize),
                            tint = OnGraphiteMuted,
                            modifier = Modifier.size(Sizes.iconSmall)
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    ModeChip(
                        label = stringResource(R.string.mode_floating),
                        icon = R.drawable.ic_window,
                        items = modes,
                        onSelected = { onOpen(it.key) }
                    )
                }

                Spacer(Modifier.height(Spacing.s))
                Text(
                    text = stringResource(R.string.floating_message),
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
                    LevelUpChip(text = stringResource(R.string.chip_explain_again), onClick = {})
                    LevelUpChip(text = stringResource(R.string.chat_chip_steps), onClick = {})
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
                Spacer(Modifier.height(Spacing.xs))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                    Icon(
                        painter = painterResource(R.drawable.ic_grip),
                        contentDescription = null,
                        tint = OnGraphiteMuted,
                        modifier = Modifier.size(Sizes.iconSmall)
                    )
                }
            }

            Spacer(Modifier.weight(1.15f))

            // The radar's edge button, still reachable while the window is open.
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .size(56.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(GraphiteContainerLow.copy(alpha = 0.92f))
                    .border(1.dp, GraphiteOutlineVariant, RoundedCornerShape(18.dp))
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_gamepad),
                    contentDescription = stringResource(R.string.mode_radar),
                    tint = OnGraphite,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(Modifier.height(Spacing.xl))
        }
    }
}
