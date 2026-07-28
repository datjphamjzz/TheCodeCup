package com.example.thecodecup.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.repository.CoffeeRepository
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY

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
        viewModelScope.launch {
            rewardsRepository.resetStamps()
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val coffeeRepository = application.container.coffeeRepository
                val rewardsRepository = application.container.rewardsRepository
                HomeViewModel(
                    coffeeRepository = coffeeRepository,
                    rewardsRepository = rewardsRepository
                )
            }
        }
    }
}