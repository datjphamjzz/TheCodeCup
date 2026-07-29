package com.example.thecodecup.data.local

import com.example.thecodecup.R
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.ItemType
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.data.model.PromoCode
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.data.model.UserProfile

object DatabaseSeed {

    private val placeholderImage = R.drawable.ic_launcher_foreground

    private val coffeeItems = listOf(
        CoffeeItem(1, "Americano", "Espresso shots topped with hot water", 3.50, R.drawable.p_americano, ItemType.COFFEE),
        CoffeeItem(2, "Cappuccino", "Espresso with steamed milk foam", 4.00, R.drawable.p_cappuccino, ItemType.COFFEE),
        CoffeeItem(3, "Mocha", "Espresso with chocolate and steamed milk", 4.50, R.drawable.p_mocha, ItemType.COFFEE),
        CoffeeItem(4, "Flat White", "Espresso with velvety microfoam", 4.00, R.drawable.p_flatwhite, ItemType.COFFEE),
        CoffeeItem(5, "Orange Juice", "Freshly squeezed orange juice", 3.00, R.drawable.p_orange_juice, ItemType.JUICE),
        CoffeeItem(6, "Apple Juice", "Crisp apple juice", 2.50, R.drawable.p_apple_juice, ItemType.JUICE),
        CoffeeItem(7, "Cheesecake", "Creamy New York style cheesecake", 5.00, R.drawable.p_cheesecake, ItemType.DESSERT),
        CoffeeItem(8, "Chocolate Brownie", "Rich fudge brownie with walnuts", 4.50, R.drawable.p_chocolate_brownie, ItemType.DESSERT),
        CoffeeItem(9, "Matcha Latte", "Ceremonial matcha whisked with steamed milk", 4.00, R.drawable.p_matcha_latte, ItemType.TEA),
        CoffeeItem(10, "Earl Grey", "Classic bergamot-infused black tea", 3.00, R.drawable.p_earl_grey, ItemType.TEA),
    )

    private val promoSeeds = listOf(
        PromoCode("PROMO10", 10),
        PromoCode("COFFEE20", 20),
        PromoCode("CODE50", 50),
    )

    private val redeemableItems = listOf(
        RedeemableItem(1, "Free Coffee", "Redeem for any regular coffee drink", 50, placeholderImage),
        RedeemableItem(2, "Free Tea", "Redeem for any tea drink", 40, placeholderImage),
        RedeemableItem(3, "Free Dessert", "Redeem for any dessert item", 60, placeholderImage),
        RedeemableItem(4, "Merch Mug", "Limited edition The Code Cup mug", 100, placeholderImage),
    )

    suspend fun seedIfNeeded(database: TheCodeCupDatabase) {
        if (database.coffeeItemDao().getCoffeeItemById(1) != null) return
        database.coffeeItemDao().insertAll(coffeeItems)
        database.redeemableItemDao().insertAll(redeemableItems)
        database.userProfileDao().insert(UserProfile(1, "User", "user@example.com", "0123456789", null, "123 Coffee Street"))
        database.loyaltyCardDao().insert(LoyaltyCard(1, 0))
        database.promoCodeDao().insertAll(promoSeeds)
    }
}
