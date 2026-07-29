package com.example.thecodecup.ui.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.ItemType
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.ui.components.CoffeeSection
import com.example.thecodecup.ui.components.LoyaltyCardView

@Composable
fun HomeScreenRoute(
    onCoffeeItemClick: (Int) -> Unit,
) {
    val viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory)
    val coffeeItems by viewModel.coffeeItems.collectAsState()
    val loyaltyCard by viewModel.loyaltyCard.collectAsState()
    val grouped = coffeeItems.groupBy { it.type }

    HomeScreen(
        groupedCoffeeItems = grouped,
        loyaltyCard = loyaltyCard,
        onResetStamps = viewModel::onResetStamps,
        onCoffeeItemClick = onCoffeeItemClick
    )
}

@Composable
fun HomeScreen(
    groupedCoffeeItems: Map<ItemType, List<CoffeeItem>>,
    loyaltyCard: LoyaltyCard?,
    onResetStamps: () -> Unit,
    onCoffeeItemClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Text(
                text = "Have a nice day",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            HorizontalDivider(thickness = 2.dp, color = Color.Black)
        }

        LoyaltyCardView(
            loyaltyCard = loyaltyCard,
            onResetStamps = onResetStamps
        )

        for (type in ItemType.entries) {
            val items = groupedCoffeeItems[type].orEmpty()
            if (items.isNotEmpty()) {
                Text(
                    text = type.displayName,
                    style = MaterialTheme.typography.displayLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                CoffeeSection(
                    coffeeList = items,
                    onItemClick = { coffeeItem ->
                        onCoffeeItemClick(coffeeItem.id)
                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(200.dp))
    }
}
