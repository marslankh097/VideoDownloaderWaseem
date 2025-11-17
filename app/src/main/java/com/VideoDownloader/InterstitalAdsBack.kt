package com.VideoDownloader

import android.app.Activity
import android.content.Context
import android.util.Log
import com.VideoDownloader.DailyMotionVideos.InterstitalAdsFront
import com.VideoDownloader.videodownloaderwaseem.R

import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.InterstitialAd


class InterstitalAdsBack {
    companion object {
        private var mInterstitialAd: InterstitialAd? = null
        lateinit var appPurchasesPrefs: AppPurchasesPrefs


        fun loadInterstitialAd(context: Context) {
            appPurchasesPrefs = AppPurchasesPrefs(context);


            if (mInterstitialAd == null) {

                Log.d("mInterstit", "Already loaded")

                mInterstitialAd = InterstitialAd(context)
                mInterstitialAd!!.adUnitId = context.getString(R.string.interstitial_id_back)


            }



            if (mInterstitialAd!!.isLoaded) {
                Log.d("mInterstit", "Already loaded")

            } else {

                if(InterstitalAdsFront.appPurchasesPrefs.getItemDetail().equals("") && InterstitalAdsFront.appPurchasesPrefs.getProductId().equals("")) {

                    mInterstitialAd!!.loadAd(AdRequest.Builder().build())
                }
                Log.d("mInterstit", " newReq")


            }


        }



    }



    fun adMobShoeClose(context: Activity) {
        if (mInterstitialAd != null && mInterstitialAd!!.isLoaded) {
            mInterstitialAd!!.show()
            mInterstitialAd!!.adListener = object : AdListener() {
                override fun onAdClosed() {

                    if(InterstitalAdsFront.appPurchasesPrefs.getItemDetail().equals("") && InterstitalAdsFront.appPurchasesPrefs.getProductId().equals("")) {

                        mInterstitialAd!!.loadAd(AdRequest.Builder().build())
                    }


                    context.finish()

                }


            }

        } else {

            context.finish()
        }


    }
}
