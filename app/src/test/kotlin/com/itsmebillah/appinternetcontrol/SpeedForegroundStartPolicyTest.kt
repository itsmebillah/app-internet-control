package com.itsmebillah.appinternetcontrol

import org.junit.Assert.assertEquals
import org.junit.Test

class SpeedForegroundStartPolicyTest {
    @Test
    fun api34AndAboveTriesSpecialUseBeforeManifestFallback() {
        val expected = listOf(
            ForegroundStartMode.SPECIAL_USE,
            ForegroundStartMode.MANIFEST_DECLARED,
        )
        assertEquals(expected, SpeedForegroundStartPolicy.attempts(34))
        assertEquals(expected, SpeedForegroundStartPolicy.attempts(37))
    }

    @Test
    fun belowApi34OnlyUsesManifestDeclaredStart() {
        val expected = listOf(ForegroundStartMode.MANIFEST_DECLARED)
        assertEquals(expected, SpeedForegroundStartPolicy.attempts(29))
        assertEquals(expected, SpeedForegroundStartPolicy.attempts(33))
    }

    @Test
    fun attemptsNeverRepeatAMode() {
        for (sdkInt in 29..37) {
            val attempts = SpeedForegroundStartPolicy.attempts(sdkInt)
            assertEquals(attempts.distinct(), attempts)
        }
    }
}
