package com.aps.sipsenseai.feature.calculator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.core.enums.CalculatorSlider
import com.aps.sipsenseai.feature.common.components.CustomCard
import com.aps.sipsenseai.feature.common.components.SIPSenseAISlider

@Composable
fun CalculatorScreenCommonSliderCard(
    labelId: Int,
    sliderPosition: Float,
    config: CalculatorSlider,
    onSliderValueChange: (Float) -> Unit
) {
    CustomCard {
        Column(Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(labelId),
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = config.formatter(sliderPosition),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.W600,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.primary.copy(
                                alpha = 0.14f
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
            SIPSenseAISlider(
                onValueChange = onSliderValueChange,
                sliderPosition = sliderPosition,
                valueRange = config.min..config.max,
            )
            Row(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = config.formatter(config.min),
                    style = MaterialTheme.typography.bodySmall,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = config.formatter(config.max),
                    style = MaterialTheme.typography.bodySmall,
                )
            }

        }
    }
}