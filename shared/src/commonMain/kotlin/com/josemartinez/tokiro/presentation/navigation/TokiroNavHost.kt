package com.josemartinez.tokiro.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.josemartinez.tokiro.presentation.schedule.ScheduleScreen
import com.josemartinez.tokiro.presentation.calendar.CalendarScreen
import com.josemartinez.tokiro.presentation.categories.CategoriesScreen
import com.josemartinez.tokiro.presentation.settings.SettingsScreen

@Composable
fun TokiroNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = NavigationScreen.SCHEDULE.route,
        modifier = modifier
    ) {
        composable(NavigationScreen.SCHEDULE.route) {
            ScheduleScreen()
        }

        composable(NavigationScreen.CALENDAR.route) {
            CalendarScreen()
        }

        composable(NavigationScreen.CATEGORIES.route) {
            CategoriesScreen()
        }

        composable(NavigationScreen.SETTINGS.route) {
            SettingsScreen()
        }
    }
}