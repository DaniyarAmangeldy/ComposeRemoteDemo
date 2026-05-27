package android.os

public class Build {
    public object VERSION {
        @JvmField
        public val SDK_INT: Int = 33
    }
}

public class Trace {
    public companion object {
        @JvmStatic
        public fun beginSection(sectionName: String) {}
        @JvmStatic
        public fun endSection() {}
        @JvmStatic
        public fun isEnabled(): Boolean = false
    }
}
