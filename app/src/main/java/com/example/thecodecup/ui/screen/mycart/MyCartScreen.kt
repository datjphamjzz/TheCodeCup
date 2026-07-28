package com.example.thecodecup.ui.screen.mycart

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MyCartScreenRoute(
    onCheckout: (Int) -> Unit
) {
    val viewModel: MyCartViewModel = viewModel(factory = MyCartViewModel.Factory)
    MyCartScreen(
        onCheckout = onCheckout
    )
}

@Composable
fun MyCartScreen(
    onCheckout: (Int) -> Unit
) {

}
