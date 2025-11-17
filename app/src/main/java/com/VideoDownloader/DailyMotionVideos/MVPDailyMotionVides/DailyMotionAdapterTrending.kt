package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import com.VideoDownloader.DailyMotionVideos.VideoListItems
import com.VideoDownloader.videodownloaderwaseem.R

class DailyMotionAdapterTrending(videos:Pair<Context,List<VideoListItems>>) : RecyclerView.Adapter<DailyMotionHolderAllTredning>() {

    var videos=videos
//    var cont=videos.first

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): DailyMotionHolderAllTredning {

            return DailyMotionHolderAllTredning(LayoutInflater.from(videos.first).inflate(R.layout.video_items_all_trending, p0, false))
    }

    override fun getItemCount(): Int {


        Log.e("sizeis",videos.second.size.toString())

        return videos.second.size



    }

    override fun onBindViewHolder(p0: DailyMotionHolderAllTredning, p1: Int) {

        p0.VideoData(videos.second.get(p1),videos.second)

        p0.setIsRecyclable(false)

    }


    override fun getItemViewType(position: Int): Int {
        return super.getItemViewType(position)




    }
}