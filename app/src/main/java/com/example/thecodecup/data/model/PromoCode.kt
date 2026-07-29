package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class PromoCode(
    @PrimaryKey val code: String,
    val discountPercent: Int,
    val isActive: Boolean = true
)
