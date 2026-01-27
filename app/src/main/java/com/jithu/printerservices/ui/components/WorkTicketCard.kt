package com.jithu.printerservices.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
    onAddPayment: () -> Unit
) {
    val isPaid = order.paidAmount >= order.amount
    val isPartial = order.paidAmount > 0 && !isPaid
    val dueAmount = order.amount - order.paidAmount

    val statusColor = if (order.completed) ShopSuccess else ShopWarning
    val paymentColor = if (isPaid) ShopSuccess else if (isPartial) ShopWarning else ShopError

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onEdit() },
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min) // Match height of children
        ) {
            // Status Strip
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .background(statusColor)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp)
            ) {
                // Customer Name & Qty
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = order.customer,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    
                    // Qty Badge
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "${order.quantity}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // File/Desc
                if (!order.fileName.isNullOrBlank() || !order.description.isNullOrBlank()) {
                    Text(
                        text = order.fileName ?: order.description ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Attributes Icons
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Double/Single Sided
                    Icon(
                        imageVector = if (order.doubleSided) Icons.Default.FileCopy else Icons.Default.InsertDriveFile,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (order.doubleSided) "2-Side" else "1-Side",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    // Spiral
                    if (order.spiral) {
                        Icon(
                            imageVector = Icons.Default.Album, // Closest to spiral binding
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Spiral",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }

            // Actions Column
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(80.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Work Status Button
                IconButton(onClick = onToggleComplete) {
                    Icon(
                        imageVector = if (order.completed) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                        contentDescription = "Toggle Complete",
                        tint = statusColor,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Divider(modifier = Modifier.padding(horizontal = 12.dp))

                // Payment Button
                if (isPaid) {
                     Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = "Fully Paid",
                        tint = ShopSuccess,
                        modifier = Modifier.size(24.dp).clickable { onAddPayment() }
                    )
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { onAddPayment() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit, // Quick edit payment
                            contentDescription = "Edit Payment",
                            tint = paymentColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "₹${dueAmount.toInt()}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = paymentColor
                        )
                    }
                }
            }
        }
    }
}
