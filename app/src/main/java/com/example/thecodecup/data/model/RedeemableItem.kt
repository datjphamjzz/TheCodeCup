package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RedeemableItem(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String,
    val pointsCost: Int,
    val imageRes: String
)
