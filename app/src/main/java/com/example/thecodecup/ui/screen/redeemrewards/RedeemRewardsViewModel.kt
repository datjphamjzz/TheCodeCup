package com.example.thecodecup.ui.screen.redeemrewards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.repository.RewardsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY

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

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val rewardsRepository = application.container.rewardsRepository
                RedeemRewardsViewModel(
                    rewardsRepository = rewardsRepository
                )
            }
        }
    }
}