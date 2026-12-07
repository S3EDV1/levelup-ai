package ai.levelup.app.ui.components

import ai.levelup.app.R
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * The header every screen wears.
 *
 * The dismiss control sits at the top right on the title's row, in a 48dp target.
 * The mode chip is the end slot and it is the only mode control on the screen.
 * Screens whose title belongs under the row (the log, settings) pass titleBelow.
 *
 * Over a game frame the header carries a 20-25% top scrim so the title keeps its
 * contrast over bright art.
 */
@Composable
fun LevelUpHeader(
    title: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    mode: String? = null,
    modeIcon: Int = R.drawable.ic_chat,
    modes: List<ModeItem> = emptyList(),
    onModeSelected: (ModeItem) -> Unit = {},
    centerTitle: Boolean = true,
    wordmark: Boolean = false,
    scrim: Boolean = true,
    titleBelow: Boolean = false
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                if (scrim) {
                    Brush.verticalGradient(
                        listOf(GraphiteBase.copy(alpha = 0.78f), Color.Transparent)
                    )
                } else {
                    Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                }
            )
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = Spacing.m, vertical = Spacing.s)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CloseControl(onClose = onClose)

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = Spacing.s),
                    contentAlignment = if (centerTitle) Alignment.Center else Alignment.CenterStart
                ) {
                    if (!titleBelow) {
                        Text(
                            text = title,
                            style = if (wordmark) {
                                MaterialTheme.typography.titleLarge.copy(letterSpacing = 1.5.sp)
                            } else {
                                MaterialTheme.typography.titleLarge
                            },
                            color = OnGraphite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = if (centerTitle) TextAlign.Center else TextAlign.Start
                        )
                    }
                }

                if (mode != null) {
                    ModeChip(
                        label = mode,
                        icon = modeIcon,
                        items = modes,
                        onSelected = onModeSelected
                    )
                } else {
                    Spacer(Modifier.width(Sizes.topBarTarget))
                }
            }

            if (titleBelow) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = OnGraphite,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.padding(start = Spacing.xs, top = Spacing.xs)
                )
            }
        }
    }
}

@Composable
fun CloseControl(onClose: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(Sizes.topBarTarget)
            .clip(CircleShape)
            .clickable(onClick = onClose),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(Sizes.topBarVisual)
                .clip(CircleShape)
                .background(GraphiteCard.copy(alpha = 0.7f))
                .border(1.dp, GraphiteOutlineVariant, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_close),
                contentDescription = stringResource(R.string.action_close),
                tint = OnGraphiteMuted,
                modifier = Modifier.size(Sizes.iconSmall)
            )
        }
    }
}

/** The mode chip: icon, label, chevron. The only way to change mode. */
@Composable
fun ModeChip(
    label: String,
    icon: Int,
    items: List<ModeItem>,
    onSelected: (ModeItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val shape = RoundedCornerShape(Radii.pill)
    Box {
        Box(
            modifier = modifier
                .height(Sizes.topBarTarget)
                .clip(shape)
                .clickable { expanded = true },
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .height(Sizes.topBarVisual)
                    .clip(shape)
                    .background(GraphiteCard.copy(alpha = 0.85f))
                    .border(1.dp, GraphiteOutlineVariant, shape)
                    .padding(horizontal = Spacing.m),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.s)
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = OnGraphiteMuted,
                    modifier = Modifier.size(Sizes.iconSmall)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = OnGraphite,
                    maxLines = 1
                )
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_down),
                    contentDescription = null,
                    tint = OnGraphiteMuted,
                    modifier = Modifier.size(Sizes.iconSmall)
                )
            }
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item.label) },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(item.icon),
                            contentDescription = null,
                            modifier = Modifier.size(Sizes.icon)
                        )
                    },
                    onClick = {
                        expanded = false
                        onSelected(item)
                    }
                )
            }
        }
    }
}

/** One row in the mode menu. */
data class ModeItem(val key: String, val label: String, val icon: Int)
