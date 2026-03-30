package com.aps.sipsenseai.feature.portfolio.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.common.components.GradientCard
import com.aps.sipsenseai.feature.portfolio.presentation.components.PortfolioScreenAppBar
import com.aps.sipsenseai.feature.portfolio.presentation.components.PortfolioStatsColumn

@Composable
fun PortfolioScreen(
    modifier: Modifier
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f),
        topBar = {
            PortfolioScreenAppBar()
        }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp),
        ) {


            GradientCard(shape = RoundedCornerShape(12.dp)) {
                Row {
                    PortfolioStatsColumn(
                        labelId = R.string.invested,
                        value = "₹1,50,000",
                        modifier = Modifier.weight(1f),
                    )
                    PortfolioStatsColumn(
                        labelId = R.string.current,
                        value = "₹1,93,400",
                        modifier = Modifier.weight(1f),
                    )
                    PortfolioStatsColumn(
                        labelId = R.string.pnl,
                        value = "+₹43,400",
                        modifier = Modifier.weight(1f),
                        valueColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.2f)
                    )

                }
            }

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PortfolioScreenPreview() {
    SIPSenseAITheme {
        PortfolioScreen(
            modifier = Modifier.fillMaxSize()
        )
    }
}
