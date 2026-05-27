package com.example.screens.playground

import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.background
import androidx.compose.remote.creation.compose.modifier.clip
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Box
import com.example.screens.Column
import com.example.screens.Modifier
import com.example.screens.Text
import com.example.screens.border
import com.example.screens.dp
import com.example.screens.sp

/**
 * Category Content: Typography detail screen
 */
@Composable
fun TypographyDetailContent(
    modifier: RemoteModifier = Modifier
) {
    Column(modifier.fillMaxWidth().padding(20.dp, 8.dp, 20.dp, 8.dp)) {
        Text("Typography Scale", color = COLOR_ON_SURFACE.rc, fontSize = 28.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
        VerticalSpacer(8f)
        Text("System-wide type tokens for semantic rendering.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 14.sp, fontFamily = "Geist")
        
        VerticalSpacer(24f)

        // Font Demos
        FontTokenCard("Geist Sans - Bold 32sp", "Display Large", 32f, 700f, "Geist", COLOR_PRIMARY)
        VerticalSpacer(12f)
        FontTokenCard("Inter - SemiBold 24sp", "Headline Medium", 24f, 600f, "Inter", COLOR_ON_SURFACE)
        VerticalSpacer(12f)
        FontTokenCard("Manrope - Medium 18sp", "Title Medium", 18f, 500f, "Manrope", COLOR_ON_SURFACE)
        VerticalSpacer(12f)
        FontTokenCard("JetBrains Mono - Regular 14sp", "Code Snippet", 14f, 400f, "JetBrains Mono", COLOR_SECONDARY)
    }
}

@Composable
fun FontTokenCard(
    sampleText: String,
    tokenLabel: String,
    sizeSp: Float,
    weight: Float,
    family: String,
    textColor: Color,
    modifier: RemoteModifier = Modifier
) {
    Box(
        modifier
            .fillMaxWidth()
            .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
            .background(COLOR_SURFACE_CONTAINER_LOW.rc)
            .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
            .padding(16.dp)
    ) {
        Column(Modifier.fillMaxWidth()) {
            Text(tokenLabel, color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
            VerticalSpacer(8f)
            Text(sampleText, color = textColor.rc, fontSize = sizeSp.sp, fontWeight = FontWeight(weight.toInt()), fontFamily = family)
        }
    }
}
