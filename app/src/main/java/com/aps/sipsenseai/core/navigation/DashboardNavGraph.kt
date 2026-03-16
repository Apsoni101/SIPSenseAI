package com.aps.sipsenseai.core.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.aps.sipsenseai.feature.dashboard.presentation.screens.DashboardScreen

fun NavGraphBuilder.dashboardNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Routes.DASHBOARD.route,
        route = "dashboard_graph"
    ) {
        composable(Routes.DASHBOARD.route) {
            DashboardScreen()
        }
    }
}