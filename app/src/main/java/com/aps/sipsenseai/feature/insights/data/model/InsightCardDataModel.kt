package com.aps.sipsenseai.feature.insights.data.model

import com.aps.sipsenseai.core.enums.Risk


data class InsightCardDataModel(
    val description: String = "",
    val confidencePercent: Int = 0,
    val risk: Risk = Risk.LOW
)