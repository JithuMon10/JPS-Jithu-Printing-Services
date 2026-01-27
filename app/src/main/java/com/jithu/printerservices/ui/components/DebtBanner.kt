package com.jithu.printerservices.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.ui.theme.AccentWarning
import com.jithu.printerservices.ui.theme.TextPrimary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DebtAlertBanner(
    pendingAmount: Double,
    pendingCount: Int,
    onClick: () -> Unit
) {
    if (pendingAmount > 500) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(AccentWarning.copy(alpha = 0.1f))
                .clickable { onClick() }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .background(AccentWarning)
                        .align(Alignment.CenterVertically)
                )
                
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = AccentWarning,
                    modifier = Modifier.padding(horizontal = 12.dp).size(20.dp)
                )
                
                Text(
                    text = "₹${formatCurrencyNoSymbol(pendingAmount)} pending from $pendingCount customers",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

private fun formatCurrencyNoSymbol(amount: Double): String {
    // Basic formatting without parsing symbol manually, just reusing locale but stripping symbol if needed
    // or simply using string format for simplicity in banner
    return "%.0f".format(amount)
}
