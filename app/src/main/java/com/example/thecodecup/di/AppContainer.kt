package com.example.thecodecup.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.thecodecup.data.local.TheCodeCupDatabase
import com.example.thecodecup.data.repository.CartRepository
import com.example.thecodecup.data.repository.CartRepositoryImpl
import com.example.thecodecup.data.repository.CoffeeRepository
import com.example.thecodecup.data.repository.CoffeeRepositoryImpl
import com.example.thecodecup.data.repository.OrderRepository
import com.example.thecodecup.data.repository.OrderRepositoryImpl
import com.example.thecodecup.data.repository.RewardsRepository
import com.example.thecodecup.data.repository.RewardsRepositoryImpl
import com.example.thecodecup.data.repository.UserRepository
import com.example.thecodecup.data.repository.UserRepositoryImpl

class AppContainer(context: Context) {

    private val database: TheCodeCupDatabase = Room.databaseBuilder(
        context.applicationContext,
        TheCodeCupDatabase::class.java,
        "the_code_cup_db"
    ).build()

    val coffeeRepository: CoffeeRepository = CoffeeRepositoryImpl(database.coffeeItemDao())
    val cartRepository: CartRepository = CartRepositoryImpl(database.cartItemDao())
    val orderRepository: OrderRepository = OrderRepositoryImpl(
        database.orderDao(),
        database.orderItemDao()
    )
    val userRepository: UserRepository = UserRepositoryImpl(database.userProfileDao())
    val rewardsRepository: RewardsRepository = RewardsRepositoryImpl(
        database.loyaltyCardDao(),
        database.rewardPointsEntryDao(),
        database.redeemableItemDao()
    )

    val factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            // TODO: instantiate ViewModels with repositories
            return super.create(modelClass)
        }
    }
}
