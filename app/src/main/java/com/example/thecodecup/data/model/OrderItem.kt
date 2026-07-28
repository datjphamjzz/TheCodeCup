package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class OrderItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val orderId: Int,
    val coffeeItemId: Int,
    val name: String,
    val quantity: Int,
    val customization: String,
    val unitPrice: Double
)
