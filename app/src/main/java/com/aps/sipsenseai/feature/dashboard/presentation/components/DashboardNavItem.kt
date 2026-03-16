// DashboardNavItem.kt
import androidx.annotation.DrawableRes
import com.aps.sipsenseai.R
import com.aps.sipsenseai.core.navigation.Routes

enum class DashboardNavItem(
    @DrawableRes val icon: Int,
    val route: String
) {
    Home(
        icon = R.drawable.home_ic,
        route = Routes.HOME.route
    ),
    Portfolio(
        icon = R.drawable.portfolio_ic,
        route = Routes.PORTFOLIO.route
    ),
    Calculator(
        icon = R.drawable.calculator_ic,
        route = Routes.CALCULATOR.route
    ),
    Insights(
        icon = R.drawable.insights_ic,
        route = Routes.INSIGHTS.route
    ),
    Profile(
        icon = R.drawable.profile_ic,
        route = Routes.PROFILE.route
    );

    companion object {
        val items = entries.toList() // or enumValues<DashboardNavItem>().toList()
    }
}