package com.petrochain.presentation.logistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.petrochain.core.theme.PetroChainTheme
import com.petrochain.domain.model.Shipment
import com.petrochain.domain.model.ShipmentStatus

@Composable
fun LogisticsScreen(viewModel: LogisticsViewModel = hiltViewModel()) {
    val shipment by viewModel.shipment.collectAsState()
    LogisticsContent(shipment = shipment)
}

@Composable
fun LogisticsContent(shipment: Shipment) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Logistics Tracker",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Tracking ID: ${shipment.id}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(16.dp))
                
                TimelineStep("Ordered", shipment.status >= ShipmentStatus.ORDERED)
                TimelineStep("Refined", shipment.status >= ShipmentStatus.REFINED)
                TimelineStep("In Transit", shipment.status >= ShipmentStatus.IN_TRANSIT)
                TimelineStep("Delivered", shipment.status >= ShipmentStatus.DELIVERED)
            }
        }
    }
}

@Composable
fun TimelineStep(label: String, isCompleted: Boolean) {
    Row(modifier = Modifier.padding(vertical = 8.dp)) {
        val color = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(color, shape = androidx.compose.foundation.shape.CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = label, color = color)
    }
}

@Preview(showBackground = true)
@Composable
fun LogisticsPreview() {
    PetroChainTheme {
        LogisticsContent(shipment = com.petrochain.data.mock.MockData.shipments.first())
    }
}
