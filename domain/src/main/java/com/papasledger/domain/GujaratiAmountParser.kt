package com.papasledger.domain

object GujaratiAmountParser {

    private val gujaratiDigits = mapOf(
        '૦' to '0', '૧' to '1', '૨' to '2', '૩' to '3', '૪' to '4',
        '૫' to '5', '૬' to '6', '૭' to '7', '૮' to '8', '૯' to '9',
    )

    private val currencyTokens = setOf(
        "રૂપિયા", "રૂપિયાં", "રૂપિયો", "રૂપિયે", "રૂ.", "રૂ", "rupees", "rupee", "rs", "rs.",
    )

    private val units = mapOf(
        "શૂન્ય" to 0L, "શુન્ય" to 0L,
        "એક" to 1L, "બે" to 2L, "ત્રણ" to 3L, "ચાર" to 4L, "પાંચ" to 5L, "પાચ" to 5L,
        "છ" to 6L, "સાત" to 7L, "આઠ" to 8L, "નવ" to 9L,
        "દસ" to 10L, "અગિયાર" to 11L, "બાર" to 12L, "તેર" to 13L, "ચૌદ" to 14L,
        "પંદર" to 15L, "સોળ" to 16L, "સત્તર" to 17L, "અઢાર" to 18L, "ઓગણીસ" to 19L,
        "વીસ" to 20L, "એકવીસ" to 21L, "બાવીસ" to 22L, "ત્રેવીસ" to 23L, "ચોવીસ" to 24L,
        "પચ્ચીસ" to 25L, "પચીસ" to 25L, "છવ્વીસ" to 26L, "સત્તાવીસ" to 27L,
        "અઠ્ઠાવીસ" to 28L, "ઓગણત્રીસ" to 29L,
        "ત્રીસ" to 30L, "એકત્રીસ" to 31L, "બત્રીસ" to 32L, "તેત્રીસ" to 33L,
        "ચોત્રીસ" to 34L, "પાંત્રીસ" to 35L, "છત્રીસ" to 36L, "સાડત્રીસ" to 37L,
        "અડત્રીસ" to 38L, "ઓગણચાલીસ" to 39L,
        "ચાલીસ" to 40L, "એકતાલીસ" to 41L, "બેતાલીસ" to 42L, "ત્રેતાલીસ" to 43L,
        "ચુમ્માલીસ" to 44L, "પિસ્તાલીસ" to 45L, "છેતાલીસ" to 46L, "સુડતાલીસ" to 47L,
        "અડતાલીસ" to 48L, "ઓગણપચાસ" to 49L,
        "પચાસ" to 50L, "એકાવન" to 51L, "બાવન" to 52L, "ત્રેપન" to 53L, "ચોપન" to 54L,
        "પંચાવન" to 55L, "છપ્પન" to 56L, "સત્તાવન" to 57L, "અઠ્ઠાવન" to 58L,
        "ઓગણસાઠ" to 59L,
        "સાઠ" to 60L, "એકસઠ" to 61L, "બાસઠ" to 62L, "ત્રેસઠ" to 63L, "ચોસઠ" to 64L,
        "પાંસઠ" to 65L, "છાસઠ" to 66L, "સડસઠ" to 67L, "અડસઠ" to 68L,
        "ઓગણસિત્તેર" to 69L,
        "સિત્તેર" to 70L, "એકોતેર" to 71L, "બોતેર" to 72L, "તોતેર" to 73L,
        "ચુમોતેર" to 74L, "પંચોતેર" to 75L, "છોતેર" to 76L, "સિત્તોતેર" to 77L,
        "ઇઠોતેર" to 78L, "ઈઠોતેર" to 78L, "ઓગણાએંસી" to 79L,
        "એંસી" to 80L, "એંશી" to 80L, "એક્યાસી" to 81L, "બ્યાસી" to 82L, "ત્યાસી" to 83L,
        "ચોર્યાસી" to 84L, "પંચાસી" to 85L, "છ્યાસી" to 86L, "સિત્યાસી" to 87L,
        "ઈઠ્યાસી" to 88L, "ઇઠ્યાસી" to 88L, "નેવ્યાસી" to 89L,
        "નેવું" to 90L, "નેવુ" to 90L, "એકાણું" to 91L, "એકાણુ" to 91L,
        "બાણું" to 92L, "બાણુ" to 92L, "ત્રાણું" to 93L, "ત્રાણુ" to 93L,
        "ચોરાણું" to 94L, "ચોરાણુ" to 94L, "પંચાણું" to 95L, "પંચાણુ" to 95L,
        "છન્નું" to 96L, "છન્નુ" to 96L, "સત્તાણું" to 97L, "સત્તાણુ" to 97L,
        "અઠ્ઠાણું" to 98L, "અઠ્ઠાણુ" to 98L, "નવ્વાણું" to 99L, "નવ્વાણુ" to 99L,
    )

    private val hundredCompounds = mapOf(
        "સો" to 100L,
        "એકસો" to 100L,
        "બસો" to 200L,
        "બેસો" to 200L,
        "ત્રણસો" to 300L,
        "ચારસો" to 400L,
        "પાંચસો" to 500L,
        "પાચસો" to 500L,
        "છસો" to 600L,
        "સાતસો" to 700L,
        "આઠસો" to 800L,
        "નવસો" to 900L,
    )

    private val scaleWords = mapOf(
        "સો" to 100L,
        "હજાર" to 1_000L,
        "હજારો" to 1_000L,
        "લાખ" to 100_000L,
        "લાખો" to 100_000L,
        "કરોડ" to 10_000_000L,
        "કરોડો" to 10_000_000L,
    )

    private val fractionPrefixes = mapOf(
        "સવા" to Fraction(5, 4),
        "દોઢ" to Fraction(3, 2),
        "અઢી" to Fraction(5, 2),
        "અઢે" to Fraction(5, 2),
    )

    fun parseToPaise(raw: String): ParseResult {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) {
            return ParseResult.Failure("empty input")
        }

        val normalized = normalize(trimmed)
        val withoutCurrency = stripCurrency(normalized)
        if (withoutCurrency.isBlank()) {
            return ParseResult.Failure("no amount found after removing currency words")
        }

        parseNumericRupees(withoutCurrency)?.let { rupees ->
            return if (rupees < 0L) {
                ParseResult.Failure("negative amounts are not supported")
            } else {
                ParseResult.Success(rupees * 100L)
            }
        }

        return parseSpokenRupees(withoutCurrency)
    }

    private fun normalize(input: String): String {
        val mapped = buildString(input.length) {
            for (ch in input) {
                append(gujaratiDigits[ch] ?: ch)
            }
        }
        return mapped
            .replace(',', ' ')
            .replace('،', ' ')
            .replace('\u00A0', ' ')
            .replace(Regex("[()\\[\\]\"']"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun stripCurrency(input: String): String {
        val tokens = input.split(' ').filter { it.isNotBlank() }
        val kept = tokens.filterNot { token ->
            currencyTokens.contains(token.lowercase()) || currencyTokens.contains(token)
        }
        return kept.joinToString(" ")
    }

    private fun parseNumericRupees(input: String): Long? {
        val compact = input.replace(" ", "")
        if (compact.isEmpty()) return null
        if (!compact.all { it.isDigit() }) return null
        return compact.toLongOrNull()
    }

    private fun parseSpokenRupees(input: String): ParseResult {
        val tokens = tokenize(input)
        if (tokens.isEmpty()) {
            return ParseResult.Failure("no recognizable amount tokens")
        }

        var index = 0
        var totalRupees = 0L
        var consumedAny = false

        while (index < tokens.size) {
            val fraction = fractionPrefixes[tokens[index]]
            if (fraction != null) {
                if (index + 1 >= tokens.size) {
                    return ParseResult.Failure("fraction word '${tokens[index]}' is missing a unit")
                }
                val unitParse = parseScaleUnit(tokens, index + 1)
                    ?: return ParseResult.Failure(
                        "could not parse unit after fraction word '${tokens[index]}'",
                    )
                val scaled = multiplyExact(unitParse.value, fraction)
                    ?: return ParseResult.Failure(
                        "fraction '${tokens[index]}' does not yield a whole number of paise for ${unitParse.value}",
                    )
                totalRupees = addExact(totalRupees, scaled)
                    ?: return ParseResult.Failure("amount overflow")
                index = unitParse.nextIndex
                consumedAny = true
                continue
            }

            val group = parseNumberGroup(tokens, index)
                ?: return ParseResult.Failure("unrecognized token '${tokens[index]}'")
            totalRupees = addExact(totalRupees, group.value)
                ?: return ParseResult.Failure("amount overflow")
            index = group.nextIndex
            consumedAny = true
        }

        if (!consumedAny) {
            return ParseResult.Failure("no amount could be parsed")
        }
        if (totalRupees < 0L) {
            return ParseResult.Failure("negative amounts are not supported")
        }

        val paise = multiplyExactLong(totalRupees, 100L)
            ?: return ParseResult.Failure("amount overflow converting to paise")
        return ParseResult.Success(paise)
    }

    private fun tokenize(input: String): List<String> {
        val rough = input.split(' ').filter { it.isNotBlank() }
        val out = mutableListOf<String>()
        for (token in rough) {
            when {
                hundredCompounds.containsKey(token) ||
                    units.containsKey(token) ||
                    scaleWords.containsKey(token) ||
                    fractionPrefixes.containsKey(token) -> out += token

                token.all { it.isDigit() } -> out += token

                else -> {
                    val split = splitCompound(token)
                    if (split != null) out += split
                    else out += token
                }
            }
        }
        return out
    }

    private fun splitCompound(token: String): List<String>? {
        hundredCompounds.keys.sortedByDescending { it.length }.forEach { compound ->
            if (token == compound) return listOf(compound)
            if (token.endsWith(compound) && token.length > compound.length) {
                val head = token.removeSuffix(compound)
                if (units.containsKey(head) || head.all { it.isDigit() }) {
                    return listOf(head, compound)
                }
            }
        }
        scaleWords.keys.sortedByDescending { it.length }.forEach { scale ->
            if (token.endsWith(scale) && token.length > scale.length) {
                val head = token.removeSuffix(scale)
                if (units.containsKey(head) || hundredCompounds.containsKey(head) || head.all { it.isDigit() }) {
                    return listOf(head, scale)
                }
            }
        }
        return null
    }

    private data class Parsed(val value: Long, val nextIndex: Int)
    private data class Fraction(val numerator: Long, val denominator: Long)

    private fun parseScaleUnit(tokens: List<String>, start: Int): Parsed? {
        val token = tokens.getOrNull(start) ?: return null
        val scale = scaleWords[token]
        if (scale != null) {
            return Parsed(scale, start + 1)
        }
        val hundred = hundredCompounds[token]
        if (hundred != null) {
            return Parsed(hundred, start + 1)
        }
        return parseNumberGroup(tokens, start)
    }

    private fun parseNumberGroup(tokens: List<String>, start: Int): Parsed? {
        var i = start
        var current = 0L
        var group = 0L
        var sawValue = false

        while (i < tokens.size) {
            val token = tokens[i]

            if (fractionPrefixes.containsKey(token)) {
                break
            }

            when {
                token.all { it.isDigit() } -> {
                    val n = token.toLongOrNull() ?: return null
                    current = addExact(current, n) ?: return null
                    sawValue = true
                    i++
                }

                units.containsKey(token) -> {
                    current = addExact(current, units.getValue(token)) ?: return null
                    sawValue = true
                    i++
                }

                hundredCompounds.containsKey(token) -> {
                    current = addExact(current, hundredCompounds.getValue(token)) ?: return null
                    sawValue = true
                    i++
                }

                token == "સો" -> {
                    val base = if (current == 0L) 1L else current
                    current = 0L
                    group = addExact(group, multiplyExactLong(base, 100L) ?: return null) ?: return null
                    sawValue = true
                    i++
                }

                scaleWords.containsKey(token) && token != "સો" -> {
                    val scale = scaleWords.getValue(token)
                    val base = when {
                        current > 0L -> current
                        group > 0L -> {
                            val g = group
                            group = 0L
                            g
                        }
                        else -> 1L
                    }
                    group = addExact(group, multiplyExactLong(base, scale) ?: return null) ?: return null
                    current = 0L
                    sawValue = true
                    i++
                }

                else -> break
            }
        }

        if (!sawValue) return null
        val value = addExact(group, current) ?: return null
        return Parsed(value, i)
    }

    private fun multiplyExact(rupees: Long, fraction: Fraction): Long? {
        val num = multiplyExactLong(rupees, fraction.numerator) ?: return null
        if (num % fraction.denominator != 0L) return null
        return num / fraction.denominator
    }

    private fun multiplyExactLong(a: Long, b: Long): Long? {
        return try {
            Math.multiplyExact(a, b)
        } catch (_: ArithmeticException) {
            null
        }
    }

    private fun addExact(a: Long, b: Long): Long? {
        return try {
            Math.addExact(a, b)
        } catch (_: ArithmeticException) {
            null
        }
    }
}
