package com.tarunthakur.amphibian.ui.viewmodel

import com.tarunthakur.amphibian.data.Amphibian

sealed class AmphibianUiState {
    object Loading : AmphibianUiState()
    data class Success(val amphibians: List<Amphibian>) : AmphibianUiState()
    data class Error(val message: String) : AmphibianUiState()
}