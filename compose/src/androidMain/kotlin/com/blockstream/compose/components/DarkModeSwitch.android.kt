package com.blockstream.compose.components

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.koin.mp.KoinPlatform

/** KompaktOS decides for every app with its own dark setting; there is no switch to show there. */
actual val darkModeAvailable: Boolean
    get() = runCatching { KoinPlatform.getKoin().get<Context>() }.getOrNull()?.let { DarkMode.ownSwitch(it) } ?: true

actual fun darkModeOn(): Boolean = DarkMode.on

actual fun setDarkModeOn(on: Boolean) {
    runCatching { KoinPlatform.getKoin().get<Context>() }.getOrNull()?.let { DarkMode.set(it, on) }
}

actual fun Modifier.keepColorsInDark(): Modifier = keepColors()

@Composable
actual fun DarkModeWindow() = DarkWindow()

@Composable
actual fun DarkModeSelection(content: @Composable () -> Unit) = DarkSelection(content)
