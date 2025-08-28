package com.example.deposit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BonusSection(bonusData: List<Pair<String, String>>, modifier: Modifier = Modifier) {
    val startColor = Color(0xFF1E2A44)
    val centerColor = Color(0xFF218EDF)
    val endColor = Color(0xFF1E2A44)

    Card(
        modifier = modifier
            .background(Brush.verticalGradient(listOf(startColor, centerColor, endColor)))
            .border(
                border = BorderStroke(2.dp, Color(0xFF218EDF)),
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(
            modifier = Modifier

                .padding(16.dp)
        ) {
            Text("Bonus", color = Color(0xFFFFA500), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            bonusData.forEach { (range, percentage) ->
                Text(
                    text = "$range → $percentage",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1E2A44)
@Composable
fun BonusSectionPreview() {
    val bonusData = listOf(
        Pair("30,000 - 60,000", "1%"),
        Pair("5,000 - 25,000", "2%"),
        Pair("100 - 1,000", "5%")
    )
    BonusSection(bonusData = bonusData)
}