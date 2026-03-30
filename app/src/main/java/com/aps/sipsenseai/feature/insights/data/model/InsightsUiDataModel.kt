package com.aps.sipsenseai.feature.insights.data.model

data class InsightsUiDataModel(
    val healthScore: Int = 0,
    val healthLabel: String = "",
    val insights: List<InsightCardDataModel> = emptyList(),

)
