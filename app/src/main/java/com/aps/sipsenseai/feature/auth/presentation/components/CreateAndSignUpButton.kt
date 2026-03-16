package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CreateAndSignUpButton(label: String, enabled:Boolean, onLoginOrSignUpPressed: () -> Unit, isLoading: Boolean = false) {
    Button(
        onClick = onLoginOrSignUpPressed,
        enabled = !isLoading,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        modifier = Modifier
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.secondary
                    )
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .fillMaxWidth(),
        content = {
            if (isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.background
                )
            } else
                Text(
                    label,
                    color = MaterialTheme.colorScheme.surface,
                    style = MaterialTheme.typography.labelLarge
                )
        }
    )
}