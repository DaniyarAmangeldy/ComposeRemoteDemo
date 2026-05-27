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
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _uiState.value = MainScreenUiState.Loading
            dataRepository.getDashboardScreen()
                .map { bytes -> RemoteDocument(bytes) }
                .flowOn(kotlinx.coroutines.Dispatchers.IO)
                .catch { throwable ->
                    _uiState.value = MainScreenUiState.Error(throwable)
                }
                .collect { document ->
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
