package com.jithu.printerservices.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.components.OrderCard
import com.jithu.printerservices.ui.theme.TextSecondary

@Composable
fun OrderListScreen(
    orders: List<AppOrder>,
    onToggleAmountReceived: (AppOrder) -> Unit,
    onToggleCompleted: (AppOrder) -> Unit,
    onEditOrder: (AppOrder) -> Unit,
    onDeleteOrder: (AppOrder) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredOrders by remember(orders, searchQuery) {
        derivedStateOf {
            if (searchQuery.isBlank()) {
                orders.sortedByDescending { it.addedTime }
            } else {
                orders.filter {
                    it.customer.contains(searchQuery, ignoreCase = true) ||
                    (it.fileName?.contains(searchQuery, ignoreCase = true) == true) ||
                    it.id.toString().contains(searchQuery)
                }.sortedByDescending { it.addedTime }
            }
        }
    }

    if (filteredOrders.isEmpty()) {
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (searchQuery.isEmpty()) "No orders yet.\nTap + to add one." else "No results found.",
                textAlign = TextAlign.Center,
                color = TextSecondary,
                fontSize = 16.sp
            )
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = filteredOrders,
                key = { it.id }
            ) { order ->
                OrderCard(
                    order = order,
                    onToggleAmountReceived = { onToggleAmountReceived(order) },
                    onToggleCompleted = { onToggleCompleted(order) },
                    onEdit = { onEditOrder(order) },
                    onDelete = { onDeleteOrder(order) }
                )
            }
        }
    }
}
