package com.papasledger.domain

object GujaratiReadBack {

    private val digitWords = listOf(
        "શૂન્ય", "એક", "બે", "ત્રણ", "ચાર", "પાંચ", "છ", "સાત", "આઠ", "નવ",
    )

    private val ones = listOf(
        "", "એક", "બે", "ત્રણ", "ચાર", "પાંચ", "છ", "સાત", "આઠ", "નવ",
        "દસ", "અગિયાર", "બાર", "તેર", "ચૌદ", "પંદર", "સોળ", "સત્તર", "અઢાર", "ઓગણીસ",
        "વીસ", "એકવીસ", "બાવીસ", "ત્રેવીસ", "ચોવીસ", "પચ્ચીસ", "છવ્વીસ", "સત્તાવીસ",
        "અઠ્ઠાવીસ", "ઓગણત્રીસ",
        "ત્રીસ", "એકત્રીસ", "બત્રીસ", "તેત્રીસ", "ચોત્રીસ", "પાંત્રીસ", "છત્રીસ",
        "સાડત્રીસ", "અડત્રીસ", "ઓગણચાલીસ",
        "ચાલીસ", "એકતાલીસ", "બેતાલીસ", "ત્રેતાલીસ", "ચુમ્માલીસ", "પિસ્તાલીસ",
        "છેતાલીસ", "સુડતાલીસ", "અડતાલીસ", "ઓગણપચાસ",
        "પચાસ", "એકાવન", "બાવન", "ત્રેપન", "ચોપન", "પંચાવન", "છપ્પન", "સત્તાવન",
        "અઠ્ઠાવન", "ઓગણસાઠ",
        "સાઠ", "એકસઠ", "બાસઠ", "ત્રેસઠ", "ચોસઠ", "પાંસઠ", "છાસઠ", "સડસઠ", "અડસઠ",
        "ઓગણસિત્તેર",
        "સિત્તેર", "એકોતેર", "બોતેર", "તોતેર", "ચુમોતેર", "પંચોતેર", "છોતેર",
        "સિત્તોતેર", "ઇઠોતેર", "ઓગણાએંસી",
        "એંસી", "એક્યાસી", "બ્યાસી", "ત્યાસી", "ચોર્યાસી", "પંચાસી", "છ્યાસી",
        "સિત્યાસી", "ઈઠ્યાસી", "નેવ્યાસી",
        "નેવું", "એકાણું", "બાણું", "ત્રાણું", "ચોરાણું", "પંચાણું", "છન્નું",
        "સત્તાણું", "અઠ્ઠાણું", "નવ્વાણું",
    )

    private val hundredCompounds = listOf(
        "", "એકસો", "બસો", "ત્રણસો", "ચારસો", "પાંચસો", "છસો", "સાતસો", "આઠસો", "નવસો",
    )

    fun amountDigitsSpoken(amountPaise: Long): String {
        require(amountPaise >= 0L) { "amountPaise must be non-negative" }
        val rupees = amountPaise / 100L
        return rupees.toString().map { digitWords[it - '0'] }.joinToString(" ")
    }

    fun amountInWords(amountPaise: Long): String {
        require(amountPaise >= 0L) { "amountPaise must be non-negative" }
        val rupees = amountPaise / 100L
        val paise = amountPaise % 100L
        val rupeeWords = rupeesToWords(rupees)
        return if (paise == 0L) {
            "$rupeeWords રૂપિયા"
        } else {
            "$rupeeWords રૂપિયા ${rupeesToWords(paise)} પૈસા"
        }
    }

    fun confirmationSentence(entry: LedgerEntry): String {
        val digits = amountDigitsSpoken(entry.amountPaise)
        val words = amountInWords(entry.amountPaise)
        val amountPhrase = "$digits, એટલે કે $words"

        val itemPhrase = when {
            entry.item != null && entry.quantity != null ->
                " ${entry.quantity} ${entry.item}"
            entry.item != null -> " ${entry.item}"
            else -> ""
        }

        return when (entry.type) {
            EntryType.OWED ->
                "${entry.partyName} પાસેથી$itemPhrase $amountPhrase લેવાના છે. બરાબર?"
            EntryType.PAID ->
                "${entry.partyName}ને$itemPhrase $amountPhrase આપ્યા. બરાબર?"
            EntryType.SOLD ->
                "${entry.partyName}ને$itemPhrase ${amountPhrase}માં વેચ્યા. બરાબર?"
            EntryType.BOUGHT ->
                "${entry.partyName} પાસેથી$itemPhrase ${amountPhrase}માં ખરીદ્યા. બરાબર?"
        }
    }

    fun listLine(entry: LedgerEntry): String {
        val words = amountInWords(entry.amountPaise)
        val itemBit = when {
            entry.item != null && entry.quantity != null ->
                " · ${entry.quantity} ${entry.item}"
            entry.item != null -> " · ${entry.item}"
            else -> ""
        }
        val typeBit = when (entry.type) {
            EntryType.OWED -> "લેવાના"
            EntryType.PAID -> "આપ્યા"
            EntryType.SOLD -> "વેચાણ"
            EntryType.BOUGHT -> "ખરીદી"
        }
        return "${entry.partyName}$itemBit · $words · $typeBit"
    }

    private fun rupeesToWords(value: Long): String {
        if (value == 0L) return "શૂન્ય"
        require(value > 0L)

        val crore = value / 10_000_000L
        val afterCrore = value % 10_000_000L
        val lakh = afterCrore / 100_000L
        val afterLakh = afterCrore % 100_000L
        val thousand = afterLakh / 1_000L
        val rem = afterLakh % 1_000L

        val parts = mutableListOf<String>()
        if (crore > 0L) {
            parts += "${belowThousand(crore.toInt())} કરોડ"
        }
        if (lakh > 0L) {
            parts += "${belowThousand(lakh.toInt())} લાખ"
        }
        if (thousand > 0L) {
            parts += "${belowThousand(thousand.toInt())} હજાર"
        }
        if (rem > 0L) {
            parts += belowThousand(rem.toInt())
        }
        return parts.joinToString(" ")
    }

    private fun belowThousand(n: Int): String {
        require(n in 1..999)
        val hundreds = n / 100
        val rest = n % 100
        return when {
            hundreds > 0 && rest > 0 -> "${hundredCompounds[hundreds]} ${ones[rest]}"
            hundreds > 0 -> hundredCompounds[hundreds]
            else -> ones[rest]
        }
    }
}
