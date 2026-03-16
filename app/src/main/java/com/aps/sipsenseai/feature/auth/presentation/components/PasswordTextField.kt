package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R


@Composable
fun PasswordTextField(
    password: String,
    passwordHint: String = stringResource(R.string.enter_password),
    onPasswordValueChange: (String) -> Unit,
    enabled: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordValueChange,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        placeholder = {
            Text(passwordHint)
        },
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
                imageVector = Icons.Outlined.Lock,
                modifier = Modifier.size(24.dp),
                contentDescription = stringResource(R.string.password),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None
        else PasswordVisualTransformation(),

        suffix = {
            IconButton(
                onClick = { passwordVisible = !passwordVisible },
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    painter = painterResource(
                        if (passwordVisible)
                            R.drawable.outline_visibility_off_24
                        else
                            R.drawable.outline_visibility_24
                    ),
                    contentDescription = stringResource(R.string.password),
                    modifier = Modifier.size(24.dp)
                )
            }
        }

    )
}