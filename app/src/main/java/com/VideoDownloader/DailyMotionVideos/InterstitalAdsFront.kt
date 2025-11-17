package com.VideoDownloader.DailyMotionVideos

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import com.VideoDownloader.AppPurchasesPrefs
import com.VideoDownloader.videodownloaderwaseem.R

import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.InterstitialAd


class InterstitalAdsFront {
    companion object {
        private var mInterstitialAd: InterstitialAd? = null
        lateinit var appPurchasesPrefs: AppPurchasesPrefs




        fun loadInterstitialAd(context: Context) {
            appPurchasesPrefs = AppPurchasesPrefs(context);


            if (mInterstitialAd == null) {

                Log.d("mInterstit", "Already loaded")

                mInterstitialAd = InterstitialAd(context)
                mInterstitialAd!!.adUnitId = context.getString(R.string.interstitial_id)


            }



            if (mInterstitialAd!!.isLoaded) {
                Log.d("mInterstit", "Already loaded")

            } else {

                if(appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {

                    mInterstitialAd!!.loadAd(AdRequest.Builder().build())
                }
                Log.d("mInterstit", " newReq")
            }


        }

    }


    fun ShowAdMob(context: Activity, newIntent: Intent) {
        if (mInterstitialAd != null && mInterstitialAd!!.isLoaded) {
            mInterstitialAd!!.show()
            mInterstitialAd!!.adListener = object : AdListener() {
                override fun onAdClosed() {


                    if(appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {

                        mInterstitialAd!!.loadAd(AdRequest.Builder().build())
                    }

                    context.startActivity(newIntent)

                }
            }
        } else {
            context.startActivity(newIntent)

        }

    }


    fun ShowAdMobClose(context: Activity, newIntent: Intent) {
        if (mInterstitialAd != null && mInterstitialAd!!.isLoaded) {
            mInterstitialAd!!.show()
            mInterstitialAd!!.adListener = object : AdListener() {
                override fun onAdClosed() {

                    if(appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {

                        mInterstitialAd!!.loadAd(AdRequest.Builder().build())
                    }


                    context.startActivity(newIntent)
                    context.finish()

                }
            }
        } else {
            context.startActivity(newIntent)
            context.finish()

        }

    }


}
