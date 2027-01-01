package com.papasledger.domain

import java.time.Instant
import java.time.LocalDate

data class LedgerEntry(
    val id: String,
    val partyName: String,
    val item: String? = null,
    val quantity: Long? = null,
    val amountPaise: Long,
    val type: EntryType,
    val date: LocalDate,
    val createdAt: Instant,
    val correctsEntryId: String? = null,
) {
    init {
        require(partyName.isNotBlank()) { "partyName must not be blank" }
        require(quantity == null || quantity > 0L) { "quantity must be null or positive" }
        require(correctsEntryId == null || correctsEntryId.isNotBlank()) {
            "correctsEntryId must be null or non-blank"
        }
    }

    val amountRupees: Long get() = amountPaise / 100L
}
