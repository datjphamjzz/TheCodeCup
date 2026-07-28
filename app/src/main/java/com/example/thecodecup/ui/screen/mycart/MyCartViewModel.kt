package com.example.thecodecup.ui.screen.mycart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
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
        viewModelScope.launch {
            cartRepository.removeFromCart(item)
        }
    }

    fun checkout() {
        // TODO: create Order, clear cart, navigate to OrderSuccess
    }

    val totalPrice: Double
        get() = _cartItems.value.sumOf { it.quantity * it.unitPrice }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val cartRepository = application.container.cartRepository
                MyCartViewModel(
                    cartRepository = cartRepository
                )
            }
        }
    }
}