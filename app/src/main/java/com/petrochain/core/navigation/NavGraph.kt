package com.petrochain.core.navigation

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.petrochain.presentation.dashboard.DashboardScreen
import com.petrochain.presentation.contract.ContractScreen
import com.petrochain.presentation.logistics.LogisticsScreen
import com.petrochain.presentation.wallet.WalletScreen

@Composable
fun AppNavigation() {
    Log.d("PetroChain_Debug", "AppNavigation composing")
    val navController = rememberNavController()

    val items = listOf(
        Screen.Dashboard,
        Screen.SmartContract,
        Screen.Logistics,
        Screen.Wallet
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { /* Add icons later */ },
                        label = { Text(screen.route.replace("_", " ").replaceFirstChar { it.uppercase() }) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                Log.d("PetroChain_Debug", "Navigating to DashboardScreen")
                DashboardScreen()
            }
            composable(Screen.SmartContract.route) { ContractScreen() }
            composable(Screen.Logistics.route) { LogisticsScreen() }
            composable(Screen.Wallet.route) { WalletScreen() }
        }
    }
}
