package com.example.remotecomposedemo.ui.main

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.platform.LocalContext
import androidx.compose.remote.player.compose.RemoteDocumentPlayer
import com.example.remotecomposedemo.data.DefaultDataRepository
import com.example.remotecomposedemo.RemoteScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onItemClick: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = viewModel { MainScreenViewModel(DefaultDataRepository()) },
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF131313)) // OLED background
    ) {
        when (state) {
            MainScreenUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFF3FE56C)
                )
            }
            is MainScreenUiState.Success -> {
                val document = (state as MainScreenUiState.Success).document
                var isRefreshing by remember { mutableStateOf(false) }

                var curveToggle by remember(document) { mutableIntStateOf(0) }
                var transitionToggle by remember(document) { mutableIntStateOf(1) }
                var widgetSwitchState by remember(document) { mutableIntStateOf(0) }

                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = {
                        isRefreshing = true
                        viewModel.refreshDashboard(onComplete = { isRefreshing = false })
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
                            android.util.Log.d("MainScreen", "onNamedAction called with: actionName=$actionName, actionValue=$valueStr")
                            when {
                                actionName == "NAVIGATE" || actionName.startsWith("NAVIGATE:") -> {
                                    val targetUrl = if (actionName.startsWith("NAVIGATE:")) {
                                        actionName.substringAfter("NAVIGATE:")
                                    } else {
                                        valueStr
                                    }
                                    if (targetUrl.isNotEmpty()) {
                                        onItemClick(RemoteScreen(targetUrl))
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
            is MainScreenUiState.Error -> {
                val error = (state as MainScreenUiState.Error).throwable
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Ошибка загрузки интерфейса",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = error.localizedMessage ?: "Не удалось подключиться к серверу",
                        color = Color(0xFFBBCBB8),
                        fontSize = 14.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { viewModel.loadDashboard() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3FE56C))
                    ) {
                        Text("Повторить попытку", color = Color(0xFF003912))
                    }
                }
            }
        }
    }
}
