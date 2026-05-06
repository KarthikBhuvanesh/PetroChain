package com.petrochain.presentation.contract

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.petrochain.core.theme.PetroChainTheme

@Composable
fun ContractScreen(viewModel: ContractViewModel = hiltViewModel()) {
    val status by viewModel.signStatus.collectAsState()
    ContractContent(
        status = status,
        onSignClick = { viewModel.signContract("dummy_private_key") }
    )
}

@Composable
fun ContractContent(status: String, onSignClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Smart Contract Delivery",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Parties:", color = MaterialTheme.colorScheme.secondary)
                Text("Refinery: Texas Operations", color = MaterialTheme.colorScheme.onSurface)
                Text("Buyer: Chicago Paints", color = MaterialTheme.colorScheme.onSurface)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Terms: Delivery of 5000 bbl upon payment", color = MaterialTheme.colorScheme.onSurface)
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = onSignClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Sign Contract with Web3j", color = MaterialTheme.colorScheme.onPrimary)
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("Status: $status", color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContractPreview() {
    PetroChainTheme {
        ContractContent(status = "Pending Signature", onSignClick = {})
    }
}
