package com.jithu.printerservices.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.components.DebtAlertBanner
import com.jithu.printerservices.ui.components.OrderCard
import com.jithu.printerservices.ui.components.RevenueCardsRow
import com.jithu.printerservices.ui.theme.TextPrimary
import com.jithu.printerservices.ui.theme.TextSecondary

@Composable
fun DashboardScreen(
    totalRevenue: Double,
    monthRevenue: Double,
    totalOrders: Int,
    pendingOrders: Int,
    recentOrders: List<AppOrder>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    
    // Calculate pending debt info for banner
    val pendingPaymentOrders = recentOrders.filter { !it.amountReceived }
    val totalPendingDebt = pendingPaymentOrders.sumOf { it.amount }
    val pendingCustomersCount = pendingPaymentOrders.map { it.customer }.distinct().count()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        // Revenue Summary
        RevenueCardsRow(
            monthRevenue = monthRevenue,
            lifetimeRevenue = totalRevenue,
            totalOrders = totalOrders,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Debt Banner
        DebtAlertBanner(
            pendingAmount = totalPendingDebt,
            pendingCount = pendingCustomersCount,
            onClick = { /* TODO: Navigate to pending filter */ }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Recent Activity Header
        Text(
            text = "Recent Activity",
            style = androidx.compose.ui.text.TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            ),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (recentOrders.isEmpty()) {
            Text(
                text = "No recent orders",
                style = androidx.compose.ui.text.TextStyle(
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            )
        } else {
            // Show only top 5 recent orders for dashboard
            recentOrders.take(5).forEach { order ->
                OrderCard(
                    order = order,
                    onToggleAmountReceived = { },
                    onToggleCompleted = { },
                    onEdit = { },
                    onDelete = { },
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp)) // Bottom padding for FAB
    }
}
