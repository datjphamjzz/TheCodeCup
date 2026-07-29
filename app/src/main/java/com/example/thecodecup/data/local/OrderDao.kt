package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Query("SELECT * FROM `order`")
    fun getAllOrders(): Flow<List<Order>>

    @Query("SELECT * FROM `order` WHERE status = :status")
    fun getOrdersByStatus(status: OrderStatus): Flow<List<Order>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(order: Order): Long

    @Update
    suspend fun update(order: Order)

    @Query("UPDATE `order` SET rating = :rating WHERE id = :orderId")
    suspend fun updateRating(orderId: Int, rating: Int)
}
