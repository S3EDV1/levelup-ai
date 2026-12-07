package ai.levelup.app.ui.screens.permissions

import ai.levelup.app.R
import ai.levelup.app.ui.components.AllowPill
import ai.levelup.app.ui.components.GhostAction
import ai.levelup.app.ui.components.LevelUpCard
import ai.levelup.app.ui.components.PrimaryButton
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.GraphiteCard
import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteFaint
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Sizes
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Screen 10: first-run permissions. Two asks, nothing more. */
@Composable
fun PermissionsScreen(
    modifier: Modifier = Modifier,
    onStart: () -> Unit = {},
    onSkip: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
            .statusBarsPadding()
            .padding(horizontal = Spacing.l)
    ) {
        Spacer(Modifier.height(Spacing.xl))
        StepProgress(step = 1, total = 4)
        Spacer(Modifier.height(Spacing.xs))
        Text(
            text = stringResource(R.string.permissions_step),
            style = MaterialTheme.typography.labelMedium,
            color = OnGraphiteFaint,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.weight(1f))

        Text(
            text = stringResource(R.string.permissions_title),
            style = MaterialTheme.typography.headlineMedium,
            color = OnGraphite,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(Spacing.s))
        Text(
            text = stringResource(R.string.permissions_body),
            style = MaterialTheme.typography.bodyMedium,
            color = OnGraphiteMuted,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(Spacing.xl))

        PermissionCard(
            icon = R.drawable.ic_screen,
            title = stringResource(R.string.permissions_screen_title),
            body = stringResource(R.string.permissions_screen_body)
        )
        Spacer(Modifier.height(Spacing.m))
        PermissionCard(
            icon = R.drawable.ic_window,
            title = stringResource(R.string.permissions_overlay_title),
            body = stringResource(R.string.permissions_overlay_body)
        )

        Spacer(Modifier.weight(1f))

        PrimaryButton(
            text = stringResource(R.string.permissions_start),
            onClick = onStart,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(Spacing.s))
        GhostAction(
            text = stringResource(R.string.permissions_later),
            onClick = onSkip,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(Spacing.l))
    }
}

@Composable
private fun StepProgress(step: Int, total: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
    ) {
        repeat(total) { index ->
            Box(
                Modifier
                    .weight(1f)
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(if (index < step) OnGraphite else GraphiteOutlineVariant)
            )
        }
    }
}

@Composable
private fun PermissionCard(
    icon: Int,
    title: String,
    body: String
) {
    LevelUpCard {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.l),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(GraphiteCard),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = OnGraphiteMuted,
                    modifier = Modifier.size(Sizes.icon)
                )
            }
            Spacer(Modifier.width(Spacing.m))
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = OnGraphite,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(Spacing.xxs))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnGraphiteMuted,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.width(Spacing.m))
            AllowPill(text = stringResource(R.string.permissions_allow), onClick = {})
        }
    }
}
