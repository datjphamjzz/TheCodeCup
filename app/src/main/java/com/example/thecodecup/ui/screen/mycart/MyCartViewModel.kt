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
import com.example.thecodecup.data.model.PromoCode
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.OrderRepository
import com.example.thecodecup.data.repository.PromoCodeRepository
import com.example.thecodecup.data.repository.RewardsRepository
import com.example.thecodecup.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyCartViewModel(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val rewardsRepository: RewardsRepository,
    private val userRepository: UserRepository,
    private val promoCodeRepository: PromoCodeRepository,
) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _deliveryAddress = MutableStateFlow("")
    val deliveryAddress: StateFlow<String> = _deliveryAddress.asStateFlow()

    private val _profileAddress = MutableStateFlow("")
    val profileAddress: StateFlow<String> = _profileAddress.asStateFlow()

    private val _promoInput = MutableStateFlow("")
    val promoInput: StateFlow<String> = _promoInput.asStateFlow()

    private val _appliedPromo = MutableStateFlow<PromoCode?>(null)
    val appliedPromo: StateFlow<PromoCode?> = _appliedPromo.asStateFlow()

    private val _promoError = MutableStateFlow<String?>(null)
    val promoError: StateFlow<String?> = _promoError.asStateFlow()

    init {
        viewModelScope.launch {
            cartRepository.getAllCartItems().collect { _cartItems.value = it }
        }
        viewModelScope.launch {
            val profile = userRepository.getProfileOnce()
            if (profile != null) {
                _deliveryAddress.value = profile.address
                _profileAddress.value = profile.address
            }
        }
    }

    fun updateDeliveryAddress(address: String) {
        _deliveryAddress.value = address
    }

    fun updatePromoInput(input: String) {
        _promoInput.value = input
        _promoError.value = null
    }

    fun applyPromoCode() {
        viewModelScope.launch {
            val code = _promoInput.value.trim()
            if (code.isBlank()) return@launch
            val promo = promoCodeRepository.validateCode(code)
            if (promo != null) {
                _appliedPromo.value = promo
                _promoInput.value = ""
                _promoError.value = null
            } else {
                _promoError.value = "Invalid or expired code"
            }
        }
    }

    fun removePromoCode() {
        _appliedPromo.value = null
        _promoError.value = null
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            cartRepository.removeFromCart(item)
        }
    }

    private val rawTotal: Double
        get() = _cartItems.value.sumOf { it.quantity * it.unitPrice }

    private val discountPercent: Int
        get() = _appliedPromo.value?.discountPercent ?: 0

    private val discountAmount: Double
        get() = rawTotal * discountPercent / 100.0

    val totalPrice: Double
        get() = rawTotal - discountAmount

    val pointsToEarn: Int
        get() = (_cartItems.value
            .filter { it.coffeeItemId != -1 }
            .sumOf { it.quantity * it.unitPrice } * (100 - discountPercent) / 100)
            .toInt()

    fun checkout(onSuccess: (Int) -> Unit) {
        viewModelScope.launch {
            val items = _cartItems.value
            if (items.isEmpty()) return@launch

            val total = totalPrice
            val order = Order(
                orderDate = System.currentTimeMillis(),
                totalAmount = total,
                status = OrderStatus.ONGOING,
                deliveryAddress = _deliveryAddress.value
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

            val totalUnits = items.filter { it.coffeeItemId != -1 }.sumOf { it.quantity }
            val orderId = orderRepository.placeOrder(order, orderItems)
            cartRepository.clearCart()
            _appliedPromo.value = null
            rewardsRepository.incrementStamps(totalUnits)
            rewardsRepository.awardPoints(orderId.toInt(), total.toInt())
            onSuccess(orderId.toInt())
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val container = application.container
                MyCartViewModel(
                    cartRepository = container.cartRepository,
                    orderRepository = container.orderRepository,
                    rewardsRepository = container.rewardsRepository,
                    userRepository = container.userRepository,
                    promoCodeRepository = container.promoCodeRepository,
                )
            }
        }
    }
}
