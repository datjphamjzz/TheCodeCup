package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderStatus
import com.example.thecodecup.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyOrdersViewModel(
    private val orderRepository: OrderRepository
) : ViewModel() {

    private val _ongoingOrders = MutableStateFlow<List<Order>>(emptyList())
    val ongoingOrders: StateFlow<List<Order>> = _ongoingOrders.asStateFlow()

    private val _completedOrders = MutableStateFlow<List<Order>>(emptyList())
    val completedOrders: StateFlow<List<Order>> = _completedOrders.asStateFlow()

    init {
        viewModelScope.launch {
            orderRepository.getOrdersByStatus(OrderStatus.ONGOING).collect { _ongoingOrders.value = it }
        }
        viewModelScope.launch {
            orderRepository.getOrdersByStatus(OrderStatus.COMPLETED).collect { _completedOrders.value = it }
        }
    }

    fun markAsCompleted(order: Order) {
        viewModelScope.launch {
            orderRepository.updateOrderStatus(order.copy(status = OrderStatus.COMPLETED))
        }
    }

    class Factory(
        private val orderRepository: OrderRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MyOrdersViewModel(orderRepository) as T
        }
    }
}

@Composable
fun MyOrdersScreen(
    viewModel: MyOrdersViewModel
) {
    // TODO: two sections - ongoing orders and completed orders, using OrderCard with swipe to complete
}
