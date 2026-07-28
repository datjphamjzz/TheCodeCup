package com.example.thecodecup.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.thecodecup.di.AppContainer
import com.example.thecodecup.ui.screen.DetailsScreen
import com.example.thecodecup.ui.screen.HomeScreen
import com.example.thecodecup.ui.screen.MyCartScreen
import com.example.thecodecup.ui.screen.MyOrdersScreen
import com.example.thecodecup.ui.screen.OrderSuccessScreen
import com.example.thecodecup.ui.screen.ProfileScreen
import com.example.thecodecup.ui.screen.RedeemRewardsScreen
import com.example.thecodecup.ui.screen.RewardsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    appContainer: AppContainer
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME
    ) {
        composable(NavRoutes.HOME) {
            HomeScreen(
                // TODO: pass repositories and nav actions
            )
        }
        composable(
            route = NavRoutes.DETAILS,
            arguments = listOf(androidx.navigation.NavType.IntType("coffeeItemId"))
        ) {
            DetailsScreen(
                // TODO: pass arguments and repositories
            )
        }
        composable(NavRoutes.MY_CART) {
            MyCartScreen(
                // TODO
            )
        }
        composable(
            route = NavRoutes.ORDER_SUCCESS,
            arguments = listOf(androidx.navigation.NavType.IntType("orderId"))
        ) {
            OrderSuccessScreen(
                // TODO
            )
        }
        composable(NavRoutes.MY_ORDERS) {
            MyOrdersScreen(
                // TODO
            )
        }
        composable(NavRoutes.REWARDS) {
            RewardsScreen(
                // TODO
            )
        }
        composable(NavRoutes.REDEEM_REWARDS) {
            RedeemRewardsScreen(
                // TODO
            )
        }
        composable(NavRoutes.PROFILE) {
            ProfileScreen(
                // TODO
            )
        }
    }
}
