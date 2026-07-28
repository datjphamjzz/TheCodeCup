package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.thecodecup.data.model.RedeemableItem
import kotlinx.coroutines.flow.Flow

@Dao
interface RedeemableItemDao {
    @Query("SELECT * FROM redeemableitem")
    fun getAllRedeemableItems(): Flow<List<RedeemableItem>>

    @Query("SELECT * FROM redeemableitem WHERE id = :id")
    suspend fun getRedeemableItemById(id: Int): RedeemableItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<RedeemableItem>)

    @Delete
    suspend fun delete(item: RedeemableItem)
}
