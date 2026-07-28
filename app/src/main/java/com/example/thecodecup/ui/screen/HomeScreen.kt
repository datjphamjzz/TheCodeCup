package com.example.thecodecup.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.repository.CoffeeRepository
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val coffeeRepository: CoffeeRepository,
    private val rewardsRepository: RewardsRepository
) : ViewModel() {

    private val _coffeeItems = MutableStateFlow<List<CoffeeItem>>(emptyList())
    val coffeeItems: StateFlow<List<CoffeeItem>> = _coffeeItems.asStateFlow()

    private val _loyaltyCard = MutableStateFlow<LoyaltyCard?>(null)
    val loyaltyCard: StateFlow<LoyaltyCard?> = _loyaltyCard.asStateFlow()

    init {
        viewModelScope.launch {
            coffeeRepository.getAllCoffeeItems().collect { _coffeeItems.value = it }
        }
        viewModelScope.launch {
            rewardsRepository.getLoyaltyCard().collect { _loyaltyCard.value = it }
        }
    }

    fun onResetStamps() {
        viewModelScope.launch { rewardsRepository.resetStamps() }
    }

    class Factory(
        private val coffeeRepository: CoffeeRepository,
        private val rewardsRepository: RewardsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(coffeeRepository, rewardsRepository) as T
        }
    }
}

@androidx.compose.runtime.Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onCoffeeItemClick: (Int) -> Unit,
    onCartClick: () -> Unit
) {
    // TODO: compose header, loyalty card, coffee list with CoffeeListItem
}
