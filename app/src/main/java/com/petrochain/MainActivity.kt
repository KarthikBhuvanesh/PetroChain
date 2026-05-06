package com.petrochain

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.petrochain.core.navigation.AppNavigation
import com.petrochain.core.theme.PetroChainTheme
import dagger.hilt.android.AndroidEntryPoint

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("PetroChain_Debug", "MainActivity.onCreate started")
        setContent {
            Log.d("PetroChain_Debug", "setContent composing")
            PetroChainTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
        Log.d("PetroChain_Debug", "MainActivity.onCreate completed")
    }
}
