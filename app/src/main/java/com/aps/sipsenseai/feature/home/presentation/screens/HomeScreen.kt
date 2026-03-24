package com.aps.sipsenseai.feature.home.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.home.presentation.components.HomeScreenAppBar
import com.aps.sipsenseai.feature.home.presentation.components.HomeScreenLabel
import com.aps.sipsenseai.feature.home.presentation.components.HomeScreenPortfolioCard
import com.aps.sipsenseai.feature.home.presentation.components.MarketsCardItem
import com.aps.sipsenseai.feature.home.presentation.components.QuickActionButton

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onAddSipButtonClick: () -> Unit = {},
    onCalculatorButtonClick: () -> Unit = {},
    onAiInsightsButtonClick: () -> Unit = {},
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f),
        topBar = {
            HomeScreenAppBar()
        }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
        ) {

            HomeScreenPortfolioCard()
            Spacer(modifier = Modifier.height(12.dp))

            Row {

            }
            HomeScreenLabel(R.string.quick_actions)

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    iconId = R.drawable.add,
                    labelId = R.string.add_sip,
                    onClick = onAddSipButtonClick
                )
                Spacer(modifier = Modifier.width(12.dp))
                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    iconId = R.drawable.calculator_ic,
                    labelId = R.string.calculator,
                    onClick = onCalculatorButtonClick
                )
                Spacer(modifier = Modifier.width(12.dp))
                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    iconId = R.drawable.insights_ic,
                    labelId = R.string.ai_insights,
                    onClick = onAiInsightsButtonClick
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            HomeScreenLabel(R.string.markets)
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                MarketsCardItem(
                    modifier = Modifier.weight(1f),
                    value ="23,435.00",
                    labelId = R.string.nifty_50,
                    percentChange =0.82
                )
                Spacer(modifier = Modifier.width(12.dp))

                MarketsCardItem(
                    modifier = Modifier.weight(1f),
                    value ="73,812.30",
                    labelId = R.string.sensex,
                    percentChange =0.76
                )
                Spacer(modifier = Modifier.width(12.dp))

                MarketsCardItem(
                    modifier = Modifier.weight(1f),
                    value = "₹6,420/g",
                    isPositive = false,
                    labelId = R.string.gold,
                    percentChange =0.12
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    SIPSenseAITheme {
        HomeScreen()
    }
}