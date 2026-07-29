package com.example.thecodecup.ui.screen.mycart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.R
import com.example.thecodecup.data.model.CartItem
import com.example.thecodecup.ui.theme.onPrimaryContainerLight
import com.example.thecodecup.ui.theme.primaryLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCartScreenRoute(
    onCheckout: (Int) -> Unit
) {
    val viewModel: MyCartViewModel = viewModel(factory = MyCartViewModel.Factory)
    val cartItems by viewModel.cartItems.collectAsState()

    MyCartScreen(
        cartItems = cartItems,
        totalPrice = viewModel.totalPrice,
        onRemoveItem = viewModel::removeItem,
        onCheckout = { viewModel.checkout(onCheckout) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCartScreen(
    cartItems: List<CartItem>,
    totalPrice: Double,
    onRemoveItem: (CartItem) -> Unit,
    onCheckout: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp)) {
            Text(
                text = "MY CART",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            HorizontalDivider(thickness = 2.dp, color = Color.Black)
        }

        if (cartItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Your cart is empty",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 8.dp)
            ) {
                cartItems.forEach { item ->
                    var removed by remember { mutableStateOf(false) }

                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = { dismissValue ->
                            if (dismissValue == SwipeToDismissBoxValue.EndToStart && !removed) {
                                removed = true
                                onRemoveItem(item)
                                true
                            } else {
                                false
                            }
                        }
                    )

                    if (!removed) {
                        SwipeToDismissBox(
                            state = dismissState,
                            enableDismissFromStartToEnd = false,
                            backgroundContent = {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                        // 2. Change the corner radius from 12.dp to 16.dp to match the Card
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(Color(0xFFFF4444))
                                        .padding(horizontal = 20.dp),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Text(
                                        text = "Delete",
                                        color = Color.White,
                                        style = MaterialTheme.typography.displayLarge,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        ) {
                            CartItemRow(item = item)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Total",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp
            )
            Text(
                text = "$${String.format("%.2f", totalPrice)}",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 18.sp
            )
        }

        Button(
            onClick = onCheckout,
            enabled = cartItems.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = onPrimaryContainerLight,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Text(
                text = "Checkout",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
private fun CartItemRow(item: CartItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = primaryLight
        ),
        // Adds a subtle drop shadow for depth
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Icon / Image Placeholder
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                // You can replace this Icon with an AsyncImage (like Coil) later if you add image URLs
                Icon(
                    painter = painterResource(R.drawable.ic_drink),
                    contentDescription = "Coffee Icon",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // 2. Details Column
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.displayLarge, // Kept your original typography style
                    fontSize = 16.sp
                )
                if (item.selectedOptions.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    item.selectedOptions.forEach { (key, value) ->
                        Text(
                            text = "$key: $value",
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 3. Quantity Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Quantity: ${item.quantity}",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // 4. Price
            Text(
                text = "$${String.format("%.2f", item.unitPrice * item.quantity)}",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.primary // Changed to primary color to make it pop
            )
        }
    }
}
