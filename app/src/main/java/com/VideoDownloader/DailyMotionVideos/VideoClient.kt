package com.VideoDownloader.DailyMotionVideos

import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
object VideoClient {


    val BASE_URL = "https://api.dailymotion.com/"
    var retrofit: Retrofit? = null


    @Provides
    @Singleton
    fun getClient(): Retrofit {
        if (retrofit == null) {
            retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build()
        }
        return retrofit!!
    }


//    .addConverterFactory(GsonConverterFactory.create())

}