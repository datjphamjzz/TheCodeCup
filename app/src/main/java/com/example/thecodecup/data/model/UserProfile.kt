package com.example.thecodecup.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val email: String,
    val phone: String,
    val avatarUri: String?,
    val address: String = ""
)
