package android.graphics

open class Canvas {
    constructor()
    constructor(bitmap: Bitmap)
    open fun drawColor(color: Int) {}
    open fun drawText(text: String, x: Float, y: Float, paint: Paint) {}
    open fun drawRect(left: Float, top: Float, right: Float, bottom: Float, paint: Paint) {}
    open fun drawRect(rect: Rect, paint: Paint) {}
    open fun drawRect(rect: RectF, paint: Paint) {}
    open fun drawOval(left: Float, top: Float, right: Float, bottom: Float, paint: Paint) {}
    open fun drawRoundRect(left: Float, top: Float, right: Float, bottom: Float, rx: Float, ry: Float, paint: Paint) {}
    open fun drawLine(startX: Float, startY: Float, stopX: Float, stopY: Float, paint: Paint) {}
    open fun translate(dx: Float, dy: Float) {}
    open fun scale(sx: Float, sy: Float) {}
    open fun getSaveCount(): Int = 0
    open fun drawTextOnPath(text: String, path: Path, hOffset: Float, vOffset: Float, paint: Paint) {}
    open fun clipRect(left: Float, top: Float, right: Float, bottom: Float): Boolean = true
    open fun clipRect(rect: Rect): Boolean = true
    open fun clipRect(rect: RectF): Boolean = true
    open fun clipRect(left: Float, top: Float, right: Float, bottom: Float, op: Region.Op): Boolean = true
    open fun drawTextRun(text: CharSequence, start: Int, end: Int, contextStart: Int, contextEnd: Int, x: Float, y: Float, isRtl: Boolean, paint: Paint) {}
    open fun drawPath(path: Path, paint: Paint) {}
    open fun save(): Int = 0
    open fun restore() {}
    open fun restoreToCount(saveCount: Int) {}
    open fun getClipBounds(bounds: Rect): Boolean = true
    open fun rotate(degrees: Float) {}
}

open class Bitmap {
    enum class Config {
        ALPHA_8, RGB_565, ARGB_4444, ARGB_8888, RGBA_F16, HARDWARE
    }
    companion object {
        @JvmStatic
        fun createBitmap(width: Int, height: Int, config: Config): Bitmap = Bitmap()
    }
}

open class Paint {
    constructor()
    constructor(flags: Int)
    constructor(paint: Paint)
    
    enum class Style {
        FILL, STROKE, FILL_AND_STROKE
    }

    enum class Cap {
        BUTT, ROUND, SQUARE
    }

    enum class Join {
        MITER, ROUND, BEVEL
    }

    open fun setColorFilter(filter: android.graphics.ColorFilter?): android.graphics.ColorFilter? = null
    open fun getColorFilter(): android.graphics.ColorFilter? = null

    var isAntiAlias: Boolean = true
    var style: Style = Style.FILL
    var strokeWidth: Float = 0f
    var strokeCap: Cap = Cap.BUTT
    var strokeJoin: Join = Join.MITER
    var isFilterBitmap: Boolean = true
    var shader: Any? = null
    var pathEffect: Any? = null
    var textSize: Float = 12f
    var typeface: Typeface? = Typeface.DEFAULT
    var fontVariationSettings: String? = null
    var color: Int = 0
    var blendMode: Any? = null
}

open class Path

open class Rect {
    var left: Int = 0
    var top: Int = 0
    var right: Int = 0
    var bottom: Int = 0
    fun set(l: Int, t: Int, r: Int, b: Int) {
        left = l
        top = t
        right = r
        bottom = b
    }
}

open class RectF {
    var left: Float = 0f
    var top: Float = 0f
    var right: Float = 0f
    var bottom: Float = 0f
}

class Region {
    class Op
}

public open class Typeface {
    public companion object {
        @JvmField
        public val DEFAULT: Typeface = Typeface()
    }
}

public open class ColorFilter

public class BlendModeColorFilter : ColorFilter {
    constructor(color: Int, mode: Any) : super()
    val color: Int = 0
    val mode: Any = Any()
}



