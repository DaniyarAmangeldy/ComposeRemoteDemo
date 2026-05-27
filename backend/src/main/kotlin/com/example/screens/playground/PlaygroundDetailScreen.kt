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
import com.example.screens.captureRemoteDocument
import com.example.screens.dp
import com.example.screens.onClick
import com.example.screens.rememberBitmapUrl
import com.example.screens.sp
import com.example.screens.verticalScroll

/**
 * Screen builder for details page in the Minimalist Playground.
 * Renders rich educational mockups for Typography, Layouts, Animations, and Media.
 */
class PlaygroundDetailScreen(private val category: String, private val density: Float) {

    suspend fun build(widthDp: Int, heightDp: Int): ByteArray {
        return captureRemoteDocument(widthDp, heightDp, density) {
            // Register Icons / Images
            val arrowBackIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/arrow_back_black.png", 48, 48)
            val avatarImage = rememberBitmapUrl("http://10.0.2.2:8080/static/avatar_cartoon.png", 1024, 1024)
            val servicesIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/services.png", 128, 128)
            val walletIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/wallet.png", 128, 128)
            val qrIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/qr.png", 128, 128)
            val aviaIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/avia.png", 128, 128)
            val phoneIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/phone.png", 128, 128)
            val productsIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/products.png", 128, 128)
            val notificationIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/notification.png", 48, 48)
            val shieldIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/shield.png", 48, 48)
            val addCardIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/add_card.png", 128, 128)
            val afishaIcon = rememberBitmapUrl("http://10.0.2.2:8080/static/afisha.png", 128, 128)
            val remoteLandscape = rememberBitmapUrl("http://10.0.2.2:8080/static/picsum_landscape.png", 600, 400)
            val remoteAvatar = rememberBitmapUrl("http://10.0.2.2:8080/static/picsum_avatar.png", 200, 200)
            val remoteNature = rememberBitmapUrl("http://10.0.2.2:8080/static/picsum_nature.png", 600, 400)
            val remoteFood = rememberBitmapUrl("http://10.0.2.2:8080/static/picsum_food.png", 600, 400)
            val remoteTech = rememberBitmapUrl("http://10.0.2.2:8080/static/picsum_tech.png", 600, 400)

            Column(Modifier.fillMaxSize().background(COLOR_BACKGROUND.rc).verticalScroll()) {
                // 1. Header with back button
                PlaygroundDetailHeader(arrowBackIcon)
                
                VerticalSpacer(16f)

                // 2. Specific Screen Content
                when (category.lowercase()) {
                    "typography" -> TypographyDetailContent()
                    "layouts" -> LayoutsDetailContent()
                    "media" -> MediaDetailContent(
                        avatarImage = avatarImage,
                        servicesIcon = servicesIcon,
                        walletIcon = walletIcon,
                        qrIcon = qrIcon,
                        aviaIcon = aviaIcon,
                        phoneIcon = phoneIcon,
                        productsIcon = productsIcon,
                        notificationIcon = notificationIcon,
                        shieldIcon = shieldIcon,
                        addCardIcon = addCardIcon,
                        afishaIcon = afishaIcon,
                        remoteLandscape = remoteLandscape,
                        remoteAvatar = remoteAvatar,
                        remoteNature = remoteNature,
                        remoteFood = remoteFood,
                        remoteTech = remoteTech
                    )
                    else -> DefaultDetailContent()
                }

                VerticalSpacer(24f) // Scroll spacing
            }
        }
    }

    /**
     * Shared AppBar/Header back navigation.
     */
    @Composable
    private fun PlaygroundDetailHeader(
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
                category,
                color = COLOR_PRIMARY.rc,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = "Geist"
            )
        }
    }
}
