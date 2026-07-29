package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.thecodecup.data.model.RedeemedReward
import kotlinx.coroutines.flow.Flow

@Dao
interface RedeemedRewardDao {
    @Query("SELECT * FROM redeemedreward ORDER BY redeemedDate DESC")
    fun getAll(): Flow<List<RedeemedReward>>

    @Query("SELECT * FROM redeemedreward WHERE isUsed = 0 ORDER BY redeemedDate DESC")
    fun getUnused(): Flow<List<RedeemedReward>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reward: RedeemedReward)

    @Update
    suspend fun update(reward: RedeemedReward)
}
