package com.example.thecodecup.ui.navigation

object NavRoutes {
    const val HOME = "home"
    const val DETAILS = "details/{coffeeItemId}"
    const val MY_CART = "my_cart"
    const val ORDER_SUCCESS = "order_success/{orderId}"
    const val MY_ORDERS = "my_orders"
    const val REWARDS = "rewards"
    const val REDEEM_REWARDS = "redeem_rewards"
    const val PROFILE = "profile"

    fun details(coffeeItemId: Int) = "details/$coffeeItemId"
    fun orderSuccess(orderId: Int) = "order_success/$orderId"
}
