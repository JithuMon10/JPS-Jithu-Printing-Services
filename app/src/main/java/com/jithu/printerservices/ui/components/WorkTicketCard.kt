package com.jithu.printerservices.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.theme.*

@Composable
fun WorkTicketCard(
    order: AppOrder,
    onEdit: () -> Unit,
    onToggleComplete: () -> Unit,
    onAddPayment: () -> Unit,
    modifier: Modifier = Modifier
) {
    // 1. Status Logic
    val isPaid = order.paidAmount >= order.amount
    val isPendingWork = !order.completed
    val currentDue = order.amount - order.paidAmount

    // 2. Colors & Styles
    // Slight emphasis for active cards (Tinted background) vs Clean white for others
    val cardBg = if (isPendingWork) ShopPrimary.copy(alpha = 0.05f) else ShopSurface
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isPendingWork) 3.dp else 1.dp)
        // Removed awkward left border as per feedback
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            // -- Header: Name + Done Status --
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = order.customer,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        ),
                        color = ShopTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    // Job Details (Spiral, Double-sided, etc.)
                    val details = buildString {
                        if (order.fileName != null) append("${order.fileName} • ")
                        append("${order.quantity} copies")
                        if (order.doubleSided) append(" • 2-Sided") else append(" • 1-Sided")
                        if (order.spiral) append(" • Spiral")
                        if (order.description != null && order.description.isNotBlank()) append(" • ${order.description}")
                    }
                    
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodySmall,
                        color = ShopTextSecondary,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                
                if (!isPendingWork) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = ShopTextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Done",
                            style = MaterialTheme.typography.labelMedium,
                            color = ShopTextSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // -- Financials --
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isPaid) {
                    Text(
                        text = "₹${order.amount.toInt()}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = ShopTextSecondary.copy(alpha = 0.7f)
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    // Logic: If work is pending, say "received" instead of "settled"
                    val statusText = if (isPendingWork) "received" else "settled"
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ShopTextSecondary.copy(alpha = 0.7f)
                    )
                } else {
                    // Big Due Amount
                    Text(
                        text = "₹${currentDue.toInt()}",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = ShopTextPrimary
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "remaining",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ShopTextSecondary
                    )
                }
            }
            
            // Paid vs Total Subtext
            if (!isPaid) {
                Text(
                    text = "₹${order.paidAmount.toInt()} paid of ₹${order.amount.toInt()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = ShopTextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // -- Actions --
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (isPendingWork) {
                    // 1. Mark Complete (Primary)
                    Button(
                        onClick = onToggleComplete,
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ShopTextPrimary, // Dark Navy
                            contentColor = Color.White
                        )
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Mark Complete")
                    }

                    // 2. Quick Payment (Rupee Icon) - Button alongside
                    if (!isPaid) {
                        OutlinedIconButton(
                            onClick = onAddPayment,
                            modifier = Modifier.size(44.dp),
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ShopDivider)
                        ) {
                            Text(
                                text = "₹",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = ShopTextPrimary
                            )
                        }
                    }

                    // 3. Edit (Pen Icon)
                    OutlinedIconButton(
                        onClick = onEdit,
                        modifier = Modifier.size(44.dp),
                        shape = RoundedCornerShape(6.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ShopDivider)
                        // Make edit button slightly more subtle if needed, but standard is fine
                    ) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Edit",
                            tint = ShopTextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                } else {
                    // Completed Work Actions
                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Payment Action (if needed)
                        if (!isPaid) {
                            OutlinedButton(
                                onClick = onAddPayment,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(44.dp),
                                shape = RoundedCornerShape(6.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, ShopDivider),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = ShopTextPrimary
                                )
                            ) {
                                Text("Record Payment", fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        // Reopen Link
                        Text(
                            text = "Reopen work",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
                            ),
                            color = ShopTextSecondary,
                            modifier = Modifier.clickable { onToggleComplete() }
                        )
                    }
                }
            }
        }
    }
}
