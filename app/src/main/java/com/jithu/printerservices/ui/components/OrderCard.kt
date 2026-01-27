package com.jithu.printerservices.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.theme.AccentDanger
import com.jithu.printerservices.ui.theme.AccentPrimary
import com.jithu.printerservices.ui.theme.AccentSecondary
import com.jithu.printerservices.ui.theme.AccentSuccess
import com.jithu.printerservices.ui.theme.AccentWarning
import com.jithu.printerservices.ui.theme.SurfaceElevated01
import com.jithu.printerservices.ui.theme.TextPrimary
import com.jithu.printerservices.ui.theme.TextSecondary
import com.jithu.printerservices.ui.theme.TextTertiary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun OrderCard(
    order: AppOrder,
    onToggleAmountReceived: () -> Unit,
    onToggleCompleted: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val statusColor by animateColorAsState(
        targetValue = when {
            order.completed -> AccentSuccess
            order.amountReceived -> AccentPrimary
            else -> AccentWarning
        },
        label = "StatusColor"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceElevated01),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Status Indicator Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(statusColor)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Header: ID and Amount
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Order #${order.id}",
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                    )
                    Text(
                        text = formatCurrency(order.amount),
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    )
                }
                
                // Timestamp
                Text(
                    text = "Added: ${formatDateTime(order.addedTime)}",
                    style = androidx.compose.ui.text.TextStyle(
                        fontSize = 12.sp,
                        color = TextTertiary
                    ),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Customer Info
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 4.dp)) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = order.customer,
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    )
                }

                // File Details
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
                    Icon(Icons.Default.Description, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${order.fileName ?: "No file"} • ${order.quantity} copies",
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 14.sp,
                            color = TextSecondary
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Payment Status Chips
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Payment Chip
                    StatusChip(
                        text = if (order.amountReceived) "PAID" else "PENDING: ₹${formatCurrencyNoSymbol(order.amount)}",
                        color = if (order.amountReceived) AccentSuccess else AccentWarning,
                        onClick = onToggleAmountReceived
                    )
                    
                    // Completion Chip
                    if (order.completed) {
                         StatusChip(
                            text = "COMPLETED",
                            color = AccentSuccess,
                            onClick = onToggleCompleted
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Edit (Outlined)
                    OutlinedButton(
                        onClick = onEdit,
                        modifier = Modifier.weight(1f).height(36.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AccentSecondary),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = AccentSecondary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Edit", color = AccentSecondary, fontSize = 13.sp)
                    }
                    
                    // Toggle Complete (Filled)
                    Button(
                        onClick = onToggleCompleted,
                        modifier = Modifier.weight(1f).height(36.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentPrimary),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                    ) {
                         Icon(Icons.Default.Check, contentDescription = "Complete", tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (order.completed) "Reopen" else "Complete", color = Color.White, fontSize = 13.sp)
                    }

                    // Delete (Icon only)
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = AccentDanger)
                    }
                }
            }
        }
    }
}

@Composable
fun StatusChip(
    text: String,
    color: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.12f))
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

private fun formatCurrency(amount: Double): String {
    return NumberFormat.getCurrencyInstance(Locale("en", "IN")).format(amount)
}

private fun formatCurrencyNoSymbol(amount: Double): String {
    return "%.0f".format(amount)
}

private fun formatDateTime(isoString: String): String {
    return try {
        // Simple extraction for visual display vs full parsing if format is standard ISO
        isoString.replace("T", " ").substring(0, 16)
    } catch (e: Exception) {
        isoString
    }
}
