package com.aps.sipsenseai.feature.splash.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.aps.sipsenseai.feature.common.components.Loader
import com.aps.sipsenseai.feature.splash.presentation.viewmodels.SplashViewModel

@Composable
fun SplashScreen(
    onNavigateToAuth: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {

    val isSignedIn = viewModel.isSignedIn.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Loader(
            onAnimationFinished = {
                if (isSignedIn.value == true) {
                    onNavigateToDashboard()
                } else {
                    onNavigateToAuth()
                }
            }
        )

    }
}