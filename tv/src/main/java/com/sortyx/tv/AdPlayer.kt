package com.sortyx.tv

import android.content.Context
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player
import com.google.android.exoplayer2.ui.PlayerView

class AdPlayer(
    context: Context,
    private val playerView: PlayerView
) {

    private val player = ExoPlayer.Builder(context).build()

    fun playAd(url: String) {
        playerView.player = player
        player.setMediaItem(MediaItem.fromUri(url))
        player.repeatMode = Player.REPEAT_MODE_ALL
        player.prepare()
        player.play()
    }

    fun stop() {
        player.stop()
    }
}
