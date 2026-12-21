package com.devmeister.movies.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.readValue
import platform.CoreGraphics.CGRectZero
import platform.Foundation.NSBundle
import platform.Foundation.NSURL
import platform.WebKit.WKAudiovisualMediaTypeNone
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun YouTubePlayer(
    videoId: String,
    modifier: Modifier,
    autoPlay: Boolean,
    showControls: Boolean,
) {
    val html = remember(videoId, autoPlay, showControls) {
        buildYouTubeHtml(
            videoId = videoId,
            autoPlay = autoPlay,
            showControls = showControls,
        )
    }

    key(html) {
        UIKitView(
            factory = {
                val configuration = WKWebViewConfiguration().apply {
                    allowsInlineMediaPlayback = true
                    mediaTypesRequiringUserActionForPlayback = WKAudiovisualMediaTypeNone
                }
                WKWebView(frame = CGRectZero.readValue(), configuration = configuration).apply {
                    scrollView.scrollEnabled = false
                    loadHTMLString(html, baseURL = youTubeBaseUrl())
                }
            },
            modifier = modifier,
            onRelease = { webView ->
                webView.stopLoading()
                webView.loadHTMLString("", baseURL = null)
            },
            properties = UIKitInteropProperties(
                isInteractive = true,
                isNativeAccessibilityEnabled = true,
            ),
        )
    }
}

private fun youTubeBaseUrl(): NSURL? {
    val bundleId = NSBundle.mainBundle.bundleIdentifier?.lowercase() ?: "localhost"
    return NSURL.URLWithString("https://$bundleId")
}

private fun buildYouTubeHtml(
    videoId: String,
    autoPlay: Boolean,
    showControls: Boolean,
): String {
    val autoplay = if (autoPlay) 1 else 0
    val controls = if (showControls) 1 else 0
    return """
        <!DOCTYPE html>
        <html>
        <head>
            <meta name="viewport" content="width=device-width, initial-scale=1, user-scalable=no">
            <style>
                html, body { margin: 0; padding: 0; width: 100%; height: 100%; overflow: hidden; background-color: black; }
                #player { position: absolute; top: 0; left: 0; width: 100%; height: 100%; }
            </style>
        </head>
        <body>
            <div id="player"></div>
            <script>
                function onYouTubeIframeAPIReady() {
                    new YT.Player('player', {
                        width: '100%',
                        height: '100%',
                        videoId: '$videoId',
                        playerVars: {
                            autoplay: $autoplay,
                            controls: $controls,
                            playsinline: 1,
                            rel: 0,
                            iv_load_policy: 3,
                            origin: window.location.origin
                        },
                        events: {
                            onReady: function (event) {
                                if ($autoplay) event.target.playVideo();
                            }
                        }
                    });
                }
            </script>
            <script src="https://www.youtube.com/iframe_api"></script>
        </body>
        </html>
    """.trimIndent()
}
