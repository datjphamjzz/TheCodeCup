package com.example.thecodecup.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.ui.theme.primaryLight

@Composable
fun CoffeeListItem(
    coffeeItem: CoffeeItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .clickable(onClick = { onClick() }),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = primaryLight // Light gray from the mockup
        )
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {
            // 1. Image (The white part)
            Image(
                painter = painterResource(id = coffeeItem.imageRes),
                contentDescription = coffeeItem.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Coffee Item Name
            Text(
                text = coffeeItem.name.uppercase(),
                style = MaterialTheme.typography.displayLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 4. Price Row
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = "From ",
                    style = MaterialTheme.typography.displayMedium,
                    modifier = Modifier.padding(bottom = 2.dp)
                )

                val formattedPrice = if (coffeeItem.basePrice % 1.0 == 0.0) {
                    coffeeItem.basePrice.toInt().toString()
                } else {
                    coffeeItem.basePrice.toString()
                }

                Text(
                    text = "$$formattedPrice",
                    style = MaterialTheme.typography.displayLarge
                )
            }
        }
    }
}

@Composable
fun CoffeeGrid(
    coffeeList: List<CoffeeItem>,
    onItemClick: (CoffeeItem) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = coffeeList,
            key = { coffee -> coffee.id }
        ) { coffee ->
            CoffeeListItem(
                coffeeItem = coffee,
                onClick = { onItemClick(coffee) }
            )
        }
    }
}

@Composable
fun CoffeeSection(
    coffeeList: List<CoffeeItem>,
    onItemClick: (CoffeeItem) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        val chunked = coffeeList.chunked(2)
        for (row in chunked) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                row.forEach { coffee ->
                    CoffeeListItem(
                        coffeeItem = coffee,
                        onClick = { onItemClick(coffee) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (row.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

//val coffeeItems = listOf(
//    CoffeeItem(1, "Americano", "Espresso shots topped with hot water", 3.50, R.drawable.ic_home, ItemType.COFFEE),
//    CoffeeItem(2, "Cappuccino", "Espresso with steamed milk foam", 4.00, R.drawable.ic_home, ItemType.COFFEE),
//    CoffeeItem(3, "Mocha", "Espresso with chocolate and steamed milk", 4.50, R.drawable.ic_home, ItemType.COFFEE),
//    CoffeeItem(4, "Flat White", "Espresso with velvety microfoam", 4.00, R.drawable.ic_home, ItemType.COFFEE),
//)
//
//@Preview
//@Composable
//fun GridPreview() {
//    TheCodeCupTheme() {
//        CoffeeGrid(
//            coffeeList = coffeeItems,
//            onItemClick = {},
//        )
//    }
//}