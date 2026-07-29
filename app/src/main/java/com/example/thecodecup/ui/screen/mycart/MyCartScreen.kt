package com.example.thecodecup.ui.screen.mycart

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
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
import com.example.thecodecup.data.model.PromoCode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCartScreenRoute(
    onCheckout: (Int) -> Unit
) {
    val viewModel: MyCartViewModel = viewModel(factory = MyCartViewModel.Factory)
    val cartItems by viewModel.cartItems.collectAsState()
    val deliveryAddress by viewModel.deliveryAddress.collectAsState()
    val profileAddress by viewModel.profileAddress.collectAsState()
    val promoInput by viewModel.promoInput.collectAsState()
    val appliedPromo by viewModel.appliedPromo.collectAsState()
    val promoError by viewModel.promoError.collectAsState()

    MyCartScreen(
        cartItems = cartItems,
        totalPrice = viewModel.totalPrice,
        pointsToEarn = viewModel.pointsToEarn,
        deliveryAddress = deliveryAddress,
        profileAddress = profileAddress,
        promoInput = promoInput,
        appliedPromo = appliedPromo,
        promoError = promoError,
        onDeliveryAddressChange = viewModel::updateDeliveryAddress,
        onRemoveItem = viewModel::removeItem,
        onPromoInputChange = viewModel::updatePromoInput,
        onApplyPromo = viewModel::applyPromoCode,
        onRemovePromo = viewModel::removePromoCode,
        onCheckout = { viewModel.checkout(onCheckout) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCartScreen(
    cartItems: List<CartItem>,
    totalPrice: Double,
    pointsToEarn: Int,
    deliveryAddress: String,
    profileAddress: String,
    promoInput: String,
    appliedPromo: PromoCode?,
    promoError: String?,
    onDeliveryAddressChange: (String) -> Unit,
    onRemoveItem: (CartItem) -> Unit,
    onPromoInputChange: (String) -> Unit,
    onApplyPromo: () -> Unit,
    onRemovePromo: () -> Unit,
    onCheckout: () -> Unit,
) {
    val rawTotal = cartItems.sumOf { it.quantity * it.unitPrice }
    val discountAmount = rawTotal - totalPrice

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
            HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.outlineVariant)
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
                    key(item.id) {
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
        }

        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)

        if (cartItems.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Delivery Address",
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 13.sp
                )
                if (profileAddress.isNotBlank()) {
                    Text(
                        text = "Use Profile Address",
                        style = MaterialTheme.typography.displayMedium,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.clickable { onDeliveryAddressChange(profileAddress) }
                    )
                }
            }
            OutlinedTextField(
                value = deliveryAddress,
                onValueChange = onDeliveryAddressChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                placeholder = { Text("Enter delivery address") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = promoInput,
                    onValueChange = onPromoInputChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Promo code") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    enabled = appliedPromo == null
                )
                Spacer(modifier = Modifier.width(8.dp))
                if (appliedPromo != null) {
                    Button(
                        onClick = onRemovePromo,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            text = "${appliedPromo.discountPercent}% OFF",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    }
                } else {
                    Button(
                        onClick = onApplyPromo,
                        enabled = promoInput.isNotBlank(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Apply", fontSize = 12.sp)
                    }
                }
            }
            if (promoError != null) {
                Text(
                    text = promoError,
                    color = Color(0xFFFF4444),
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
        }

        if (pointsToEarn > 0) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = "You'll earn $pointsToEarn points!",
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        if (discountAmount > 0) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Discount (${appliedPromo?.discountPercent}% off)",
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 14.sp,
                    color = Color(0xFF4CAF50)
                )
                Text(
                    text = "-$${String.format("%.2f", discountAmount)}",
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 14.sp,
                    color = Color(0xFF4CAF50)
                )
            }
        }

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
                containerColor = MaterialTheme.colorScheme.onPrimaryContainer,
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
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_drink),
                    contentDescription = "Coffee Icon",
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.displayLarge,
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

            Text(
                text = "$${String.format("%.2f", item.unitPrice * item.quantity)}",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
