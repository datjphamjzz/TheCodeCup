package com.example.thecodecup.ui.screen.profile

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProfileScreenRoute() {
    val viewModel: ProfileViewModel = viewModel(factory = ProfileViewModel.Factory)
    ProfileScreen()
}

@Composable
fun ProfileScreen() {

}
