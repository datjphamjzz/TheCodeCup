package com.example.thecodecup.ui.screen.rewards

import androidx.compose.foundation.background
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.data.model.RedeemedReward
import com.example.thecodecup.data.model.RewardPointsEntry
import com.example.thecodecup.ui.components.LoyaltyCardView


import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.platform.LocalLocale

@Composable
fun RewardsScreenRoute(
    onRedeemClick: () -> Unit,
    onNavigateToCart: () -> Unit
) {
    val viewModel: RewardsViewModel = viewModel(factory = RewardsViewModel.Factory)
    val loyaltyCard by viewModel.loyaltyCard.collectAsState()
    val pointsEntries by viewModel.pointsEntries.collectAsState()
    val totalPoints by viewModel.totalPoints.collectAsState()
    val unusedVouchers by viewModel.unusedVouchers.collectAsState()
    val navigateToCart by viewModel.navigateToCart.collectAsState()
    val claimMessage by viewModel.claimMessage.collectAsState()

    LaunchedEffect(navigateToCart) {
        if (navigateToCart) {
            viewModel.onNavigatedToCart()
            onNavigateToCart()
        }
    }

    RewardsScreen(
        loyaltyCard = loyaltyCard,
        pointsEntries = pointsEntries,
        totalPoints = totalPoints,
        unusedVouchers = unusedVouchers,
        claimMessage = claimMessage,
        onResetStamps = viewModel::onResetStamps,
        onRedeemClick = onRedeemClick,
        onUseVoucher = viewModel::useVoucher,
        onClearClaimMessage = viewModel::clearClaimMessage
    )
}

@Composable
fun RewardsScreen(
    loyaltyCard: com.example.thecodecup.data.model.LoyaltyCard?,
    pointsEntries: List<RewardPointsEntry>,
    totalPoints: Int,
    unusedVouchers: List<RedeemedReward>,
    claimMessage: String?,
    onResetStamps: () -> Unit,
    onRedeemClick: () -> Unit,
    onUseVoucher: (RedeemedReward) -> Unit,
    onClearClaimMessage: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp)) {
            Text(
                text = "REWARDS",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.outlineVariant)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            LoyaltyCardView(
                loyaltyCard = loyaltyCard,
                onResetStamps = onResetStamps
            )

            if (claimMessage != null) {
                Text(
                    text = claimMessage,
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = 16.dp)
                )
                LaunchedEffect(claimMessage) {
                    kotlinx.coroutines.delay(3000)
                    onClearClaimMessage()
                }
            }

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
                    text = "Total Points",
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

            Spacer(modifier = Modifier.height(16.dp))

            if (unusedVouchers.isNotEmpty()) {
                Text(
                    text = "My Vouchers",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                unusedVouchers.forEach { voucher ->
                    VoucherCard(voucher = voucher, onUse = { onUseVoucher(voucher) })
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (pointsEntries.isNotEmpty()) {
                Text(
                    text = "Points History",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))

                pointsEntries.forEach { entry ->
                    PointsHistoryRow(entry = entry)
                }
            } else {
                Text(
                    text = "No points history yet",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        Button(
            onClick = onRedeemClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Text(
                text = "Redeem Rewards",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
private fun VoucherCard(voucher: RedeemedReward, onUse: () -> Unit) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", LocalLocale.current.platformLocale)
    val dateStr = dateFormat.format(Date(voucher.redeemedDate))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = voucher.itemName,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "-${voucher.pointsCost} pts  |  $dateStr",
                style = MaterialTheme.typography.displayMedium,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = onUse,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Text(
                text = "Use",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 12.sp,
                color = Color.White
            )
        }
    }
}

@Composable
private fun PointsHistoryRow(entry: RewardPointsEntry) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", LocalLocale.current.platformLocale)
    val dateStr = dateFormat.format(Date(entry.date))
    val isRedemption = entry.pointsAwarded < 0
    val pointsText = if (isRedemption) "${entry.pointsAwarded}" else "+${entry.pointsAwarded}"
    val label = when {
        entry.orderId == -1 -> "Redemption"
        entry.orderId == -2 -> "Loyalty Bonus"
        else -> "Order #${entry.orderId}"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = dateStr,
                style = MaterialTheme.typography.displayMedium,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = pointsText,
            style = MaterialTheme.typography.displayLarge,
            fontSize = 14.sp,
            color = if (isRedemption) Color(0xFFFF4444) else MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
