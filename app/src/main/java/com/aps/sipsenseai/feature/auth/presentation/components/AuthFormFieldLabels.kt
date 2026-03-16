package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight

@Composable
fun AuthFormFieldLabels(stringId:Int) {
    Text(
        text = stringResource(stringId),
        style = MaterialTheme
            .typography
            .titleSmall
            .copy(
                fontWeight = FontWeight.W500,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
    )
}