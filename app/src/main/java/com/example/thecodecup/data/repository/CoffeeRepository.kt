package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.CoffeeItem
import kotlinx.coroutines.flow.Flow

interface CoffeeRepository {
    fun getAllCoffeeItems(): Flow<List<CoffeeItem>>
    suspend fun getCoffeeItemById(id: Int): CoffeeItem?
    suspend fun seedCoffeeItems(items: List<CoffeeItem>)
}

class CoffeeRepositoryImpl(
    private val coffeeItemDao: com.example.thecodecup.data.local.CoffeeItemDao
) : CoffeeRepository {
    override fun getAllCoffeeItems(): Flow<List<CoffeeItem>> = coffeeItemDao.getAllCoffeeItems()

    override suspend fun getCoffeeItemById(id: Int): CoffeeItem? = coffeeItemDao.getCoffeeItemById(id)

    override suspend fun seedCoffeeItems(items: List<CoffeeItem>) = coffeeItemDao.insertAll(items)
}
