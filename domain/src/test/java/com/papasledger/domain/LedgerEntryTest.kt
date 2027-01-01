package com.papasledger.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.Instant
import java.time.LocalDate

class LedgerEntryTest {

    @Test
    fun `stores money as integer paise and exposes rupee quotient`() {
        val entry = LedgerEntry(
            id = "e1",
            partyName = "રમેશ ભાઈ",
            amountPaise = 250_000L,
            type = EntryType.OWED,
            date = LocalDate.of(2026, 1, 1),
            createdAt = Instant.parse("2026-01-01T10:00:00Z"),
        )
        assertEquals(250_000L, entry.amountPaise)
        assertEquals(2_500L, entry.amountRupees)
        assertNull(entry.correctsEntryId)
    }

    @Test
    fun `correction references prior entry without editing history`() {
        val correction = LedgerEntry(
            id = "e2",
            partyName = "રમેશ ભાઈ",
            amountPaise = 200_000L,
            type = EntryType.OWED,
            date = LocalDate.of(2026, 1, 2),
            createdAt = Instant.parse("2026-01-02T10:00:00Z"),
            correctsEntryId = "e1",
        )
        assertEquals("e1", correction.correctsEntryId)
        assertEquals(200_000L, correction.amountPaise)
    }

    @Test
    fun `rejects blank party name`() {
        assertThrows<IllegalArgumentException> {
            LedgerEntry(
                id = "e3",
                partyName = "  ",
                amountPaise = 100L,
                type = EntryType.SOLD,
                date = LocalDate.of(2026, 1, 1),
                createdAt = Instant.parse("2026-01-01T10:00:00Z"),
            )
        }
    }
}
