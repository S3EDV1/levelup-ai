package ai.levelup.app.ui.components

import ai.levelup.app.R
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteEdge
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteFaint
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.OnPrimaryFill
import ai.levelup.app.ui.theme.PrimaryFill
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/**
 * The composer.
 *
 * Text-first screens show field, mic, send. Voice-first screens (the four modes)
 * show field and mic only, and the mic carries the fill because it is then the
 * forward action on that screen.
 */
@Composable
fun LevelUpComposer(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    onVoice: () -> Unit,
    modifier: Modifier = Modifier,
    voiceFirst: Boolean = false,
    onSend: () -> Unit = {}
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.s)
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .heightIn(min = Sizes.fieldHeight)
                .clip(RoundedCornerShape(Radii.pill))
                .background(GraphiteCard)
                .border(1.dp, GraphiteEdge, RoundedCornerShape(Radii.pill))
                .padding(horizontal = Spacing.l),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = MaterialTheme.typography.bodyMedium.copy(color = OnGraphite),
                cursorBrush = SolidColor(OnGraphite),
                maxLines = 3,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = Spacing.m),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = MaterialTheme.typography.bodyMedium,
                                color = OnGraphiteFaint
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }

        CircleControl(
            icon = R.drawable.ic_mic,
            description = stringResource(R.string.action_voice),
            filled = voiceFirst,
            onClick = onVoice
        )

        if (!voiceFirst) {
            CircleControl(
                icon = R.drawable.ic_send,
                description = stringResource(R.string.action_send),
                filled = true,
                onClick = onSend
            )
        }
    }
}

@Composable
fun CircleControl(
    icon: Int,
    description: String,
    filled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = CircleShape
    Box(
        modifier = modifier
            .size(Sizes.fieldHeight)
            .clip(shape)
            .background(if (filled) PrimaryFill else GraphiteCard)
            .border(1.dp, if (filled) Color.Transparent else GraphiteOutlineVariant, shape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = description,
            tint = if (filled) OnPrimaryFill else OnGraphiteMuted,
            modifier = Modifier.size(Sizes.icon)
        )
    }
}
