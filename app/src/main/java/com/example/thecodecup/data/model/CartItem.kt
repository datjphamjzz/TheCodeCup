package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CartItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val coffeeItemId: Int,
    val name: String,
    val quantity: Int,
    val selectedOptions: Map<String, String>,
    val unitPrice: Double
)
