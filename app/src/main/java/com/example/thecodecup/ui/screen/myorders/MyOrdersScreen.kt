package com.example.thecodecup.ui.screen.myorders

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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.data.model.Order
import com.example.thecodecup.ui.components.StarRating

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.platform.LocalLocale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreenRoute() {
    val viewModel: MyOrdersViewModel = viewModel(factory = MyOrdersViewModel.Factory)
    val ongoingOrders by viewModel.ongoingOrders.collectAsState()
    val completedOrders by viewModel.completedOrders.collectAsState()

    MyOrdersScreen(
        ongoingOrders = ongoingOrders,
        completedOrders = completedOrders,
        onMarkCompleted = viewModel::markAsCompleted,
        onRateOrder = viewModel::rateOrder
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreen(
    ongoingOrders: List<OrderWithItems>,
    completedOrders: List<OrderWithItems>,
    onMarkCompleted: (Order) -> Unit,
    onRateOrder: (Int, Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp)) {
            Text(
                text = "MY ORDERS",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.outlineVariant)
        }

        if (ongoingOrders.isEmpty() && completedOrders.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No orders yet",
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
                if (ongoingOrders.isNotEmpty()) {
                    Text(
                        text = "ONGOING",
                        style = MaterialTheme.typography.displayLarge,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    ongoingOrders.forEach { orderWithItems ->
                        key(orderWithItems.order.id) {
                            var removed by remember { mutableStateOf(false) }

                            val dismissState = rememberSwipeToDismissBoxState(
                                confirmValueChange = { dismissValue ->
                                    if (dismissValue == SwipeToDismissBoxValue.EndToStart && !removed) {
                                        removed = true
                                        onMarkCompleted(orderWithItems.order)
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
                                                text = "Complete",
                                                color = Color.White,
                                                style = MaterialTheme.typography.displayLarge,
                                                fontSize = 14.sp
                                            )
                                        }
                                    }
                                ) {
                                    OrderCard(orderWithItems = orderWithItems, isOngoing = true)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }

                if (completedOrders.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "COMPLETED",
                        style = MaterialTheme.typography.displayLarge,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    completedOrders.forEach { orderWithItems ->
                        OrderCard(
                            orderWithItems = orderWithItems,
                            isOngoing = false,
                            onRateOrder = onRateOrder
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }

                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun OrderCard(
    orderWithItems: OrderWithItems,
    isOngoing: Boolean,
    onRateOrder: (Int, Int) -> Unit = { _, _ -> }
) {
    val order = orderWithItems.order
    val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", LocalLocale.current.platformLocale)
    val formattedDate = dateFormat.format(Date(order.orderDate))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isOngoing) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Order #${order.id}",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = if (isOngoing) "ONGOING" else "COMPLETED",
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = formattedDate,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            orderWithItems.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "${item.quantity}× ${item.name}",
                        style = MaterialTheme.typography.displayMedium,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$${String.format("%.2f", item.unitPrice * item.quantity)}",
                        style = MaterialTheme.typography.displayMedium,
                        fontSize = 12.sp,
                        textAlign = TextAlign.End
                    )
                }
                if (item.customization.isNotBlank() && item.customization != "Standard") {
                    Text(
                        text = item.customization,
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 14.sp
                )
                Text(
                    text = "$${String.format("%.2f", order.totalAmount)}",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 14.sp
                )
            }

            if (!isOngoing) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (order.rating == 0) "Tap to rate" else "Your rating",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                StarRating(
                    rating = order.rating,
                    onRatingChange = { onRateOrder(order.id, it) }
                )
            }
        }
    }
}
