package com.VideoDownloader

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import com.VideoDownloader.videodownloaderwaseem.R

class DownloadedAdapter(videos: Pair<Context, List<AllDownloadedVideosModel>>) :
    RecyclerView.Adapter<AllDownloadHolder>() {

    var videos = videos
//    var cont=videos.first

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): AllDownloadHolder {

        return AllDownloadHolder(LayoutInflater.from(videos.first).inflate(R.layout.downloadall_item, p0, false))
    }

    override fun getItemCount(): Int {


//        Log.e("sizeis", videos.second.size.toString())

        return videos.second.size


    }

    override fun onBindViewHolder(p0: AllDownloadHolder, p1: Int) {

        p0.VideoData(videos.second.get(p1),p1)
        p0.setIsRecyclable(false)

    }


    override fun getItemViewType(position: Int): Int {
        return super.getItemViewType(position)


    }






}