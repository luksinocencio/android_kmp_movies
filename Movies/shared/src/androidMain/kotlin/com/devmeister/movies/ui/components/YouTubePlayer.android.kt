package com.devmeister.movies.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer as NativeYouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

@Composable
actual fun YouTubePlayer(
    videoId: String,
    modifier: Modifier,
    autoPlay: Boolean,
    showControls: Boolean,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val playerView = remember(context) {
        YouTubePlayerView(context).apply {
            enableAutomaticInitialization = false
        }
    }

    DisposableEffect(playerView, lifecycleOwner, videoId, autoPlay, showControls) {
        val listener = object : AbstractYouTubePlayerListener() {
            override fun onReady(youTubePlayer: NativeYouTubePlayer) {
                if (autoPlay) {
                    youTubePlayer.loadVideo(videoId, 0f)
                } else {
                    youTubePlayer.cueVideo(videoId, 0f)
                }
            }
        }

        val options = IFramePlayerOptions.Builder(context)
            .controls(if (showControls) 1 else 0)
            .autoplay(if (autoPlay) 1 else 0)
            .fullscreen(0)
            .rel(0)
            .ivLoadPolicy(3)
            .build()

        lifecycleOwner.lifecycle.addObserver(playerView)
        playerView.initialize(listener, options)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(playerView)
            playerView.removeYouTubePlayerListener(listener)
            playerView.release()
        }
    }

    AndroidView(
        factory = { playerView },
        modifier = modifier,
    )
}
