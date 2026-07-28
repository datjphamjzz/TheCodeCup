package com.example.thecodecup.ui.components

import androidx.compose.runtime.Composable
import com.example.thecodecup.data.model.Order

@Composable
fun OrderCard(
    order: Order,
    onSwipeToComplete: () -> Unit
) {
    // TODO: display order summary, status badge; implement SwipeToDismissBox for status transition
}
