package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val orderDate: Long,
    val totalAmount: Double,
    val status: OrderStatus,
    val deliveryAddress: String = "",
    val rating: Int = 0
)

enum class OrderStatus {
    ONGOING,
    COMPLETED
}
