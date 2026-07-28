package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.RewardPointsEntry
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RewardsViewModel(
    private val rewardsRepository: RewardsRepository
) : ViewModel() {

    private val _loyaltyCard = MutableStateFlow<LoyaltyCard?>(null)
    val loyaltyCard: StateFlow<LoyaltyCard?> = _loyaltyCard.asStateFlow()

    private val _pointsEntries = MutableStateFlow<List<RewardPointsEntry>>(emptyList())
    val pointsEntries: StateFlow<List<RewardPointsEntry>> = _pointsEntries.asStateFlow()

    private val _totalPoints = MutableStateFlow(0)
    val totalPoints: StateFlow<Int> = _totalPoints.asStateFlow()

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
    }

    fun onResetStamps() {
        viewModelScope.launch { rewardsRepository.resetStamps() }
    }

    class Factory(
        private val rewardsRepository: RewardsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RewardsViewModel(rewardsRepository) as T
        }
    }
}

@Composable
fun RewardsScreen(
    viewModel: RewardsViewModel,
    onRedeemClick: () -> Unit
) {
    // TODO: display loyalty card with stamp progress, total points, points history list, redeem button
}
