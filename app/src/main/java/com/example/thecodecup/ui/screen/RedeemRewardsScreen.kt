package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RedeemRewardsViewModel(
    private val rewardsRepository: RewardsRepository
) : ViewModel() {

    private val _redeemableItems = MutableStateFlow<List<RedeemableItem>>(emptyList())
    val redeemableItems: StateFlow<List<RedeemableItem>> = _redeemableItems.asStateFlow()

    private val _totalPoints = MutableStateFlow(0)
    val totalPoints: StateFlow<Int> = _totalPoints.asStateFlow()

    init {
        viewModelScope.launch {
            rewardsRepository.getAllRedeemableItems().collect { _redeemableItems.value = it }
        }
        viewModelScope.launch {
            rewardsRepository.getTotalPoints().collect { _totalPoints.value = it }
        }
    }

    fun redeemItem(item: RedeemableItem) {
        viewModelScope.launch {
            rewardsRepository.redeemItem(item.pointsCost)
        }
    }

    class Factory(
        private val rewardsRepository: RewardsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RedeemRewardsViewModel(rewardsRepository) as T
        }
    }
}

@Composable
fun RedeemRewardsScreen(
    viewModel: RedeemRewardsViewModel
) {
    // TODO: display total points, list of RedeemableItemCard items with redeem buttons, disable when insufficient points
}
