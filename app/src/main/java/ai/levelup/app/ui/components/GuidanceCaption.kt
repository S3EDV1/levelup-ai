package ai.levelup.app.ui.components

import ai.levelup.app.ui.theme.OnGraphiteFaint
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * "إرشاد فقط — أنت من تتحكم". It sits inside the container, directly above the
 * bottom action area, on every screen that has one. It is the product promise.
 */
@Composable
fun GuidanceCaption(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = OnGraphiteFaint,
        textAlign = TextAlign.Start,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
    )
}
