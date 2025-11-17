package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides


import android.content.Intent
import androidx.recyclerview.widget.RecyclerView
import android.view.View

import com.bumptech.glide.Glide
import com.VideoDownloader.DailyMotionVideos.VideoListItems


import kotlinx.android.synthetic.main.video_items.view.player


class DailyMotionHolder(view: View) : RecyclerView.ViewHolder(view) {


    lateinit var links: String
    lateinit var names: String
    lateinit var types: String
    lateinit var sizes: String
    lateinit var pages: String
    var chunkeds: Boolean = false

    lateinit var websites: String





    var vie = view
    fun VideoData(data: VideoListItems) {


//        vie.player.autoplay = true
//        vie.player.setImageResource("https://www.dailymotion.com/thumbnail/video/" + data.getId())
        Glide.with(vie.context).load("https://www.dailymotion.com/thumbnail/video/"+data.getId()).into(vie.player);

        vie.setOnClickListener {
            var int = Intent(vie.context, PlayVideo::class.java)
            int.putExtra("url", data.getId())
            vie.context.startActivity(int)
        }




    }






}