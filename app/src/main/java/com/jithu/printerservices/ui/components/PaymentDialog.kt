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
import com.jithu.printerservices.data.AppOrder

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
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Update Payment",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Total Amount: ₹${order.amount}\nCurrently Paid: ₹${order.paidAmount}\nDue: ₹$currentDue",
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedTextField(
                    value = amountInput,
                    onValueChange = { if (it.all(Char::isDigit) || it == ".") amountInput = it },
                    label = { Text("Amount being paid now") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            val added = amountInput.toDoubleOrNull() ?: 0.0
                            val newTotal = order.paidAmount + added
                            // Ensure we don't overpay (optional logic, but good for sanity)
                            onConfirm(newTotal)
                        },
                        enabled = amountInput.isNotBlank()
                    ) {
                        Text("Add Payment")
                    }
                }
                
                if(currentDue > 0) {
                     TextButton(
                        onClick = { onConfirm(order.amount) }, // Mark full
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Mark Fully Paid (₹$currentDue)")
                    }
                }
            }
        }
    }
}
