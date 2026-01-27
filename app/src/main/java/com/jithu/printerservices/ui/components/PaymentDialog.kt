package com.jithu.printerservices.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.theme.ShopDivider
import com.jithu.printerservices.ui.theme.ShopTextPrimary
import com.jithu.printerservices.ui.theme.ShopTextSecondary

@Composable
fun PaymentDialog(
    order: AppOrder,
    onDismiss: () -> Unit,
    onConfirm: (Double) -> Unit
) {
    var amountInput by remember { mutableStateOf("") }
    val currentDue = order.amount - order.paidAmount

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Record Payment",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = ShopTextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = order.customer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ShopTextSecondary
                )
                Text(
                    text = "Remaining: ₹${currentDue.toInt()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ShopTextSecondary
                )
                
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Amount Received",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = ShopTextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = amountInput,
                    onValueChange = { if (it.all(Char::isDigit) || it == ".") amountInput = it },
                    prefix = { Text("₹") },
                    textStyle = MaterialTheme.typography.headlineSmall,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ShopDivider)
                    ) {
                        Text("Cancel", color = ShopTextPrimary)
                    }
                    
                    Button(
                        onClick = {
                            val added = amountInput.toDoubleOrNull() ?: 0.0
                            val newTotal = order.paidAmount + added
                            onConfirm(newTotal)
                        },
                        enabled = amountInput.isNotBlank(),
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ShopTextPrimary, // Dark Button
                            contentColor = Color.White
                        )
                    ) {
                        Text("Record")
                    }
                }
            }
        }
    }
}
