package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides


import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import androidx.recyclerview.widget.RecyclerView
import android.view.View

import android.widget.LinearLayout

import com.bumptech.glide.Glide
import com.VideoDownloader.DailyMotionVideos.VideoListItems
import com.VideoDownloader.ViewAllDailyMotion
import com.VideoDownloader.videodownloaderwaseem.R

import com.facebook.ads.*

import kotlinx.android.synthetic.main.fb_native_main_layout.view.*


import kotlinx.android.synthetic.main.video_items.view.player
import kotlinx.android.synthetic.main.video_items_all_trending.view.*


class DailyMotionHolderAllTredning(view: View) : RecyclerView.ViewHolder(view) {


    lateinit var links: String
    lateinit var names: String
    lateinit var types: String
    lateinit var sizes: String
    lateinit var pages: String
    var chunkeds: Boolean = false

    lateinit var websites: String


    var nativeAd: NativeAd = ViewAllDailyMotion.nativeAd
    var nativeAdLayout: NativeAdLayout? = null
    var adView: LinearLayout? = null


    var vie = view
    fun VideoData(data: VideoListItems,pos: List<VideoListItems>) {


//        vie.player.autoplay = true
//        vie.player.setImageResource("https://www.dailymotion.com/thumbnail/video/" + data.getId())
        Glide.with(vie.context).load("https://www.dailymotion.com/thumbnail/video/"+data.getId()).into(vie.player);






        if((data.getId()==pos.get(2).getId() || data.getId()==pos.get(7).getId())) {
            inflateAd(nativeAd)

            vie.ads.visibility = View.VISIBLE
            vie.card.visibility=View.GONE
            vie.vbtn.visibility=View.GONE
//            vie.player.visibility=View.GONE
        }
        else
        {
            vie.setOnClickListener {
                var int = Intent(vie.context, PlayVideo::class.java)
                int.putExtra("url", data.getId())
                vie.context.startActivity(int)

            }
        }

    }


    private fun inflateAd(nativeAd:NativeAd) {
        nativeAd.unregisterView()
        // Add the Ad view into the ad container.
        val inflater = LayoutInflater.from(vie.context)
        // Inflate the Ad view. The layout referenced should be the one you created in the last step.
        adView = inflater.inflate(R.layout.fb_native_main_layout, nativeAdLayout, false) as LinearLayout
        vie.native_ad_container.addView(adView)
        // Add the AdOptionsView
        val adChoicesContainer = vie.ad_choices_container
        val adOptionsView = AdOptionsView(vie.context, nativeAd, nativeAdLayout)
        adOptionsView.setIconColor(Color.parseColor("#016BE7"))
        adChoicesContainer.removeAllViews()
        adChoicesContainer.addView(adOptionsView, 0)
        // Create native UI using the ad metadata.
        val nativeAdIcon = vie.native_ad_icon
        val nativeAdTitle = vie!!.native_ad_title
        val nativeAdMedia = adView!!.native_ad_media

        val nativeAdBody = vie!!.native_ad_body
        val sponsoredLabel = vie!!.native_ad_sponsored_label
        val nativeAdCallToAction = vie!!.native_ad_call_to_action

        // Set the Text.
        nativeAdTitle.setText(nativeAd.getAdvertiserName())
        nativeAdBody.setText(nativeAd.getAdBodyText())

        nativeAdCallToAction.setVisibility(if (nativeAd.hasCallToAction()) View.VISIBLE else View.INVISIBLE)
        nativeAdCallToAction.setText(nativeAd.getAdCallToAction())
        sponsoredLabel.setText(nativeAd.getSponsoredTranslation())
        // Create a list of clickable views
        val clickableViews = arrayListOf<View>()
        clickableViews.add(nativeAdTitle)
        clickableViews.add(nativeAdCallToAction)
        clickableViews.add(nativeAdMedia)
        // Register the Title and CTA button to listen for clicks.
        nativeAd.registerViewForInteraction(
            adView,
            nativeAdMedia,
            nativeAdIcon,
            clickableViews
        )
    }





}