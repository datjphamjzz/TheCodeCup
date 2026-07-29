package com.example.thecodecup.ui.screen.details

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.R
import com.example.thecodecup.data.model.CoffeeItem
import com.example.thecodecup.data.model.ItemOptionsConfig
import com.example.thecodecup.data.model.ItemType
import com.example.thecodecup.data.model.OptionChoice
import com.example.thecodecup.data.model.OptionDef
import com.example.thecodecup.ui.theme.onPrimaryContainerLight
import com.example.thecodecup.ui.theme.primaryLight

@Composable
fun DetailsScreenRoute(
    coffeeItemId: Int,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit
) {
    val viewModel: DetailsViewModel = viewModel(factory = DetailsViewModel.Factory)
    val coffeeItem by viewModel.coffeeItem.collectAsState()
    val quantity by viewModel.quantity.collectAsState()
    val selectedOptions by viewModel.selectedOptions.collectAsState()
    val totalPrice by viewModel.totalPrice.collectAsState()
    val cartItemCount by viewModel.cartItemCount.collectAsState()

    LaunchedEffect(coffeeItemId) {
        viewModel.loadCoffeeItem(coffeeItemId)
    }

    val options = coffeeItem?.let { ItemOptionsConfig.getOptions(it.type) } ?: emptyList()

    DetailsScreen(
        coffeeItem = coffeeItem,
        quantity = quantity,
        selectedOptions = selectedOptions,
        totalPrice = totalPrice,
        cartItemCount = cartItemCount,
        options = options,
        onBackClick = onBackClick,
        onCartClick = onCartClick,
        onUpdateOption = viewModel::updateOption,
        onUpdateQuantity = viewModel::updateQuantity,
        onAddToCart = {
            viewModel.addToCart()
            onCartClick()
        }
    )
}

@Composable
fun DetailsScreen(
    coffeeItem: CoffeeItem?,
    quantity: Int,
    selectedOptions: Map<String, String>,
    totalPrice: Double,
    cartItemCount: Int,
    options: List<OptionDef>,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit,
    onUpdateOption: (key: String, value: String) -> Unit,
    onUpdateQuantity: (Int) -> Unit,
    onAddToCart: () -> Unit,
) {
    if (coffeeItem == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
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
                text = coffeeItem.name,
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Box {
                IconButton(onClick = onCartClick) {
                    Icon(
                        painter = painterResource(R.drawable.ic_basket),
                        contentDescription = "Cart",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (cartItemCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(Color.Red),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$cartItemCount",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
            ) {
                Icon(
                    painter = painterResource(id = coffeeItem.imageRes),
                    contentDescription = coffeeItem.name,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = coffeeItem.name,
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = coffeeItem.description,
                style = MaterialTheme.typography.displayMedium,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
        Spacer(modifier = Modifier.height(16.dp))

        options.forEach { optionDef ->
            OptionRow(
                optionDef = optionDef,
                selectedValue = selectedOptions[optionDef.key],
                onSelect = { value -> onUpdateOption(optionDef.key, value) },
                getChoiceIcon = {  optionDef, choice ->
                    when (coffeeItem.type) {
                        ItemType.COFFEE -> when (optionDef.key to choice.label) {
                            "size" to "Small" -> R.drawable.ic_coffee_small_size
                            "size" to "Medium" -> R.drawable.ic_coffee_medium_size
                            "size" to "Large" -> R.drawable.ic_coffee_large_size
                            "shots" to "1 Shot" -> R.drawable.ic_drink
                            "shots" to "2 Shots" -> R.drawable.ic_drink
                            "shots" to "3 Shots" -> R.drawable.ic_drink
                            "ice" to "None" -> R.drawable.empty_ic
                            "ice" to "Less" -> R.drawable.ic_ice
                            "ice" to "Normal" -> R.drawable.ic_ice2
                            "ice" to "Extra" -> R.drawable.ic_ice3
                            "milk" to "Regular" -> R.drawable.ic_milk
                            "milk" to "Oat" -> R.drawable.ic_milk
                            "milk" to "Almond" -> R.drawable.ic_milk
                            "milk" to "Soy" -> R.drawable.ic_milk
                            else -> R.drawable.ic_drink
                        }
                        ItemType.JUICE -> when (optionDef.key to choice.label) {
                            "size" to "Small" -> R.drawable.ic_juice
                            "size" to "Medium" -> R.drawable.ic_juice
                            "size" to "Large" -> R.drawable.ic_juice
                            "ice" to "None" -> R.drawable.empty_ic
                            "ice" to "Less" -> R.drawable.ic_ice
                            "ice" to "Normal" -> R.drawable.ic_ice2
                            "ice" to "Extra" -> R.drawable.ic_ice3
                            else -> R.drawable.ic_drink
                        }
                        ItemType.DESSERT -> when (optionDef.key to choice.label) {
                            "size" to "Regular" -> R.drawable.ic_cake
                            "size" to "Large" -> R.drawable.ic_cake
                            "topping" to "None" -> R.drawable.ic_cherry
                            "topping" to "Whipped Cream" -> R.drawable.ic_cherry
                            "topping" to "Chocolate Sauce" -> R.drawable.ic_cherry
                            "topping" to "Caramel" -> R.drawable.ic_cherry
                            else -> R.drawable.ic_drink
                        }
                        ItemType.TEA -> when (optionDef.key to choice.label) {
                            "size" to "Small" -> R.drawable.ic_tea
                            "size" to "Medium" -> R.drawable.ic_tea
                            "size" to "Large" -> R.drawable.ic_tea
                            "ice" to "None" -> R.drawable.empty_ic
                            "ice" to "Less" -> R.drawable.ic_ice
                            "ice" to "Normal" -> R.drawable.ic_ice2
                            "ice" to "Extra" -> R.drawable.ic_ice3
                            "sugar" to "None" -> R.drawable.empty_ic
                            "sugar" to "Less" -> R.drawable.ic_protein
                            "sugar" to "Normal" -> R.drawable.ic_protein
                            "sugar" to "Extra" -> R.drawable.ic_protein
                            else -> R.drawable.ic_drink
                        }
                    }
                } // TODO: replace with your icon mapping using (optionDef.key, choice.label)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Quantity",
                style = MaterialTheme.typography.displayLarge
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(primaryLight)
                        .clickable { onUpdateQuantity(quantity - 1) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "-",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.Black
                    )
                }
                Text(
                    text = "$quantity",
                    style = MaterialTheme.typography.displayLarge,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(primaryLight)
                        .clickable { onUpdateQuantity(quantity + 1) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "$${String.format("%.2f", totalPrice)}",
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onAddToCart,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = onPrimaryContainerLight
            )
        ) {
            Text(
                text = "Add to Cart - $${String.format("%.2f", totalPrice)}",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(200.dp))
    }
}

@Composable
private fun OptionRow(
    optionDef: OptionDef,
    selectedValue: String?,
    onSelect: (String) -> Unit,
    getChoiceIcon: (OptionDef, OptionChoice) -> Int
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = optionDef.label,
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            optionDef.choices.forEach { choice ->
                OptionChoiceButton(
                    label = choice.label,
                    isSelected = selectedValue == choice.value,
                    onClick = { onSelect(choice.value) },
                    iconRes = getChoiceIcon(optionDef, choice),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun OptionChoiceButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    iconRes: Int,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) onPrimaryContainerLight else Color.Transparent,
        animationSpec = tween(300),
        label = "optionBg"
    )
    val textColor by animateColorAsState(
        targetValue = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
        animationSpec = tween(300),
        label = "optionText"
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(vertical = 8.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            tint = textColor,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.displayMedium,
            fontSize = 14.sp,
            color = textColor,
            maxLines = 1
        )
    }
}
