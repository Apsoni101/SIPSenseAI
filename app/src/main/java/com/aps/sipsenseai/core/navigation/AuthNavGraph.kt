package com.aps.sipsenseai.core.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.aps.sipsenseai.feature.auth.presentation.screens.Login
import com.aps.sipsenseai.feature.auth.presentation.screens.SignUp

fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Routes.LOGIN.route,
        route = "auth_graph"
    ) {
        composable(Routes.LOGIN.route) {
            Login(
                onNavigateToSignUp = {
                    navController.navigate(Routes.SIGNUP.route)
                },
                onLoginSuccess = {
                    navController.navigate("dashboard_graph") {
                        popUpTo("auth_graph") { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.SIGNUP.route) {
            SignUp(
                onSignUpSuccess = {
                    navController.navigate("dashboard_graph") {
                        popUpTo("auth_graph") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }
    }
}