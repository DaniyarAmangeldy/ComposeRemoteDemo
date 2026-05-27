package androidx.tracing

public object Trace {
    @JvmStatic
    public fun beginSection(sectionName: String) {}

    @JvmStatic
    public fun endSection() {}

    @JvmStatic
    public fun beginAsyncSection(methodName: String, cookie: Int) {}

    @JvmStatic
    public fun endAsyncSection(methodName: String, cookie: Int) {}

    @JvmStatic
    public fun isEnabled(): Boolean = false
}
