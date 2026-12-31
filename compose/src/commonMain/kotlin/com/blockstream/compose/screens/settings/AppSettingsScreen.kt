@file:OptIn(ExperimentalComposeUiApi::class)

package com.blockstream.compose.screens.settings

import com.blockstream.compose.components.DarkModeWindow
import com.blockstream.compose.components.MmdTextField
import com.blockstream.compose.components.MmdSwitch
import com.blockstream.compose.components.MmdCheckbox
import com.blockstream.compose.components.MmdRadioButton
import com.blockstream.compose.components.PagedColumn
import com.blockstream.compose.components.PagedListPadding
import com.blockstream.compose.components.darkModeAvailable
import com.blockstream.compose.components.darkModeOn
import com.blockstream.compose.components.setDarkModeOn
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import blockstream_green.common.generated.resources.Res
import blockstream_green.common.generated.resources.id_address_scan_limit
import blockstream_green.common.generated.resources.id_advanced
import blockstream_green.common.generated.resources.id_allow_testnet_wallets
import blockstream_green.common.generated.resources.id_allowed_range
import blockstream_green.common.generated.resources.id_connect_through_a_proxy
import blockstream_green.common.generated.resources.id_connect_with_tor
import blockstream_green.common.generated.resources.id_custom_network_route
import blockstream_green.common.generated.resources.id_custom_server_gap_limit
import blockstream_green.common.generated.resources.id_custom_server_settings
import blockstream_green.common.generated.resources.id_enable_experimental_features
import blockstream_green.common.generated.resources.id_enable_limited_usage_data
import blockstream_green.common.generated.resources.id_enable_testnet
import blockstream_green.common.generated.resources.id_enhanced_privacy
import blockstream_green.common.generated.resources.id_experimental_features_might
import blockstream_green.common.generated.resources.id_help_us_improve
import blockstream_green.common.generated.resources.id_language
import blockstream_green.common.generated.resources.id_more_info
import blockstream_green.common.generated.resources.id_number_of_unused_addresses_to_scan
import blockstream_green.common.generated.resources.id_personal_electrum_server
import blockstream_green.common.generated.resources.id_private_but_less_stable
import blockstream_green.common.generated.resources.id_remember_hardware_devices
import blockstream_green.common.generated.resources.id_screen_lock
import blockstream_green.common.generated.resources.id_server_ip_and_port_ipport
import blockstream_green.common.generated.resources.id_system_default
import blockstream_green.common.generated.resources.id_use_host_and_port_format
import blockstream_green.common.generated.resources.id_use_secure_display_and_screen
import blockstream_green.common.generated.resources.id_use_your_own_server
import blockstream_green.common.generated.resources.id_your_settings_are_unsavednndo
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.regular.CaretRight
import com.blockstream.compose.GreenPreview
import com.blockstream.compose.LocalDialog
import com.blockstream.compose.components.GreenColumn
import com.blockstream.compose.components.GreenRow
import com.blockstream.compose.extensions.getStringList
import com.blockstream.compose.models.settings.AppSettingsViewModel
import com.blockstream.compose.models.settings.AppSettingsViewModelAbstract
import com.blockstream.compose.models.settings.AppSettingsViewModelAbstract.Companion.DEFAULT_SCAN_GAP_LIMIT
import com.blockstream.compose.models.settings.AppSettingsViewModelAbstract.Companion.SCAN_GAP_LIMIT_MAX
import com.blockstream.compose.models.settings.AppSettingsViewModelAbstract.Companion.SCAN_GAP_LIMIT_MIN
import com.blockstream.compose.models.settings.AppSettingsViewModelPreview
import com.blockstream.compose.screens.settings.components.PersonalElectrumServerSection
import com.blockstream.compose.screens.settings.components.PlainSettingRow
import com.blockstream.compose.screens.settings.components.PlainSwitchRow
import com.blockstream.compose.glance.glanceInstalled
import com.blockstream.compose.glance.lockScreenPriceOn
import com.blockstream.compose.glance.setLockScreenPriceOn
import blockstream_green.common.generated.resources.zeni_price_on_lock_screen
import blockstream_green.common.generated.resources.zeni_price_on_lock_screen_detail
import blockstream_green.common.generated.resources.zeni_settings_dark
import com.blockstream.compose.screens.settings.components.SettingsHeading
import com.blockstream.compose.screens.settings.components.SettingsRowValue
import com.blockstream.compose.sheets.LanguagePickerBottomSheet
import com.blockstream.compose.sideeffects.OpenDialogData
import com.blockstream.compose.utils.SetupScreen
import com.blockstream.compose.utils.StringHolder
import com.blockstream.compose.utils.TextInputPaste
import com.blockstream.compose.utils.appTestTag
import com.blockstream.data.data.ScreenLockSetting
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppSettingsScreen(
    viewModel: AppSettingsViewModelAbstract
) {
    // Helper function to handle value changes and auto-save for Boolean
    fun autoSaveOnBooleanChange(
        stateFlow: MutableStateFlow<Boolean>
    ): (Boolean) -> Unit = { newValue ->
        stateFlow.value = newValue
        viewModel.postEvent(AppSettingsViewModel.LocalEvents.AutoSave)
    }

    // Helper function to handle value changes and auto-save for String
    fun autoSaveOnStringChange(
        stateFlow: MutableStateFlow<String>,
        errorStateFlow: MutableStateFlow<String?>? = null
    ): (String) -> Unit = { newValue ->
        errorStateFlow?.value = null
        stateFlow.value = newValue
        viewModel.postEvent(AppSettingsViewModel.LocalEvents.AutoSave)
    }

    val dialog = LocalDialog.current
    val focusManager = LocalFocusManager.current

    SetupScreen(viewModel = viewModel, withPadding = false, scrollable = false, sideEffectsHandler = {
        if (it is AppSettingsViewModel.LocalSideEffects.UnsavedAppSettings) {
            val openDialogData =
                OpenDialogData(
                    title = StringHolder.create(Res.string.id_advanced),
                    message = StringHolder.create(
                        Res.string.id_your_settings_are_unsavednndo
                    ),
                    onPrimary = {
                        viewModel.postEvent(AppSettingsViewModel.LocalEvents.Cancel)
                    },
                    onSecondary = {

                    })

            launch {
                dialog.openDialog(openDialogData)
            }
        }
    }) {

        // Collected here, outside the list: a LazyColumn's rows are built from plain values.
        val torEnabled by viewModel.torEnabled.collectAsStateWithLifecycle()
        val proxyEnabled by viewModel.proxyEnabled.collectAsStateWithLifecycle()
        val proxyUrlError by viewModel.proxyUrlError.collectAsStateWithLifecycle()
        val proxyUrl by viewModel.proxyUrl.collectAsStateWithLifecycle()
        val rememberHardwareDevices by viewModel.rememberHardwareDevices.collectAsStateWithLifecycle()
        val testnetEnabled by viewModel.testnetEnabled.collectAsStateWithLifecycle()
        val experimentalFeaturesEnabled by viewModel.experimentalFeaturesEnabled.collectAsStateWithLifecycle()
        val analyticsEnabled by viewModel.analyticsEnabled.collectAsStateWithLifecycle()
        val locales by viewModel.locales.collectAsStateWithLifecycle()
        val locale by viewModel.locale.collectAsStateWithLifecycle()
        val enhancedPrivacyEnabled by viewModel.enhancedPrivacyEnabled.collectAsStateWithLifecycle()
        val screenLockInSeconds by viewModel.screenLockInSeconds.collectAsStateWithLifecycle()
        val electrumNodeEnabled by viewModel.electrumNodeEnabled.collectAsStateWithLifecycle()
        val electrumServerGapLimit by viewModel.electrumServerGapLimit.collectAsStateWithLifecycle()
        val customGapLimitEnabled by viewModel.customGapLimitEnabled.collectAsStateWithLifecycle()
        val electrumServerGapLimitError by viewModel.electrumServerGapLimitError.collectAsStateWithLifecycle()

        // zeni: the price on Glance's lock-screen panel, off until switched on. Shown only
        // while Glance is on the phone, or while the switch is already on so it can go off.
        var priceOnLockScreen by remember { mutableStateOf(lockScreenPriceOn()) }
        val glanceHere = remember { glanceInstalled() }
        val showPriceOnLockScreen = remember { glanceHere || priceOnLockScreen }

        var showLanguagePicker by remember { mutableStateOf(false) }
        val languageValue = locale?.let { locales[it] } ?: stringResource(Res.string.id_system_default)

        val screenLockSettings = ScreenLockSetting.getStringList().map { stringResource(it) }
        var screenLockExpanded by remember { mutableStateOf(false) }

        // The house settings page (STYLE.md): plain rows on MMD's scrollbar, pages ending on
        // whole rows, side padding on the rows so the bar sits at the screen's edge.
        PagedColumn(
            modifier = Modifier
                .fillMaxSize()
                .imePadding(),
            contentPadding = PagedListPadding,
        ) {
            item(key = "tor") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_connect_with_tor),
                    subtitle = stringResource(Res.string.id_private_but_less_stable),
                    checked = torEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.torEnabled),
                    testTag = "tor_switch"
                )
            }

            item(key = "proxy") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_connect_through_a_proxy),
                    // Said once the proxy is switched on, above its address field.
                    subtitle = if (proxyEnabled) stringResource(Res.string.id_custom_network_route) else null,
                    checked = proxyEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.proxyEnabled),
                    testTag = "proxy_switch"
                )
            }

            if (proxyEnabled) {
                item(key = "proxy_url") {
                    PlainSettingRow(
                        title = stringResource(Res.string.id_server_ip_and_port_ipport),
                        content = {
                            MmdTextField(
                                value = proxyUrl,
                                onValueChange = autoSaveOnStringChange(
                                    viewModel.proxyUrl,
                                    viewModel.proxyUrlError
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .appTestTag("proxy_url_textfield"),
                                placeholder = { Text(AppSettingsViewModelAbstract.DEFAULT_IP_AND_PORT) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        focusManager.clearFocus()
                                    }
                                ),
                                supportingText = {
                                    Text(proxyUrlError ?: stringResource(Res.string.id_use_host_and_port_format))
                                },
                                isError = proxyUrlError != null,
                                trailingIcon = {
                                    TextInputPaste(
                                        state = viewModel.proxyUrl,
                                        onValueChange = autoSaveOnStringChange(
                                            viewModel.proxyUrl,
                                            viewModel.proxyUrlError
                                        )
                                    )
                                }
                            )
                        }
                    )
                }
            }

            item(key = "remember_devices") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_remember_hardware_devices),
                    checked = rememberHardwareDevices,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.rememberHardwareDevices),
                    testTag = "remember_devices_switch"
                )
            }

            if (showPriceOnLockScreen) {
                item(key = "lock_screen_price") {
                    PlainSwitchRow(
                        title = stringResource(Res.string.zeni_price_on_lock_screen),
                        subtitle = stringResource(Res.string.zeni_price_on_lock_screen_detail),
                        checked = priceOnLockScreen,
                        onCheckedChange = {
                            priceOnLockScreen = it
                            setLockScreenPriceOn(it)
                        },
                    )
                }
            }

            item(key = "testnet") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_enable_testnet),
                    subtitle = if (testnetEnabled) stringResource(Res.string.id_allow_testnet_wallets) else null,
                    checked = testnetEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.testnetEnabled),
                    testTag = "enable_testnet_switch"
                )
            }

            if (viewModel.experimentalFeatureEnabled) {
                item(key = "experimental") {
                    PlainSwitchRow(
                        title = stringResource(Res.string.id_enable_experimental_features),
                        subtitle = stringResource(Res.string.id_experimental_features_might),
                        checked = experimentalFeaturesEnabled,
                        onCheckedChange = autoSaveOnBooleanChange(viewModel.experimentalFeaturesEnabled),
                        testTag = "experimental_switch"
                    )
                }
            }

            if (viewModel.analyticsFeatureEnabled) {
                item(key = "analytics") {
                    PlainSettingRow(
                        title = stringResource(Res.string.id_help_us_improve),
                        subtitle = stringResource(Res.string.id_enable_limited_usage_data),
                        rightContent = {
                            MmdSwitch(
                                checked = analyticsEnabled,
                                onCheckedChange = autoSaveOnBooleanChange(viewModel.analyticsEnabled),
                                modifier = Modifier.appTestTag("analytics_switch"),
                            )
                        },
                    )
                    Text(
                        text = stringResource(Res.string.id_more_info),
                        style = SettingsRowValue.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .appTestTag("analytics_more_info")
                            .clickable {
                                viewModel.postEvent(AppSettingsViewModel.LocalEvents.AnalyticsMoreInfo)
                            }
                            .padding(bottom = 14.dp)
                    )
                }
            }

            item(key = "language") {
                PlainSettingRow(
                    title = stringResource(Res.string.id_language),
                    subtitle = languageValue,
                    onClick = {
                        showLanguagePicker = true
                    },
                    modifier = Modifier.appTestTag("language_button"),
                )
            }

            if (darkModeAvailable) {
                item(key = "dark") {
                    PlainSwitchRow(
                        title = stringResource(Res.string.zeni_settings_dark),
                        checked = darkModeOn(),
                        onCheckedChange = { setDarkModeOn(it) },
                    )
                }
            }

            item(key = "enhanced_privacy") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_enhanced_privacy),
                    subtitle = stringResource(Res.string.id_use_secure_display_and_screen),
                    checked = enhancedPrivacyEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.enhancedPrivacyEnabled),
                    testTag = "enhanced_privacy_switch"
                )
            }

            if (enhancedPrivacyEnabled) {
                item(key = "screen_lock") {
                    PlainSettingRow(
                        title = stringResource(Res.string.id_screen_lock),
                        content = {
                            // We want to react on tap/press on TextField to show menu
                            ExposedDropdownMenuBox(
                                expanded = screenLockExpanded,
                                onExpandedChange = { screenLockExpanded = it },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                MmdTextField(
                                    // The `menuAnchor` modifier must be passed to the text field for correctness.
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .appTestTag("screen_lock_selector")
                                        .menuAnchor(),
                                    readOnly = true,
                                    value = screenLockSettings[screenLockInSeconds.ordinal],
                                    onValueChange = {},
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = screenLockExpanded) }
                                )
                                ExposedDropdownMenu(
                                    expanded = screenLockExpanded,
                                    onDismissRequest = { screenLockExpanded = false },
                                ) {
                                    DarkModeWindow()
                                    screenLockSettings.forEachIndexed { index, selectionOption ->
                                        DropdownMenuItem(
                                            modifier = Modifier.appTestTag("screen_lock_option_$index"),
                                            text = { Text(selectionOption) },
                                            onClick = {
                                                ScreenLockSetting.byPosition(index).let {
                                                    viewModel.screenLockInSeconds.value = it
                                                    viewModel.postEvent(AppSettingsViewModel.LocalEvents.AutoSave)
                                                }
                                                screenLockExpanded = false
                                            },
                                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                                        )
                                    }
                                }
                            }
                        }
                    )
                }
            }

            // Custom Server Settings section
            item(key = "custom_server_heading") {
                SettingsHeading(text = stringResource(Res.string.id_custom_server_settings))
            }

            item(key = "electrum") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_personal_electrum_server),
                    subtitle = stringResource(Res.string.id_use_your_own_server),
                    checked = electrumNodeEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.electrumNodeEnabled),
                    testTag = "electrum_switch"
                )
            }

            if (electrumNodeEnabled) {
                item(key = "electrum_servers") {
                    PersonalElectrumServerSection(
                        viewModel = viewModel,
                        testnetEnabled = testnetEnabled,
                        autoSaveOnBooleanChange = ::autoSaveOnBooleanChange,
                        autoSaveOnStringChange = ::autoSaveOnStringChange,
                    )
                }
            }

            item(key = "gap_limit") {
                PlainSwitchRow(
                    title = stringResource(Res.string.id_custom_server_gap_limit),
                    subtitle = stringResource(Res.string.id_number_of_unused_addresses_to_scan),
                    checked = customGapLimitEnabled,
                    onCheckedChange = autoSaveOnBooleanChange(viewModel.customGapLimitEnabled),
                    testTag = "gap_limit_switch"
                )
            }

            if (customGapLimitEnabled) {
                item(key = "gap_limit_value") {
                    PlainSettingRow(
                        title = stringResource(Res.string.id_address_scan_limit),
                        content = {
                            MmdTextField(
                                value = electrumServerGapLimit,
                                onValueChange = autoSaveOnStringChange(
                                    viewModel.electrumServerGapLimit,
                                    viewModel.electrumServerGapLimitError
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .appTestTag("gap_limit_textfield"),
                                singleLine = true,
                                placeholder = { Text(DEFAULT_SCAN_GAP_LIMIT) },
                                isError = electrumServerGapLimitError != null,
                                supportingText = {
                                    Text(
                                        text = electrumServerGapLimitError
                                            ?: stringResource(
                                                Res.string.id_allowed_range,
                                                SCAN_GAP_LIMIT_MIN,
                                                SCAN_GAP_LIMIT_MAX
                                            )
                                    )
                                },
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        focusManager.clearFocus()
                                    }
                                ),
                            )
                        }
                    )
                }
            }
        }

        if (showLanguagePicker) {
            LanguagePickerBottomSheet(
                viewModel = viewModel,
                onDismissRequest = {
                    showLanguagePicker = false
                }
            )
        }
    }
}

@Composable
@Preview
fun AppSettingsScreenPreview() {
    GreenPreview {
        AppSettingsScreen(
            viewModel = AppSettingsViewModelPreview.preview(true)
        )
    }
}
