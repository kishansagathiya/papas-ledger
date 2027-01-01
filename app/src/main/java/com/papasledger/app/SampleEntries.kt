package com.papasledger.app

import com.papasledger.domain.EntryType
import com.papasledger.domain.LedgerEntry
import java.time.Instant
import java.time.LocalDate

object SampleEntries {
    val recent: List<LedgerEntry> = listOf(
        LedgerEntry(
            id = "seed-1",
            partyName = "રમેશ ભાઈ",
            amountPaise = 250_000L,
            type = EntryType.OWED,
            date = LocalDate.of(2026, 12, 30),
            createdAt = Instant.parse("2026-12-30T09:15:00Z"),
        ),
        LedgerEntry(
            id = "seed-2",
            partyName = "કિરણ",
            item = "ટાયર",
            quantity = 10,
            amountPaise = 800_000L,
            type = EntryType.SOLD,
            date = LocalDate.of(2026, 12, 30),
            createdAt = Instant.parse("2026-12-30T11:40:00Z"),
        ),
        LedgerEntry(
            id = "seed-3",
            partyName = "સુરેશ",
            amountPaise = 120_000L,
            type = EntryType.PAID,
            date = LocalDate.of(2026, 12, 29),
            createdAt = Instant.parse("2026-12-29T16:05:00Z"),
        ),
        LedgerEntry(
            id = "seed-4",
            partyName = "મહેશ ભાઈ",
            item = "રબર",
            quantity = 5,
            amountPaise = 350_000L,
            type = EntryType.BOUGHT,
            date = LocalDate.of(2026, 12, 28),
            createdAt = Instant.parse("2026-12-28T08:20:00Z"),
        ),
        LedgerEntry(
            id = "seed-5",
            partyName = "અનિલ",
            amountPaise = 100_500L,
            type = EntryType.OWED,
            date = LocalDate.of(2026, 12, 27),
            createdAt = Instant.parse("2026-12-27T14:00:00Z"),
            correctsEntryId = null,
        ),
    ).sortedByDescending { it.createdAt }
}
