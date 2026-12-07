package ai.levelup.app.ui.components

import ai.levelup.app.ui.theme.GraphiteOutlineVariant
import ai.levelup.app.ui.theme.Radii
import ai.levelup.app.ui.theme.Sizes
import ai.levelup.app.ui.theme.Spacing
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

/** The grab handle: 32x4, hairline coloured, 12dp above and below. */
@Composable
fun SheetHandle(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Spacing.m),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier
                .size(width = Sizes.sheetHandleWidth, height = Sizes.sheetHandleHeight)
                .clip(RoundedCornerShape(Radii.pill))
                .background(GraphiteOutlineVariant)
        )
    }
}
