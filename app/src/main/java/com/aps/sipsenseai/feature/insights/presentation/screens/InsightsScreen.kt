package com.aps.sipsenseai.feature.insights.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.enums.Risk
import com.aps.sipsenseai.core.extensions.shimmer
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.common.components.CustomCard
import com.aps.sipsenseai.feature.insights.presentation.components.ButtonWithForwardArrowTitleAndIcon
import com.aps.sipsenseai.feature.insights.presentation.components.CircularProgressScore
import com.aps.sipsenseai.feature.insights.presentation.components.InsightsScreenAppBar
import com.aps.sipsenseai.feature.insights.presentation.components.InsightsStatsCards
import com.aps.sipsenseai.feature.insights.presentation.viewmodels.InsightsScreenViewModel

@Composable
fun InsightsScreen(
    modifier: Modifier = Modifier,
    viewModel: InsightsScreenViewModel = hiltViewModel()
) {


    val state = viewModel.uiState.collectAsState()
    val insights = state.value.data?.insights.orEmpty()

    LaunchedEffect(Unit) {
        viewModel.loadInsights()
    }
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f),
        topBar = { InsightsScreenAppBar() }) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 8.dp),
        ) {


            CustomCard(modifier = Modifier.shimmer(isLoading = state.value.isLoading)) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        stringResource(R.string.portfolio_health_score),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.W500,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    CircularProgressScore(
                        score = state.value.data?.healthScore ?: 0,
                        sizeRatio = 0.26f,
                        strokeRatio = 0.12f,
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        state.value.data?.healthLabel ?: stringResource(R.string.good_health),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(modifier = Modifier.padding(horizontal = 12.dp)) {
                ButtonWithForwardArrowTitleAndIcon(
                    modifier = Modifier.weight(1f),
                    titleId = R.string.markets,
                    iconId = R.drawable.graph_ic,
                    iconTintId = R.color.brand_primary
                )
                Spacer(modifier = Modifier.width(10.dp))
                ButtonWithForwardArrowTitleAndIcon(
                    modifier = Modifier.weight(1f),
                    titleId = R.string.ai_chat,
                    iconId = R.drawable.chat_ic,
                    iconTintId = R.color.brand_primary
                )
                Spacer(modifier = Modifier.width(10.dp))
                ButtonWithForwardArrowTitleAndIcon(
                    modifier = Modifier.weight(1f),
                    titleId = R.string.simulator,
                    iconId = R.drawable.graph_ic,
                    iconTintId = R.color.icon_amber
                )

            }
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                stringResource(R.string.your_insights),
                modifier = Modifier.padding(horizontal = 12.dp),
                fontWeight = FontWeight.SemiBold,
            )


            LazyColumn {
                items(
                    count = if (state.value.isLoading) 5 else insights.size
                ) { index ->

                    val item = insights.getOrNull(index)

                    InsightsStatsCards(
                        isLoading = state.value.isLoading,
                        confidencePercent = item?.confidencePercent ?: 0,
                        description = item?.description.orEmpty(),
                        risk = item?.risk ?: Risk.LOW
                    )
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InsightsScreenPreview() {
    SIPSenseAITheme() {
        InsightsScreen()

    }
}