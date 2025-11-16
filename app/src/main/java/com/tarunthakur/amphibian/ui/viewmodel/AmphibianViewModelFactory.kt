package com.tarunthakur.amphibian.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tarunthakur.amphibian.data.AmphibianRepository

class AmphibianViewModelFactory(
    private val repository: AmphibianRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AmphibianViewModel::class.java)) {
            return AmphibianViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}