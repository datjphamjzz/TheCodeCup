package com.example.thecodecup.ui.screen.rewards

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RewardsScreenRoute(
    onRedeemClick: () -> Unit
) {
    val viewModel: RewardsViewModel = viewModel(factory = RewardsViewModel.Factory)
    RewardsScreen(
        onRedeemClick = onRedeemClick
    )
}

@Composable
fun RewardsScreen(
    onRedeemClick: () -> Unit
) {

}
