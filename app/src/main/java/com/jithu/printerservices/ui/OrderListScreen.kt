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
import com.jithu.printerservices.ui.theme.ShopPrimary
import com.jithu.printerservices.ui.theme.ShopTextSecondary
import androidx.compose.ui.Alignment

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

    // Grouping: Simpler "Active Attention" vs "Archive"
    val attentionNeeded = remember(filteredOrders) { 
        filteredOrders.filter { !it.completed || it.paidAmount < it.amount }
                      .sortedBy { it.dueDate } // Sort by urgency
    }
    val archive = remember(filteredOrders) { 
        filteredOrders.filter { it.completed && it.paidAmount >= it.amount }
                      .sortedByDescending { it.id } // Newest first
    }

    Box(modifier = Modifier.fillMaxSize().background(ShopBackground)) {
        LazyColumn(
            contentPadding = PaddingValues(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Active / Attention Needed
            if (attentionNeeded.isNotEmpty()) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SectionHeader("Active Orders")
                        Spacer(Modifier.width(8.dp))
                        Badge(containerColor = ShopPrimary) { Text("${attentionNeeded.size}") }
                    }
                }
                items(attentionNeeded, key = { it.id }) { order ->
                    WorkTicketCard(
                        order = order,
                        onEdit = { onEditOrder(order) },
                        onToggleComplete = { onToggleCompleted(order) },
                        onAddPayment = { showPaymentDialogFor = order }
                    )
                }
            } else if (searchQuery.isBlank() && archive.isEmpty()) {
                 item {
                    Text("No orders pending.", modifier = Modifier.padding(16.dp), color = ShopTextSecondary)
                }
            }

            // 2. Archive (Completed & Paid)
            if (archive.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(16.dp))
                    SectionHeader("Completed History", isMuted = true)
                }
                items(archive, key = { it.id }) { order ->
                    WorkTicketCard(
                        order = order,
                        onEdit = { onEditOrder(order) }, // Edit still allowed? user said "No edit order feature" but also "Reopen work should exist". Card hides edit. We pass it but card ignores it on click.
                        onToggleComplete = { onToggleCompleted(order) },
                        onAddPayment = { /* Already paid */ }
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
