package com.aps.sipsenseai.core.extensions


fun Double.toIndianCurrencyFormat(): String {
    return when {
        this >= 1_00_00_000 -> "₹${"%.2f".format(this / 1_00_00_000)} Cr"
        this >= 1_00_000    -> "₹${"%.2f".format(this / 1_00_000)} L"
        this >= 1_000       -> "₹${formatWithCommas(this)}"
        else                -> "₹${"%.2f".format(this)}"
    }
}

private fun formatWithCommas(value: Double): String {
    val intPart = value.toLong()
    val decPart = value - intPart

    val intStr = intPart.toString()
    val result = StringBuilder()

    // Indian numbering: last 3 digits, then groups of 2
    val last3 = intStr.takeLast(3)
    val remaining = intStr.dropLast(3)

    if (remaining.isNotEmpty()) {
        remaining.reversed().chunked(2).joinToString(",") { it.reversed() }
            .reversed()
            .also { result.append(it).append(",") }
    }
    result.append(last3)

    if (decPart > 0.0) {
        result.append(".${"%.0f".format(decPart * 100).padStart(2, '0')}")
    }

    return result.toString()
}