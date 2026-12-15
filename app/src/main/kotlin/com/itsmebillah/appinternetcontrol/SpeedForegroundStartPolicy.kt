package com.itsmebillah.appinternetcontrol

/** How [SpeedMonitorService] asks Android to promote it to the foreground. */
enum class ForegroundStartMode {
    /** Explicit `specialUse` type passed to `startForeground` (API 34+). */
    SPECIAL_USE,

    /**
     * Untyped `startForeground` call; Android applies the type declared for
     * the service in the manifest (`specialUse` for this service).
     */
    MANIFEST_DECLARED,
}

/**
 * Order in which foreground-start modes are attempted.
 *
 * The explicit specialUse type only exists on API 34+, where it is tried
 * first so the running service keeps the exact type (and subtype property)
 * declared in the manifest. The manifest-declared call is the fallback if
 * the typed call is rejected, and the only attempt below API 34. Kept free
 * of Android types so the ordering is unit-testable on the JVM.
 */
object SpeedForegroundStartPolicy {
    fun attempts(sdkInt: Int): List<ForegroundStartMode> =
        if (sdkInt >= 34) {
            listOf(ForegroundStartMode.SPECIAL_USE, ForegroundStartMode.MANIFEST_DECLARED)
        } else {
            listOf(ForegroundStartMode.MANIFEST_DECLARED)
        }
}
