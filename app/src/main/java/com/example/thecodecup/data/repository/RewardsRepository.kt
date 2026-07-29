package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.model.RedeemedReward
import com.example.thecodecup.data.model.RewardPointsEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

interface RewardsRepository {
    fun getLoyaltyCard(): Flow<LoyaltyCard?>
    suspend fun getLoyaltyCardOnce(): LoyaltyCard?
    suspend fun incrementStamp()
    suspend fun incrementStamps(count: Int)
    suspend fun resetStamps()
    fun getAllPointsEntries(): Flow<List<RewardPointsEntry>>
    fun getTotalPoints(): Flow<Int>
    suspend fun awardPoints(orderId: Int, points: Int)
    fun getAllRedeemableItems(): Flow<List<RedeemableItem>>
    suspend fun getRedeemableItemById(id: Int): RedeemableItem?
    suspend fun seedRedeemableItems(items: List<RedeemableItem>)
    suspend fun redeemItem(pointsCost: Int): Boolean
    suspend fun createVoucher(itemName: String, pointsCost: Int)
    fun getUnusedVouchers(): Flow<List<RedeemedReward>>
    suspend fun markVoucherAsUsed(id: Int)
}

class RewardsRepositoryImpl(
    private val loyaltyCardDao: com.example.thecodecup.data.local.LoyaltyCardDao,
    private val rewardPointsEntryDao: com.example.thecodecup.data.local.RewardPointsEntryDao,
    private val redeemableItemDao: com.example.thecodecup.data.local.RedeemableItemDao,
    private val redeemedRewardDao: com.example.thecodecup.data.local.RedeemedRewardDao
) : RewardsRepository {
    override fun getLoyaltyCard(): Flow<LoyaltyCard?> = loyaltyCardDao.getLoyaltyCard()

    override suspend fun getLoyaltyCardOnce(): LoyaltyCard? = loyaltyCardDao.getLoyaltyCardOnce()

    override suspend fun incrementStamp() {
        val card = loyaltyCardDao.getLoyaltyCardOnce()
        if (card != null) {
            val newCount = (card.stampCount + 1).coerceAtMost(10)
            loyaltyCardDao.update(card.copy(stampCount = newCount))
        }
    }

    override suspend fun incrementStamps(count: Int) {
        val card = loyaltyCardDao.getLoyaltyCardOnce()
        if (card != null) {
            val newCount = (card.stampCount + count).coerceAtMost(10)
            loyaltyCardDao.update(card.copy(stampCount = newCount))
        }
    }

    override suspend fun resetStamps() {
        val card = loyaltyCardDao.getLoyaltyCardOnce()
        if (card != null) {
            loyaltyCardDao.update(card.copy(stampCount = 0))
        }
    }

    override fun getAllPointsEntries(): Flow<List<RewardPointsEntry>> = rewardPointsEntryDao.getAllEntries()

    override fun getTotalPoints(): Flow<Int> = rewardPointsEntryDao.getTotalPoints()

    override suspend fun awardPoints(orderId: Int, points: Int) {
        rewardPointsEntryDao.insert(
            RewardPointsEntry(orderId = orderId, pointsAwarded = points, date = System.currentTimeMillis())
        )
    }

    override fun getAllRedeemableItems(): Flow<List<RedeemableItem>> = redeemableItemDao.getAllRedeemableItems()

    override suspend fun getRedeemableItemById(id: Int): RedeemableItem? = redeemableItemDao.getRedeemableItemById(id)

    override suspend fun seedRedeemableItems(items: List<RedeemableItem>) = redeemableItemDao.insertAll(items)

    override suspend fun redeemItem(pointsCost: Int): Boolean {
        val totalPoints = rewardPointsEntryDao.getTotalPoints().first()
        if (totalPoints < pointsCost) return false
        rewardPointsEntryDao.insert(
            RewardPointsEntry(orderId = -1, pointsAwarded = -pointsCost, date = System.currentTimeMillis())
        )
        return true
    }

    override suspend fun createVoucher(itemName: String, pointsCost: Int) {
        redeemedRewardDao.insert(
            RedeemedReward(itemName = itemName, pointsCost = pointsCost, redeemedDate = System.currentTimeMillis())
        )
    }

    override fun getUnusedVouchers(): Flow<List<RedeemedReward>> = redeemedRewardDao.getUnused()

    override suspend fun markVoucherAsUsed(id: Int) {
        val voucher = redeemedRewardDao.getAll().first().find { it.id == id }
        voucher?.let { redeemedRewardDao.update(it.copy(isUsed = true)) }
    }
}
