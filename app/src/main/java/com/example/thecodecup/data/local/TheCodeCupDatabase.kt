package com.example.thecodecup.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderItem
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.model.RewardPointsEntry
import com.example.thecodecup.data.model.UserProfile

@Database(
    entities = [
        CoffeeItem::class,
        UserProfile::class,
        CartItem::class,
        Order::class,
        OrderItem::class,
        LoyaltyCard::class,
        RewardPointsEntry::class,
        RedeemableItem::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TheCodeCupDatabase : RoomDatabase() {
    abstract fun coffeeItemDao(): CoffeeItemDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun cartItemDao(): CartItemDao
    abstract fun orderDao(): OrderDao
    abstract fun orderItemDao(): OrderItemDao
    abstract fun loyaltyCardDao(): LoyaltyCardDao
    abstract fun rewardPointsEntryDao(): RewardPointsEntryDao
    abstract fun redeemableItemDao(): RedeemableItemDao
}
