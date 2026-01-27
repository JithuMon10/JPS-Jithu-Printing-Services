package com.jithu.printerservices.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jithu.printerservices.ui.theme.AccentPrimary
import com.jithu.printerservices.ui.theme.AccentSuccess
import com.jithu.printerservices.ui.theme.SurfaceElevated01
import com.jithu.printerservices.ui.theme.TextPrimary
import com.jithu.printerservices.ui.theme.TextSecondary
import com.jithu.printerservices.ui.theme.TextTertiary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun RevenueCardsRow(
    monthRevenue: Double,
    lifetimeRevenue: Double,
    totalOrders: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        RevenueCard(
            title = "THIS MONTH",
            amount = monthRevenue,
            subtitle = "Active trending",
            isPrimary = false,
            modifier = Modifier.weight(1f).padding(end = 8.dp)
        )
        RevenueCard(
            title = "LIFETIME",
            amount = lifetimeRevenue,
            subtitle = "$totalOrders orders",
            isPrimary = true,
            modifier = Modifier.weight(1f).padding(start = 8.dp)
        )
    }
}

@Composable
private fun RevenueCard(
    title: String,
    amount: Double,
    subtitle: String,
    isPrimary: Boolean,
    modifier: Modifier = Modifier
) {
    val animatedAmount by animateIntAsState(
        targetValue = amount.toInt(),
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "RevenueAnimation"
    )

    Card(
        modifier = modifier.height(140.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceElevated01),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Background gradient hint
            if (isPrimary) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(AccentPrimary.copy(alpha = 0.5f))
                        .align(androidx.compose.ui.Alignment.TopCenter)
                )
            } else {
                 Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(AccentSuccess.copy(alpha = 0.5f))
                         .align(androidx.compose.ui.Alignment.TopCenter)
                )
            }

            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = title.uppercase(),
                    style = androidx.compose.ui.text.TextStyle(
                        color = TextTertiary,
                        fontSize = 12.sp,
                        letterSpacing = 0.5.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = Modifier.weight(1f))
                
                Text(
                    text = formatCurrency(animatedAmount.toDouble()),
                    style = androidx.compose.ui.text.TextStyle(
                        color = TextPrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    if (!isPrimary) {
                         Text(
                            text = "↑",
                            color = AccentSuccess,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    Text(
                        text = subtitle,
                        style = androidx.compose.ui.text.TextStyle(
                            color = TextSecondary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}

private fun formatCurrency(amount: Double): String {
    return NumberFormat.getCurrencyInstance(Locale("en", "IN")).format(amount)
}
