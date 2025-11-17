package com.VideoDownloader

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.VideoDownloader.DailyMotionVideos.InterstitalAdsFront
import com.VideoDownloader.videodownloaderwaseem.R
import com.facebook.ads.*
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.formats.UnifiedNativeAd
import com.google.android.gms.ads.formats.UnifiedNativeAdView
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import kotlinx.android.synthetic.main.admob_native_main.view.*
import kotlinx.android.synthetic.main.fb_native_main_layout.*
import kotlinx.android.synthetic.main.loading.*
import kotlinx.android.synthetic.main.main_page.admobNativeView
import kotlinx.android.synthetic.main.main_page.native_ad_container

class LoadingActivity:Activity(){

    var nativeAd: NativeAd? = null
    var nativeAdLayout: NativeAdLayout? = null
    var adView: LinearLayout? = null

    lateinit var appPurchasesPrefs: AppPurchasesPrefs
    var fbRemoteConfig: FirebaseRemoteConfig? = null


    var prefs: SharedPreferences? = null
    var editor: SharedPreferences.Editor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.loading)

        appPurchasesPrefs = AppPurchasesPrefs(this);


        prefs = getSharedPreferences("downloader", Context.MODE_PRIVATE)
        editor = prefs!!.edit()


        ApiChanger()


        InterstitalAdsFront.loadInterstitialAd(this)
        InterstitalAdsBack.loadInterstitialAd(this)


       /* if(appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {

            loadNativeAd()
        }*/


        val handler = Handler()
        handler.postDelayed({

            InterstitalAdsFront().ShowAdMobClose(this,Intent(this@LoadingActivity, Main_Page::class.java))
        }, 3000)


    }

    private fun loadNativeAd() {
        nativeAd = NativeAd(this,
            prefs?.getString("fbnativesplash", getResources().getString(R.string.official_facebook_native_splash))
        )
        nativeAd!!.setAdListener(object : NativeAdListener {
            override fun onMediaDownloaded(ad: Ad) {
                // Native ad finished downloading all assets
//                Log.e(TAG, "Native ad finished downloading all assets.")
            }

            override fun onError(ad: Ad, adError: AdError) {
                // Native ad failed to load
//                Log.e(TAG, "Native ad failed to load: " + adError.getErrorMessage())


                native_ad_container.visibility = View.GONE
//                loadAdmobNativeAd()
//                admobNativeView.setVisibility(View.VISIBLE)

            }

            override fun onAdLoaded(ad: Ad) {
                // Native ad is loaded and ready to be displayed
//                Log.d(TAG, "Native ad is loaded and ready to be displayed!")
                if (nativeAd == null || nativeAd !== ad) {
                    return
                }
                // Inflate Native Ad into Container
                inflateAd(nativeAd!!)

                ads.visibility=View.VISIBLE
                admobNativeView.visibility=View.GONE
                native_ad_container.setVisibility(View.VISIBLE)


            }

            override fun onAdClicked(ad: Ad) {
                // Native ad clicked
//                Log.d(TAG, "Native ad clicked!")
            }

            override fun onLoggingImpression(ad: Ad) {
                // Native ad impression
//                Log.d(TAG, "Native ad impression logged!")
            }
        })
        // Request an ad
        nativeAd!!.loadAd()
    }

    private fun inflateAd(nativeAd: NativeAd) {
        nativeAd.unregisterView()
        // Add the Ad view into the ad container.
        val inflater = LayoutInflater.from(this)
        // Inflate the Ad view. The layout referenced should be the one you created in the last step.
        adView =
            inflater.inflate(R.layout.fb_native_main_loading, nativeAdLayout, false) as LinearLayout
        native_ad_container.addView(adView)
        // Add the AdOptionsView
        val adChoicesContainer = ad_choices_container
        val adOptionsView = AdOptionsView(this, nativeAd, nativeAdLayout)
        adOptionsView.setIconColor(Color.parseColor("#016BE7"))
        adChoicesContainer.removeAllViews()
        adChoicesContainer.addView(adOptionsView, 0)
        // Create native UI using the ad metadata.
        val nativeAdIcon = native_ad_icon
        val nativeAdTitle = native_ad_title
        val nativeAdMedia = native_ad_media

        val nativeAdBody = native_ad_body
        val sponsoredLabel = native_ad_sponsored_label
        val nativeAdCallToAction = native_ad_call_to_action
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

    internal var nativeAdAdmob: UnifiedNativeAd? = null

    private fun populateUnifiedNativeAdView(
        nativeAd: UnifiedNativeAd,
        adView: UnifiedNativeAdView
    ) {
        // Set the media view. Media content will be automatically populated in the media view once
        // adView.setNativeAd() is called.
        val mediaView = adView.ad_media

        mediaView.setImageScaleType(ImageView.ScaleType.FIT_XY)
        adView.mediaView = mediaView
        // Set other ad assets.
        adView.headlineView = adView.ad_headline
        adView.bodyView = adView.ad_body
        adView.callToActionView = adView.ad_call_to_action

        adView.iconView = adView.ad_app_icon
        /*adView.priceView = adView.findViewById(R.id.ad_price)
        adView.starRatingView = adView.findViewById(R.id.ad_stars)
        adView.storeView = adView.findViewById(R.id.ad_store)
        adView.advertiserView = adView.findViewById(R.id.ad_advertiser)*/
        // The headline is guaranteed to be in every UnifiedNativeAd.
        (adView.headlineView as TextView).text = nativeAd.headline

        // These assets aren't guaranteed to be in every UnifiedNativeAd, so it's important to
        // check before trying to display them.
        if (nativeAd.body == null) {
            adView.bodyView.visibility = View.INVISIBLE
        } else {
            adView.bodyView.visibility = View.VISIBLE
            (adView.bodyView as TextView).text = nativeAd.body
        }
        if (nativeAd.callToAction == null) {
            adView.callToActionView.visibility = View.INVISIBLE
        } else {
            adView.callToActionView.visibility = View.VISIBLE
            (adView.callToActionView as Button).text = nativeAd.callToAction
        }
        if (nativeAd.icon == null) {
            adView.iconView.visibility = View.INVISIBLE
        } else {
            (adView.iconView as ImageView).setImageDrawable(
                nativeAd.icon.drawable
            )
            adView.iconView.visibility = View.VISIBLE
        }
        /* if (nativeAd.price == null) {
             adView.priceView.visibility = View.INVISIBLE
         } else {
             adView.priceView.visibility = View.VISIBLE
             (adView.priceView as TextView).text = nativeAd.price
         }
         if (nativeAd.store == null) {
             adView.storeView.visibility = View.INVISIBLE
         } else {
             adView.storeView.visibility = View.VISIBLE
             (adView.storeView as TextView).text = nativeAd.store
         }
         if (nativeAd.starRating == null) {
             adView.starRatingView.visibility = View.INVISIBLE
         } else {
             (adView.starRatingView as RatingBar).rating = java.lang.Float.valueOf(nativeAd.starRating!!.toString())
             adView.starRatingView.visibility = View.VISIBLE
         }
         if (nativeAd.advertiser == null) {
             adView.advertiserView.visibility = View.INVISIBLE
         } else {
             (adView.advertiserView as TextView).text = nativeAd.advertiser
             adView.advertiserView.visibility = View.VISIBLE
         }*/
        // This method tells the Google Mobile Ads SDK that you have finished populating your
        // native ad view with this native ad. The SDK will populate the adView's MediaView
        // with the media content from this native ad.
        adView.setNativeAd(nativeAd)
        // Get the video controller for the ad. One will always be provided, even if the ad doesn't
        // have a video asset.
        val vc = nativeAd.videoController
        // Updates the UI to say whether or not this ad has a video asset.
        /* if (vc.hasVideoContent())
        {
            videoStatus.setText(String.format(
                Locale.getDefault(),
                "Video status: Ad contains a %.2f:1 video asset.",
                vc.getAspectRatio()))
            // Create a new VideoLifecycleCallbacks object and pass it to the VideoController. The
            // VideoController will call methods on this object when events occur in the video
            // lifecycle.
            vc.setVideoLifecycleCallbacks(object: VideoController.VideoLifecycleCallbacks() {
                override fun onVideoEnd() {
                    // Publishers should allow native ads to complete video playback before
                    // refreshing or replacing them with another ad in the same UI location.
                    refresh.setEnabled(true)
                    videoStatus.setText("Video status: Video playback has ended.")
                    super.onVideoEnd()
                }
            })
        }
        else
        {
            videoStatus.setText("Video status: Ad does not contain a video asset.")
            refresh.setEnabled(true)
        }*/
    }

    private fun loadAdmobNativeAd() {

        val builder = AdLoader.Builder(this, getString(R.string.nativeadmob))

        builder.forUnifiedNativeAd { unifiedNativeAd ->
            // OnUnifiedNativeAdLoadedListener implementation.
            // You must call destroy on old ads when you are done with them,
            // otherwise you will have a memory leak.
            if (nativeAdAdmob != null) {
                nativeAdAdmob!!.destroy()
            }
            nativeAdAdmob = unifiedNativeAd
            val frameLayout = admobNativeView
            val adView = layoutInflater
                .inflate(R.layout.admob_native_loading, null) as UnifiedNativeAdView
            populateUnifiedNativeAdView(unifiedNativeAd, adView)
            frameLayout.removeAllViews()
            frameLayout.addView(adView)
        }
        val adLoader = builder.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(errorCode: Int) {

                //                binding.splashicon.setVisibility(View.VISIBLE);
                admobNativeView.setVisibility(View.GONE)
                native_ad_container.setVisibility(View.GONE)
                ads.visibility=View.GONE


            }


            override fun onAdLoaded() {
                super.onAdLoaded()

                ads.visibility=View.VISIBLE
                admobNativeView.visibility=View.VISIBLE
                native_ad_container.setVisibility(View.GONE)

            }
        }).build()





        adLoader.loadAd(AdRequest.Builder().build())


    }


    fun ApiChanger() {
        fbRemoteConfig = FirebaseRemoteConfig.getInstance()
        fbRemoteConfig!!.setDefaults(R.xml.voice_apis)
        fbRemoteConfig!!.setConfigSettings(
            FirebaseRemoteConfigSettings.Builder()
                .setDeveloperModeEnabled(true)
                .build()
        )
        fbRemoteConfig!!.fetch(0)
            .addOnCompleteListener(this, object : OnCompleteListener<Void?> {


                override fun onComplete(p0: Task<Void?>) {


                    if (p0.isSuccessful) { //                fbRemoteConfig.activateFetched()
                        FirebaseRemoteConfig.getInstance().activateFetched()
                        fbRemoteConfig!!.activateFetched()
                        editor!!.putString(
                            "fbnativesplash",
                            fbRemoteConfig!!.getString("Facebook_Native_Downloader_Splash")
                        ).commit()
                        editor!!.putString(
                            "nativeprioritysplash",
                            fbRemoteConfig!!.getString("Native_Priority_Downloader_Splash")
                        )
                        editor!!.putString(
                            "fbnative",
                            fbRemoteConfig!!.getString("Facebook_Native_Downloader")
                        )
                            .commit()
                    } else {
                        editor!!.putString(
                            "fbnativesplash",
                            resources.getString(R.string.official_facebook_native_splash)
                        ).commit()
                        editor!!.putString(
                            "fbnative",
                            resources.getString(R.string.official_facebook_native_id)
                        ).commit()
                        editor!!.putString(
                            "nativeprioritysplash",
                            "true"
                        ).commit()
                    }
                    if (appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {
                        if (prefs!!.getString("nativeprioritysplash", "true") == "true") {
                            loadNativeAd()
                        } else {
                            loadAdmobNativeAd()
                        }
                    }

                }




            })
    }


}