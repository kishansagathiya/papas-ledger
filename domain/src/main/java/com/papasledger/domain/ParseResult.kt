package com.papasledger.domain

sealed class ParseResult {
    data class Success(val amountPaise: Long) : ParseResult()
    data class Failure(val reason: String) : ParseResult()
}
