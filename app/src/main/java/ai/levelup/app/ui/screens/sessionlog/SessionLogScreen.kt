package ai.levelup.app.ui.screens.sessionlog

import ai.levelup.app.R
import ai.levelup.app.ui.components.Hairline
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.LiveGreen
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.unit.sp

private data class LogRow(
    val time: String,
    val icon: Int,
    val text: String,
    val live: Boolean = false
)

/** Screen 7: the session log. Times stay in Latin digits; the prose stays Arabic. */
@Composable
fun SessionLogScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rows = listOf(
        LogRow("00:00", R.drawable.ic_screen, stringResource(R.string.log_1)),
        LogRow("00:40", R.drawable.ic_chat, stringResource(R.string.log_2)),
        LogRow("00:50", R.drawable.ic_bulb, stringResource(R.string.log_3)),
        LogRow("01:00", R.drawable.ic_screen, stringResource(R.string.log_4)),
        LogRow("01:20", R.drawable.ic_screen, stringResource(R.string.log_5)),
        LogRow("02:10", R.drawable.ic_chat, stringResource(R.string.log_6)),
        LogRow("02:22", R.drawable.ic_bulb, stringResource(R.string.log_7)),
        LogRow("02:48", R.drawable.ic_screen, stringResource(R.string.log_8)),
        LogRow("03:10", 0, stringResource(R.string.log_9), live = true)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        LevelUpHeader(
            title = stringResource(R.string.log_title),
            onClose = onClose,
            centerTitle = false,
            titleBelow = true
        )

        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.l)
        ) {
            Text(
                text = stringResource(R.string.log_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = OnGraphiteMuted,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.size(Spacing.m))
            rows.forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = Spacing.m),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (row.live) {
                        Box(
                            Modifier
                                .size(Sizes.liveDot)
                                .clip(CircleShape)
                                .background(LiveGreen)
                        )
                    } else {
                        Icon(
                            painter = painterResource(row.icon),
                            contentDescription = null,
                            tint = OnGraphiteFaint,
                            modifier = Modifier.size(Sizes.iconSmall)
                        )
                    }
                    Spacer(Modifier.width(Spacing.m))
                    Text(
                        text = row.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (row.live) LiveGreen else OnGraphite,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(Spacing.m))
                    Text(
                        text = row.time,
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.5.sp),
                        color = OnGraphiteFaint
                    )
                }
                Hairline()
            }
        }
    }
}
