package com.example.thecodecup.ui.screen.myorders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderStatus
import com.example.thecodecup.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer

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

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val orderRepository = application.container.orderRepository
                MyOrdersViewModel(
                    orderRepository = orderRepository
                )
            }
        }
    }
}