package com.VideoDownloader

import android.app.Activity
import android.os.Bundle
import android.view.View
import com.VideoDownloader.videodownloaderwaseem.R
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.downloadall_item.view.*
import kotlinx.android.synthetic.main.swipe.*

class DemoSwipe : Activity() {

    var position = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.swipe)
    }

    fun Next(view: View) {

        position++
        when (position) {
            1 -> {
                Glide.with(this).load(R.drawable.step_two).into(topimages);
            }
            2 -> {
                Glide.with(this).load(R.drawable.step_three).into(topimages);
                Glide.with(this).load(R.drawable.check_icon).into(done);
            }
            3 -> {
                finish()
            }


        }
    }
}