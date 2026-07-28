package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class LoyaltyCard(
    @PrimaryKey val id: Int = 1,
    val stampCount: Int
)
