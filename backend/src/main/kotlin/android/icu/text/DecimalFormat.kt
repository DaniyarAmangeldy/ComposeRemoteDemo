package android.icu.text

public open class DecimalFormat {
    constructor()
    constructor(pattern: String)
    public open fun setMaximumFractionDigits(newValue: Int) {}
    public open fun setMinimumFractionDigits(newValue: Int) {}
    public open fun setGroupingUsed(newValue: Boolean) {}
}
