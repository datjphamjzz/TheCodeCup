package com.example.thecodecup.ui.screen.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.ItemOptionsConfig
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.CoffeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val coffeeRepository: CoffeeRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _coffeeItem = MutableStateFlow<CoffeeItem?>(null)
    val coffeeItem: StateFlow<CoffeeItem?> = _coffeeItem.asStateFlow()

    val cartItemCount: StateFlow<Int> = cartRepository.getAllCartItems()
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity.asStateFlow()

    private val _selectedOptions = MutableStateFlow<Map<String, String>>(emptyMap())
    val selectedOptions: StateFlow<Map<String, String>> = _selectedOptions.asStateFlow()

    val totalPrice: StateFlow<Double> = combine(
        _coffeeItem, _selectedOptions, _quantity
    ) { item, options, qty ->
        if (item == null) 0.0
        else {
            val adjustment = ItemOptionsConfig.calculatePriceAdjustment(item.type, options)
            (item.basePrice + adjustment) * qty
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    val availableOptions
        get(): List<com.example.thecodecup.data.model.OptionDef> {
            val item = _coffeeItem.value ?: return emptyList()
            return ItemOptionsConfig.getOptions(item.type)
        }

    fun loadCoffeeItem(id: Int) {
        viewModelScope.launch {
            val item = coffeeRepository.getCoffeeItemById(id)
            _coffeeItem.value = item
            if (item != null) {
                initDefaults(item)
            }
        }
    }

    private fun initDefaults(item: CoffeeItem) {
        val defaults = mutableMapOf<String, String>()
        for (option in ItemOptionsConfig.getOptions(item.type)) {
            if (option.required && option.choices.isNotEmpty()) {
                defaults[option.key] = option.choices.first().value
            }
        }
        _selectedOptions.value = defaults
    }

    fun updateOption(key: String, value: String) {
        _selectedOptions.value = _selectedOptions.value + (key to value)
    }

    fun updateQuantity(qty: Int) {
        _quantity.value = qty.coerceAtLeast(1)
    }

    fun addToCart() {
        val item = _coffeeItem.value ?: return
        val options = _selectedOptions.value
        val qty = _quantity.value
        val adjustment = ItemOptionsConfig.calculatePriceAdjustment(item.type, options)
        val unitPrice = item.basePrice + adjustment

        val customization = ItemOptionsConfig.formatCustomizations(item.type, options)

        viewModelScope.launch {
            cartRepository.addToCart(
                CartItem(
                    coffeeItemId = item.id,
                    name = item.name,
                    quantity = qty,
                    selectedOptions = options,
                    unitPrice = unitPrice
                )
            )
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val coffeeRepository = application.container.coffeeRepository
                val cartRepository = application.container.cartRepository
                DetailsViewModel(
                    coffeeRepository = coffeeRepository,
                    cartRepository = cartRepository
                )
            }
        }
    }
}
