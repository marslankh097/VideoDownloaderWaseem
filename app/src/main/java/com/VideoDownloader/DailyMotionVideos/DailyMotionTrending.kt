package com.VideoDownloader.DailyMotionVideos

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query


interface DailyMotionTrending {

        @GET("videos")
        fun GetVideos(@Query("search") channel: String, @Query("limit") limit: String): Call<DailyMotionVideos>

}