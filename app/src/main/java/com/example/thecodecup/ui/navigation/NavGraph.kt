package com.example.thecodecup.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.thecodecup.ui.screen.details.DetailsScreenRoute
import com.example.thecodecup.ui.screen.home.HomeScreenRoute
import com.example.thecodecup.ui.screen.mycart.MyCartScreenRoute
import com.example.thecodecup.ui.screen.myorders.MyOrdersScreenRoute
import com.example.thecodecup.ui.screen.ordersucess.OrderSuccessScreen
import com.example.thecodecup.ui.screen.profile.ProfileScreenRoute
import com.example.thecodecup.ui.screen.redeemrewards.RedeemRewardsScreenRoute
import com.example.thecodecup.ui.screen.rewards.RewardsScreenRoute

@Composable
fun NavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME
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
                onCartClick = { navController.navigate(NavRoutes.MY_CART) }
            )
        }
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
                onTrackOrder = { navController.navigate(NavRoutes.MY_ORDERS) },
                onBackToHome = { navController.navigate(NavRoutes.HOME) }
            )
        }
        composable(NavRoutes.MY_ORDERS) {
            MyOrdersScreenRoute()
        }
        composable(NavRoutes.REWARDS) {
            RewardsScreenRoute(
                onRedeemClick = { navController.navigate(NavRoutes.REDEEM_REWARDS) }
            )
        }
        composable(NavRoutes.REDEEM_REWARDS) {
            RedeemRewardsScreenRoute()
        }
        composable(NavRoutes.PROFILE) {
            ProfileScreenRoute()
        }
    }
}
