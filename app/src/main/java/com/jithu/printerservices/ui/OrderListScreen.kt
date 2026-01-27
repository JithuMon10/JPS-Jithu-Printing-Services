package com.jithu.printerservices.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.components.WorkTicketCard
import com.jithu.printerservices.ui.components.PaymentDialog
import com.jithu.printerservices.ui.theme.ShopBackground
import com.jithu.printerservices.ui.theme.ShopTextSecondary

@Composable
fun OrderListScreen(
    orders: List<AppOrder>,
    onToggleAmountReceived: (AppOrder) -> Unit,
    onUpdatePayment: (AppOrder, Double) -> Unit,
    onToggleCompleted: (AppOrder) -> Unit,
    onEditOrder: (AppOrder) -> Unit,
    onDeleteOrder: (AppOrder) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onRefresh: () -> Unit
) {
    var showPaymentDialogFor by remember { mutableStateOf<AppOrder?>(null) }
    
    // Filtering
    val filteredOrders = remember(orders, searchQuery) {
        if (searchQuery.isBlank()) orders else orders.filter {
            it.customer.contains(searchQuery, ignoreCase = true) ||
            (it.fileName?.contains(searchQuery, ignoreCase = true) == true)
        }
    }

    // Grouping
    val activeWork = remember(filteredOrders) { filteredOrders.filter { !it.completed }.sortedBy { it.dueDate } }
    val collections = remember(filteredOrders) { filteredOrders.filter { it.completed && it.paidAmount < it.amount } }
    val archive = remember(filteredOrders) { filteredOrders.filter { it.completed && it.paidAmount >= it.amount }.sortedByDescending { it.id } }

    Box(modifier = Modifier.fillMaxSize().background(ShopBackground)) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Active Work
            if (activeWork.isNotEmpty()) {
                item {
                    SectionHeader("Active Work (${activeWork.size})")
                }
                items(activeWork, key = { it.id }) { order ->
                    WorkTicketCard(
                        order = order,
                        onEdit = { onEditOrder(order) },
                        onToggleComplete = { onToggleCompleted(order) },
                        onAddPayment = { showPaymentDialogFor = order }
                    )
                }
            } else if (searchQuery.isBlank() && collections.isEmpty() && archive.isEmpty()) {
                 item {
                    Text("No orders yet.", modifier = Modifier.padding(16.dp))
                }
            }

            // 2. Collections (Money Pending)
            if (collections.isNotEmpty()) {
                item {
                    SectionHeader("Collections / Pending Payment (${collections.size})")
                }
                items(collections, key = { it.id }) { order ->
                    WorkTicketCard(
                        order = order,
                        onEdit = { onEditOrder(order) },
                        onToggleComplete = { onToggleCompleted(order) },
                        onAddPayment = { showPaymentDialogFor = order }
                    )
                }
            }

            // 3. Archive
            if (archive.isNotEmpty()) {
                item {
                    SectionHeader("Completed & Paid", isMuted = true)
                }
                items(archive, key = { it.id }) { order ->
                    WorkTicketCard(
                        order = order,
                        onEdit = { onEditOrder(order) },
                        onToggleComplete = { onToggleCompleted(order) },
                        onAddPayment = { /* Already paid, maybe show history later */ }
                    )
                }
            }
        }
    }

    // Payment Dialog handling
    if (showPaymentDialogFor != null) {
        PaymentDialog(
            order = showPaymentDialogFor!!,
            onDismiss = { showPaymentDialogFor = null },
            onConfirm = { newTotal ->
                onUpdatePayment(showPaymentDialogFor!!, newTotal)
                showPaymentDialogFor = null
            }
        )
    }
}

@Composable
private fun SectionHeader(title: String, isMuted: Boolean = false) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = FontWeight.Bold,
            color = if (isMuted) ShopTextSecondary.copy(alpha = 0.6f) else ShopTextSecondary
        ),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}
