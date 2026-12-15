package com.josemartinez.tokiro

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.josemartinez.tokiro.presentation.components.TokiroTopBar
import com.josemartinez.tokiro.presentation.navigation.BottomNavigationBar
import com.josemartinez.tokiro.presentation.navigation.NavigationScreen
import com.josemartinez.tokiro.presentation.navigation.TokiroNavHost
import com.josemartinez.tokiro.presentation.theme.TokiroTheme

@Composable
@Preview
fun App() {

    val darkMode = isSystemInDarkTheme()

    TokiroTheme(darkMode = darkMode) {

        val navController = rememberNavController()

        val backStackEntry by
        navController.currentBackStackEntryAsState()

        val currentRoute = backStackEntry?.destination?.route
            ?: NavigationScreen.SCHEDULE.route

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,

            topBar = {
                TokiroTopBar(darkMode = darkMode)
            },

            bottomBar = {
                BottomNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { screen ->

                        navController.navigate(screen.route) {

                            popUpTo(NavigationScreen.SCHEDULE.route) {
                                saveState = true
                            }

                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

        ) { innerPadding ->

            TokiroNavHost(
                navController = navController,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}