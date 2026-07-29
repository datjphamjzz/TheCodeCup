package com.example.thecodecup.ui.screen.myorders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication
import kotlinx.coroutines.ExperimentalCoroutinesApi
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderItem
import com.example.thecodecup.data.model.OrderStatus
import com.example.thecodecup.data.repository.OrderRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class OrderWithItems(
    val order: Order,
    val items: List<OrderItem>
)

@OptIn(ExperimentalCoroutinesApi::class)
class MyOrdersViewModel(
    private val orderRepository: OrderRepository
) : ViewModel() {

    val ongoingOrders: StateFlow<List<OrderWithItems>> =
        orderRepository.getOrdersByStatus(OrderStatus.ONGOING)
            .mapLatest { orders ->
                orders.map { order ->
                    val items = orderRepository.getOrderItems(order.id).first()
                    OrderWithItems(order, items)
                }
            }
            .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val completedOrders: StateFlow<List<OrderWithItems>> =
        orderRepository.getOrdersByStatus(OrderStatus.COMPLETED)
            .mapLatest { orders ->
                orders.map { order ->
                    val items = orderRepository.getOrderItems(order.id).first()
                    OrderWithItems(order, items)
                }
            }
            .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun markAsCompleted(order: Order) {
        viewModelScope.launch {
            orderRepository.updateOrderStatus(order.copy(status = OrderStatus.COMPLETED))
        }
    }

    fun rateOrder(orderId: Int, rating: Int) {
        viewModelScope.launch {
            orderRepository.updateRating(orderId, rating)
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
