package com.example.thecodecup.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thecodecup.R
import com.example.thecodecup.data.model.LoyaltyCard
import com.example.thecodecup.ui.theme.TheCodeCupTheme
import com.example.thecodecup.ui.theme.onTertiaryContainerLight
import com.example.thecodecup.ui.theme.primaryLight

@Composable
fun LoyaltyCardView(
    loyaltyCard: LoyaltyCard?,
    onResetStamps: () -> Unit
) {
    val maxStamps = 10
    // Default to 0 if null, cap at maxStamps to prevent overflow visually
    val currentStamps = (loyaltyCard?.stampCount ?: 0).coerceIn(0, maxStamps)
    val remainingStamps = maxStamps - currentStamps

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp) // Outer padding for the entire component
    ) {
        // 1. Header Title
        Text(
            text = "LOYALTY CARD",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 2. Pink Stamp Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = primaryLight, // Pink background from the mockup
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(horizontal = 12.dp, vertical = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Generate 10 visual stamps
                for (i in 1..maxStamps) {
                    val isEarned = i <= currentStamps

                    Icon(
                        // Replace with painterResource(id = R.drawable.your_cup_icon) for custom vector
                        painter = painterResource(R.drawable.ic_drink),
                        contentDescription = if (isEarned) "Earned Stamp" else "Unearned Stamp",
                        tint = if (isEarned) onTertiaryContainerLight else Color(0xffffdddd),
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 3. Footer Text or Action Button
        if (remainingStamps > 0) {
            Text(
                text = "Buy more $remainingStamps drinks to earn rewards",
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.align(Alignment.End) // Aligns to the right side
            )
        } else {
            Button(
                onClick = onResetStamps,
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = onTertiaryContainerLight
                )
            ) {
                Text(text = "Claim Reward & Reset")
            }
        }
    }
}

val mockLoyaltyCard = LoyaltyCard(stampCount = 4)

@Preview
@Composable
fun CardPreview() {
    TheCodeCupTheme() {
        LoyaltyCardView(loyaltyCard = mockLoyaltyCard, onResetStamps = {})
    }
}