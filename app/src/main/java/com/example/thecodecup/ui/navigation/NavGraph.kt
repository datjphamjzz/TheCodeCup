package com.example.thecodecup.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.example.thecodecup.ui.screen.details.DetailsScreenRoute
import com.example.thecodecup.ui.screen.home.HomeScreenRoute
import com.example.thecodecup.ui.screen.mycart.MyCartScreenRoute
import com.example.thecodecup.ui.screen.myorders.MyOrdersScreenRoute
import com.example.thecodecup.ui.screen.ordersucess.OrderSuccessScreen
import com.example.thecodecup.ui.screen.profile.ProfileScreenRoute
import com.example.thecodecup.ui.screen.redeemrewards.RedeemRewardsScreenRoute
import com.example.thecodecup.ui.screen.rewards.RewardsScreenRoute

private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME_TAB
    ) {
        navigation(
            startDestination = NavRoutes.HOME,
            route = NavRoutes.HOME_TAB
        ) {
            composable(NavRoutes.HOME) {
                HomeScreenRoute(
                    onCoffeeItemClick = { id ->
                        navController.navigate(NavRoutes.details(id))
                    },
                )
            }
            composable(
                route = NavRoutes.DETAILS,
                arguments = listOf(
                    navArgument("coffeeItemId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val coffeeItemId = backStackEntry.arguments?.getInt("coffeeItemId") ?: return@composable
                DetailsScreenRoute(
                    coffeeItemId = coffeeItemId,
                    onBackClick = { navController.popBackStack() },
                    onCartClick = {
                        navController.navigateToTab(NavRoutes.CART_TAB)
                    }
                )
            }
        }

        navigation(
            startDestination = NavRoutes.MY_CART,
            route = NavRoutes.CART_TAB
        ) {
            composable(NavRoutes.MY_CART) {
                MyCartScreenRoute(
                    onCheckout = { orderId ->
                        navController.navigate(NavRoutes.orderSuccess(orderId))
                    }
                )
            }
            composable(
                route = NavRoutes.ORDER_SUCCESS,
                arguments = listOf(
                    navArgument("orderId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val orderId = backStackEntry.arguments?.getInt("orderId") ?: return@composable
                OrderSuccessScreen(
                    orderId = orderId,
                    onTrackOrder = {
                        navController.navigateToTab(NavRoutes.ORDERS_TAB)
                    },
                    onBackToCart = {
                        navController.popBackStack()
                    }
                )
            }
        }

        navigation(
            startDestination = NavRoutes.MY_ORDERS,
            route = NavRoutes.ORDERS_TAB
        ) {
            composable(NavRoutes.MY_ORDERS) {
                MyOrdersScreenRoute()
            }
        }

        navigation(
            startDestination = NavRoutes.REWARDS,
            route = NavRoutes.REWARDS_TAB
        ) {
            composable(NavRoutes.REWARDS) {
                RewardsScreenRoute(
                    onRedeemClick = { navController.navigate(NavRoutes.REDEEM_REWARDS) },
                    onNavigateToCart = { navController.navigateToTab(NavRoutes.CART_TAB) }
                )
            }
            composable(NavRoutes.REDEEM_REWARDS) {
                RedeemRewardsScreenRoute(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        navigation(
            startDestination = NavRoutes.PROFILE,
            route = NavRoutes.PROFILE_TAB
        ) {
            composable(NavRoutes.PROFILE) {
                ProfileScreenRoute()
            }
        }
    }
}
