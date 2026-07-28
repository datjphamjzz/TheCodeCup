package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CoffeeItem(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String,
    val basePrice: Double,
    val imageRes: Int,
    val type: ItemType
)
