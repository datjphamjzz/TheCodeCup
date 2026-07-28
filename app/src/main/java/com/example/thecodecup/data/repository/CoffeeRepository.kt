package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.ItemType
import kotlinx.coroutines.flow.Flow

interface CoffeeRepository {
    fun getAllCoffeeItems(): Flow<List<CoffeeItem>>
    suspend fun getCoffeeItemById(id: Int): CoffeeItem?
    fun getCoffeeItemsByType(type: ItemType): Flow<List<CoffeeItem>>
    fun getDistinctTypes(): Flow<List<ItemType>>
    suspend fun seedCoffeeItems(items: List<CoffeeItem>)
}

class CoffeeRepositoryImpl(
    private val coffeeItemDao: com.example.thecodecup.data.local.CoffeeItemDao
) : CoffeeRepository {
    override fun getAllCoffeeItems(): Flow<List<CoffeeItem>> = coffeeItemDao.getAllCoffeeItems()

    override suspend fun getCoffeeItemById(id: Int): CoffeeItem? = coffeeItemDao.getCoffeeItemById(id)

    override fun getCoffeeItemsByType(type: ItemType): Flow<List<CoffeeItem>> = coffeeItemDao.getCoffeeItemsByType(type)

    override fun getDistinctTypes(): Flow<List<ItemType>> = coffeeItemDao.getDistinctTypes()

    override suspend fun seedCoffeeItems(items: List<CoffeeItem>) = coffeeItemDao.insertAll(items)
}
