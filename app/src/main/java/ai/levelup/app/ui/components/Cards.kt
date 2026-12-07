package ai.levelup.app.ui.components

import ai.levelup.app.R
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteContainerLow
import ai.levelup.app.ui.theme.GraphiteEdge
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteFaint
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.PrimaryFill
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import ai.levelup.app.ui.theme.WarningLabel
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Hairline(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(GraphiteOutlineVariant.copy(alpha = 0.7f))
    )
}

/** The small muted section label above a group: التطبيق، الصوت، الصلاحيات. */
@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = OnGraphiteFaint,
        textAlign = TextAlign.Start,
        modifier = modifier
            .fillMaxWidth()
            .padding(start = Spacing.l, end = Spacing.l, top = Spacing.l, bottom = Spacing.s)
    )
}

/** A card: #222528 with a 1px #32363B edge. */
@Composable
fun LevelUpCard(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(Radii.card),
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(GraphiteCard)
            .border(1.dp, GraphiteEdge, shape)
    ) {
        content()
    }
}

/** The live row: a green dot and a green label. Nothing else is green text. */
@Composable
fun LiveRow(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.s)
    ) {
        Box(
            Modifier
                .size(Sizes.liveDot)
                .clip(CircleShape)
                .background(LiveGreen)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = LiveGreen
        )
    }
}

/** A status row: label, dot, state. */
@Composable
fun StatusRow(
    label: String,
    state: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.l, vertical = Spacing.m),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = OnGraphite,
            modifier = Modifier.weight(1f)
        )
        Box(
            Modifier
                .size(Sizes.liveDot)
                .clip(CircleShape)
                .background(LiveGreen)
        )
        Spacer(Modifier.width(Spacing.s))
        Text(
            text = state,
            style = MaterialTheme.typography.bodyMedium,
            color = LiveGreen
        )
    }
}

/** An assistant answer card: a muted label, then the line. Warning keeps a red edge. */
@Composable
fun AnswerCard(
    label: String,
    body: String,
    modifier: Modifier = Modifier,
    warning: Boolean = false
) {
    val shape = RoundedCornerShape(Radii.card)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(GraphiteCard)
            .border(1.dp, GraphiteEdge, shape)
    ) {
        if (warning) {
            Box(
                Modifier
                    .width(Sizes.edge)
                    .heightIn(min = 64.dp)
                    .background(WarningLabel)
            )
        }
        Column(
            Modifier
                .weight(1f)
                .padding(horizontal = Spacing.l, vertical = Spacing.m)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (warning) WarningLabel else OnGraphiteFaint,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start
            )
            Spacer(Modifier.height(Spacing.xs))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = OnGraphite,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start
            )
        }
    }
}

/** The "مسار مقترح" card: a label, a title, then numbered steps. */
@Composable
fun StepsCard(
    label: String,
    title: String,
    steps: List<String>,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(Radii.card)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(GraphiteCard)
            .border(1.dp, GraphiteEdge, shape)
            .padding(horizontal = Spacing.l, vertical = Spacing.m)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphiteFaint,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = OnGraphite
            )
        }
        Spacer(Modifier.height(Spacing.m))
        steps.forEachIndexed { index, step ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.m)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(if (index == 0) PrimaryFill else GraphiteOutlineVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = arabicDigit(index + 1),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (index == 0) OnGraphite else OnGraphiteMuted
                    )
                }
                Text(
                    text = step,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (index == 0) OnGraphite else OnGraphiteMuted,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/** Arabic-Indic digits, the only digits in prose in this app. */
fun arabicDigit(value: Int): String {
    val digits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
    return value.toString().map { digits[it - '0'] }.joinToString("")
}

/** A settings row: label on the start, value and chevron on the end. */
@Composable
fun SettingRow(
    label: String,
    value: String? = null,
    onClick: (() -> Unit)? = null,
    showChevron: Boolean = true
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(horizontal = Spacing.l, vertical = Spacing.m),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = OnGraphite,
            modifier = Modifier.weight(1f)
        )
        if (value != null) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = OnGraphiteMuted
            )
        }
        if (showChevron) {
            Spacer(Modifier.width(Spacing.xs))
            // autoMirrored: the glyph points left in RTL, which is "deeper" here.
            Icon(
                painter = painterResource(R.drawable.ic_chevron_back),
                contentDescription = null,
                tint = OnGraphiteFaint,
                modifier = Modifier.size(Sizes.iconSmall)
            )
        }
    }
}

/** A row with a switch. */
@Composable
fun SwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.l, vertical = Spacing.s),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = OnGraphite,
            modifier = Modifier.weight(1f)
        )
        LevelUpSwitch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun LevelUpSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(width = 46.dp, height = 26.dp)
            .clip(RoundedCornerShape(Radii.pill))
            .background(if (checked) PrimaryFill else GraphiteOutlineVariant)
            .clickable { onCheckedChange(!checked) }
            .padding(3.dp)
    ) {
        Box(
            modifier = Modifier
                .align(if (checked) Alignment.CenterStart else Alignment.CenterStart)
                .size(20.dp)
                .clip(CircleShape)
                .background(if (checked) Color.White else OnGraphiteFaint)
        )
    }
}

/** A row with a segmented control on the end. */
@Composable
fun SegmentedRow(
    label: String,
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.l, vertical = Spacing.s),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = OnGraphite,
            modifier = Modifier.weight(1f)
        )
        Segmented(options = options, selected = selected, onSelect = onSelect)
    }
}

@Composable
fun Segmented(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    fillWidth: Boolean = false
) {
    val trackShape = RoundedCornerShape(Radii.pill)
    Row(
        modifier = modifier
            .clip(trackShape)
            .background(GraphiteContainerLow)
            .border(1.dp, GraphiteOutlineVariant, trackShape)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
    ) {
        options.forEachIndexed { index, option ->
            val isSelected = index == selected
            Box(
                modifier = Modifier
                    .then(if (fillWidth) Modifier.weight(1f) else Modifier)
                    .heightIn(min = 34.dp)
                    .clip(trackShape)
                    .background(if (isSelected) GraphiteCard else Color.Transparent)
                    .clickable { onSelect(index) }
                    .padding(horizontal = Spacing.m),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isSelected) OnGraphite else OnGraphiteFaint
                )
            }
        }
    }
}
