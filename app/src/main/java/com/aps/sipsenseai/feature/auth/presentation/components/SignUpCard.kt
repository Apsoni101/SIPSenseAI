package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.feature.common.components.AuthFormCard
import com.aps.sipsenseai.feature.common.components.DividerWithText

@Composable
fun SignUpCard(
    name: String,
    onNameValueChange: (String) -> Unit,
    email: String,
    onEmailValueChange: (String) -> Unit,
    password: String,
    onPasswordValueChange: (String) -> Unit,
    confirmPassword: String,
    onConfirmPasswordValueChange: (String) -> Unit,
    onSignUpPressed: () -> Unit,
    onGoogleSignUpPressed: () -> Unit,
    isLoading: Boolean = false,
    onNavigateToLogin: () -> Unit,
) {

    AuthFormCard {
        AuthFormFieldLabels(R.string.full_name)
        Spacer(modifier = Modifier.height(6.dp))
        AuthCommonTextField(
            enabled = !isLoading,
            value = name,
            onValueChange = onNameValueChange,
            hint = stringResource(R.string.enter_your_full_name),
            iconImageVector = Icons.Outlined.Person
        )
        Spacer(modifier = Modifier.height(18.dp))

        AuthFormFieldLabels(R.string.email)
        Spacer(modifier = Modifier.height(6.dp))
        AuthCommonTextField(
            enabled = !isLoading,
            value = email,
            onValueChange = onEmailValueChange,
            hint = stringResource(R.string.you_example_com),
            iconImageVector = Icons.Outlined.Email
        )
        Spacer(modifier = Modifier.height(18.dp))

        AuthFormFieldLabels(R.string.password)
        Spacer(modifier = Modifier.height(6.dp))
        PasswordTextField(
            enabled = !isLoading,
            password = password,
            onPasswordValueChange = onPasswordValueChange,
            passwordHint = stringResource(R.string.create_password)
        )
        Spacer(modifier = Modifier.height(18.dp))

        AuthFormFieldLabels(R.string.confirm_password)
        Spacer(modifier = Modifier.height(6.dp))
        PasswordTextField(
            enabled = !isLoading,
            password = confirmPassword,
            onPasswordValueChange = onConfirmPasswordValueChange,
            passwordHint = stringResource(R.string.confirm_password)

        )
        Spacer(modifier = Modifier.height(18.dp))
        CreateAndSignUpButton(
            label = stringResource(R.string.sign_up),
            enabled = !isLoading,
            onLoginOrSignUpPressed = onSignUpPressed,
            isLoading = isLoading
        )
        Spacer(modifier = Modifier.height(12.dp))

        DividerWithText(R.string.or)
        Spacer(modifier = Modifier.height(12.dp))

        ContinueWithGoogleButton(onGoogleLoginPressed = onGoogleSignUpPressed, enabled = !isLoading)
        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            Text(
                stringResource(R.string.already_have_an_account),
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                stringResource(R.string.login),
                Modifier.clickable(onClick = onNavigateToLogin),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black)
            )
        }

    }

}
