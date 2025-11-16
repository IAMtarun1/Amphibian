package com.tarunthakur.amphibian.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.tarunthakur.amphibian.data.Amphibian
import com.tarunthakur.amphibian.data.AmphibianRepository

class AmphibianViewModel(private val repository: AmphibianRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<AmphibianUiState>(AmphibianUiState.Loading)
    val uiState: StateFlow<AmphibianUiState> = _uiState.asStateFlow()

    init {
        loadAmphibians()
    }

    fun loadAmphibians() {
        viewModelScope.launch {
            _uiState.value = AmphibianUiState.Loading
            try {
                val result = repository.getAmphibians()
                if (result.isSuccess) {
                    _uiState.value = AmphibianUiState.Success(result.getOrThrow())
                } else {
                    _uiState.value = AmphibianUiState.Error("Failed to load amphibians")
                }
            } catch (e: Exception) {
                _uiState.value = AmphibianUiState.Error("Network error: ${e.message}")
            }
        }
    }
}