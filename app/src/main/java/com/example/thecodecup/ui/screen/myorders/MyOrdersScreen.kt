package com.example.thecodecup.ui.screen.myorders

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MyOrdersScreenRoute() {
    val viewModel: MyOrdersViewModel = viewModel(factory = MyOrdersViewModel.Factory)
    MyOrdersScreen()
}

@Composable
fun MyOrdersScreen() {

}
