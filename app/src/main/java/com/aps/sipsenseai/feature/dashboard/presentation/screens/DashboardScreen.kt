package com.aps.sipsenseai.feature.dashboard.presentation.screens

import DashboardNavItem
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.aps.sipsenseai.core.theme.SIPSenseAITheme
import com.aps.sipsenseai.feature.calculator.presentation.screens.CalculatorScreen
import com.aps.sipsenseai.feature.home.presentation.screens.HomeScreen
import com.aps.sipsenseai.feature.insights.presentation.screens.InsightsScreen
import com.aps.sipsenseai.feature.portfolio.presentation.screens.PortfolioScreen
import com.aps.sipsenseai.feature.profile.presentation.screens.ProfileScreen

@Composable
fun DashboardScreen(
    initialSelectedItem: DashboardNavItem? = null,
    onAddSipButtonClick: () -> Unit = {},
) {

    var selectedItem by remember { mutableStateOf(DashboardNavItem.Home) }
    Scaffold(
        modifier = Modifier.fillMaxSize(), bottomBar = {
            NavigationBar(
                containerColor = Color.Transparent
            ) {

                DashboardNavItem.items.forEach { item ->

                    NavigationBarItem(
                        selected = selectedItem == item,

                        onClick = {
                            selectedItem = item
                        },

                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent,
                            selectedIconColor = MaterialTheme.colorScheme.primary
                        ),

                        icon = {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.route
                                )
                                Text(item.name, style = MaterialTheme.typography.labelSmall)
                            }
                        })
                }
            }
        }) { padding ->

        ContentScreen(
            modifier = Modifier.padding(padding),
            selectedItem = initialSelectedItem ?: selectedItem,
            onCalculatorButtonClick = { selectedItem = DashboardNavItem.Calculator },
            onAiInsightsButtonClick = { selectedItem = DashboardNavItem.Insights },
            onAddSipButtonClick = onAddSipButtonClick
        )

    }
}

@Composable
fun ContentScreen(
    modifier: Modifier = Modifier, selectedItem: DashboardNavItem,
    onAddSipButtonClick: () -> Unit = {},
    onCalculatorButtonClick: () -> Unit = {},
    onAiInsightsButtonClick: () -> Unit = {},
) {

    when (selectedItem) {

        DashboardNavItem.Home -> HomeScreen(
            modifier = modifier,
            onCalculatorButtonClick = onCalculatorButtonClick,
            onAiInsightsButtonClick = onAiInsightsButtonClick,
            onAddSipButtonClick = onAddSipButtonClick
        )

        DashboardNavItem.Portfolio -> PortfolioScreen(modifier = modifier)

        DashboardNavItem.Calculator -> CalculatorScreen(modifier = modifier)

        DashboardNavItem.Insights -> InsightsScreen(modifier = modifier)

        DashboardNavItem.Profile -> ProfileScreen(modifier = modifier)
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardScreenPreview() {
    SIPSenseAITheme {
        DashboardScreen()
    }
}