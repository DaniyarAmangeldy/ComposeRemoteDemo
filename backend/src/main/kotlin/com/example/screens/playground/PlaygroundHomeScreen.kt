package com.example.screens.playground

import androidx.compose.remote.creation.compose.action.Action
import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.background
import androidx.compose.remote.creation.compose.modifier.clip
import androidx.compose.remote.creation.compose.modifier.fillMaxSize
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.RemoteBitmap
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Alignment
import com.example.screens.Arrangement
import com.example.screens.Box
import com.example.screens.Column
import com.example.screens.HostAction
import com.example.screens.Image
import com.example.screens.Modifier
import com.example.screens.Row
import com.example.screens.Text
import com.example.screens.border
import com.example.screens.captureRemoteDocument
import com.example.screens.dp
import com.example.screens.onClick
import com.example.screens.rememberBitmapUrl
import com.example.screens.sp
import com.example.screens.verticalScroll

/**
 * Screen builder for the Minimalist Playground Home UI using Compose Remote.
 * Represents a systematic playground for exploring Material Design 3 and Jetpack Compose.
 */
class PlaygroundHomeScreen(private val density: Float) {

    /**
     * Builds the screen binary data.
     */
    suspend fun build(widthDp: Int, heightDp: Int): ByteArray {
        return captureRemoteDocument(widthDp, heightDp, density) {
            // Register Images/Icons
            val arrowBackIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/arrow_back_black.png", 48, 48)
            val chevronRightIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/chevron_right.png", 48, 48)
            val constructionIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/construction.png", 48, 48)

            Column(Modifier.fillMaxSize().background(COLOR_BACKGROUND.rc).verticalScroll()) {
                // 1. Header component
                PlaygroundHeader(arrowBackIcon)
                
                VerticalSpacer(16f)

                // 2. Welcome Hero Section
                HeroSection()

                VerticalSpacer(24f)

                // 3. Bento Grid of items
                BentoGrid(chevronRightIcon, constructionIcon)

                VerticalSpacer(24f)
            }
        }
    }

    // --- Modular Layout Functions ---

    /**
     * 1. Top AppBar/Header component.
     */
    @Composable
    private fun PlaygroundHeader(
        arrowBackIcon: RemoteBitmap,
        modifier: RemoteModifier = Modifier
    ) {
        Row(
            modifier.fillMaxWidth().padding(16.dp, 48.dp, 16.dp, 12.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RemoteRoundedCornerShape(20.dp, 20.dp, 20.dp, 20.dp))
                    .onClick(HostAction("BACK") as Action),
                contentAlignment = Alignment.Center
            ) {
                Image(arrowBackIcon, "back", Modifier.size(24.dp))
            }
            HorizontalSpacer(16f)
            Text(
                "Remote Compose",
                color = COLOR_PRIMARY.rc,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = "Geist"
            )
        }
    }

    /**
     * 2. Welcome Hero Section.
     */
    @Composable
    private fun HeroSection(
        modifier: RemoteModifier = Modifier
    ) {
        Column(modifier.fillMaxWidth().padding(20.dp, 8.dp, 20.dp, 8.dp)) {
            Text(
                "Build. Preview. Compose.",
                color = COLOR_ON_SURFACE.rc,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = "Geist"
            )
            VerticalSpacer(8f)
            Text(
                "A systematic playground for exploring Material Design 3 and Jetpack Compose primitives in a live, interactive environment.",
                color = COLOR_ON_SURFACE_VARIANT.rc,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = "Geist"
            )
        }
    }

    /**
     * 3. Bento Grid mapping gateway paths to specific screens.
     */
    @Composable
    private fun BentoGrid(
        chevronRightIcon: RemoteBitmap,
        constructionIcon: RemoteBitmap,
        modifier: RemoteModifier = Modifier
    ) {
        Column(modifier.fillMaxWidth().padding(16.dp, 8.dp, 16.dp, 8.dp)) {
            // Typography Card
            BentoCard(
                title = "Typography",
                description = "Explore type scales, fonts, and baseline alignment rules for systemic readability.",
                accentColor = COLOR_PRIMARY,
                targetUrl = "http://10.0.2.2:8080/v1/screen/typography",
                chevronRightIcon = chevronRightIcon
            )
            
            VerticalSpacer(12f)
            
            // Layouts Card
            BentoCard(
                title = "Layouts",
                description = "Master Row, Column, and Box nesting with intrinsic measurements and responsive slots.",
                accentColor = COLOR_SECONDARY,
                targetUrl = "http://10.0.2.2:8080/v1/screen/layouts",
                chevronRightIcon = chevronRightIcon
            )
            
            VerticalSpacer(12f)
            
            // Animations Card
            BentoCard(
                title = "Animations",
                description = "Visualizing state transitions, springs, and custom easing functions in real-time.",
                accentColor = COLOR_TERTIARY,
                targetUrl = "http://10.0.2.2:8080/v1/screen/animations",
                chevronRightIcon = chevronRightIcon,
                enabled = false,
                disabledIcon = constructionIcon
            )
            
            VerticalSpacer(12f)
            
            // Media Card
            BentoCard(
                title = "Media",
                description = "Manage image loading, vector assets, and video frame handling within the shell.",
                accentColor = COLOR_PRIMARY,
                targetUrl = "http://10.0.2.2:8080/v1/screen/media",
                chevronRightIcon = chevronRightIcon
            )
        }
    }

    // Helper for Bento item layout
    @Composable
    private fun BentoCard(
        title: String,
        description: String,
        accentColor: Color,
        targetUrl: String,
        chevronRightIcon: RemoteBitmap,
        modifier: RemoteModifier = Modifier,
        enabled: Boolean = true,
        disabledIcon: RemoteBitmap? = null
    ) {
        var cardModifier = modifier
            .fillMaxWidth()
            .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
            .background(COLOR_SURFACE_CONTAINER_LOW.rc)
            .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)

        if (enabled) {
            cardModifier = cardModifier.onClick(HostAction("NAVIGATE:$targetUrl") as Action)
        }

        cardModifier = cardModifier.padding(16.dp)

        Box(cardModifier) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            title,
                            color = (if (enabled) accentColor else COLOR_ON_SURFACE_VARIANT).rc,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = "Geist"
                        )
                        if (!enabled) {
                            HorizontalSpacer(8f)
                            Box(
                                Modifier
                                    .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .padding(8.dp, 3.dp, 8.dp, 3.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "coming soon",
                                    color = COLOR_ON_SURFACE.rc,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = "Geist"
                                )
                            }
                        }
                    }
                    VerticalSpacer(4f)
                    Text(
                        description,
                        color = COLOR_ON_SURFACE_VARIANT.rc,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        fontFamily = "Geist"
                    )
                }
                HorizontalSpacer(12f)
                Box(Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                    if (enabled) {
                        Image(chevronRightIcon, "go", Modifier.fillMaxSize())
                    } else if (disabledIcon != null) {
                        Image(disabledIcon, "disabled", Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}
