package ai.levelup.app.ui.components

import ai.levelup.app.ui.theme.LiveGreen
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

/**
 * A dot and a word. The dot carries the live green because it is a non-text
 * element; the word never does, because bright green on a whole label reads as a
 * link and pulls the eye off the content.
 */
@Composable
fun LiveStatus(
    text: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(Sizes.liveDot)
                .clip(CircleShape)
                .background(LiveGreen)
        )
        Spacer(Modifier.width(Spacing.s))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = OnGraphiteMuted
        )
    }
}
