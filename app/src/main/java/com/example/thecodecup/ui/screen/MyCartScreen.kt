package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyCartViewModel(
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    init {
        viewModelScope.launch {
            cartRepository.getAllCartItems().collect { _cartItems.value = it }
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch { cartRepository.removeFromCart(item) }
    }

    fun checkout() {
        // TODO: create Order, clear cart, navigate to OrderSuccess
    }

    val totalPrice: Double
        get() = _cartItems.value.sumOf { it.quantity * it.unitPrice }

    class Factory(
        private val cartRepository: CartRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MyCartViewModel(cartRepository) as T
        }
    }
}

@Composable
fun MyCartScreen(
    viewModel: MyCartViewModel,
    onCheckout: (Int) -> Unit
) {
    // TODO: render cart items with CartItemCard, total price display, checkout button
}
