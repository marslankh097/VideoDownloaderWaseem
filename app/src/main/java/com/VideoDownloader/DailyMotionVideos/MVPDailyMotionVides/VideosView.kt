package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides

import com.VideoDownloader.DailyMotionVideos.DailyMotionVideos

interface VideosView {

    fun VideoData(data:DailyMotionVideos)

    fun Error()

}