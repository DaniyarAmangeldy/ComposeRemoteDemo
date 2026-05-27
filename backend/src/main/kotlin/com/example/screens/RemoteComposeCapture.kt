package com.example.screens

import androidx.compose.remote.creation.compose.action.Action
import androidx.compose.remote.creation.compose.action.hostAction
import androidx.compose.remote.creation.compose.layout.RemoteAlignment
import androidx.compose.remote.creation.compose.layout.RemoteArrangement
import androidx.compose.remote.creation.compose.layout.RemoteBox
import androidx.compose.remote.creation.compose.layout.RemoteColumn
import androidx.compose.remote.creation.compose.layout.RemoteColumnScope
import androidx.compose.remote.creation.compose.layout.RemoteImage
import androidx.compose.remote.creation.compose.layout.RemoteRow
import androidx.compose.remote.creation.compose.layout.RemoteRowScope
import androidx.compose.remote.creation.compose.layout.RemoteSpacer
import androidx.compose.remote.creation.compose.layout.RemoteText
import androidx.compose.remote.creation.compose.modifier.RemoteModifier
import androidx.compose.remote.creation.compose.modifier.border
import androidx.compose.remote.creation.compose.modifier.clickable
import androidx.compose.remote.creation.compose.modifier.horizontalScroll
import androidx.compose.remote.creation.compose.modifier.rememberRemoteScrollState
import androidx.compose.remote.creation.compose.modifier.verticalScroll
import androidx.compose.remote.creation.compose.state.RemoteBitmap
import androidx.compose.remote.creation.compose.state.RemoteColor
import androidx.compose.remote.creation.compose.state.RemoteDp
import androidx.compose.remote.creation.compose.state.RemoteFloat
import androidx.compose.remote.creation.compose.state.RemoteString
import androidx.compose.remote.creation.compose.state.RemoteTextUnit
import androidx.compose.remote.creation.compose.state.rdp
import androidx.compose.remote.creation.compose.state.rf
import androidx.compose.remote.creation.compose.state.rs
import androidx.compose.remote.creation.compose.state.rsp
import androidx.compose.remote.creation.compose.text.RemoteFontFamily
import androidx.compose.remote.creation.compose.text.RemoteTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.remote.creation.compose.capture.LocalRemoteComposeCreationState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

/**
 * Executes standard Compose composition on JVM and serializes the recorded layout.
 */
suspend fun captureRemoteDocument(
    widthDp: Int,
    heightDp: Int,
    density: Float,
    content: @Composable () -> Unit
): ByteArray {
    val context = android.content.Context()
    val displayInfo = androidx.compose.remote.creation.CreationDisplayInfo(
        (widthDp * density).toInt(),
        (heightDp * density).toInt(),
        (density * 160).toInt()
    )
    val captured = androidx.compose.remote.creation.compose.capture.captureSingleRemoteDocument(
        context = context,
        creationDisplayInfo = displayInfo,
        profile = androidx.compose.remote.creation.profile.RcPlatformProfiles.ANDROIDX,
        content = content
    )
    return captured.bytes
}

/**
 * Helper function to reference raw bitmap IDs loaded dynamically into standard RemoteBitmap format using reflection.
 */
fun RemoteBitmapFromId(id: Int): RemoteBitmap {
    val mutableRemoteBitmapClass = Class.forName("androidx.compose.remote.creation.compose.state.MutableRemoteBitmap")
    val constructor = mutableRemoteBitmapClass.getDeclaredConstructors().first {
        it.parameterCount == 3
    }
    constructor.isAccessible = true
    return constructor.newInstance(null, null, { _: Any? -> id }) as RemoteBitmap
}

// Global aliases to align with standard Android Compose usage
val Modifier: RemoteModifier get() = RemoteModifier
val Alignment: RemoteAlignment.Companion get() = RemoteAlignment
val Arrangement: RemoteArrangement get() = RemoteArrangement

fun HostAction(name: String): Action = hostAction(name.rs)
fun RemoteModifier.onClick(action: Action): RemoteModifier = this.clickable(action)

@Composable
fun rememberBitmapUrl(url: String, width: Int, height: Int): RemoteBitmap {
    val creationState = LocalRemoteComposeCreationState.current
    return remember(url, width, height) {
        val id = creationState.document.addBitmapUrl(url, width, height)
        RemoteBitmapFromId(id)
    }
}

// Composable dp/sp extensions mapped to RemoteDp and RemoteTextUnit
val Float.dp: RemoteDp
    @Composable
    get() = this.rdp

val Int.dp: RemoteDp
    @Composable
    get() = this.rdp

val Float.sp: RemoteTextUnit
    @Composable
    get() = this.toInt().rsp

val Int.sp: RemoteTextUnit
    @Composable
    get() = this.rsp



@Composable
fun RemoteModifier.verticalScroll(): RemoteModifier {
    return this.verticalScroll(rememberRemoteScrollState())
}

@Composable
fun RemoteModifier.horizontalScroll(): RemoteModifier {
    return this.horizontalScroll(rememberRemoteScrollState())
}

// Backward compatible border extension mapping low-level builder signature to Composable style
fun RemoteModifier.border(
    width: RemoteDp,
    radius: RemoteDp,
    color: RemoteColor,
    borderType: Int = 2
): RemoteModifier {
    return this.border(width, color, androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape(radius))
}

// Composable Layout Wrappers matching standard Android Compose styles

@Composable
fun Box(
    modifier: RemoteModifier = RemoteModifier,
    contentAlignment: RemoteAlignment = RemoteAlignment.TopStart,
    content: @Composable () -> Unit = {}
) {
    RemoteBox(modifier = modifier, contentAlignment = contentAlignment, content = content)
}

@Composable
fun Column(
    modifier: RemoteModifier = RemoteModifier,
    verticalArrangement: RemoteArrangement.Vertical = RemoteArrangement.Top,
    horizontalAlignment: RemoteAlignment.Horizontal = RemoteAlignment.Start,
    content: @Composable RemoteColumnScope.() -> Unit
) {
    RemoteColumn(
        modifier = modifier,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        content = content
    )
}

@Composable
fun Row(
    modifier: RemoteModifier = RemoteModifier,
    horizontalArrangement: RemoteArrangement.Horizontal = RemoteArrangement.Start,
    verticalAlignment: RemoteAlignment.Vertical = RemoteAlignment.Top,
    content: @Composable RemoteRowScope.() -> Unit
) {
    RemoteRow(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = verticalAlignment,
        content = content
    )
}

@Composable
fun Spacer(modifier: RemoteModifier) {
    RemoteSpacer(modifier = modifier)
}

@Composable
fun Text(
    text: String,
    modifier: RemoteModifier = RemoteModifier,
    color: RemoteColor = RemoteColor(Color.Black),
    fontSize: RemoteTextUnit? = null,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: String? = null,
    textAlign: TextAlign = TextAlign.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    maxLines: Int = Int.MAX_VALUE,
    style: RemoteTextStyle = RemoteTextStyle.Default
) {
    RemoteText(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily?.let { RemoteFontFamily.Named(it) },
        textAlign = textAlign,
        overflow = overflow,
        maxLines = maxLines,
        style = style
    )
}

@Composable
fun Text(
    text: RemoteString,
    modifier: RemoteModifier = RemoteModifier,
    color: RemoteColor = RemoteColor(Color.Black),
    fontSize: RemoteTextUnit? = null,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: String? = null,
    textAlign: TextAlign = TextAlign.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    maxLines: Int = Int.MAX_VALUE,
    style: RemoteTextStyle = RemoteTextStyle.Default
) {
    RemoteText(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily?.let { RemoteFontFamily.Named(it) },
        textAlign = textAlign,
        overflow = overflow,
        maxLines = maxLines,
        style = style
    )
}

@Composable
fun Image(
    remoteBitmap: RemoteBitmap,
    contentDescription: String?,
    modifier: RemoteModifier = RemoteModifier,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: RemoteFloat = DefaultAlpha.rf
) {
    RemoteImage(
        remoteBitmap = remoteBitmap,
        contentDescription = contentDescription?.rs,
        modifier = modifier,
        contentScale = contentScale,
        alpha = alpha
    )
}
