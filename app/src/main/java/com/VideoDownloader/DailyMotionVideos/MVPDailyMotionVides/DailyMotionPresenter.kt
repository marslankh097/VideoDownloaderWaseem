package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides

import com.VideoDownloader.DailyMotionVideos.DailyMotionChannel
import com.VideoDownloader.DailyMotionVideos.DailyMotionTrending
import com.VideoDownloader.DailyMotionVideos.DailyMotionVideos
import com.VideoDownloader.DailyMotionVideos.VideoClient
import dagger.Module
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit

@Module
class DailyMotionPresenter {


    var data: DailyMotionVideos? = null
    lateinit var callback: VideosView
    lateinit var client:Retrofit



    fun CallModel(category: String, limit: String, vieww: VideosView) {


        callback = vieww

        if(category.equals("trending")) {

            var client = VideoClient.getClient().create(DailyMotionTrending::class.java)

            client.GetVideos(category, limit).enqueue(object : Callback<DailyMotionVideos> {
                override fun onFailure(call: Call<DailyMotionVideos>, t: Throwable) {
                    data = null
                    callback.Error()

                }

                override fun onResponse(call: Call<DailyMotionVideos>, response: Response<DailyMotionVideos>) {
                    response.body()

                    data = response.body()

                    callback.VideoData(data!!)


                }

            }
            )
        }
        else
        {
            var client = VideoClient.getClient().create(DailyMotionChannel::class.java)

            client.GetVideos(category, limit).enqueue(object : Callback<DailyMotionVideos> {
                override fun onFailure(call: Call<DailyMotionVideos>, t: Throwable) {
                    data = null
                    callback.Error()

                }

                override fun onResponse(call: Call<DailyMotionVideos>, response: Response<DailyMotionVideos>) {
                    response.body()

                    data = response.body()

                    callback.VideoData(data!!)


                }

            }
            )
        }


    }
}