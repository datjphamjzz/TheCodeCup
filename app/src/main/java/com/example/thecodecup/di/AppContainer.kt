package com.example.thecodecup.di

import android.content.Context
import androidx.room.Room
import com.example.thecodecup.data.local.DatabaseSeed
import com.example.thecodecup.data.local.TheCodeCupDatabase
import com.example.thecodecup.data.local.ThemePreferences
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.CartRepositoryImpl
import com.example.thecodecup.data.repository.CoffeeRepository
import com.example.thecodecup.data.repository.CoffeeRepositoryImpl
import com.example.thecodecup.data.repository.PromoCodeRepository
import com.example.thecodecup.data.repository.PromoCodeRepositoryImpl
import com.example.thecodecup.data.repository.OrderRepository
import com.example.thecodecup.data.repository.OrderRepositoryImpl
import com.example.thecodecup.data.repository.RewardsRepository
import com.example.thecodecup.data.repository.RewardsRepositoryImpl
import com.example.thecodecup.data.repository.UserRepository
import com.example.thecodecup.data.repository.UserRepositoryImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

interface AppContainer {
    val coffeeRepository: CoffeeRepository
    val cartRepository: CartRepository
    val orderRepository: OrderRepository
    val userRepository: UserRepository
    val rewardsRepository: RewardsRepository
    val themePreferences: ThemePreferences
    val promoCodeRepository: PromoCodeRepository
}

class DefaultAppContainer(context: Context) : AppContainer {

    private val database: TheCodeCupDatabase = Room.databaseBuilder(
        context.applicationContext,
        TheCodeCupDatabase::class.java,
        "the_code_cup_db"
    )
        .fallbackToDestructiveMigration(true)
        .build()

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    init {
        scope.launch {
            DatabaseSeed.seedIfNeeded(database)
        }
    }

    override val coffeeRepository: CoffeeRepository by lazy {
        CoffeeRepositoryImpl(database.coffeeItemDao())
    }

    override val cartRepository: CartRepository by lazy {
        CartRepositoryImpl(database.cartItemDao())
    }

    override val orderRepository: OrderRepository by lazy {
        OrderRepositoryImpl(
            database.orderDao(),
            database.orderItemDao()
        )
    }

    override val userRepository: UserRepository by lazy {
        UserRepositoryImpl(database.userProfileDao())
    }

    override val rewardsRepository: RewardsRepository by lazy {
        RewardsRepositoryImpl(
            database.loyaltyCardDao(),
            database.rewardPointsEntryDao(),
            database.redeemableItemDao(),
            database.redeemedRewardDao()
        )
    }

    override val themePreferences: ThemePreferences by lazy {
        ThemePreferences(context)
    }

    override val promoCodeRepository: PromoCodeRepository by lazy {
        PromoCodeRepositoryImpl(database.promoCodeDao())
    }
}
