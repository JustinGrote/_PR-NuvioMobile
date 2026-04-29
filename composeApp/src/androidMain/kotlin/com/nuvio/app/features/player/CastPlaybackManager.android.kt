package com.nuvio.app.features.player

import android.content.Context
import android.webkit.MimeTypeMap
import com.google.android.gms.cast.MediaInfo
import com.google.android.gms.cast.MediaLoadRequestData
import com.google.android.gms.cast.MediaMetadata
import com.google.android.gms.cast.framework.CastContext

internal object CastPlaybackManager {
    private var appContext: Context? = null

    fun initialize(context: Context) {
        appContext = context.applicationContext
        runCatching {
            CastContext.getSharedInstance(context.applicationContext)
        }
    }

    fun castCurrentMedia(
        context: Context,
        sourceUrl: String,
        title: String,
        subtitle: String?,
        positionMs: Long,
        playWhenReady: Boolean,
    ): Boolean {
        val castContext = runCatching {
            CastContext.getSharedInstance(appContext ?: context.applicationContext)
        }.getOrNull() ?: return false

        val session = castContext.sessionManager.currentCastSession ?: return false
        val remoteMediaClient = session.remoteMediaClient ?: return false

        val metadata = MediaMetadata(MediaMetadata.MEDIA_TYPE_MOVIE).apply {
            putString(MediaMetadata.KEY_TITLE, title)
            if (!subtitle.isNullOrBlank()) {
                putString(MediaMetadata.KEY_SUBTITLE, subtitle)
            }
        }

        val mediaInfo = MediaInfo.Builder(sourceUrl)
            .setStreamType(MediaInfo.STREAM_TYPE_BUFFERED)
            .setContentType(inferContentType(sourceUrl))
            .setMetadata(metadata)
            .build()

        val request = MediaLoadRequestData.Builder()
            .setMediaInfo(mediaInfo)
            .setCurrentTime(positionMs.coerceAtLeast(0L))
            .setAutoplay(playWhenReady)
            .build()

        remoteMediaClient.load(request)
        return true
    }

    private fun inferContentType(url: String): String {
        val extension = MimeTypeMap.getFileExtensionFromUrl(url)
            .orEmpty()
            .lowercase()
        val mimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension)
        return mimeType ?: "video/*"
    }
}
