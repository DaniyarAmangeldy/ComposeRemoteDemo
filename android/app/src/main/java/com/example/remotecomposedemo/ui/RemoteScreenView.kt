package com.example.remotecomposedemo.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.remote.player.core.RemoteDocument
import androidx.compose.remote.player.compose.RemoteDocumentPlayer
import androidx.compose.remote.player.core.state.StateUpdater
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import com.example.remotecomposedemo.data.DataRepository
import com.example.remotecomposedemo.data.DefaultDataRepository
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemoteScreenView(
    url: String,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    dataRepository: DataRepository = DefaultDataRepository()
) {
    val context = LocalContext.current
    var uiState by remember { mutableStateOf<RemoteScreenUiState>(RemoteScreenUiState.Loading) }
    val scope = rememberCoroutineScope()

    fun loadScreen() {
        uiState = RemoteScreenUiState.Loading
        scope.launch {
            dataRepository.getScreen(url)
                .map { bytes -> RemoteDocument(bytes) }
                .catch { throwable ->
                    uiState = RemoteScreenUiState.Error(throwable)
                }
                .collect { document ->
                    uiState = RemoteScreenUiState.Success(document)
                }
        }
    }

    LaunchedEffect(url) {
        loadScreen()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFCF9F8)) // Default light bg matching systematic design
    ) {
        when (val state = uiState) {
            RemoteScreenUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFF0058BD)
                )
            }
            is RemoteScreenUiState.Success -> {
                val document = state.document
                var isRefreshing by remember { mutableStateOf(false) }
                
                var curveToggle by remember(document) { mutableIntStateOf(0) }
                var transitionToggle by remember(document) { mutableIntStateOf(1) }
                var widgetSwitchState by remember(document) { mutableIntStateOf(0) }
                
                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = {
                        isRefreshing = true
                        scope.launch {
                            dataRepository.getScreen(url)
                                .map { bytes -> RemoteDocument(bytes) }
                                .catch { throwable ->
                                    Toast.makeText(context, "Failed to refresh: ${throwable.message}", Toast.LENGTH_SHORT).show()
                                    isRefreshing = false
                                }
                                .collect { newDoc ->
                                    uiState = RemoteScreenUiState.Success(newDoc)
                                    isRefreshing = false
                                }
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    val metrics = android.content.res.Resources.getSystem().displayMetrics
                    val density = metrics.density
                    val screenWidthDp = (metrics.widthPixels / density).toInt()
                    val screenHeightDp = (metrics.heightPixels / density).toInt()

                    RemoteDocumentPlayer(
                        document = document.document,
                        documentWidth = screenWidthDp,
                        documentHeight = screenHeightDp,
                        modifier = Modifier.fillMaxSize(),
                        update = { player ->
                            player.setUserLocalInt("curveToggle", curveToggle)
                            player.setUserLocalInt("transitionToggle", transitionToggle)
                            player.setUserLocalInt("widgetSwitchState", widgetSwitchState)
                        },
                        onNamedAction = { actionName, actionValue, stateUpdater ->
                            val valueStr = actionValue?.toString() ?: ""
                            android.util.Log.d("RemoteScreenView", "Action: $actionName, Value: $valueStr")
                            
                            when {
                                actionName == "BACK" -> {
                                    onBack()
                                }
                                actionName == "NAVIGATE" || actionName.startsWith("NAVIGATE:") -> {
                                    val targetUrl = if (actionName.startsWith("NAVIGATE:")) {
                                        actionName.substringAfter("NAVIGATE:")
                                    } else {
                                        valueStr
                                    }
                                    if (targetUrl.isNotEmpty()) {
                                        onNavigate(targetUrl)
                                    }
                                }
                                actionName == "TOAST" || actionName.startsWith("TOAST:") -> {
                                    val message = if (actionName.startsWith("TOAST:")) {
                                        actionName.substringAfter("TOAST:")
                                    } else {
                                        valueStr
                                    }
                                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                }
                                actionName == "CYCLE_POSITIONS" -> {
                                    curveToggle = (curveToggle + 1) % 2
                                    stateUpdater.setUserLocalInt("curveToggle", curveToggle)
                                }
                                actionName == "TOGGLE_VISIBILITIES" -> {
                                    transitionToggle = (transitionToggle + 1) % 2
                                    stateUpdater.setUserLocalInt("transitionToggle", transitionToggle)
                                }
                                actionName == "TOGGLE_SWITCH" -> {
                                    widgetSwitchState = (widgetSwitchState + 1) % 2
                                    stateUpdater.setUserLocalInt("widgetSwitchState", widgetSwitchState)
                                }
                                else -> {
                                    Toast.makeText(context, "Action: $actionName ($valueStr)", Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    )
                }
            }
            is RemoteScreenUiState.Error -> {
                val error = state.throwable
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Ошибка загрузки интерфейса",
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = error.localizedMessage ?: "Не удалось подключиться к серверу",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { loadScreen() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0058BD))
                    ) {
                        Text("Повторить попытку", color = Color.White)
                    }
                }
            }
        }
    }
}

sealed interface RemoteScreenUiState {
    object Loading : RemoteScreenUiState
    data class Error(val throwable: Throwable) : RemoteScreenUiState
    data class Success(val document: RemoteDocument) : RemoteScreenUiState
}
