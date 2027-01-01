package com.papasledger.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.time.Instant
import java.time.LocalDate

class GujaratiReadBackTest {

    @ParameterizedTest
    @CsvSource(
        delimiter = '|',
        value = [
            "250000|બે પાંચ શૂન્ય શૂન્ય",
            "100500|એક શૂન્ય શૂન્ય પાંચ",
            "50000|પાંચ શૂન્ય શૂન્ય",
            "0|શૂન્ય",
            "700|સાત",
            "10100|એક શૂન્ય એક",
        ],
    )
    fun `speaks rupee amount digit by digit`(amountPaise: Long, expected: String) {
        assertEquals(expected, GujaratiReadBack.amountDigitsSpoken(amountPaise))
    }

    @ParameterizedTest
    @CsvSource(
        delimiter = '|',
        value = [
            "250000|બે હજાર પાંચસો રૂપિયા",
            "50000|પાંચસો રૂપિયા",
            "150000|એક હજાર પાંચસો રૂપિયા",
            "12500000|એક લાખ પચ્ચીસ હજાર રૂપિયા",
            "100500|એક હજાર પાંચ રૂપિયા",
            "0|શૂન્ય રૂપિયા",
            "20000|બસો રૂપિયા",
            "100000|એક હજાર રૂપિયા",
            "10100|એકસો એક રૂપિયા",
        ],
    )
    fun `speaks amount in gujarati words`(amountPaise: Long, expected: String) {
        assertEquals(expected, GujaratiReadBack.amountInWords(amountPaise))
    }

    @Test
    fun `owed confirmation includes party type digits and words`() {
        val entry = sample(
            partyName = "રમેશ ભાઈ",
            amountPaise = 250_000L,
            type = EntryType.OWED,
        )
        val text = GujaratiReadBack.confirmationSentence(entry)
        assertTrue(text.contains("રમેશ ભાઈ"))
        assertTrue(text.contains("બે પાંચ શૂન્ય શૂન્ય"))
        assertTrue(text.contains("બે હજાર પાંચસો રૂપિયા"))
        assertTrue(text.contains("લેવાના છે"))
        assertTrue(text.endsWith("બરાબર?"))
    }

    @Test
    fun `sold confirmation includes item quantity and sale phrasing`() {
        val entry = sample(
            partyName = "કિરણ",
            item = "ટાયર",
            quantity = 10,
            amountPaise = 800_000L,
            type = EntryType.SOLD,
        )
        val text = GujaratiReadBack.confirmationSentence(entry)
        assertEquals(
            "કિરણને 10 ટાયર આઠ શૂન્ય શૂન્ય શૂન્ય, એટલે કે આઠ હજાર રૂપિયામાં વેચ્યા. બરાબર?",
            text,
        )
    }

    @Test
    fun `paid and bought confirmations use distinct verbs`() {
        val paid = GujaratiReadBack.confirmationSentence(
            sample(partyName = "સુરેશ", amountPaise = 10_000L, type = EntryType.PAID),
        )
        val bought = GujaratiReadBack.confirmationSentence(
            sample(
                partyName = "મહેશ",
                item = "રબર",
                quantity = 2,
                amountPaise = 50_000L,
                type = EntryType.BOUGHT,
            ),
        )
        assertTrue(paid.contains("આપ્યા"))
        assertTrue(bought.contains("ખરીદ્યા"))
        assertTrue(bought.contains("2 રબર"))
    }

    @Test
    fun `list line is large-text friendly gujarati summary`() {
        val line = GujaratiReadBack.listLine(
            sample(
                partyName = "રમેશ ભાઈ",
                amountPaise = 250_000L,
                type = EntryType.OWED,
            ),
        )
        assertEquals("રમેશ ભાઈ · બે હજાર પાંચસો રૂપિયા · લેવાના", line)
    }

    private fun sample(
        partyName: String,
        amountPaise: Long,
        type: EntryType,
        item: String? = null,
        quantity: Long? = null,
    ): LedgerEntry = LedgerEntry(
        id = "test",
        partyName = partyName,
        item = item,
        quantity = quantity,
        amountPaise = amountPaise,
        type = type,
        date = LocalDate.of(2026, 1, 1),
        createdAt = Instant.parse("2026-01-01T00:00:00Z"),
    )
}
