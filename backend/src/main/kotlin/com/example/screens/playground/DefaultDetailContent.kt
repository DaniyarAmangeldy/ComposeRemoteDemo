package com.example.screens.playground

import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Alignment
import com.example.screens.Column
import com.example.screens.Modifier
import com.example.screens.Text
import com.example.screens.dp
import com.example.screens.sp

/**
 * Default fallback screen content.
 */
@Composable
fun DefaultDetailContent(
    modifier: RemoteModifier = Modifier
) {
    Column(
        modifier.fillMaxWidth().padding(20.dp, 8.dp, 20.dp, 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Under Construction",
            color = COLOR_ON_SURFACE.rc,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = "Geist"
        )
        VerticalSpacer(8f)
        Text(
            "This section details are currently being worked on.",
            color = COLOR_ON_SURFACE_VARIANT.rc,
            fontSize = 14.sp,
            fontFamily = "Geist"
        )
    }
}
