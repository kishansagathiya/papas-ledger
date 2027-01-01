package com.papasledger.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

class GujaratiAmountParserTest {

    @ParameterizedTest
    @CsvSource(
        delimiter = '|',
        value = [
            "પાંચસો|50000",
            "બે હજાર પાંચસો|250000",
            "સવા લાખ|12500000",
            "દોઢ હજાર|150000",
            "અઢી હજાર|250000",
            "૨,૫૦૦|250000",
            "2500 રૂપિયા|250000",
            "૧૦૦૫|100500",
            "૧૦૦૫ રૂપિયા|100500",
            "એક હજાર|100000",
            "પચાસ|5000",
            "સો|10000",
            "બસો|20000",
            "ત્રણસો|30000",
            "નવસો|90000",
            "બે લાખ|20000000",
            "સવા હજાર|125000",
            "દોઢ લાખ|15000000",
            "અઢી લાખ|25000000",
            "૨૫૦૦|250000",
            "2,500|250000",
            "રૂપિયા 2500|250000",
            "પાંચ હજાર ત્રણસો|530000",
            "એક લાખ પચાસ હજાર|15000000",
            "શૂન્ય|0",
            "0|0",
            "૦|0",
        ],
    )
    fun `parses spoken and written amounts into paise`(input: String, expectedPaise: Long) {
        val result = GujaratiAmountParser.parseToPaise(input)
        assertEquals(ParseResult.Success(expectedPaise), result, "input=$input")
    }

    @Test
    fun `mixed gujarati and latin digits`() {
        assertEquals(
            ParseResult.Success(250_000L),
            GujaratiAmountParser.parseToPaise("૨5૦0 રૂપિયા"),
        )
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            "   ",
            "રૂપિયા",
            "આજે વરસાદ",
            "સવા",
            "કંઈક રૂપિયા",
            "હજાર સવા",
            "abc",
            "૨૫૦૦abc",
            "સવા કંઈક",
        ],
    )
    fun `rejects ambiguous or unparseable input`(input: String) {
        val result = GujaratiAmountParser.parseToPaise(input)
        assertTrue(result is ParseResult.Failure, "expected failure for '$input' but got $result")
    }

    @Test
    fun `failure includes a clear reason`() {
        val result = GujaratiAmountParser.parseToPaise("સવા")
        assertTrue(result is ParseResult.Failure)
        assertTrue((result as ParseResult.Failure).reason.isNotBlank())
    }
}
