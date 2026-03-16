package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun AuthCommonTextField(enabled:Boolean,value: String,onValueChange:(String)-> Unit,hint:String,iconImageVector: ImageVector) {
    OutlinedTextField(
        enabled = enabled,
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(hint)
        },
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                alpha = 0.4f
            ),
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                alpha = 0.4f
            ),
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                alpha = 0.05f
            ),
        ),
        shape = RoundedCornerShape(32),
        leadingIcon = {
            Icon(
                imageVector = iconImageVector,
                modifier = Modifier.size(20.dp),
                contentDescription = "",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
        },

        )
}