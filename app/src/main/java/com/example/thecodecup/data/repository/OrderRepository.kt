package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderItem
import com.example.thecodecup.data.model.OrderStatus
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getAllOrders(): Flow<List<Order>>
    fun getOrdersByStatus(status: OrderStatus): Flow<List<Order>>
    fun getOrderItems(orderId: Int): Flow<List<OrderItem>>
    suspend fun placeOrder(order: Order, items: List<OrderItem>): Long
    suspend fun updateOrderStatus(order: Order)
    suspend fun updateRating(orderId: Int, rating: Int)
}

class OrderRepositoryImpl(
    private val orderDao: com.example.thecodecup.data.local.OrderDao,
    private val orderItemDao: com.example.thecodecup.data.local.OrderItemDao
) : OrderRepository {
    override fun getAllOrders(): Flow<List<Order>> = orderDao.getAllOrders()

    override fun getOrdersByStatus(status: OrderStatus): Flow<List<Order>> = orderDao.getOrdersByStatus(status)

    override fun getOrderItems(orderId: Int): Flow<List<OrderItem>> = orderItemDao.getItemsForOrder(orderId)

    override suspend fun placeOrder(order: Order, items: List<OrderItem>): Long {
        val orderId = orderDao.insert(order)
        orderItemDao.insertAll(items.map { it.copy(orderId = orderId.toInt()) })
        return orderId
    }

    override suspend fun updateOrderStatus(order: Order) = orderDao.update(order)

    override suspend fun updateRating(orderId: Int, rating: Int) = orderDao.updateRating(orderId, rating)
}
