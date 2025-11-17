package com.VideoDownloader

import android.app.Activity
import com.VideoDownloader.DailyMotionVideos.VideoClient
import dagger.Component

@Component(modules = [VideoClient::class])


interface ComponentDailyMotion {

    fun inject(ac:Activity)
}