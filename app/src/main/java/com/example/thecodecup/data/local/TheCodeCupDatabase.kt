package com.example.thecodecup.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.data.model.OrderItem
import com.example.thecodecup.data.model.PromoCode
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.model.RedeemedReward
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
        RedeemableItem::class,
        RedeemedReward::class,
        PromoCode::class
    ],
    version = 8,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TheCodeCupDatabase : RoomDatabase() {
    abstract fun coffeeItemDao(): CoffeeItemDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun cartItemDao(): CartItemDao
    abstract fun orderDao(): OrderDao
    abstract fun orderItemDao(): OrderItemDao
    abstract fun loyaltyCardDao(): LoyaltyCardDao
    abstract fun rewardPointsEntryDao(): RewardPointsEntryDao
    abstract fun redeemableItemDao(): RedeemableItemDao
    abstract fun redeemedRewardDao(): RedeemedRewardDao
    abstract fun promoCodeDao(): PromoCodeDao
}
