package com.example.thecodecup.ui.screen.details

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DetailsScreenRoute(
    coffeeItemId: Int,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit
) {
    val viewModel: DetailsViewModel = viewModel(factory = DetailsViewModel.Factory)
    DetailsScreen(
        onBackClick = onBackClick,
        onCartClick = onCartClick
    )
}

@Composable
fun DetailsScreen(
    onBackClick: () -> Unit,
    onCartClick: () -> Unit
) {

}
