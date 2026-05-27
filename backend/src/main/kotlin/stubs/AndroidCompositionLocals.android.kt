package androidx.compose.ui.platform

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.compositionLocalOf

public val LocalConfiguration: androidx.compose.runtime.ProvidableCompositionLocal<Configuration> =
    compositionLocalOf { error("No LocalConfiguration provided") }

public val LocalContext: androidx.compose.runtime.ProvidableCompositionLocal<Context> =
    staticCompositionLocalOf { error("No LocalContext provided") }

public val LocalResources: androidx.compose.runtime.ProvidableCompositionLocal<Resources> =
    compositionLocalOf { error("No LocalResources provided") }
