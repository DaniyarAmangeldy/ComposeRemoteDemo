package androidx.compose.remote.creation

import androidx.compose.remote.creation.profile.Profile
import androidx.compose.remote.core.RcPlatformServices

class RemoteComposeWriterAndroid : RemoteComposeWriter {
    constructor(
        displayInfo: CreationDisplayInfo?,
        s: String?,
        profile: Profile?,
        obj: Any?
    ) : super(displayInfo!!, s, profile!!, obj)

    constructor(
        width: Int,
        height: Int,
        contentDescription: String?,
        platform: RcPlatformServices
    ) : super(width, height, contentDescription, platform)
}
