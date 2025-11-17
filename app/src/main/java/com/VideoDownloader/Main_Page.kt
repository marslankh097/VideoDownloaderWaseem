package com.VideoDownloader

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.annotation.NonNull
import androidx.core.app.ActivityCompat
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.VideoDownloader.pushnotification.service.VoiceIds
import com.anjlab.android.iab.v3.BillingProcessor
import com.anjlab.android.iab.v3.TransactionDetails
import com.VideoDownloader.DailyMotionVideos.DailyMotionVideos
import com.VideoDownloader.DailyMotionVideos.InterstitalAdsFront
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.DailyMotionAdapter
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.DailyMotionPresenter
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.VideosView
import com.VideoDownloader.DailyMotionVideos.VideoListItems
import com.VideoDownloader.WebView.VideoUrl
import com.VideoDownloader.videodownloaderwaseem.R
import com.facebook.ads.*
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.formats.UnifiedNativeAd
import com.google.android.gms.ads.formats.UnifiedNativeAdView
import com.google.android.material.navigation.NavigationView
import com.google.firebase.FirebaseApp
import com.google.firebase.analytics.FirebaseAnalytics
import kotlinx.android.synthetic.main.admob_native_main.view.*
import kotlinx.android.synthetic.main.custom_dialogue_information.*
import kotlinx.android.synthetic.main.custom_dialogue_marker.*
import kotlinx.android.synthetic.main.drawer_layout.*
import kotlinx.android.synthetic.main.fb_native_main_layout.*
import kotlinx.android.synthetic.main.main_page.*

class Main_Page : Activity(), VideosView, BillingProcessor.IBillingHandler {

    lateinit var videosAdapter: DailyMotionAdapter

    lateinit var Video: Pair<Context, List<VideoListItems>>

    lateinit var VideoList: List<VideoListItems>

    lateinit var appPurchasesPrefs: AppPurchasesPrefs

    private lateinit var firebaseAnalytics: FirebaseAnalytics


    var nativeAd: NativeAd? = null
    var nativeAdLayout: NativeAdLayout? = null
    var adView: LinearLayout? = null


    var prefs: SharedPreferences? = null
    var editor: SharedPreferences.Editor? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        Thread.setDefaultUncaughtExceptionHandler(object : Thread.UncaughtExceptionHandler {
            public override fun uncaughtException(paramThread: Thread, paramThrowable: Throwable) {
                System.exit(0)
            }
        })


        setContentView(R.layout.drawer_layout)


        appPurchasesPrefs = AppPurchasesPrefs(this);


        prefs = getSharedPreferences("downloader", Context.MODE_PRIVATE)
        editor = prefs!!.edit()


        var imp = DaggerComponentDailyMotion.builder().build()

        FirebaseApp.initializeApp(this)


        firebaseAnalytics = FirebaseAnalytics.getInstance(this)


        imp.inject(this)

        billingHandler =
            BillingProcessor.newBillingProcessor(this, getString(R.string.inapp_purchase), this)
        billingHandler!!.initialize()


        VoiceIds.subscribeToTopic()

        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("trending", "6", this as VideosView)


        Video = Pair(this, VideoList)


        isStoragePermissionGranted()

        if (appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals(
                ""
            )
        ) {

            loadNativeAd()
        }



        nav_view.setNavigationItemSelectedListener(object :
            NavigationView.OnNavigationItemSelectedListener {
            override fun onNavigationItemSelected(@NonNull item: MenuItem): Boolean {
                val id = item.getItemId()
                when (id) {
                    R.id.share -> Utils.share(
                        this@Main_Page,
                        "Best Video Downloader",
                        "https://play.google.com/store/apps/details?id=" + application.packageName
                    )
                    R.id.privacy -> startActivity(Intent(this@Main_Page, PrivacyPolicy::class.java))
                    R.id.removeads -> billingHandler!!.purchase(
                        this@Main_Page,
                        getString(R.string.product_id)
                    )
                    R.id.rateus -> Utils.openapp(this@Main_Page)
                    R.id.help -> startActivity(Intent(this@Main_Page, DemoSwipe::class.java))
                    else -> return true
                }
                return true
            }
        })


    }


    override fun VideoData(data: DailyMotionVideos) {


        VideoList = data.VideoListItems!!

        Video = Pair(this, VideoList)

        videosAdapter = DailyMotionAdapter(Video)


//        videosRec.layoutManager = GridLayoutManager(this@Main_Page, 1)

//        videosRec.adapter = videosAdapter

        videosRec.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        videosRec.adapter = videosAdapter



        videosAdapter.notifyDataSetChanged()
    }

    override fun Error() {


    }

    fun All(view: View) {


//        val bundle = Bundle()
    /*    bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "1")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "all_trending")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")*/
//        firebaseAnalytics.logEvent("All");


         var bundle = Bundle();
            bundle.putString("all_Category", "all_catValue");
//            bundle.putLong(FirebaseAnalytics.Param.VALUE, "value");
            firebaseAnalytics.logEvent("all_trending_event", bundle);




        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, ViewAllDailyMotion::class.java)
        )


    }

    fun DailyMotion(view: View) {


        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "2")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "daily_motion")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)


        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, VideoUrl::class.java).putExtra("url", "dailymotion.com")
        )


    }

    fun Facebook(view: View) {


        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "3")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "facebook")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)


        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, VideoUrl::class.java).putExtra("url", "facebook.com")
        )


    }

    fun Instagram(view: View) {


        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "4")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "instagram")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)

        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, VideoUrl::class.java).putExtra("url", "instagram.com")
        )

    }

    fun Twitter(view: View) {


        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "5")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "twitter")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)


        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, VideoUrl::class.java).putExtra("url", "twitter.com")
        )
    }

    fun Vimeo(view: View) {


        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "6")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "vimeo")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)


        InterstitalAdsFront().ShowAdMob(
            this,
            Intent(Main_Page@ this, VideoUrl::class.java).putExtra("url", "vimeo.com/watch")
        )

    }

    fun Download(view: View) {

        val bundle = Bundle()
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "7")
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, "download")
        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)


        startActivity(Intent(this, ShowDownloadedVideos::class.java))
    }

    fun Drawer(view: View) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }


    fun isStoragePermissionGranted(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if ((checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) === PackageManager.PERMISSION_GRANTED)) {
//                Log.v(TAG, "Permission is granted")
                return true
            } else {
//                Log.v(TAG, "Permission is revoked")
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf<String>(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                    1
                )
                return false
            }
        } else { //permission is automatically granted on sdk<23 upon installation
//            Log.v(TAG, "Permission is granted")
            return true
        }
    }


    fun DialogueMaps() {
        val dialog =
            Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.setContentView(R.layout.custom_dialogue_information)
        dialog.window!!.setLayout(
            RelativeLayout.LayoutParams.MATCH_PARENT,
            RelativeLayout.LayoutParams.MATCH_PARENT
        )
        dialog.window!!.setFormat(PixelFormat.TRANSLUCENT)
        dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.show()
        //        AdsClass.loadAdmob(this, "rectangular", dialog.adlayoutdialogue)
        if (dialog.isShowing) {


            BannerAds.loadAdmob(this, "rectangular", dialog.ad)

            dialog.findViewById<View>(R.id.yes)
                .setOnClickListener {


                    Utils.openapp(this@Main_Page)
//                    finish()
                }
            dialog.findViewById<View>(R.id.no)
                .setOnClickListener {
                    dialog.dismiss()
                    finish()
                }
        }
    }


    override fun onBackPressed() {
        DialogueMaps()
    }


    private fun loadNativeAd() {
        nativeAd = NativeAd(this, prefs?.getString("fbnative", getResources().getString(R.string.official_facebook_native_id)))
        nativeAd!!.setAdListener(object : NativeAdListener {
            override fun onMediaDownloaded(ad: Ad) {
                // Native ad finished downloading all assets
//                Log.e(TAG, "Native ad finished downloading all assets.")
            }

            override fun onError(ad: Ad, adError: AdError) {
                // Native ad failed to load
//                Log.e(TAG, "Native ad failed to load: " + adError.getErrorMessage())


                native_ad_container.visibility = View.GONE
                loadAdmobNativeAd()
                admobNativeView.setVisibility(View.VISIBLE)

            }

            override fun onAdLoaded(ad: Ad) {
                // Native ad is loaded and ready to be displayed
//                Log.d(TAG, "Native ad is loaded and ready to be displayed!")
                if (nativeAd == null || nativeAd !== ad) {
                    return
                }
                // Inflate Native Ad into Container
                inflateAd(nativeAd!!)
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
            inflater.inflate(R.layout.fb_native_main_layout, nativeAdLayout, false) as LinearLayout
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
                .inflate(R.layout.admob_native_main, null) as UnifiedNativeAdView
            populateUnifiedNativeAdView(unifiedNativeAd, adView)
            frameLayout.removeAllViews()
            frameLayout.addView(adView)
        }
        val adLoader = builder.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(errorCode: Int) {

                //                binding.splashicon.setVisibility(View.VISIBLE);
                admobNativeView.setVisibility(View.GONE)
                native_ad_container.setVisibility(View.GONE)

            }
        }).build()

        adLoader.loadAd(AdRequest.Builder().build())


    }


    var billingHandler: BillingProcessor? = null


    override fun onBillingInitialized() {

    }

    override fun onPurchaseHistoryRestored() {

    }

    override fun onProductPurchased(productId: String, details: TransactionDetails?) {


        if (details != null) {
            appPurchasesPrefs.setProductId(productId);
            appPurchasesPrefs.setItemDetails(details.toString());
        }

    }

    override fun onBillingError(errorCode: Int, error: Throwable?) {

    }

    fun Purchase(view: View) {
        billingHandler!!.purchase(this@Main_Page, getString(R.string.product_id))
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (!billingHandler!!.handleActivityResult(requestCode, resultCode, data)) {
            super.onActivityResult(requestCode, resultCode, data)
        }

    }

    fun DoneSearch(view: View) {


        if(searchVideo.text.toString().toLowerCase().contains("youtube"))
        {
            Restriction()
        }
        else {


            InterstitalAdsFront().ShowAdMob(
                this,
                Intent(Main_Page@ this, VideoUrl::class.java).putExtra(
                    "url",
                    "google.com/search?q=" + searchVideo.text.toString()
                )
            )
        }


        /*try {
            var browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("http://www.google.com/" + searchVideo.text.toString())
            );
            startActivity(browserIntent)
        } catch (exc: ActivityNotFoundException) {

        }*/
    }







    fun Restriction() {


        val dialog = Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.setContentView(R.layout.custom_dialogue_marker)
        dialog.getWindow()
            ?.setLayout(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
            );
        dialog.getWindow()?.setFormat(PixelFormat.TRANSLUCENT);
        dialog.getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.show()


//        AdsClass.loadAdmob(this, "rectangular", dialog.adlayoutdialogue)

        if (dialog.isShowing) {


            dialog.donee.setOnClickListener {

                dialog.dismiss()


            }

        }
    }




}