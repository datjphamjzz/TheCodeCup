package com.example.thecodecup.ui.screen.rewards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.RedeemedReward
import com.example.thecodecup.data.model.RewardPointsEntry
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication

class RewardsViewModel(
    private val rewardsRepository: RewardsRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _loyaltyCard = MutableStateFlow<LoyaltyCard?>(null)
    val loyaltyCard: StateFlow<LoyaltyCard?> = _loyaltyCard.asStateFlow()

    private val _pointsEntries = MutableStateFlow<List<RewardPointsEntry>>(emptyList())
    val pointsEntries: StateFlow<List<RewardPointsEntry>> = _pointsEntries.asStateFlow()

    private val _totalPoints = MutableStateFlow(0)
    val totalPoints: StateFlow<Int> = _totalPoints.asStateFlow()

    private val _unusedVouchers = MutableStateFlow<List<RedeemedReward>>(emptyList())
    val unusedVouchers: StateFlow<List<RedeemedReward>> = _unusedVouchers.asStateFlow()

    private val _navigateToCart = MutableStateFlow(false)
    val navigateToCart: StateFlow<Boolean> = _navigateToCart.asStateFlow()

    private val _claimMessage = MutableStateFlow<String?>(null)
    val claimMessage: StateFlow<String?> = _claimMessage.asStateFlow()

    init {
        viewModelScope.launch {
            rewardsRepository.getLoyaltyCard().collect { _loyaltyCard.value = it }
        }
        viewModelScope.launch {
            rewardsRepository.getAllPointsEntries().collect { _pointsEntries.value = it }
        }
        viewModelScope.launch {
            rewardsRepository.getTotalPoints().collect { _totalPoints.value = it }
        }
        viewModelScope.launch {
            rewardsRepository.getUnusedVouchers().collect { _unusedVouchers.value = it }
        }
    }

    fun onResetStamps() {
        viewModelScope.launch {
            rewardsRepository.awardPoints(-2, 20)
            rewardsRepository.resetStamps()
            _claimMessage.value = "You earned 20 bonus points!"
        }
    }

    fun clearClaimMessage() {
        _claimMessage.value = null
    }

    fun useVoucher(voucher: RedeemedReward) {
        viewModelScope.launch {
            rewardsRepository.markVoucherAsUsed(voucher.id)
            cartRepository.addToCart(
                CartItem(
                    coffeeItemId = -1,
                    name = voucher.itemName,
                    quantity = 1,
                    selectedOptions = emptyMap(),
                    unitPrice = 0.0
                )
            )
            _navigateToCart.value = true
        }
    }

    fun onNavigatedToCart() {
        _navigateToCart.value = false
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val container = application.container
                RewardsViewModel(
                    rewardsRepository = container.rewardsRepository,
                    cartRepository = container.cartRepository
                )
            }
        }
    }
}
