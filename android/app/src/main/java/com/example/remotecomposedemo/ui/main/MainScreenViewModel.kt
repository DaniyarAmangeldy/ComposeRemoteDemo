package com.example.remotecomposedemo.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remotecomposedemo.data.DataRepository
import androidx.compose.remote.player.core.RemoteDocument
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class MainScreenViewModel(private val dataRepository: DataRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<MainScreenUiState>(MainScreenUiState.Loading)
    val uiState: StateFlow<MainScreenUiState> = _uiState.asStateFlow()

    init {
        android.util.Log.d("MainScreenViewModel", "ViewModel initialized!")
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            android.util.Log.d("MainScreenViewModel", "loadDashboard starting...")
            _uiState.value = MainScreenUiState.Loading
            dataRepository.getDashboardScreen()
                .map { bytes -> 
                    android.util.Log.d("MainScreenViewModel", "Mapping bytes to RemoteDocument...")
                    RemoteDocument(bytes) 
                }
                .flowOn(kotlinx.coroutines.Dispatchers.IO)
                .catch { throwable ->
                    android.util.Log.e("MainScreenViewModel", "loadDashboard error caught", throwable)
                    _uiState.value = MainScreenUiState.Error(throwable)
                }
                .collect { document ->
                    android.util.Log.d("MainScreenViewModel", "loadDashboard success: document width=${document.width}, height=${document.height}")
                    _uiState.value = MainScreenUiState.Success(document)
                }
        }
    }

    fun refreshDashboard(onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            delay(2000) // Artificial delay to visualize the refreshing state
            dataRepository.getDashboardScreen()
                .map { bytes -> RemoteDocument(bytes) }
                .flowOn(kotlinx.coroutines.Dispatchers.IO)
                .catch { throwable ->
                    android.util.Log.e("MainScreenViewModel", "refreshDashboard error", throwable)
                    _uiState.value = MainScreenUiState.Error(throwable)
                    onComplete()
                }
                .collect { document ->
                    _uiState.value = MainScreenUiState.Success(document)
                    onComplete()
                }
        }
    }
}

sealed interface MainScreenUiState {
    object Loading : MainScreenUiState
    data class Error(val throwable: Throwable) : MainScreenUiState
    data class Success(val document: RemoteDocument) : MainScreenUiState
}
