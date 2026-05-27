package com.example.remotecomposedemo

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.remotecomposedemo.ui.main.MainScreen
import com.example.remotecomposedemo.ui.RemoteScreenView

@Composable
fun MainNavigation() {
  val backStack = rememberNavBackStack(Main)

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider =
      entryProvider {
        entry<Main> {
          MainScreen(onItemClick = { navKey -> backStack.add(navKey) })
        }
        entry<RemoteScreen> { remoteScreen ->
          RemoteScreenView(
            url = remoteScreen.url,
            onNavigate = { url -> backStack.add(RemoteScreen(url)) },
            onBack = { backStack.removeLastOrNull() }
          )
        }
      },
  )
}
