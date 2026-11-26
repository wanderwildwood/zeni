package com.blockstream.compose.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp

// zeni: the tallest a dialog's panel may be, read inside a dialog's content. On Android it is the
// height the system gives the dialog's window (the screen less the bars and a cutout), which is
// less than the height Compose lays the panel out against. Elsewhere there is no such gap:
// Dp.Unspecified, which caps nothing.
@Composable
expect fun dialogWindowHeight(): Dp
