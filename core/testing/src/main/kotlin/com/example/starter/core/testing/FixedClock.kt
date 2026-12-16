package com.example.starter.core.testing

import com.example.starter.core.common.Clock
import java.time.Instant
import java.time.ZoneId

/** Stable UTC time for tests that need a clock. */
object FixedClock : Clock {
    val zone: ZoneId = ZoneId.of("UTC")
    val instant: Instant = Instant.parse("2024-01-01T12:00:00Z")

    override fun now(): Instant = instant
}
