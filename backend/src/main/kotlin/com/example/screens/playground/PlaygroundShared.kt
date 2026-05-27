package com.example.screens.playground

import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.height
import androidx.compose.remote.creation.compose.modifier.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.screens.Modifier
import com.example.screens.Spacer
import com.example.screens.dp

// Shared layout spacer helpers
@Composable
fun VerticalSpacer(heightDp: Float, modifier: RemoteModifier = Modifier) {
    Spacer(modifier.height(heightDp.dp))
}

@Composable
fun HorizontalSpacer(widthDp: Float, modifier: RemoteModifier = Modifier) {
    Spacer(modifier.width(widthDp.dp))
}

// Clean, structured palette constants matching the Stitch Design system
val COLOR_BACKGROUND = Color(0xFFFCF9F8)
val COLOR_SURFACE = Color(0xFFFCF9F8)
val COLOR_SURFACE_CONTAINER_LOW = Color(0xFFF6F3F2)
val COLOR_SURFACE_CONTAINER_HIGH = Color(0xFFEAE7E7)
val COLOR_SURFACE_CONTAINER_HIGHEST = Color(0xFFE5E2E1)

val COLOR_ON_SURFACE = Color(0xFF1B1B1C)
val COLOR_ON_SURFACE_VARIANT = Color(0xFF424753)

val COLOR_PRIMARY = Color(0xFF0058BD) // Compose Blue
val COLOR_ON_PRIMARY = Color(0xFFFFFFFF)
val COLOR_PRIMARY_CONTAINER = Color(0xFF2771DF)
val COLOR_ON_PRIMARY_CONTAINER = Color(0xFFFEFCFF)

val COLOR_SECONDARY = Color(0xFF006E2C) // Layout Green
val COLOR_TERTIARY = Color(0xFF8A2BB9)  // Animation Purple

val COLOR_OUTLINE_VARIANT = Color(0xFFC2C6D5)
