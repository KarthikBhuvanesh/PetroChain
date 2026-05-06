package com.petrochain.presentation.wallet

import androidx.lifecycle.ViewModel
import com.petrochain.data.mock.MockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class WalletViewModel @Inject constructor() : ViewModel() {
    private val _balance = MutableStateFlow(MockData.energyCredits)
    val balance: StateFlow<Double> = _balance
}
