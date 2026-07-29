package com.example.thecodecup.ui.screen.mycart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderItem
import com.example.thecodecup.data.model.OrderStatus
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.OrderRepository
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyCartViewModel(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val rewardsRepository: RewardsRepository,
) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    init {
        viewModelScope.launch {
            cartRepository.getAllCartItems().collect { _cartItems.value = it }
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            cartRepository.removeFromCart(item)
        }
    }

    fun checkout(onSuccess: (Int) -> Unit) {
        viewModelScope.launch {
            val items = _cartItems.value
            if (items.isEmpty()) return@launch

            val total = items.sumOf { it.quantity * it.unitPrice }
            val order = Order(
                orderDate = System.currentTimeMillis(),
                totalAmount = total,
                status = OrderStatus.ONGOING
            )

            val orderItems = items.map { cartItem ->
                OrderItem(
                    orderId = 0,
                    coffeeItemId = cartItem.coffeeItemId,
                    name = cartItem.name,
                    quantity = cartItem.quantity,
                    customization = cartItem.selectedOptions.values.joinToString(", "),
                    unitPrice = cartItem.unitPrice
                )
            }

            val totalUnits = items.sumOf { it.quantity }
            val orderId = orderRepository.placeOrder(order, orderItems)
            cartRepository.clearCart()
            rewardsRepository.incrementStamps(totalUnits)
            rewardsRepository.awardPoints(orderId.toInt(), total.toInt())
            onSuccess(orderId.toInt())
        }
    }

    val totalPrice: Double
        get() = _cartItems.value.sumOf { it.quantity * it.unitPrice }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val container = application.container
                MyCartViewModel(
                    cartRepository = container.cartRepository,
                    orderRepository = container.orderRepository,
                    rewardsRepository = container.rewardsRepository,
                )
            }
        }
    }
}
