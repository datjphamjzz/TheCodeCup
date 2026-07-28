package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getAllCartItems(): Flow<List<CartItem>>
    suspend fun addToCart(item: CartItem)
    suspend fun removeFromCart(item: CartItem)
    suspend fun clearCart()
}

class CartRepositoryImpl(
    private val cartItemDao: com.example.thecodecup.data.local.CartItemDao
) : CartRepository {
    override fun getAllCartItems(): Flow<List<CartItem>> = cartItemDao.getAllCartItems()

    override suspend fun addToCart(item: CartItem) = cartItemDao.insert(item)

    override suspend fun removeFromCart(item: CartItem) = cartItemDao.delete(item)

    override suspend fun clearCart() = cartItemDao.clearCart()
}
