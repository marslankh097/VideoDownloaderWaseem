package com.VideoDownloader

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import com.VideoDownloader.videodownloaderwaseem.R
import com.google.android.exoplayer2.ExoPlayerFactory
import com.google.android.exoplayer2.SimpleExoPlayer
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
import com.google.android.exoplayer2.source.ExtractorMediaSource
import com.google.android.exoplayer2.source.MediaSource
import kotlinx.android.synthetic.main.play_downloaded_videos.*
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory


class PlayDownloadedVideos : Activity() {
    lateinit var player: SimpleExoPlayer
    lateinit var simpleExoPlayer:SimpleExoPlayer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        var int=intent
        setContentView(R.layout.play_downloaded_videos)



//        player = ExoPlayerFactory.newSimpleInstance(this)
//        player_view.player=player
//        val dataSourceFactory = DefaultDataSourceFactory(this, "ua")
//        val uri = Uri.parse(int.getStringExtra("uri"))



        val bandwidthMeter = DefaultBandwidthMeter()
        val trackSelector = DefaultTrackSelector(AdaptiveTrackSelection.Factory(bandwidthMeter))

        simpleExoPlayer = ExoPlayerFactory.newSimpleInstance(this, trackSelector)
        player_view.setPlayer(simpleExoPlayer)

        simpleExoPlayer.prepare(buildMediaSource(Uri.parse(int.getStringExtra("uri"))))


    }

    fun  buildMediaSource(uri:Uri): MediaSource {
        return ExtractorMediaSource(uri,
        DefaultDataSourceFactory(this,"ua"),
        DefaultExtractorsFactory(), null, null);
    }

    override fun onBackPressed() {
        super.onBackPressed()

        simpleExoPlayer.stop()
        simpleExoPlayer.release()


    }
}