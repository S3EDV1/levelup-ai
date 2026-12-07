package ai.levelup.app.ui.screens.settings

import ai.levelup.app.R
import ai.levelup.app.ui.components.DangerButton
import ai.levelup.app.ui.components.Hairline
import ai.levelup.app.ui.components.LevelUpCard
import ai.levelup.app.ui.components.LevelUpHeader
import ai.levelup.app.ui.components.SectionLabel
import ai.levelup.app.ui.components.SegmentedRow
import ai.levelup.app.ui.components.SettingRow
import ai.levelup.app.ui.components.StatusRow
import ai.levelup.app.ui.components.SwitchRow
import ai.levelup.app.ui.components.TonalButton
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.OnGraphite
import ai.levelup.app.ui.theme.OnGraphiteMuted
import ai.levelup.app.ui.theme.Spacing
import ai.levelup.app.ui.theme.WarningLabel
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

/** Screen 8: settings. */
@Composable
fun SettingsScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var sound by remember { mutableStateOf(true) }
    var guideSound by remember { mutableStateOf(true) }
    var haptics by remember { mutableStateOf(false) }
    var markers by remember { mutableStateOf(true) }
    var fontSize by remember { mutableStateOf(1) }
    var detail by remember { mutableStateOf(1) }
    var confirmVisible by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GraphiteBase)
    ) {
        LevelUpHeader(
            title = stringResource(R.string.settings_title),
            onClose = onClose,
            centerTitle = false,
            scrim = false,
            titleBelow = true
        )

        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.l)
        ) {
            SectionLabel(stringResource(R.string.settings_section_app))
            LevelUpCard {
                Column {
                    SettingRow(
                        label = stringResource(R.string.settings_language),
                        value = stringResource(R.string.settings_language_value),
                        onClick = {}
                    )
                    Hairline()
                    SettingRow(
                        label = stringResource(R.string.settings_theme),
                        value = stringResource(R.string.settings_theme_value),
                        onClick = {}
                    )
                    Hairline()
                    SegmentedRow(
                        label = stringResource(R.string.settings_font_size),
                        options = listOf(
                            stringResource(R.string.settings_font_small),
                            stringResource(R.string.settings_font_medium),
                            stringResource(R.string.settings_font_large)
                        ),
                        selected = fontSize,
                        onSelect = { fontSize = it }
                    )
                }
            }

            SectionLabel(stringResource(R.string.settings_section_sound))
            LevelUpCard {
                Column {
                    SwitchRow(
                        label = stringResource(R.string.settings_sound),
                        checked = sound,
                        onCheckedChange = { sound = it }
                    )
                    Hairline()
                    SettingRow(
                        label = stringResource(R.string.settings_reply_voice),
                        value = stringResource(R.string.settings_reply_voice_value),
                        onClick = {}
                    )
                    Hairline()
                    SwitchRow(
                        label = stringResource(R.string.settings_guide_voice),
                        checked = guideSound,
                        onCheckedChange = { guideSound = it }
                    )
                    Hairline()
                    SwitchRow(
                        label = stringResource(R.string.settings_haptics),
                        checked = haptics,
                        onCheckedChange = { haptics = it }
                    )
                }
            }

            SectionLabel(stringResource(R.string.settings_section_markers))
            LevelUpCard {
                Column {
                    SwitchRow(
                        label = stringResource(R.string.settings_show_markers),
                        checked = markers,
                        onCheckedChange = { markers = it }
                    )
                    Hairline()
                    SegmentedRow(
                        label = stringResource(R.string.settings_explain_detail),
                        options = listOf(
                            stringResource(R.string.settings_detail_brief),
                            stringResource(R.string.settings_detail_full)
                        ),
                        selected = detail,
                        onSelect = { detail = it }
                    )
                    Hairline()
                    SettingRow(
                        label = stringResource(R.string.settings_marker_duration),
                        value = stringResource(R.string.settings_marker_duration_value),
                        onClick = {}
                    )

                }
            }

            SectionLabel(stringResource(R.string.settings_section_permissions))
            LevelUpCard {
                Column {
                    StatusRow(
                        label = stringResource(R.string.settings_screen_access),
                        state = stringResource(R.string.settings_state_on)
                    )
                    Hairline()
                    StatusRow(
                        label = stringResource(R.string.settings_overlay_access),
                        state = stringResource(R.string.settings_state_on)
                    )
                }
            }

            SectionLabel(stringResource(R.string.settings_section_about))
            LevelUpCard {
                Column {
                    SettingRow(
                        label = stringResource(R.string.settings_version),
                        value = stringResource(R.string.settings_version_value),
                        showChevron = false
                    )
                }
            }

            Spacer(Modifier.height(Spacing.m))
            LevelUpCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { confirmVisible = true }
                        .padding(horizontal = Spacing.l, vertical = Spacing.m),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.settings_clear_chats),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarningLabel,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (confirmVisible) {
                Spacer(Modifier.height(Spacing.m))
                LevelUpCard {
                    Column(Modifier.padding(Spacing.l)) {
                        Text(
                            text = stringResource(R.string.settings_clear_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = OnGraphite,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(Spacing.xs))
                        Text(
                            text = stringResource(R.string.settings_clear_body),
                            style = MaterialTheme.typography.bodySmall,
                            color = OnGraphiteMuted,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(Spacing.l))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.s)
                        ) {
                            DangerButton(
                                text = stringResource(R.string.settings_clear_confirm),
                                onClick = { confirmVisible = false },
                                modifier = Modifier.weight(1f)
                            )
                            TonalButton(
                                text = stringResource(R.string.action_cancel),
                                onClick = { confirmVisible = false },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(Spacing.xl))
        }
    }
}
