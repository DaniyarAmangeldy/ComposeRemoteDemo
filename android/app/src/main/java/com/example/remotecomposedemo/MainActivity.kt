package com.example.remotecomposedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.remotecomposedemo.theme.RemoteComposeDemoTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    // Bypass StrictMode to allow AndroidBitmapLoader to load images on main thread
    val policy = android.os.StrictMode.ThreadPolicy.Builder().permitAll().build()
    android.os.StrictMode.setThreadPolicy(policy)

    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
    )
    setContent {
      RemoteComposeDemoTheme(darkTheme = true, dynamicColor = false) {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF131313)) {
          MainNavigation()
        }
      }
    }
  }
}
