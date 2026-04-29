package com.nuvio.app.features.player

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
expect fun PlatformCastRouteButton(
    buttonSize: Dp,
    iconSize: Dp,
    modifier: Modifier = Modifier,
)

expect fun platformCastingSupported(): Boolean
