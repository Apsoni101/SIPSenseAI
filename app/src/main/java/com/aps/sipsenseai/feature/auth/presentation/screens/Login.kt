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
import com.aps.sipsenseai.feature.auth.presentation.components.LoginCard
import com.aps.sipsenseai.feature.auth.presentation.viewmodel.LoginViewModel
import com.aps.sipsenseai.feature.common.components.AppBrandHeader

@Composable
fun Login(
    onLoginSuccess: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()
    val email = viewModel.email.collectAsState()
    val password = viewModel.password.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(state.value) {

        viewModel.event.collect {event->
            if (event is UiEvent.ShowToast){
                Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                when {
                    state.value.error != null -> {
                        Toast.makeText(context, "Error: ${state.value.error}", Toast.LENGTH_LONG).show()
                    }

                    state.value.data != null -> {
                        onLoginSuccess()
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

            LoginCard(
                email = email.value,
                onEmailValueChange = viewModel::onEmailChange,
                password = password.value,
                onPasswordValueChange = viewModel::onPasswordChange,
                onLoginPressed = viewModel::login,
                onGoogleLoginPressed = {},
                onNavigateToSignUp = onNavigateToSignUp,
                isLoading = state.value.isLoading,
            )

        }

    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginPreview() {
    SIPSenseAITheme() {
        Login(
            onLoginSuccess = {},
            onNavigateToSignUp = {}
        )
    }
}