package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.thecodecup.data.model.RewardPointsEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface RewardPointsEntryDao {
    @Query("SELECT * FROM rewardpointsentry ORDER BY date DESC")
    fun getAllEntries(): Flow<List<RewardPointsEntry>>

    @Query("SELECT COALESCE(SUM(pointsAwarded), 0) FROM rewardpointsentry")
    fun getTotalPoints(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: RewardPointsEntry)
}
