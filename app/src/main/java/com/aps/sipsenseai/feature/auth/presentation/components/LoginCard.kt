package com.aps.sipsenseai.feature.auth.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aps.sipsenseai.R
import com.aps.sipsenseai.feature.common.components.AuthFormCard
import com.aps.sipsenseai.feature.common.components.DividerWithText

@Composable
fun LoginCard(
    email: String,
    onEmailValueChange: (String) -> Unit,
    password: String,
    onPasswordValueChange: (String) -> Unit,
    onLoginPressed: () -> Unit,
    onGoogleLoginPressed: () -> Unit,
    isLoading: Boolean = false,
    onNavigateToSignUp: () -> Unit,
) {

    AuthFormCard {
        Text(
            text = stringResource(R.string.welcome_back),
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold)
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
        AuthFormFieldLabels(stringId = R.string.password)
        Spacer(modifier = Modifier.height(6.dp))
        PasswordTextField(
            password = password,
            onPasswordValueChange = onPasswordValueChange,
            enabled = !isLoading
        )

        Spacer(modifier = Modifier.height(18.dp))

        CreateAndSignUpButton(
            label = stringResource(R.string.login),
            enabled = !isLoading,
            onLoginOrSignUpPressed = onLoginPressed,
            isLoading = isLoading
        )

        Spacer(modifier = Modifier.height(18.dp))

        DividerWithText(R.string.or)
        Spacer(modifier = Modifier.height(18.dp))

        ContinueWithGoogleButton(onGoogleLoginPressed = onGoogleLoginPressed, enabled = !isLoading)

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                ,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                stringResource(R.string.dont_have_an_account),
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                stringResource(R.string.sign_up),
                Modifier.clickable(onClick = onNavigateToSignUp),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black)
            )
        }
    }


}