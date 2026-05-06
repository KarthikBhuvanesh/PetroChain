package com.petrochain.presentation.contract

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.petrochain.domain.repository.ShipmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContractViewModel @Inject constructor(
    private val repository: ShipmentRepository
) : ViewModel() {

    private val _signStatus = MutableStateFlow("Pending Signature")
    val signStatus: StateFlow<String> = _signStatus

    fun signContract(privateKey: String) {
        viewModelScope.launch {
            _signStatus.value = "Signing..."
            val success = repository.signContract("SHP-001", privateKey)
            _signStatus.value = if (success) "Contract Signed Successfully on Blockchain!" else "Signing Failed"
        }
    }
}
