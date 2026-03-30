package com.aps.sipsenseai.feature.insights.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp

@Composable
fun CircularProgressScore(
    score: Int,
    maxScore: Int = 100,
    modifier: Modifier = Modifier,
    sizeRatio: Float = 0.35f,
    strokeRatio: Float = 0.08f,
    backgroundColor: Color = Color.LightGray.copy(alpha = 0.3f),
    progressColor: Color = Color(0xFF1E8E5A),
    textColor: Color = progressColor,
    subTextColor: Color = Color.Gray,
    startAngle: Float = -90f
) {
    val configuration = LocalConfiguration.current

    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    val baseSize = min(screenWidth, screenHeight) * sizeRatio
    val strokeWidth = baseSize * strokeRatio

    val sweepAngle = (score / maxScore.toFloat()) * 360f

    Box(
        modifier = modifier.size(baseSize),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val stroke = Stroke(
                width = strokeWidth.toPx(),
                cap = StrokeCap.Round
            )

            drawArc(
                color = backgroundColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke
            )

            drawArc(
                color = progressColor,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = stroke
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$score",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = (baseSize.value * 0.28f).sp,
                    fontWeight = FontWeight.Black
                ),
                color = textColor
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "/ $maxScore",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = (baseSize.value * 0.10f).sp
                ),
                color = subTextColor
            )
        }
    }
}