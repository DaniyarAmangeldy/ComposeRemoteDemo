package androidx.compose.ui.graphics

import android.graphics.Bitmap

public fun ImageBitmap.asAndroidBitmap(): Bitmap = Bitmap()
public fun ColorFilter.asAndroidColorFilter(): android.graphics.ColorFilter = android.graphics.ColorFilter()
public fun PathEffect.asAndroidPathEffect(): Any = Any()
public fun Path.asAndroidPath(): android.graphics.Path = android.graphics.Path()

public val Paint.nativePaint: android.graphics.Paint
    get() = android.graphics.Paint()
