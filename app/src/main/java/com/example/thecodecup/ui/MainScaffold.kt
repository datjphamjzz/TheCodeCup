package com.example.thecodecup.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.thecodecup.ui.components.BottomNavBar
import com.example.thecodecup.ui.navigation.NavGraph
import com.example.thecodecup.ui.navigation.NavRoutes

@Composable
fun MainScaffold() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentParentRoute = navBackStackEntry?.destination?.parent?.route

    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = currentParentRoute,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->
        NavGraph(
            navController = navController,
        )
    }
}
