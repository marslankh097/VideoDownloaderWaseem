package com.VideoDownloader.videodownloaderwaseem

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import com.VideoDownloader.DailyMotionVideos.DailyMotionVideos
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.DailyMotionAdapter
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.VideosView
import com.VideoDownloader.DailyMotionVideos.VideoListItems
import com.VideoDownloader.WebView.VideoUrl
import kotlinx.android.synthetic.main.activity_main.*


class MainActivity : AppCompatActivity(),VideosView {



    lateinit var videosAdapter: DailyMotionAdapter

    lateinit var Video:Pair<Context,List<VideoListItems>>

    lateinit var VideoList:List<VideoListItems>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        Thread.setDefaultUncaughtExceptionHandler(object:Thread.UncaughtExceptionHandler {
            public override fun uncaughtException(paramThread:Thread, paramThrowable:Throwable) {
                System.exit(0)
            }
        })

//        var int=intent

        setContentView(R.layout.activity_main)


        startActivity(Intent(this,VideoUrl::class.java))
//
//
//        VideoList= ArrayList<VideoListItems>()
//
//
//        DailyMotionPresenter().CallModel("sport", "10", this as VideosView)
//
//
//        Video=Pair(this,VideoList)
//
//
//
//        videosAdapter= DailyMotionAdapter(Video)
//
//
//        videoS.layoutManager = GridLayoutManager(this@MainActivity, 1)
//
//        videoS.adapter = videosAdapter
//
//        videosAdapter.notifyDataSetChanged()



    }



    override fun VideoData(data: DailyMotionVideos) {




        VideoList= data.VideoListItems!!

        Video=Pair(this,VideoList)

        videosAdapter= DailyMotionAdapter(Video)


        videoS.layoutManager = GridLayoutManager(this@MainActivity, 1)

        videoS.adapter = videosAdapter


        videosAdapter.notifyDataSetChanged()
    }

    override fun Error() {


    }

}
