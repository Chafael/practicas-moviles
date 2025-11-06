package com.activity.chafael.examenu2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.activity.chafael.examenu2.screens.DashboardScreen
import com.activity.chafael.examenu2.screens.FormScreen
import com.activity.chafael.examenu2.screens.ThemeScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Theme : Screen("theme")
    object Form : Screen("form")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToTheme = { navController.navigate(Screen.Theme.route) },
                onNavigateToForm = { navController.navigate(Screen.Form.route) }
            )
        }

        composable(Screen.Theme.route) {
            ThemeScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Form.route) {
            FormScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}