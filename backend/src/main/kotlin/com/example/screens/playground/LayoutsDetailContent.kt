package com.example.screens.playground

import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.background
import androidx.compose.remote.creation.compose.modifier.clip
import androidx.compose.remote.creation.compose.modifier.fillMaxHeight
import androidx.compose.remote.creation.compose.modifier.fillMaxSize
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.height
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.modifier.width
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Alignment
import com.example.screens.Arrangement
import com.example.screens.Box
import com.example.screens.Column
import com.example.screens.Modifier
import com.example.screens.Row
import com.example.screens.Text
import com.example.screens.border
import com.example.screens.dp
import com.example.screens.horizontalScroll
import com.example.screens.sp

/**
 * Category Content: Layouts detail screen.
 * Visually demonstrates Box, Row, Column, and Pager components with labels and specs.
 */
@Composable
fun LayoutsDetailContent(
    modifier: RemoteModifier = Modifier
) {
    Column(modifier.fillMaxWidth().padding(20.dp, 8.dp, 20.dp, 8.dp)) {
        Text("Layout Structures", color = COLOR_ON_SURFACE.rc, fontSize = 28.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
        VerticalSpacer(8f)
        Text("Visual examples of core layout building blocks in Compose Remote.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 14.sp, fontFamily = "Geist")
        
        VerticalSpacer(24f)

        // 1. COLUMN LAYOUTS
        LayoutSectionHeader("Column (Vertical Stack)", "Stacks children vertically. Supports various horizontal alignments.")
        VerticalSpacer(10f)
        
        // Column Sub-example 1: Width fill and spacing
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Vertical Flow & Width Options", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                // Top-aligned element (100% width)
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(36.dp)
                        .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                        .background(COLOR_PRIMARY.rc),
                    contentAlignment = Alignment.Center
                ) {
                    Text("1. Fill Width (100%)", color = COLOR_ON_PRIMARY.rc, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                }
                
                VerticalSpacer(8f)
                
                // Centered half-width element
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .width(180.dp)
                            .height(36.dp)
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_PRIMARY_CONTAINER.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("2. Centered Width", color = COLOR_ON_PRIMARY_CONTAINER.rc, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                }
                
                VerticalSpacer(8f)
                
                // End-aligned smaller element
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .width(120.dp)
                            .height(36.dp)
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_SECONDARY.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("3. Align End", color = COLOR_ON_PRIMARY.rc, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Column Sub-example 2: Child alignments side-by-side
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Horizontal Alignment Options", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) { // top-aligned
                    // Column 1: Start (horizontal = 1)
                    Column(
                        Modifier
                            .weight(1f)
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(8.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text("Start (1)", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(8f)
                        Box(Modifier.width(40.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(60.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(30.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                    }
                    
                    HorizontalSpacer(10f)
                    
                    // Column 2: Center (horizontal = 2)
                    Column(
                        Modifier
                            .weight(1f)
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Center (2)", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(8f)
                        Box(Modifier.width(40.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(60.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(30.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                    }
                    
                    HorizontalSpacer(10f)
                    
                    // Column 3: End (horizontal = 3)
                    Column(
                        Modifier
                            .weight(1f)
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(8.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text("End (3)", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(8f)
                        Box(Modifier.width(40.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(60.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.width(30.dp).height(12.dp).clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp)).background(COLOR_PRIMARY.rc))
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Column Sub-example 3: Nested Card Layout (systems composition)
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Nested Card Layout Hierarchy", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                // The Card Container
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                        .padding(16.dp)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        // Header Row (Icon/Indicator + Title + Right Action)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .size(8.dp)
                                    .clip(RemoteRoundedCornerShape(4.dp, 4.dp, 4.dp, 4.dp))
                                    .background(COLOR_TERTIARY.rc)
                            )
                            HorizontalSpacer(8f)
                            Text("System Health Check", Modifier.weight(1f), color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            Text("Active", color = COLOR_SECONDARY.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }

                        VerticalSpacer(8f)
                        // Divider Line
                        Box(Modifier.fillMaxWidth().height(1.dp).background(COLOR_OUTLINE_VARIANT.rc))
                        VerticalSpacer(8f)

                        // Content Row (Detail info blocks)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("CPU USAGE", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                                VerticalSpacer(2f)
                                Text("4.2%", color = COLOR_PRIMARY.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                            Column(Modifier.weight(1f)) {
                                Text("MEMORY", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                                VerticalSpacer(2f)
                                Text("1.8 / 8 GB", color = COLOR_PRIMARY.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                            Column(Modifier.weight(1f)) {
                                Text("UPTIME", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                                VerticalSpacer(2f)
                                Text("12d 4h", color = COLOR_PRIMARY.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                        }
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Column Sub-example 4: Vertical Spacing & Dividers
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Vertical Spacing & Dividers", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) {
                    // Left Column: Tight Stack (no spacing/dividers)
                    Column(Modifier.weight(1f).background(COLOR_SURFACE_CONTAINER_HIGH.rc).padding(8.dp)) {
                        Text("Tight Stack", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(16.dp).background(COLOR_PRIMARY.rc))
                        Box(Modifier.fillMaxWidth().height(16.dp).background(COLOR_PRIMARY_CONTAINER.rc))
                        Box(Modifier.fillMaxWidth().height(16.dp).background(COLOR_SECONDARY.rc))
                    }

                    HorizontalSpacer(12f)

                    // Right Column: Spaced Stack (explicit spacing + dividers)
                    Column(Modifier.weight(1f).background(COLOR_SURFACE_CONTAINER_HIGH.rc).padding(8.dp)) {
                        Text("Spaced Stack", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(12.dp).background(COLOR_PRIMARY.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(1.dp).background(COLOR_OUTLINE_VARIANT.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(12.dp).background(COLOR_PRIMARY_CONTAINER.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(1.dp).background(COLOR_OUTLINE_VARIANT.rc))
                        VerticalSpacer(6f)
                        Box(Modifier.fillMaxWidth().height(12.dp).background(COLOR_SECONDARY.rc))
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Column Sub-example 5: Vertical Timeline / Progress Tracker
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Vertical Timeline Tracker", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Column(Modifier.fillMaxWidth()) {
                    // Step 1
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) {
                        Column(Modifier.width(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier
                                    .size(12.dp)
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .background(COLOR_PRIMARY.rc)
                            )
                            Box(
                                Modifier
                                    .width(2.dp)
                                    .height(30.dp)
                                    .background(COLOR_PRIMARY.rc)
                            )
                        }
                        HorizontalSpacer(8f)
                        Column(Modifier.weight(1f)) {
                            Text("Card Ordered", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            Text("Your card request has been received.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                            Text("May 20, 14:32", color = COLOR_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                        }
                    }

                    // Step 2
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) {
                        Column(Modifier.width(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier
                                    .size(12.dp)
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .background(COLOR_SECONDARY.rc)
                            )
                            Box(
                                Modifier
                                    .width(2.dp)
                                    .height(30.dp)
                                    .background(COLOR_OUTLINE_VARIANT.rc)
                            )
                        }
                        HorizontalSpacer(8f)
                        Column(Modifier.weight(1f)) {
                            Text("Card Shipped", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            Text("In transit via express courier.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                            Text("May 21, 09:15 • In Progress", color = COLOR_SECONDARY.rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                        }
                    }

                    // Step 3
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) {
                        Column(Modifier.width(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier
                                    .size(12.dp)
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .border(2.dp, 6.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                                    .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                            )
                        }
                        HorizontalSpacer(8f)
                        Column(Modifier.weight(1f)) {
                            Text("Card Delivered", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                            Text("Estimated arrival on May 23.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                        }
                    }
                }
            }
        }

        VerticalSpacer(24f)

        // 2. ROW LAYOUTS
        LayoutSectionHeader("Row (Horizontal Row)", "Places children side by side. Supports distribution weights and vertical alignments.")
        VerticalSpacer(10f)
        
        // Row Sub-example 1: Proportional Weights
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Proportional Weight (1:2:1)", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .weight(1f)
                            .height(60.dp)
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_PRIMARY.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Weight 1", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    
                    HorizontalSpacer(8f)
                    
                    Box(
                        Modifier
                            .weight(2f)
                            .height(60.dp)
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_SECONDARY.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Weight 2", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                    
                    HorizontalSpacer(8f)
                    
                    Box(
                        Modifier
                            .weight(1f)
                            .height(60.dp)
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_TERTIARY.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Weight 1", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Row Sub-example 2: Vertical Alignments
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Vertical Alignment Options", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                // Row with Top alignment (vertical = 1)
                Row(Modifier.fillMaxWidth().height(48.dp).background(COLOR_SURFACE_CONTAINER_HIGH.rc).padding(8.dp), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Top) {
                    Text("Top (1):", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                    HorizontalSpacer(16f)
                    Box(Modifier.width(12.dp).height(32.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(16.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(24.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                }
                
                VerticalSpacer(8f)
                
                // Row with Center alignment (vertical = 2)
                Row(Modifier.fillMaxWidth().height(48.dp).background(COLOR_SURFACE_CONTAINER_HIGH.rc).padding(8.dp), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                    Text("Center (2):", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                    HorizontalSpacer(16f)
                    Box(Modifier.width(12.dp).height(32.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(16.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(24.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                }
                
                VerticalSpacer(8f)
                
                // Row with Bottom alignment (vertical = 3)
                Row(Modifier.fillMaxWidth().height(48.dp).background(COLOR_SURFACE_CONTAINER_HIGH.rc).padding(8.dp), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Bottom) {
                    Text("Bottom (3):", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                    HorizontalSpacer(16f)
                    Box(Modifier.width(12.dp).height(32.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(16.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                    HorizontalSpacer(8f)
                    Box(Modifier.width(12.dp).height(24.dp).clip(RemoteRoundedCornerShape(2.dp, 2.dp, 2.dp, 2.dp)).background(COLOR_SECONDARY.rc))
                }
            }
        }

        VerticalSpacer(12f)

        // Row Sub-example 3: Split Label-Value & List Item Patterns
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Common Row Patterns", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                // Pattern A: Setting Switch Row (label + spacer + action/switch)
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                        .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Enable Push Notifications", Modifier.weight(1f), color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    // A custom visual "Switch" using a Box
                    Box(
                        Modifier
                            .width(44.dp)
                            .height(24.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_PRIMARY.rc)
                            .padding(2.dp)
                    ) {
                        // Switch knob (aligned to End for ON state)
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Box(
                                Modifier
                                    .size(20.dp)
                                    .clip(RemoteRoundedCornerShape(10.dp, 10.dp, 10.dp, 10.dp))
                                    .background(COLOR_ON_PRIMARY.rc)
                            )
                        }
                    }
                }

                VerticalSpacer(8f)

                // Pattern B: Transaction List Item (Icon + Column + Value)
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                        .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left circle badge placeholder for icon
                    Box(
                        Modifier
                            .size(36.dp)
                            .clip(RemoteRoundedCornerShape(18.dp, 18.dp, 18.dp, 18.dp))
                            .background(COLOR_PRIMARY_CONTAINER.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("TX", color = COLOR_ON_PRIMARY.rc, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                    }

                    HorizontalSpacer(12f)

                    // Text Details Column
                    Column(Modifier.weight(1f)) {
                        Text("Online Subscription", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Monthly billing • 16:45", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                    }

                    // Value/Amount on the right
                    Text("-$14.99", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                }
            }
        }

        VerticalSpacer(12f)

        // Row Sub-example 4: Horizontal Badge Row (Filters / Chips)
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Horizontal Filter Chips", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Row(
                    Modifier
                        .fillMaxWidth()
                        .horizontalScroll(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Chip 1: Selected
                    Box(
                        Modifier
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_PRIMARY.rc)
                            .padding(12.dp, 6.dp, 12.dp, 6.dp)
                    ) {
                        Text("All Accounts", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                    }

                    HorizontalSpacer(8f)

                    // Chip 2: Unselected
                    Box(
                        Modifier
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .border(1.dp, 8.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                            .padding(12.dp, 6.dp, 12.dp, 6.dp)
                    ) {
                        Text("Savings", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Medium, fontFamily = "Geist")
                    }

                    HorizontalSpacer(8f)

                    // Chip 3: Unselected
                    Box(
                        Modifier
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .border(1.dp, 8.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                            .padding(12.dp, 6.dp, 12.dp, 6.dp)
                    ) {
                        Text("Investments", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Medium, fontFamily = "Geist")
                    }

                    HorizontalSpacer(8f)

                    // Chip 4: Unselected with badge dot
                    Row(
                        Modifier
                            .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .border(1.dp, 8.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                            .padding(10.dp, 6.dp, 10.dp, 6.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(6.dp)
                                .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                                .background(COLOR_TERTIARY.rc)
                        )
                        HorizontalSpacer(6f)
                        Text("Cards", color = COLOR_ON_SURFACE.rc, fontSize = 11.sp, fontWeight = FontWeight.Medium, fontFamily = "Geist")
                    }
                }
            }
        }

        VerticalSpacer(24f)

        // 3. BOX LAYOUTS
        LayoutSectionHeader("Box (Z-axis Stack)", "Overlaps elements on top of each other. Excellent for status indicators and overlays.")
        VerticalSpacer(10f)
        
        // Box Sub-example 1: Overlapping Corner Badges
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Corner Alignment Overlays", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_PRIMARY_CONTAINER.rc)
                        .padding(16.dp)
                ) {
                    // Background decorative translucent circle (Z-Index 0)
                    Box(
                        Modifier
                            .size(90.dp)
                            .clip(RemoteRoundedCornerShape(45.dp, 45.dp, 45.dp, 45.dp))
                            .background(Color(0x1AFFFFFF).rc)
                    )
                    
                    // Align Bottom-Start text content (Z-Index 1) - fills size to allow alignment
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Column(Modifier) {
                            Text("Main Content Block", color = COLOR_ON_PRIMARY_CONTAINER.rc, fontSize = 16.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(2f)
                            Text("Aligned Bottom-Start", color = COLOR_ON_PRIMARY_CONTAINER.rc, fontSize = 12.sp, fontFamily = "Geist")
                        }
                    }
                    
                    // Align Top-End badge overlay (Z-Index 2) - fills size to allow alignment
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopEnd
                    ) {
                        Box(
                            Modifier
                                .clip(RemoteRoundedCornerShape(10.dp, 10.dp, 10.dp, 10.dp))
                                .background(COLOR_TERTIARY.rc)
                                .padding(8.dp, 4.dp, 8.dp, 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("ACTIVE BADGE", color = COLOR_ON_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Box Sub-example 2: Real-world Profile Status Dot Overlay
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Real-world Status Badges", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                    // Box holding Avatar + Status Green Dot
                    Box(
                        Modifier.size(60.dp)
                    ) {
                        // Avatar background circle
                        Box(
                            Modifier
                                .fillMaxSize()
                                .clip(RemoteRoundedCornerShape(30.dp, 30.dp, 30.dp, 30.dp))
                                .background(COLOR_SURFACE_CONTAINER_HIGHEST.rc),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("JD", color = COLOR_PRIMARY.rc, fontSize = 20.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        }
                        
                        // Status Badge in the Bottom-End (bottom-right) corner
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.BottomEnd
                        ) {
                            Box(
                                Modifier
                                    .size(16.dp)
                                    .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                                    .background(COLOR_BACKGROUND.rc) // border offset container
                                    .padding(2.dp)
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                        .background(Color(0xFF3FE56C).rc) // online color green
                                )
                            }
                        }
                    }
                    
                    HorizontalSpacer(16f)
                    
                    Column(Modifier.weight(1f)) {
                        Text("John Doe", color = COLOR_ON_SURFACE.rc, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                        VerticalSpacer(2f)
                        Text("Online status badge overlayed using Box alignment constraints.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontFamily = "Geist")
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Box Sub-example 3: Layered Card with Scrim Overlay
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Layered Overlays (Z-axis stack)", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                // Large Banner Box
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                        .background(COLOR_PRIMARY_CONTAINER.rc)
                ) {
                    // Layer 1: Background Diagonal Decorative Stripe
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopEnd
                    ) {
                        Box(
                            Modifier
                                .width(120.dp)
                                .fillMaxHeight()
                                .background(Color(0x1F000000).rc) // Translucent dark area
                        )
                    }

                    // Layer 2: Visual Scrim (translucent panel covering the bottom half)
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .background(Color(0x99000000).rc) // Deep translucent black panel
                        )
                    }

                    // Layer 3: Foreground Content (placed on top of Layer 2 scrim for high contrast)
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("Premium Member Tier", color = COLOR_ON_PRIMARY.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                                VerticalSpacer(2f)
                                Text("Access premium lounge services", color = Color(0xB3FFFFFF).rc, fontSize = 10.sp, fontFamily = "Geist")
                            }
                            Box(
                                Modifier
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .background(COLOR_TERTIARY.rc)
                                    .padding(8.dp, 4.dp, 8.dp, 4.dp)
                            ) {
                                Text("UPGRADE", color = COLOR_ON_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                        }
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Box Sub-example 4: Stacked Cards Deck Effect
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Cascading Card Stack", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                ) {
                    // Card 3 (Bottom Layer)
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth(0.86f)
                                .height(80.dp)
                                .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                                .background(COLOR_TERTIARY.rc)
                        )
                    }

                    // Card 2 (Middle Layer)
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth(0.93f)
                                .height(80.dp)
                                .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                                .background(COLOR_SECONDARY.rc)
                        )
                    }

                    // Card 1 (Top Layer)
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(80.dp)
                                .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                                .background(COLOR_PRIMARY.rc)
                                .padding(12.dp)
                        ) {
                            Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text("Active Credit Card", color = COLOR_ON_PRIMARY.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                                    VerticalSpacer(2f)
                                    Text("•••• •••• •••• 4291", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontFamily = "Geist")
                                }
                                Text("VISA", color = COLOR_ON_PRIMARY.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                        }
                    }
                }
            }
        }

        VerticalSpacer(24f)

        // 4. PAGER LAYOUTS
        LayoutSectionHeader("Pager (Horizontal Carousel)", "Enables swipeable pages inside a row with dot selection indicators.")
        VerticalSpacer(10f)
        
        // Pager Sub-example 1: Slide show cards
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Classic Slide Carousel", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                Row(
                    Modifier
                        .fillMaxWidth()
                        .horizontalScroll()
                ) {
                    // Page 1
                    Box(
                        Modifier
                            .width(260.dp)
                            .height(100.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_PRIMARY.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Slide 1 of 3", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Scroll Right to Begin", color = COLOR_ON_PRIMARY.rc, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(2f)
                            Text("Swipe horizontally to see next slide.", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontFamily = "Geist")
                        }
                    }
                    
                    HorizontalSpacer(12f)
                    
                    // Page 2
                    Box(
                        Modifier
                            .width(260.dp)
                            .height(100.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SECONDARY.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Slide 2 of 3", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Server-Driven Layouts", color = COLOR_ON_PRIMARY.rc, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(2f)
                            Text("Instantly updated dynamically.", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontFamily = "Geist")
                        }
                    }
                    
                    HorizontalSpacer(12f)
                    
                    // Page 3
                    Box(
                        Modifier
                            .width(260.dp)
                            .height(100.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_TERTIARY.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Slide 3 of 3", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Dynamic Animations", color = COLOR_ON_PRIMARY.rc, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(2f)
                            Text("Ready for production usage.", color = COLOR_ON_PRIMARY.rc, fontSize = 11.sp, fontFamily = "Geist")
                        }
                    }
                }
                
                VerticalSpacer(12f)
                
                // Indicators centered below
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .width(24.dp).height(6.dp)
                            .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                            .background(COLOR_PRIMARY.rc)
                    )
                    HorizontalSpacer(6f)
                    Box(
                        Modifier
                            .size(6.dp)
                            .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                            .background(COLOR_OUTLINE_VARIANT.rc)
                    )
                    HorizontalSpacer(6f)
                    Box(
                        Modifier
                            .size(6.dp)
                            .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                            .background(COLOR_OUTLINE_VARIANT.rc)
                    )
                }
            }
        }

        VerticalSpacer(12f)

        // Pager Sub-example 2: Interactive Rich Cards Carousel
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Interactive Card Styles Carousel", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)
                
                Row(
                    Modifier
                        .fillMaxWidth()
                        .horizontalScroll()
                ) {
                    // Card 1: Balance Metric Card
                    Box(
                        Modifier
                            .width(200.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_PRIMARY_CONTAINER.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("TOTAL BALANCE", color = Color(0xB3FFFFFF).rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("$45,230.89", color = COLOR_ON_PRIMARY.rc, fontSize = 18.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(12f)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(6.dp).clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp)).background(Color(0xFF3FE56C).rc))
                                HorizontalSpacer(4f)
                                Text("+12.4% this month", color = Color(0xFF3FE56C).rc, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                            }
                        }
                    }
                    
                    HorizontalSpacer(10f)
                    
                    // Card 2: Savings Goal Progress
                    Box(
                        Modifier
                            .width(200.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SECONDARY.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("SAVINGS GOAL", color = Color(0xB3FFFFFF).rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("$15,000.00", color = COLOR_ON_PRIMARY.rc, fontSize = 18.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(8f)
                            // Progress bar layout using Box
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                                    .background(Color(0x33FFFFFF).rc)
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxWidth(0.65f)
                                        .height(6.dp)
                                        .clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp))
                                        .background(COLOR_ON_PRIMARY.rc)
                                )
                            }
                            VerticalSpacer(4f)
                            Text("65% Achieved", color = Color(0xB3FFFFFF).rc, fontSize = 9.sp, fontFamily = "Geist")
                        }
                    }
                    
                    HorizontalSpacer(10f)
                    
                    // Card 3: Quick Action Rewards
                    Box(
                        Modifier
                            .width(200.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_TERTIARY.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("CASHBACK EARNED", color = Color(0xB3FFFFFF).rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("$340.50", color = COLOR_ON_PRIMARY.rc, fontSize = 18.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(12f)
                            Box(
                                Modifier
                                    .clip(RemoteRoundedCornerShape(6.dp, 6.dp, 6.dp, 6.dp))
                                    .background(Color(0x33FFFFFF).rc)
                                    .padding(6.dp, 3.dp, 6.dp, 3.dp)
                            ) {
                                Text("Redeem Rewards", color = COLOR_ON_PRIMARY.rc, fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            }
                        }
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Pager Sub-example 3: Card Peek Carousel (Next Card Hint)
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Page Peek Carousel (Hinting next slide)", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                // Scrollable row showing peeking layout
                Row(
                    Modifier
                        .fillMaxWidth()
                        .horizontalScroll()
                ) {
                    // Card 1
                    Box(
                        Modifier
                            .width(220.dp)
                            .height(96.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("First Option", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("This card occupies 220dp, letting the next card peek into view on the right.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }

                    HorizontalSpacer(10f)

                    // Card 2
                    Box(
                        Modifier
                            .width(220.dp)
                            .height(96.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Second Option", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Users instinctively swipe left when they notice elements hanging off the edge.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }

                    HorizontalSpacer(10f)

                    // Card 3
                    Box(
                        Modifier
                            .width(220.dp)
                            .height(96.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(12.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("Third Option", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Perfect design pattern for responsive content streams and portfolios.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }
                }
            }
        }

        VerticalSpacer(12f)

        // Pager Sub-example 4: Onboarding Step Carousel
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_SURFACE_CONTAINER_LOW.rc)
                .border(1.dp, 16.dp, COLOR_OUTLINE_VARIANT.rc, 2)
                .padding(16.dp)
        ) {
            Column(Modifier.fillMaxWidth()) {
                Text("Onboarding Step Carousel", color = COLOR_ON_SURFACE.rc, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                VerticalSpacer(12f)

                Row(
                    Modifier
                        .fillMaxWidth()
                        .horizontalScroll()
                ) {
                    // Slide 1
                    Box(
                        Modifier
                            .width(240.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("WELCOME", color = COLOR_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("All Accounts in One Place", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Connect all your external bank accounts instantly.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }

                    HorizontalSpacer(10f)

                    // Slide 2
                    Box(
                        Modifier
                            .width(240.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("ANALYTICS", color = COLOR_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Smart Spending Insights", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Get AI-powered spending tips and monthly reviews.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }

                    HorizontalSpacer(10f)

                    // Slide 3
                    Box(
                        Modifier
                            .width(240.dp)
                            .height(110.dp)
                            .clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp))
                            .background(COLOR_SURFACE_CONTAINER_HIGH.rc)
                            .padding(16.dp)
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text("SECURITY", color = COLOR_PRIMARY.rc, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Biometric Verification", color = COLOR_ON_SURFACE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                            VerticalSpacer(4f)
                            Text("Your account is secured with military-grade encryption.", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 10.sp, fontFamily = "Geist")
                        }
                    }
                }

                VerticalSpacer(16f)

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Step 2 of 3", color = COLOR_ON_SURFACE_VARIANT.rc, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, fontFamily = "Geist")
                    
                    Row(Modifier.weight(1f), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(6.dp).clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp)).background(COLOR_OUTLINE_VARIANT.rc))
                        HorizontalSpacer(6f)
                        Box(Modifier.width(16.dp).height(6.dp).clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp)).background(COLOR_PRIMARY.rc))
                        HorizontalSpacer(6f)
                        Box(Modifier.size(6.dp).clip(RemoteRoundedCornerShape(3.dp, 3.dp, 3.dp, 3.dp)).background(COLOR_OUTLINE_VARIANT.rc))
                    }

                    Text("Next →", color = COLOR_PRIMARY.rc, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = "Geist")
                }
            }
        }
        
        VerticalSpacer(40f)
    }
}

// Section Header Helper
@Composable
private fun LayoutSectionHeader(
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
