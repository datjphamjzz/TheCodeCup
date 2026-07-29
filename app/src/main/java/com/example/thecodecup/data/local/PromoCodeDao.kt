package com.example.thecodecup.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.thecodecup.data.model.PromoCode

@Dao
interface PromoCodeDao {
    @Query("SELECT * FROM promocode WHERE code = :code")
    suspend fun getByCode(code: String): PromoCode?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(codes: List<PromoCode>)
}
