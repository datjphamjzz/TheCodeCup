package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.thecodecup.data.model.CoffeeItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CoffeeItemDao {
    @Query("SELECT * FROM coffeeitem")
    fun getAllCoffeeItems(): Flow<List<CoffeeItem>>

    @Query("SELECT * FROM coffeeitem WHERE id = :id")
    suspend fun getCoffeeItemById(id: Int): CoffeeItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CoffeeItem>)

    @Delete
    suspend fun delete(item: CoffeeItem)
}
