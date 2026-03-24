package com.aps.sipsenseai.core.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.aps.sipsenseai.feature.add_sip.presentation.screens.AddSipScreen
import com.aps.sipsenseai.feature.dashboard.presentation.screens.DashboardScreen

fun NavGraphBuilder.dashboardNavGraph(navController: NavHostController) {
    navigation(
        startDestination = Routes.DASHBOARD.route, route = "dashboard_graph"
    ) {
        composable(Routes.DASHBOARD.route) {
            DashboardScreen(
                onAddSipButtonClick = { navController.navigate(Routes.ADDSIP.route) },
            )
        }
        composable(Routes.ADDSIP.route) {
            AddSipScreen(onBackClick = {
                navController.popBackStack()
            })
        }



    }
}