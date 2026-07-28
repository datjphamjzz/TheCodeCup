package com.example.thecodecup.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thecodecup.R
import com.example.thecodecup.ui.navigation.NavRoutes
import com.example.thecodecup.ui.theme.onPrimaryContainerLight
import com.example.thecodecup.ui.theme.primaryContainerLight

data class BottomNavItem(
    val title: String,
    val iconId: Int,
    val route: String,
)
@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val navItems = listOf(
        BottomNavItem("Home", R.drawable.ic_home, NavRoutes.HOME_TAB),
        BottomNavItem("Cart", R.drawable.ic_basket, NavRoutes.CART_TAB),
        BottomNavItem("Orders", R.drawable.ic_order, NavRoutes.ORDERS_TAB),
        BottomNavItem("Rewards", R.drawable.ic_gift, NavRoutes.REWARDS_TAB),
        BottomNavItem("Profile", R.drawable.ic_user, NavRoutes.PROFILE_TAB),
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(percent = 50))
            .background(primaryContainerLight)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        navItems.forEach { item ->
            val isSelected = currentRoute == item.route

            val bgColor by animateColorAsState(
                targetValue = if (isSelected) onPrimaryContainerLight else Color.Transparent,
                animationSpec = tween(durationMillis = 300),
                label = "bgColor"
            )

            val scale by animateFloatAsState(
                targetValue = if (isSelected) 1.15f else 1f,
                animationSpec = tween(durationMillis = 300),
                label = "scale"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(percent = 50))
                    .background(bgColor)
                    .clickable(enabled = true, onClick = { onNavigate(item.route) })
                    .padding(
                        horizontal = if (isSelected) 24.dp else 12.dp,
                        vertical = 12.dp
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = item.iconId),
                    contentDescription = item.title,
                    modifier = Modifier.graphicsLayer(
                        scaleX = scale,
                        scaleY = scale
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavBarPreview() {
    BottomNavBar(
        currentRoute = NavRoutes.ORDERS_TAB,
        onNavigate = {},
    )
}
