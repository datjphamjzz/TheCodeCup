package com.example.thecodecup.ui.screen.redeemrewards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.R
import com.example.thecodecup.data.model.RedeemableItem
import com.example.thecodecup.ui.components.RedeemableItemCard



@Composable
fun RedeemRewardsScreenRoute(
    onBackClick: () -> Unit
) {
    val viewModel: RedeemRewardsViewModel = viewModel(factory = RedeemRewardsViewModel.Factory)
    val redeemableItems by viewModel.redeemableItems.collectAsState()
    val totalPoints by viewModel.totalPoints.collectAsState()
    val redeemMessage by viewModel.redeemMessage.collectAsState()

    LaunchedEffect(redeemMessage) {
        if (redeemMessage?.contains("successfully") == true) {
            kotlinx.coroutines.delay(2000)
            onBackClick()
        }
    }

    RedeemRewardsScreen(
        redeemableItems = redeemableItems,
        totalPoints = totalPoints,
        redeemMessage = redeemMessage,
        onBackClick = onBackClick,
        onRedeemItem = viewModel::redeemItem,
        onClearMessage = viewModel::clearMessage
    )
}

@Composable
fun RedeemRewardsScreen(
    redeemableItems: List<RedeemableItem>,
    totalPoints: Int,
    redeemMessage: String?,
    onBackClick: () -> Unit,
    onRedeemItem: (RedeemableItem) -> Unit,
    onClearMessage: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_back),
                    contentDescription = "Back",
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "REDEEM REWARDS",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.weight(1f))
        }

        HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.outlineVariant, modifier = Modifier.padding(horizontal = 10.dp))

        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Available Points",
                style = MaterialTheme.typography.displayMedium,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$totalPoints pts",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 28.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (redeemMessage != null) {
            Text(
                text = redeemMessage,
                style = MaterialTheme.typography.displayMedium,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(horizontal = 16.dp)
            )
            LaunchedEffect(redeemMessage) {
                kotlinx.coroutines.delay(3000)
                onClearMessage()
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (redeemableItems.isEmpty()) {
            Text(
                text = "No redeemable items available",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp)
            ) {
                redeemableItems.forEach { item ->
                    RedeemableItemCard(
                        item = item,
                        canAfford = totalPoints >= item.pointsCost,
                        onRedeem = { onRedeemItem(item) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
