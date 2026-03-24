package com.aps.sipsenseai.core.navigation

sealed class Routes(val route: String) {
    object LOGIN : Routes("login")
    object SPLASH : Routes("splash")
    object ONBOARDING : Routes("onboarding")
    object SIGNUP : Routes("signup")
    object DASHBOARD : Routes("dashboard")
    object HOME : Routes("home")
    object CALCULATOR : Routes("calculator")
    object INSIGHTS : Routes("insights")
    object PORTFOLIO : Routes("portfolio")
    object PROFILE : Routes("profile")
    object ADDSIP : Routes("addSip")
    object AIINSIGHTS : Routes("aiInsights")
}