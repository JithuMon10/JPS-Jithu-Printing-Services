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
    val needsAttention = isPendingWork || !isPaid
    
    val currentDue = order.amount - order.paidAmount

    // 2. Colors & Styles
    val cardBg = ShopSurface
    val accentColor = ShopPrimary
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(8.dp), // Slightly sharper as per modern look
        colors = CardDefaults.cardColors(containerColor = cardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        // No border, relying on shadow and left accent
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            // Left Accent Strip
            if (needsAttention) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(4.dp)
                        .background(accentColor)
                )
            } else {
                Spacer(modifier = Modifier.width(4.dp)) // Maintain alignment
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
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
                                fontSize = 16.sp
                            ),
                            color = ShopTextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        // Job Details
                        val details = buildString {
                            if (order.fileName != null) append("${order.fileName} • ")
                            append("${order.quantity} copies")
                            if (order.description != null) append(" • ${order.description}")
                        }
                        Text(
                            text = details,
                            style = MaterialTheme.typography.bodySmall,
                            color = ShopTextSecondary,
                            maxLines = 2,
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
                                color = ShopTextSecondary.copy(alpha = 0.7f) // Muted if settled
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "settled",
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
                if (isPendingWork) {
                    // Active Work: [ Mark Complete (Dark) ] [ Edit (Outline) ]
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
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

                        OutlinedIconButton(
                            onClick = onEdit,
                            modifier = Modifier
                                .size(44.dp),
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ShopDivider)
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Edit",
                                tint = ShopTextSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                } else {
                    // Completed Work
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
                                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Record Payment")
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
