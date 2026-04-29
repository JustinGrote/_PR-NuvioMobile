package com.nuvio.app.features.player

import android.widget.FrameLayout
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.round
import androidx.core.view.setPadding
import androidx.mediarouter.app.MediaRouteButton
import com.google.android.gms.cast.framework.CastButtonFactory

@Composable
actual fun PlatformCastRouteButton(
    buttonSize: Dp,
    iconSize: Dp,
    modifier: Modifier,
) {
    val context = LocalContext.current

    AndroidView(
        factory = { viewContext ->
            val container = FrameLayout(viewContext)
            val routeButton = MediaRouteButton(viewContext)
            val iconSizePx = iconSize.round().value
            routeButton.layoutParams = FrameLayout.LayoutParams(iconSizePx, iconSizePx)
            routeButton.setPadding(0)
            container.addView(routeButton)
            CastButtonFactory.setUpMediaRouteButton(viewContext, routeButton)
            container
        },
        modifier = modifier
            .size(buttonSize)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.35f)),
        update = { container ->
            val routeButton = container.getChildAt(0) as? MediaRouteButton ?: return@AndroidView
            CastButtonFactory.setUpMediaRouteButton(context, routeButton)
        },
    )
}

actual fun platformCastingSupported(): Boolean = true
