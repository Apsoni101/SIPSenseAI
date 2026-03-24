package com.aps.sipsenseai.feature.calculator.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.extensions.toIndianCurrencyFormat

@Composable
fun ProjectedReturnsCard(
    modifier: Modifier = Modifier,
    investedAmount: Double = 0.0,
    estimatedReturns: Double = 0.0,
    totalValue: Double = 0.0
) {
    Card(
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
        ),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.primary.copy(
                    alpha = 0.08f
                ),
                shape = RoundedCornerShape(24.dp)
            ),
        colors = CardDefaults.cardColors(
            contentColor = Color.Transparent,
            containerColor = Color.Transparent,
        ),
        content = {
            Text(
                stringResource(R.string.projected_returns),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp)

            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                MetricsColumn(
                    modifier = Modifier.weight(1f),
                    labelId = R.string.total_invested,
                    value = investedAmount.toIndianCurrencyFormat()
                )
                MetricsColumn(
                    modifier = Modifier.weight(1f),
                    labelId = R.string.estimated_value,
                    value = totalValue.toIndianCurrencyFormat()
                )
                MetricsColumn(
                    modifier = Modifier.weight(1f),
                    labelId = R.string.wealth_gained,
                    value = estimatedReturns.toIndianCurrencyFormat()
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    )
}