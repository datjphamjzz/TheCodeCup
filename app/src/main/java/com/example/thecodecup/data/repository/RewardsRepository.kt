package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.model.RewardPointsEntry
import kotlinx.coroutines.flow.Flow

interface RewardsRepository {
    fun getLoyaltyCard(): Flow<LoyaltyCard?>
    suspend fun getLoyaltyCardOnce(): LoyaltyCard?
    suspend fun incrementStamp()
    suspend fun resetStamps()
    fun getAllPointsEntries(): Flow<List<RewardPointsEntry>>
    fun getTotalPoints(): Flow<Int>
    suspend fun awardPoints(orderId: Int, points: Int)
    fun getAllRedeemableItems(): Flow<List<RedeemableItem>>
    suspend fun getRedeemableItemById(id: Int): RedeemableItem?
    suspend fun seedRedeemableItems(items: List<RedeemableItem>)
    suspend fun redeemItem(pointsCost: Int): Boolean
}

class RewardsRepositoryImpl(
    private val loyaltyCardDao: com.example.thecodecup.data.local.LoyaltyCardDao,
    private val rewardPointsEntryDao: com.example.thecodecup.data.local.RewardPointsEntryDao,
    private val redeemableItemDao: com.example.thecodecup.data.local.RedeemableItemDao
) : RewardsRepository {
    override fun getLoyaltyCard(): Flow<LoyaltyCard?> = loyaltyCardDao.getLoyaltyCard()

    override suspend fun getLoyaltyCardOnce(): LoyaltyCard? = loyaltyCardDao.getLoyaltyCardOnce()

    override suspend fun incrementStamp() {
        // TODO: increment stampCount by 1, cap at 8
    }

    override suspend fun resetStamps() {
        // TODO: set stampCount to 0
    }

    override fun getAllPointsEntries(): Flow<List<RewardPointsEntry>> = rewardPointsEntryDao.getAllEntries()

    override fun getTotalPoints(): Flow<Int> = rewardPointsEntryDao.getTotalPoints()

    override suspend fun awardPoints(orderId: Int, points: Int) {
        // TODO: insert RewardPointsEntry
    }

    override fun getAllRedeemableItems(): Flow<List<RedeemableItem>> = redeemableItemDao.getAllRedeemableItems()

    override suspend fun getRedeemableItemById(id: Int): RedeemableItem? = redeemableItemDao.getRedeemableItemById(id)

    override suspend fun seedRedeemableItems(items: List<RedeemableItem>) = redeemableItemDao.insertAll(items)

    override suspend fun redeemItem(pointsCost: Int): Boolean {
        // TODO: check total points >= pointsCost, deduct points, return true if successful
        return false
    }
}
