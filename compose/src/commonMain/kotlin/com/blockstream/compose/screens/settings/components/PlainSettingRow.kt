package com.blockstream.compose.screens.settings.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.blockstream.compose.components.MmdSwitch
import com.blockstream.compose.utils.appTestTag

/**
 * A row of the App Settings list: a large name, at most a quiet line under it, and the switch at
 * the right or a field below. Nothing is cut off with an ellipsis; long words wrap.
 */
@Composable
fun PlainSettingRow(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null,
    rightContent: (@Composable () -> Unit)? = null,
    content: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .heightIn(min = 48.dp)
            .padding(vertical = 10.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Normal),
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { heading() }
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(text = subtitle, style = SettingsRowValue, modifier = Modifier.fillMaxWidth())
                }
            }
            rightContent?.invoke()
        }
        if (content != null) {
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

/** A [PlainSettingRow] with a switch: the whole row takes the press, the switch shows the state. */
@Composable
fun PlainSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    subtitle: String? = null,
    testTag: String? = null,
) {
    PlainSettingRow(
        title = title,
        subtitle = subtitle,
        // The row is what a screen reader lands on, so it says it is a switch and whether it is on.
        modifier = Modifier.semantics {
            role = Role.Switch
            toggleableState = ToggleableState(checked)
        },
        onClick = { onCheckedChange(!checked) },
        rightContent = {
            MmdSwitch(
                checked = checked,
                onCheckedChange = null,
                modifier = Modifier.appTestTag(testTag)
            )
        }
    )
}
