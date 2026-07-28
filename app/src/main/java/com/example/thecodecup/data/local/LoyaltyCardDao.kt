package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.thecodecup.data.model.LoyaltyCard
import kotlinx.coroutines.flow.Flow

@Dao
interface LoyaltyCardDao {
    @Query("SELECT * FROM loyaltycard WHERE id = 1")
    fun getLoyaltyCard(): Flow<LoyaltyCard?>

    @Query("SELECT * FROM loyaltycard WHERE id = 1")
    suspend fun getLoyaltyCardOnce(): LoyaltyCard?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(card: LoyaltyCard)

    @Update
    suspend fun update(card: LoyaltyCard)
}
