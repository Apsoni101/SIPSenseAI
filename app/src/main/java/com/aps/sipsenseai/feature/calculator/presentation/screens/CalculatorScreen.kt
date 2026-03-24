package com.aps.sipsenseai.feature.calculator.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.enums.CalculatorSlider
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.calculator.presentation.components.CalculatorScreenCommonSliderCard
import com.aps.sipsenseai.feature.calculator.presentation.components.ProjectedReturnsCard
import com.aps.sipsenseai.feature.calculator.presentation.viewmodels.CalculatorViewModel

@Composable
fun CalculatorScreen(
    modifier: Modifier,
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val state = viewModel.uiState.collectAsState()
    val sipAmount = state.value.data?.sipAmount
    val returnPercent = state.value.data?.returnPercent
    val duration = state.value.data?.durationYears


    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
        ) {
            Text(
                text = stringResource(R.string.sip_calculator),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(16.dp))
            CalculatorScreenCommonSliderCard(
                labelId = R.string.monthly_sip_amount,
                sliderPosition = sipAmount ?: 0f,
                config = CalculatorSlider.SIP_AMOUNT,
                onSliderValueChange = viewModel::onSipAmountChanged
            )
            CalculatorScreenCommonSliderCard(
                labelId = R.string.expected_annual_return,
                sliderPosition = returnPercent ?: 0f,
                config = CalculatorSlider.RETURN_RATE,
                onSliderValueChange = viewModel::onReturnPercentChanged
            )
            CalculatorScreenCommonSliderCard(
                labelId = R.string.investment_duration,
                sliderPosition = duration ?: 0f,
                config = CalculatorSlider.DURATION,
                onSliderValueChange = viewModel::onDurationYearsChanged
            )

            Spacer(Modifier.height(12.dp))
            ProjectedReturnsCard(
                investedAmount = state.value.data?.investedAmount ?: 0.0,
                totalValue = state.value.data?.totalValue ?: 0.0,
                estimatedReturns = state.value.data?.estimatedReturns ?: 0.0,
            )
            Spacer(Modifier.height(12.dp))


        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CalculatorScreenPreview() {
    SIPSenseAITheme() {
        CalculatorScreen(
            modifier = Modifier
        )
    }
}