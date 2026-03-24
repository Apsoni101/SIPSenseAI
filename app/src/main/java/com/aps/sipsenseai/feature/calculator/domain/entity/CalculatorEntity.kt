package com.aps.sipsenseai.feature.calculator.domain.entity

data class CalculatorEntity(
    val sipAmount: Float = 0f,
    val returnPercent: Float = 0f,
    val durationYears: Float = 0f,
    val investedAmount: Double = 0.0,
    val estimatedReturns: Double = 0.0,
    val totalValue: Double = 0.0
)