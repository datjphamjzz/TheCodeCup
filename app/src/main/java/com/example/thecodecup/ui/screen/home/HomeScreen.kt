package com.example.thecodecup.ui.screen.home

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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecodecup.R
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
    val claimMessage by viewModel.claimMessage.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isSearching by viewModel.isSearching.collectAsState()

    val filtered = if (searchQuery.isBlank()) coffeeItems
    else coffeeItems.filter { it.name.contains(searchQuery, ignoreCase = true) }
    val grouped = filtered.groupBy { it.type }

    HomeScreen(
        groupedCoffeeItems = grouped,
        loyaltyCard = loyaltyCard,
        claimMessage = claimMessage,
        searchQuery = searchQuery,
        isSearching = isSearching,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onToggleSearch = viewModel::onToggleSearch,
        onCloseSearch = viewModel::onCloseSearch,
        onResetStamps = viewModel::onResetStamps,
        onCoffeeItemClick = onCoffeeItemClick,
        onClearClaimMessage = viewModel::clearClaimMessage
    )
}

@Composable
fun HomeScreen(
    groupedCoffeeItems: Map<ItemType, List<CoffeeItem>>,
    loyaltyCard: LoyaltyCard?,
    claimMessage: String?,
    searchQuery: String,
    isSearching: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onToggleSearch: () -> Unit,
    onCloseSearch: () -> Unit,
    onResetStamps: () -> Unit,
    onCoffeeItemClick: (Int) -> Unit,
    onClearClaimMessage: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isSearching) {
                IconButton(onClick = onCloseSearch) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_back),
                        contentDescription = "Close Search",
                        modifier = Modifier.size(28.dp)
                    )
                }
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Search menu...") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onCloseSearch() })
                )
            } else {
                IconButton(onClick = onToggleSearch) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Have a nice day",
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 24.sp
                )
                Spacer(modifier = Modifier.weight(1f))
            }
        }
        HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.outlineVariant)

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

        if (searchQuery.isNotBlank() && groupedCoffeeItems.values.all { it.isEmpty() }) {
            Text(
                text = "No items found",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)
            )
        }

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
