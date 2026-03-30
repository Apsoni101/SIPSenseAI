package com.aps.sipsenseai.feature.insights.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aps.sipsenseai.core.constants.AppConstants
import com.aps.sipsenseai.core.enums.Risk
import com.aps.sipsenseai.core.result.AppResult
import com.aps.sipsenseai.core.state_utils.UiState
import com.aps.sipsenseai.feature.insights.data.model.InsightCardDataModel
import com.aps.sipsenseai.feature.insights.data.model.InsightsUiDataModel
import com.aps.sipsenseai.feature.insights.domain.use_case.InsightsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InsightsScreenViewModel @Inject constructor(
    private val useCase: InsightsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState<InsightsUiDataModel>())
    val uiState = _uiState.asStateFlow()

    fun loadInsights() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val sips = when (val result = useCase.getAllUsersSips()) {
                is AppResult.Success -> result.data
                is AppResult.Error<*> -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                    return@launch
                }
            }

            val sipSummary = sips.joinToString("\n") { sip ->
                "Fund: ${sip.schemeName}, Amount: ₹${sip.sipAmount}, Start Date: ${sip.startDate}, Scheme Code: ${sip.schemeCode}"
            }

            when (val aiResult = useCase.getAiResponse(AppConstants.insightsPrompt(sipSummary))) {
                is AppResult.Success -> _uiState.update {
                    it.copy(isLoading = false, data = parseAiResult(aiResult.data.result))
                }

                is AppResult.Error<*> -> _uiState.update {
                    it.copy(isLoading = false, error = aiResult.message)
                }
            }
        }
    }

    private fun parseAiResult(result: String): InsightsUiDataModel {
        val lines = result.lines().map { it.trim() }.filter { it.isNotBlank() }

        val score = lines.firstOrNull { it.startsWith("SCORE:") }
            ?.removePrefix("SCORE:")?.trim()?.toIntOrNull() ?: 50

        val label = lines.firstOrNull { it.startsWith("LABEL:") }
            ?.removePrefix("LABEL:")?.trim() ?: "Moderate Health"

        val emoji = lines.firstOrNull { it.startsWith("EMOJI:") }
            ?.removePrefix("EMOJI:")?.trim().orEmpty()

        val finalLabel = if (emoji.isNotEmpty()) "$emoji $label" else label

        val insights = lines.filter { it.startsWith("INSIGHT:") }.mapNotNull { line ->
            val parts = line.removePrefix("INSIGHT:").split("|")
            if (parts.size < 3) return@mapNotNull null

            val description = parts[0].trim()

            val riskPart =
                parts.firstOrNull { it.trim().uppercase() in listOf("LOW", "MEDIUM", "HIGH") }
            val confidencePart = parts.firstOrNull { it.trim().toIntOrNull() != null }

            InsightCardDataModel(
                description = description,
                risk = when (riskPart?.trim()?.uppercase()) {
                    "HIGH" -> Risk.HIGH
                    "MEDIUM" -> Risk.MEDIUM
                    "LOW" -> Risk.LOW
                    else -> Risk.MEDIUM
                },
                confidencePercent = confidencePart?.trim()?.toIntOrNull() ?: 70
            )
        }

        return InsightsUiDataModel(
            healthScore = score,
            healthLabel = finalLabel,
            insights = insights
        )
    }
}