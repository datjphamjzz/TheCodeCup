package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RewardPointsEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val orderId: Int,
    val pointsAwarded: Int,
    val date: Long
)
