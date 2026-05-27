package android.util

public object Log {
    @JvmStatic
    public fun w(tag: String, msg: String, tr: Throwable? = null): Int = 0
}
