package com.aps.sipsenseai.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aps.sipsenseai.feature.splash.presentation.screens.SplashScreen

@Composable
fun RootNavGraph(navHostController: NavHostController) {

    NavHost(
        navController = navHostController,
        startDestination = Routes.SPLASH.route
    ) {
        composable(Routes.SPLASH.route) {
            SplashScreen(
                onNavigateToAuth = {
                    navHostController.navigate(Routes.LOGIN.route)
                },
                onNavigateToDashboard = {
                    navHostController.navigate(Routes.DASHBOARD.route)

                }
            )
        }
        authNavGraph(navHostController)
        dashboardNavGraph(navHostController)
    }
}
