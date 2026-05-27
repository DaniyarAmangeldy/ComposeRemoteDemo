package com.example.screens.playground

import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.background
import androidx.compose.remote.creation.compose.modifier.clip
import androidx.compose.remote.creation.compose.modifier.fillMaxSize
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.height
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.modifier.width
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.RemoteBitmap
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Alignment
import com.example.screens.Arrangement
import com.example.screens.Box
import com.example.screens.Column
import com.example.screens.Image
import com.example.screens.Modifier
import com.example.screens.Row
import com.example.screens.Text
import com.example.screens.border
import com.example.screens.dp
import com.example.screens.horizontalScroll
import com.example.screens.sp

/**
 * Category Content: Media detail screen with local and remote showcase.
 */
@Composable
fun MediaDetailContent(
    avatarImage: RemoteBitmap,
    servicesIcon: RemoteBitmap,
    walletIcon: RemoteBitmap,
    qrIcon: RemoteBitmap,
    aviaIcon: RemoteBitmap,
    phoneIcon: RemoteBitmap,
    productsIcon: RemoteBitmap,
    notificationIcon: RemoteBitmap,
    shieldIcon: RemoteBitmap,
    addCardIcon: RemoteBitmap,
    afishaIcon: RemoteBitmap,
    remoteLandscape: RemoteBitmap,
    remoteAvatar: RemoteBitmap,
    remoteNature: RemoteBitmap,
    remoteFood: RemoteBitmap,
    remoteTech: RemoteBitmap,
    modifier: RemoteModifier = Modifier
) {
    Column(modifier.fillMaxWidth().padding(20.dp, 8.dp, 20.dp, 8.dp)) {
        Text("Media Resources", color = COLOR_ON_SURFACE.rc, fontSize = 28.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
        VerticalSpacer(8f)
        Text("Displaying vector assets, bitmap files, and image scaling.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 14.sp, fontFamily = "Geist")
        
        VerticalSpacer(24f)

        // 1. LOCAL RESOURCES SECTION
        MediaSectionHeader("Local Media & Vectors", "Cached and rendered vector drawables & local bitmaps from server static directory.")
        VerticalSpacer(10f)
        
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                // Row 1
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    // Local Avatar
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(avatarImage, "Local Avatar", Modifier.size(56.dp).clip(RemoteRoundedCornerShape(28.dp, 28.dp, 28.dp, 28.dp)))
                        VerticalSpacer(6f)
                        Text("Local Avatar", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Services Vector
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x150058BD).rc), contentAlignment = Alignment.Center) {
                            Image(servicesIcon, "Services", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Services", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Wallet Raster
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x15006E2C).rc), contentAlignment = Alignment.Center) {
                            Image(walletIcon, "Wallet", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Wallet", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // QR Pay
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x158A2BB9).rc), contentAlignment = Alignment.Center) {
                            Image(qrIcon, "QR Pay", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("QR Pay", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Avia Travel
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x10424753).rc), contentAlignment = Alignment.Center) {
                            Image(aviaIcon, "Travel", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Travel", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                }

                VerticalSpacer(16f)

                // Row 2
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    // Mobile / Phone
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x15E91E63).rc), contentAlignment = Alignment.Center) {
                            Image(phoneIcon, "Mobile", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Mobile", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Shop / Products
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x15FF9800).rc), contentAlignment = Alignment.Center) {
                            Image(productsIcon, "Shop", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Shop", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Add Card
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x15009688).rc), contentAlignment = Alignment.Center) {
                            Image(addCardIcon, "Add Card", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Add Card", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Safety / Shield
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x154CAF50).rc), contentAlignment = Alignment.Center) {
                            Image(shieldIcon, "Safety", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Safety", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Alert / Notification
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x15F44336).rc), contentAlignment = Alignment.Center) {
                            Image(notificationIcon, "Alert", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Alert", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    // Events / Afisha
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp)).background(Color(0x159C27B0).rc), contentAlignment = Alignment.Center) {
                            Image(afishaIcon, "Events", Modifier.size(28.dp))
                        }
                        VerticalSpacer(6f)
                        Text("Events", color = COLOR_ON_SURFACE.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                }
            }
        }

        VerticalSpacer(24f)

        // 2. REMOTE RESOURCES SECTION
        MediaSectionHeader("Remote Media Loader", "Images loaded dynamically via HTTPS urls from external servers.")
        VerticalSpacer(10f)

        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                // Profile Header Card inside
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                    Image(remoteAvatar, "Puggy Programmer", Modifier.size(44.dp).clip(RemoteRoundedCornerShape(22.dp, 22.dp, 22.dp, 22.dp)))
                    HorizontalSpacer(12f)
                    Column(Modifier) {
                        Text("Puggy Programmer", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Loaded via picsum.photos/id/1025", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                    }
                }

                VerticalSpacer(16f)

                // Landscape Image Card
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                ) {
                    Image(remoteLandscape, "Landscape", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                }

                VerticalSpacer(8f)
                Text("Figure 1. Dog photograph showing fit crop scale type.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                
                VerticalSpacer(20f)
                
                // Remote Image Gallery Header
                Text("Remote Image Gallery", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(8f)
                
                // Horizontal scroll gallery
                Row(Modifier.fillMaxWidth().horizontalScroll()) {
                    // Nature Card
                    Box(
                        Modifier
                            .width(140.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(Color.Black.rc)
                    ) {
                        Image(remoteNature, "Nature", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        Box(Modifier.fillMaxSize().background(Color(0x44000000).rc))
                        Box(Modifier.fillMaxSize().padding(8.dp), contentAlignment = Alignment.BottomStart) {
                            Text("Nature", color = Color.White.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }
                    }
                    
                    HorizontalSpacer(12f)
                    
                    // Food Card
                    Box(
                        Modifier
                            .width(140.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(Color.Black.rc)
                    ) {
                        Image(remoteFood, "Lifestyle", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        Box(Modifier.fillMaxSize().background(Color(0x44000000).rc))
                        Box(Modifier.fillMaxSize().padding(8.dp), contentAlignment = Alignment.BottomStart) {
                            Text("Lifestyle", color = Color.White.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }
                    }
                    
                    HorizontalSpacer(12f)
                    
                    // Tech Card
                    Box(
                        Modifier
                            .width(140.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(Color.Black.rc)
                    ) {
                        Image(remoteTech, "Gadgets", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        Box(Modifier.fillMaxSize().background(Color(0x44000000).rc))
                        Box(Modifier.fillMaxSize().padding(8.dp), contentAlignment = Alignment.BottomStart) {
                            Text("Gadgets", color = Color.White.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }
                    }
                }
            }
        }

        VerticalSpacer(24f)

        // 3. SCALE TYPES SHOWCASE SECTION
        MediaSectionHeader("Content Scaling (scaleType)", "Demonstrating different scaleType parameters which control visual stretching and fitting.")
        VerticalSpacer(10f)

        Row(Modifier.fillMaxWidth()) {
            // Card 1: scaleType = 3 (Stretch/FillBounds)
            Column(Modifier.weight(1f)) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                        .border(1.dp, 12.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                        .padding(8.dp)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                                .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                                .background(Color.Black.rc)
                        ) {
                            Image(remoteLandscape, "Stretch", Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds)
                        }
                        VerticalSpacer(8f)
                        Text("scaleType = 3 (Stretch)", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Fills container, non-uniformly stretching image.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontFamily = "Geist")
                    }
                }
            }

            HorizontalSpacer(8f)

            // Card 2: scaleType = 4 (Fit)
            Column(Modifier.weight(1f)) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                        .border(1.dp, 12.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                        .padding(8.dp)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                                .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                                .background(Color.Black.rc)
                        ) {
                            Image(remoteLandscape, "Fit", Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
                        }
                        VerticalSpacer(8f)
                        Text("scaleType = 4 (Fit)", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Maintains aspect ratio, fits inside bounds.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontFamily = "Geist")
                    }
                }
            }

            HorizontalSpacer(8f)

            // Card 3: scaleType = 6 (Crop)
            Column(Modifier.weight(1f)) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                        .border(1.dp, 12.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                        .padding(8.dp)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                                .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                                .background(Color.Black.rc)
                        ) {
                            Image(remoteLandscape, "Crop", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                        }
                        VerticalSpacer(8f)
                        Text("scaleType = 6 (Crop)", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Scales uniformly to fill, cropping if needed.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontFamily = "Geist")
                    }
                }
            }
        }
    }
}

// Section Header Helper
@Composable
private fun MediaSectionHeader(
    title: String,
    description: String,
    modifier: RemoteModifier = Modifier
) {
    Column(modifier.fillMaxWidth()) {
        Text(title, color = COLOR_ON_SURFACE.rc, fontSize = 16.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
        VerticalSpacer(4f)
        Text(description, color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 12.sp, fontFamily = "Geist")
    }
}
