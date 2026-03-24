package com.aps.sipsenseai.feature.calculator.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.aps.sipsenseai.core.state_utils.UiState
import com.aps.sipsenseai.feature.calculator.domain.entity.CalculatorEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.math.pow

@HiltViewModel
class CalculatorViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(UiState(data = CalculatorEntity()))
    val uiState = _uiState.asStateFlow()

    fun onSipAmountChanged(value: Float) {
        _uiState.update { it.copy(data = it.data?.copy(sipAmount = value)) }
        calculate()

    }

    fun onReturnPercentChanged(value: Float) {
        _uiState.update { it.copy(data = it.data?.copy(returnPercent = value)) }
        calculate()

    }

    fun onDurationYearsChanged(value: Float) {
        _uiState.update { it.copy(data = it.data?.copy(durationYears = value)) }
        calculate()

    }

    fun calculate() {
        val entity = _uiState.value.data ?: return

        val monthlyInvestment = entity.sipAmount.toDouble()
        val annualRate = entity.returnPercent.toDouble()
        val months = (entity.durationYears * 12).toInt()
        val monthlyRate = annualRate / 12 / 100

        val futureValue = if (monthlyRate == 0.0) {
            monthlyInvestment * months
        } else {
            monthlyInvestment *
                    ((1 + monthlyRate).pow(months) - 1) / monthlyRate *
                    (1 + monthlyRate)
        }

        val investedAmount = monthlyInvestment * months
        val returns = futureValue - investedAmount

        _uiState.update {
            it.copy(
                data = it.data?.copy(
                    investedAmount = investedAmount,
                    estimatedReturns = returns,
                    totalValue = futureValue
                )
            )
        }
    }
}