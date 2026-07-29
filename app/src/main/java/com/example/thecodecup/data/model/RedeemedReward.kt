package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RedeemedReward(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemName: String,
    val pointsCost: Int,
    val redeemedDate: Long,
    val isUsed: Boolean = false
)
