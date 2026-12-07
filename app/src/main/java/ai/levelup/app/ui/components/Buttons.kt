package ai.levelup.app.ui.components

import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.OnPrimaryFill
import ai.levelup.app.ui.theme.PrimaryFill
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import ai.levelup.app.ui.theme.WarningContainer
import ai.levelup.app.ui.theme.WarningLabel
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/*
 * One forward action per screen, and it is the only filled thing on it.
 * Stop, pause and cancel are tonal. Delete is a dark red container with a red
 * label, never a filled primary.
 */

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .heightIn(min = Sizes.actionHeight)
            .clip(RoundedCornerShape(Radii.pill))
            .background(PrimaryFill)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.l),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = OnPrimaryFill
        )
    }
}

@Composable
fun TonalButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(Radii.pill)
    Box(
        modifier = modifier
            .heightIn(min = Sizes.actionHeight)
            .clip(shape)
            .background(GraphiteCard.copy(alpha = 0.55f))
            .border(1.dp, GraphiteOutlineVariant, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.l),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = OnGraphite
        )
    }
}

@Composable
fun DangerButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(Radii.pill)
    Box(
        modifier = modifier
            .heightIn(min = Sizes.actionHeight)
            .clip(shape)
            .background(WarningContainer)
            .border(1.dp, WarningLabel.copy(alpha = 0.55f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.l),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = WarningLabel
        )
    }
}

/** A bare text action: "مسح الجلسة", "مش دلوقتي". */
@Composable
fun GhostAction(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = OnGraphiteMuted
) {
    Box(
        modifier = modifier
            .heightIn(min = Sizes.minTarget)
            .clip(RoundedCornerShape(Radii.control))
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.m),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = tint
        )
    }
}

/** The small outline pill inside a permission card. */
@Composable
fun AllowPill(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(Radii.pill)
    Box(
        modifier = modifier
            .heightIn(min = Sizes.minTarget)
            .clip(shape)
            .border(1.dp, GraphiteOutlineVariant, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.l),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = OnGraphite
        )
    }
}
