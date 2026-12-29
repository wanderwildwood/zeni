package com.blockstream.compose.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import com.mudita.mmd.components.checkbox.CheckboxMMD
import com.mudita.mmd.components.radio_button.RadioButtonMMD
import com.mudita.mmd.components.switcher.SwitchMMD

@Composable
actual fun MmdSwitch(checked: Boolean, onCheckedChange: ((Boolean) -> Unit)?, modifier: Modifier, enabled: Boolean) {
    SwitchMMD(checked = checked, onCheckedChange = onCheckedChange, modifier = modifier.semantics { toggleableState = ToggleableState(checked) }, enabled = enabled)
}

@Composable
actual fun MmdCheckbox(checked: Boolean, onCheckedChange: ((Boolean) -> Unit)?, modifier: Modifier, enabled: Boolean) {
    CheckboxMMD(checked = checked, onCheckedChange = onCheckedChange, modifier = modifier.semantics { toggleableState = ToggleableState(checked) }, enabled = enabled)
}

@Composable
actual fun MmdRadioButton(selected: Boolean, onClick: (() -> Unit)?, modifier: Modifier, enabled: Boolean) {
    RadioButtonMMD(selected = selected, onClick = onClick, modifier = modifier.semantics { this.selected = selected }, enabled = enabled)
}
