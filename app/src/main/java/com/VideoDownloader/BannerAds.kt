package com.VideoDownloader

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.widget.RelativeLayout
import com.VideoDownloader.videodownloaderwaseem.R
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView


@SuppressLint("StaticFieldLeak")
class BannerAds {

    companion object {
        lateinit var prefs: SharedPreferences
        lateinit var editor: SharedPreferences.Editor

        private var adView: AdView? = null
        var adContainer: RelativeLayout? = null
        var adviewfb: com.facebook.ads.AdView? = null
        lateinit var sizesfb: com.facebook.ads.AdSize
        lateinit var goolglesize: AdSize




        fun loadAdmob(context: Context, size: String, layout: RelativeLayout): AdView {


            fun destroy() {
                adView!!.destroy()
            }

            adContainer = layout
            adView = AdView(context)


            if (size.equals("small")) {

                goolglesize = AdSize.BANNER
                adView!!.adUnitId = context.resources.getString(
                    R.string.banner_id
                )
            } else if (size.equals("large")) {

                goolglesize = AdSize.LARGE_BANNER
                adView!!.adUnitId = context.resources.getString(
                    R.string.banner_id
                )
            } else if (size.equals("rectangular")) {

                goolglesize = AdSize.MEDIUM_RECTANGLE
                adView!!.adUnitId = context.resources.getString(
                    R.string.banner_id_rectangular
                )
            }

            adView!!.adSize =
                goolglesize




                adView!!.loadAd(AdRequest.Builder().build())

//        }

            adView!!.adListener = object : com.google.android.gms.ads.AdListener() {

                override fun onAdLoaded() {
                    super.onAdLoaded()

                }
            }

            var params = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT

            )
            adContainer!!.addView(adView, params)

            return adView as AdView
        }





    }




}


