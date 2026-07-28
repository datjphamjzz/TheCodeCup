package com.example.thecodecup.ui.screen.redeemrewards

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RedeemRewardsScreenRoute() {
    val viewModel: RedeemRewardsViewModel = viewModel(factory = RedeemRewardsViewModel.Factory)
    RedeemRewardsScreen()
}

@Composable
fun RedeemRewardsScreen() {

}
