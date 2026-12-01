package com.blockstream.compose.utils

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

inline fun Modifier.ifTrue(
    condition: Boolean,
    ifTrue: (Modifier) -> Modifier,
): Modifier = if (condition) {
    then(ifTrue(Modifier))
} else {
    this
}

inline fun Modifier.conditional(
    condition: Boolean,
    ifTrue: (Modifier) -> Modifier,
    ifFalse: (Modifier) -> Modifier = { this },
): Modifier = if (condition) {
    then(ifTrue(Modifier))
} else {
    then(ifFalse(Modifier))
}

inline fun <T> Modifier.nullConditional(
    argument: T?,
    ifNotNull: (Modifier, T) -> Modifier,
    ifNull: (Modifier) -> Modifier = { this },
): Modifier {
    return if (argument != null) {
        then(ifNotNull(Modifier, argument))
    } else {
        then(ifNull(Modifier))
    }
}

inline fun <T> Modifier.ifNotNull(
    value: T?,
    ifNotNull: T.(Modifier) -> Modifier,
): Modifier = if (value != null) {
    then(ifNotNull(value, Modifier))
} else {
    this
}

/**
 * PagedColumn's blank tail item, known by its contentType (the same string as in PagedColumn.kt,
 * which keeps it private). The tail is not a row: since 1 Dec 2026 every PagedColumn list ends in it.
 */
private const val PAGED_COLUMN_TAIL = "paged-column-tail"

/**
 * True when the last real row is in view: the last item, or the item before PagedColumn's blank
 * tail once the tail is in view (the tail only shows once the last row is on the page). A list
 * with no rows yet, or only its first, has not reached the bottom.
 */
fun LazyListState.reachedBottom(): Boolean {
    val info = this.layoutInfo
    val last = info.visibleItemsInfo.lastOrNull() ?: return false
    val tailShown = last.contentType == PAGED_COLUMN_TAIL
    val lastRow = if (tailShown) last.index - 1 else last.index
    return lastRow > 0 && (tailShown || last.index == info.totalItemsCount - 1)
}

@Composable
fun composeIf(
    condition: Boolean?,
    content: @Composable () -> Unit,
) {
    if (condition != true) return

    return content()
}