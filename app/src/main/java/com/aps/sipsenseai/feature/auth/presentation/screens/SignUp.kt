package com.aps.sipsenseai.feature.auth.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.aps.sipsenseai.core.event_utils.UiEvent
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.auth.presentation.components.SignUpCard
import com.aps.sipsenseai.feature.auth.presentation.viewmodel.SignUpViewModel
import com.aps.sipsenseai.feature.common.components.AppBrandHeader

@Composable
fun SignUp(
    onSignUpSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()
    val name = viewModel.name.collectAsState().value
    val email = viewModel.email.collectAsState().value
    val password = viewModel.password.collectAsState().value
    val confirmPassword = viewModel.confirmPassword.collectAsState().value
    val context = LocalContext.current

    LaunchedEffect(state.value) {
        viewModel.event.collect { event ->
            if (event is UiEvent.ShowToast) {
                Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                when {
                    state.value.error != null -> {
                        Toast.makeText(context, "Error: ${state.value.error}", Toast.LENGTH_LONG)
                            .show()
                    }
                    state.value.data != null -> {
                        onSignUpSuccess()
                    }
                }

            }

        }

    }

    Scaffold(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppBrandHeader()

            Spacer(modifier = Modifier.height(60.dp))


            SignUpCard(
                email = email,
                onEmailValueChange = viewModel::onEmailChange,
                password = password,
                onPasswordValueChange = viewModel::onPasswordChange,
                onSignUpPressed = viewModel::signUp,
                onGoogleSignUpPressed = {},
                isLoading = state.value.isLoading,
                name = name,
                onNameValueChange = viewModel::onNameChange,
                confirmPassword = confirmPassword,
                onConfirmPasswordValueChange = viewModel::onConfirmPasswordChange,
                onNavigateToLogin = onNavigateToLogin
            )


        }

    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpPreview() {
    SIPSenseAITheme() {
        SignUp(
            onSignUpSuccess = {},
            onNavigateToLogin = {}
        )
    }
}
