package com.petrochain.presentation.dashboard

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.petrochain.core.theme.PetroChainTheme
import com.petrochain.domain.model.Shipment
import com.petrochain.domain.model.ShipmentStatus
import kotlinx.coroutines.flow.collectLatest

@Composable
fun DashboardScreen(viewModel: DashboardViewModel = hiltViewModel()) {
    val shipments by viewModel.shipments.collectAsState()
    val oilPrice by viewModel.oilPrice.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Log.d("PetroChain_Debug", "DashboardScreen rendering with ${shipments.size} shipments")

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collectLatest { event ->
            when (event) {
                is DashboardViewModel.UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
            }
        }
    }

    // No nested Scaffold — NavGraph.kt already provides one with bottom nav padding.
    Box(modifier = Modifier.fillMaxSize()) {
        DashboardContent(
            oilPrice = oilPrice,
            shipments = shipments,
            isLoading = isLoading,
            onSignClick = { shipmentId -> viewModel.onSignButtonClick(shipmentId) },
        )

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }

        // Snackbar host positioned at the bottom
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
fun DashboardContent(
    oilPrice: Double, 
    shipments: List<Shipment>,
    isLoading: Boolean,
    onSignClick: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
    ) {
        Text(
            text = "Business Dashboard",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Live Oil Price", color = MaterialTheme.colorScheme.secondary)
                Text("$$oilPrice / bbl", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Active Shipments",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(8.dp))
        
        LazyColumn {
            items(shipments) { shipment ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("ID: ${shipment.id}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            Text("${shipment.origin} -> ${shipment.destination}", color = MaterialTheme.colorScheme.onSurface)
                            Text("Status: ${shipment.status}", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.bodySmall)
                        }
                        
                        if (shipment.status == ShipmentStatus.IN_TRANSIT) {
                            Button(
                                onClick = { onSignClick(shipment.id) },
                                enabled = !isLoading,
                                shape = MaterialTheme.shapes.small,
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            ) {
                                Text("Sign", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    PetroChainTheme {
        DashboardContent(
            oilPrice = 85.50,
            shipments = emptyList(),
            isLoading = false,
            onSignClick = {},
        )
    }
}
