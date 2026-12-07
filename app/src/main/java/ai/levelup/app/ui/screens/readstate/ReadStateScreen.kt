package ai.levelup.app.ui.screens.readstate

import ai.levelup.app.R
import ai.levelup.app.ui.components.GhostAction
import ai.levelup.app.ui.components.GuidanceCaption
import ai.levelup.app.ui.components.Hairline
import ai.levelup.app.ui.components.LevelUpCard
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.LiveStatus
import ai.levelup.app.ui.components.SwitchRow
import ai.levelup.app.ui.components.TonalButton
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteFaint
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

/** Screen 2: read state and privacy. */
@Composable
fun ReadStateScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var hideNotifications by remember { mutableStateOf(true) }
    var onDevice by remember { mutableStateOf(true) }
    var readHint by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        LevelUpHeader(
            title = stringResource(R.string.brand_wordmark),
            onClose = onClose,
            wordmark = true,
            scrim = false
        )

        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.l)
        ) {
            Text(
                text = stringResource(R.string.read_state_title),
                style = MaterialTheme.typography.titleLarge,
                color = OnGraphite,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.xs))
            LiveStatus(
                text = stringResource(R.string.read_state_last),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(Spacing.l))

            LevelUpCard {
                Column {
                    PermissionStatusRow()
                    Hairline()
                    SwitchRow(
                        label = stringResource(R.string.read_state_hide_notifications),
                        checked = hideNotifications,
                        onCheckedChange = { hideNotifications = it }
                    )
                    Hairline()
                    SwitchRow(
                        label = stringResource(R.string.read_state_on_device),
                        checked = onDevice,
                        onCheckedChange = { onDevice = it }
                    )
                    Hairline()
                    SwitchRow(
                        label = stringResource(R.string.read_state_hint_dot),
                        checked = readHint,
                        onCheckedChange = { readHint = it }
                    )
                }
            }
            Spacer(Modifier.height(Spacing.m))
            Text(
                text = stringResource(R.string.read_state_footer),
                style = MaterialTheme.typography.labelMedium,
                color = OnGraphiteFaint,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(Modifier.padding(horizontal = Spacing.l)) {
            GuidanceCaption(text = stringResource(R.string.guidance_caption))
            Spacer(Modifier.height(Spacing.s))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.s),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TonalButton(
                    text = stringResource(R.string.read_state_pause),
                    onClick = {},
                    modifier = Modifier.weight(1f)
                )
                GhostAction(text = stringResource(R.string.read_state_clear), onClick = {})
            }
            Spacer(Modifier.height(Spacing.l))
        }
    }
}

@Composable
private fun PermissionStatusRow() {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.l, vertical = Spacing.m)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.read_state_permission),
                style = MaterialTheme.typography.bodyMedium,
                color = OnGraphite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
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
                text = stringResource(R.string.read_state_permission_on),
                style = MaterialTheme.typography.bodyMedium,
                color = LiveGreen,
                maxLines = 1
            )
        }
        Spacer(Modifier.height(Spacing.xs))
        // The way out to the system screen gets its own line, so nothing crowds.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = Sizes.minTarget)
                .clip(RoundedCornerShape(Radii.pill))
                .clickable { }
                .padding(end = Spacing.s),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.read_state_open_settings),
                style = MaterialTheme.typography.labelLarge,
                color = OnGraphiteMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.width(Spacing.xs))
            Icon(
                painter = painterResource(R.drawable.ic_chevron_back),
                contentDescription = null,
                tint = OnGraphiteMuted,
                modifier = Modifier.size(Sizes.iconSmall)
            )
        }
    }
}
