package com.jithu.printerservices.ui

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.jithu.printerservices.data.AppOrder
import com.jithu.printerservices.ui.theme.*
import java.util.Calendar

@Composable
fun OrderEditScreen(
    order: AppOrder?,
    onSave: (AppOrder) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var customer by remember { mutableStateOf(order?.customer ?: "") }
    var fileName by remember { mutableStateOf(order?.fileName ?: "") }
    var description by remember { mutableStateOf(order?.description ?: "") }
    var quantity by remember { mutableStateOf(order?.quantity?.toString() ?: "1") }
    var amount by remember { mutableStateOf(order?.amount?.toString() ?: "") }
    var doubleSided by remember { mutableStateOf(order?.doubleSided ?: true) }
    var spiral by remember { mutableStateOf(order?.spiral ?: false) }
    var dueDate by remember { mutableStateOf(order?.dueDate ?: "") }
    val isEditing = order != null
    val context = LocalContext.current

    val calendar = remember { Calendar.getInstance() }

    fun showDatePicker() {
        // ... (Date logic kept as is)
        val (year, month, day) = if (dueDate.isNotBlank()) {
             try {
                val parts = dueDate.split("-")
                Triple(parts[0].toInt(), parts[1].toInt() - 1, parts[2].toInt())
            } catch (_: Exception) {
                Triple(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            }
        } else {
            Triple(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
        }
        DatePickerDialog(
            context,
            { _, y, m, d ->
                dueDate = String.format("%04d-%02d-%02d", y, m + 1, d)
            },
            year, month, day
        ).show()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ShopBackground) // Professional background
            .padding(24.dp)
            .verticalScroll(androidx.compose.foundation.rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (isEditing) "Edit Order" else "New Job",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = ShopTextPrimary
        )
        Spacer(Modifier.height(24.dp))
        
        // Form Fields
        OutlinedTextField(
            value = customer,
            onValueChange = { customer = it },
            label = { Text("Customer Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ShopPrimary,
                focusedLabelColor = ShopPrimary
            )
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = fileName,
            onValueChange = { fileName = it },
            label = { Text("Filename (optional)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Notes / Description") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(
                value = quantity,
                onValueChange = { if (it.all(Char::isDigit)) quantity = it },
                label = { Text("Copies") },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            
            OutlinedTextField(
                value = amount,
                onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) amount = it },
                label = { Text("Amount (₹)") },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f),
                singleLine = true,
                textStyle = LocalTextStyle.current.copy(fontWeight = FontWeight.Bold)
            )
        }
        
        Spacer(Modifier.height(24.dp))
        
        // Toggles
        Card(
            colors = CardDefaults.cardColors(containerColor = ShopSurface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Double-sided", style = MaterialTheme.typography.titleSmall, color = ShopTextPrimary)
                        Text("Print on both sides", style = MaterialTheme.typography.bodySmall, color = ShopTextSecondary)
                    }
                    Switch(
                        checked = doubleSided,
                        onCheckedChange = { doubleSided = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = ShopPrimary, checkedTrackColor = ShopPrimary.copy(alpha=0.2f))
                    )
                }
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = ShopDivider)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Spiral Binding", style = MaterialTheme.typography.titleSmall, color = ShopTextPrimary)
                        Text("Includes binding ring & cover", style = MaterialTheme.typography.bodySmall, color = ShopTextSecondary)
                    }
                    Switch(
                        checked = spiral,
                        onCheckedChange = { spiral = it },
                         colors = SwitchDefaults.colors(checkedThumbColor = ShopPrimary, checkedTrackColor = ShopPrimary.copy(alpha=0.2f))
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = if (dueDate.isNotBlank()) dueDate else "",
            onValueChange = {},
            label = { Text("Due Date") },
            placeholder = { Text("Select Date") },
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker() },
            trailingIcon = { Icon(Icons.Default.DateRange, null) }
        )
        
        Spacer(Modifier.height(32.dp))
        
        // Actions
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ShopTextSecondary)
            ) { 
                Text("Cancel", color = ShopTextPrimary) 
            }
            
            Button(
                onClick = {
                    val newOrder = AppOrder(
                        id = order?.id ?: 0L,
                        customer = customer,
                        fileName = fileName.ifBlank { null },
                        description = description.ifBlank { null },
                        quantity = quantity.toIntOrNull() ?: 1,
                        amount = amount.toDoubleOrNull() ?: 0.0,
                        doubleSided = doubleSided,
                        spiral = spiral,
                        dueDate = if(dueDate.isBlank()) { 
                            val c = Calendar.getInstance() 
                            String.format("%04d-%02d-%02d", c.get(Calendar.YEAR), c.get(Calendar.MONTH)+1, c.get(Calendar.DAY_OF_MONTH)) 
                        } else dueDate,
                        addedTime = order?.addedTime ?: "", 
                        amountReceived = order?.amountReceived ?: false,
                        completed = order?.completed ?: false
                    )
                    onSave(newOrder)
                },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(8.dp),
                enabled = customer.isNotBlank() && quantity.isNotBlank() && amount.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = ShopTextPrimary)
            ) { 
                Text("Save Job") 
            }
        }
        Spacer(Modifier.height(48.dp))
    }
}
