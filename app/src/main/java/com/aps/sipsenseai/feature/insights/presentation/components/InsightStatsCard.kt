package com.aps.sipsenseai.feature.insights.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.enums.Risk
import com.aps.sipsenseai.core.extensions.shimmer

@Composable
fun InsightsStatsCards(
    isLoading: Boolean,
    confidencePercent: Int,
    title: String? = null,
    description: String,
    risk: Risk
) {
    val borderColor = colorResource(id = risk.colorRes)
    val shape = RoundedCornerShape(12.dp)
    val iconId = when (risk) {
        Risk.LOW -> R.drawable.up_ic
        Risk.MEDIUM -> R.drawable.shield
        Risk.HIGH -> R.drawable.alert_ic
    }
    Card(
        modifier = Modifier
            .padding(12.dp)
            .clip(shape)
            .shimmer(isLoading = isLoading)
            .drawWithContent {
                drawContent()

                val strokeWidth = 4.dp.toPx()

                drawRect(
                    color = borderColor,
                    topLeft = Offset(0f, 0f),
                    size = Size(strokeWidth, size.height)
                )
            },
        shape = shape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        val animatedProgress by animateFloatAsState(
            targetValue = confidencePercent.toFloat() / 100,
            animationSpec = ProgressIndicatorDefaults.ProgressAnimationSpec
        )
        Row(
            modifier = Modifier.padding(16.dp),
        ) {
            Icon(
                painter = painterResource(iconId),
                contentDescription = null,
                tint = colorResource(risk.colorRes),
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                            alpha = 0.08f
                        ),
                        shape = CircleShape
                    )
                    .padding(8.dp)
                    .size(16.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Row {
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = risk.name,
                        modifier = Modifier
                            .background(
                                color = borderColor.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        color = borderColor,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                if (title != null)
                    Text(
                        title,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium
                    )
                Text(
                    description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        stringResource(R.string.confidence),
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        "$confidencePercent%",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier.fillMaxWidth(),
                    trackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
                )
            }
        }

    }
}