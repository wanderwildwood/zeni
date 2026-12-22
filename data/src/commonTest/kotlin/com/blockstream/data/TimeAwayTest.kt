package com.blockstream.data

import com.blockstream.data.managers.isTimeUp
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TimeAwayTest {
    private val fiveMinutes = 5 * 60_000L

    @Test
    fun aShortTimeAwayKeepsTheWalletOpen() = assertFalse(isTimeUp(left = 1_000_000, now = 1_000_000 + fiveMinutes - 1, limit = fiveMinutes))

    @Test
    fun theLimitItselfLocks() = assertTrue(isTimeUp(left = 1_000_000, now = 1_000_000 + fiveMinutes, limit = fiveMinutes))

    @Test
    fun aClockSetBackLocks() = assertTrue(isTimeUp(left = 1_000_000, now = 999_999, limit = fiveMinutes))
}
