package com.example.deposit

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DepositAmountSection(
    selectedAmount: String,
    onAmountUpdated: (String) -> Unit
) {
    val amounts = listOf("100", "500", "1K", "5K", "10K", "20K", "50K", "100K", "200K")
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
            .border(
                border = BorderStroke(2.dp, Color(0xFF218EDF)),
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Deposit Amount", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(16.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(amounts) { amount ->
                    val isSelected = selectedAmount == amount
                    Button(
                        onClick = { onAmountUpdated(amount) },
                        modifier = Modifier
                            .height(50.dp)
                            .then(
                                if (!isSelected) {
                                    Modifier.border(
                                        width = 1.dp,
                                        color = Color(0xFF218EDF),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                } else {
                                    Modifier
                                }
                            ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) Color(0xFF007BFF) else Color(0xFFF0F0F0),
                            contentColor = if (isSelected) Color.White else Color.Blue
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = "₹$amount", fontSize = 14.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = selectedAmount,
                onValueChange = { newValue -> onAmountUpdated(newValue) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF007BFF),
                    unfocusedBorderColor = Color.DarkGray,
                    focusedTextColor = Color.DarkGray,
                    unfocusedTextColor = Color.DarkGray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (selectedAmount.isBlank() || selectedAmount.toIntOrNull() == 0) {
                        Toast.makeText(context, "Minimum ₹100 value is needed", Toast.LENGTH_SHORT).show()
                    } else {
                        //Nothing Now
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007BFF))
            ) {
                Text(text = "Deposit", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Preview(showBackground = true, backgroundColor = 0xFF1E2A44)
@Composable
fun DepositAmountSectionPreview() {
    DepositAmountSection(
        selectedAmount = "",
        onAmountUpdated = {}
    )
}