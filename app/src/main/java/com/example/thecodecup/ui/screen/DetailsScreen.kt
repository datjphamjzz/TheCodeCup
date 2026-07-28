package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.CoffeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val coffeeRepository: CoffeeRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _coffeeItem = MutableStateFlow<CoffeeItem?>(null)
    val coffeeItem: StateFlow<CoffeeItem?> = _coffeeItem.asStateFlow()

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity.asStateFlow()

    private val _selectedOptions = MutableStateFlow<Map<String, String>>(emptyMap())
    val selectedOptions: StateFlow<Map<String, String>> = _selectedOptions.asStateFlow()

    fun loadCoffeeItem(id: Int) {
        viewModelScope.launch {
            _coffeeItem.value = coffeeRepository.getCoffeeItemById(id)
        }
    }

    fun updateOption(key: String, value: String) {
        _selectedOptions.value = _selectedOptions.value + (key to value)
    }

    fun updateQuantity(qty: Int) {
        _quantity.value = qty.coerceAtLeast(1)
    }

    fun addToCart() {
        // TODO: create CartItem and add via cartRepository.addToCart()
    }

    class Factory(
        private val coffeeRepository: CoffeeRepository,
        private val cartRepository: CartRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DetailsViewModel(coffeeRepository, cartRepository) as T
        }
    }
}

@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    coffeeItemId: Int,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit
) {
    // TODO: display coffee item details, customization controls (shot, size, ice), quantity selector, add to cart button, dynamic price
}
