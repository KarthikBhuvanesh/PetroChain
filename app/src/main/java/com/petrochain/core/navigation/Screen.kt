package com.petrochain.core.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object SmartContract : Screen("smart_contract")
    object Logistics : Screen("logistics")
    object Wallet : Screen("wallet")
}
