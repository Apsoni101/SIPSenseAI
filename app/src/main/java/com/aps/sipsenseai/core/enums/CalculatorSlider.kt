package com.aps.sipsenseai.core.enums

enum class CalculatorSlider(
    val min: Float,
    val max: Float,
    val step: Float,
    val formatter: (Float) -> String
) {

    SIP_AMOUNT(
        min = 500f,
        max = 100_000f,
        step = 500f,
        formatter = { "₹%,.0f".format(it) }
    ),

    RETURN_RATE(
        min = 1f,
        max = 30f,
        step = 0.5f,
        formatter = { "${it.toInt()}%" }
    ),

    DURATION(
        min = 1f,
        max = 30f,
        step = 1f,
        formatter = { "${it.toInt()} yr" }
    );

    val stepsCount: Int
        get() = ((max - min) / step).toInt() - 1
}