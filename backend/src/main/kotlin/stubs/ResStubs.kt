package android.content.res

public open class Resources {
    public open val configuration: Configuration = Configuration()
}

public open class Configuration {
    public var layoutDirection: Int = 0
    @JvmField
    public var fontScale: Float = 1.0f
    @JvmField
    public var fontWeightAdjustment: Int = 0
    @JvmField
    public var densityDpi: Int = 160
}
