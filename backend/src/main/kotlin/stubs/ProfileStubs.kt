package androidx.compose.remote.creation.profile

import androidx.compose.remote.core.CoreDocument
import androidx.compose.remote.core.RcProfiles
import androidx.compose.remote.creation.JvmRcPlatformServices
import androidx.compose.remote.creation.RemoteComposeWriterAndroid

public object RcPlatformProfiles {
    @JvmField
    public val ANDROIDX: Profile = Profile(
        CoreDocument.DOCUMENT_API_LEVEL,
        RcProfiles.PROFILE_ANDROIDX,
        JvmRcPlatformServices()
    ) { creationDisplayInfo, profile, callback ->
        RemoteComposeWriterAndroid(creationDisplayInfo, null, profile, callback)
    }
}
