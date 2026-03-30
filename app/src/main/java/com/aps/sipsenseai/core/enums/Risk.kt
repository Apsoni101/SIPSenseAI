package com.aps.sipsenseai.core.enums


import com.aps.sipsenseai.R

enum class Risk(
    val value: String,
    val colorRes: Int
) {
    LOW("Low", R.color.risk_low),
    MEDIUM("Medium", R.color.risk_medium),
    HIGH("High", R.color.risk_high)
}