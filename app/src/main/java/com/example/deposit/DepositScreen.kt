package com.example.deposit

import DepositScreenTopBar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepositScreen() {
    // State management for the screen
    var balance by remember { mutableStateOf("14908121.86") }
    var selectedAmount by remember { mutableStateOf("100") }
    val bonusData = listOf(
        Pair("30,000 - 60,000", "1%"),
        Pair("5,000 - 25,000", "2%"),
        Pair("100 - 1,000", "5%")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E2A44))
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(27.dp))
        // Top Navigation
        DepositScreenTopBar()
        Spacer(modifier = Modifier.height(12.dp))

        // Balance Card
        BalanceCard(balance = balance)
        Spacer(modifier = Modifier.height(12.dp))

        // E-Wallet and Bonus Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            EWalletSection(modifier = Modifier.weight(1f).padding(end = 8.dp))
            BonusSection(bonusData = bonusData, modifier = Modifier.weight(1f).padding(start = 8.dp).fillMaxHeight(0.3f))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Deposit Amount Section
        DepositAmountSection(
            selectedAmount = selectedAmount,
            onAmountUpdated = { newAmount -> selectedAmount = newAmount }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DepositScreenPreview() {
    DepositScreen()
}

