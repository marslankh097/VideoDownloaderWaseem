package com.VideoDownloader.WebView

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.app.Activity
import android.app.Dialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.webkit.*
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.annotation.NonNull
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.GravityCompat
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.VideoDownloader.AppPurchasesPrefs
import com.VideoDownloader.PrivacyPolicy
import com.VideoDownloader.ShowDownloadedVideos
import com.VideoDownloader.Utils
import com.VideoDownloader.videodownloaderwaseem.DownloadManager
import com.VideoDownloader.videodownloaderwaseem.LMvdApp
import com.VideoDownloader.videodownloaderwaseem.R
import com.VideoDownloader.videodownloaderwaseem.VideoContent
import com.anjlab.android.iab.v3.BillingProcessor
import com.anjlab.android.iab.v3.TransactionDetails
import com.daimajia.androidanimations.library.Techniques
import com.daimajia.androidanimations.library.YoYo
import com.downloader.*
import com.facebook.ads.*
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.material.navigation.NavigationView
import com.google.firebase.analytics.FirebaseAnalytics
import kotlinx.android.synthetic.main.custom_dialogue_download.*
import kotlinx.android.synthetic.main.custom_dialogue_marker.donee
import kotlinx.android.synthetic.main.drawer_layout.*
import kotlinx.android.synthetic.main.fb_native_dialogue_layout.*
import kotlinx.android.synthetic.main.webview.*
import java.io.File
import java.security.KeyManagementException
import java.security.NoSuchAlgorithmException
import java.security.cert.CertificateException
import java.security.cert.X509Certificate
import java.util.*
import javax.net.ssl.*
import kotlin.Error


class VideoUrl : Activity(), SwipeRefreshLayout.OnRefreshListener,
    BillingProcessor.IBillingHandler {

    companion object {
         var links: String=""
         var names: String=""
         var types: String=""
        var sizes: String=""
        var pages: String=""
        var check = 0
        var chunkeds: Boolean = false
        var websites: String=""
    }


    lateinit var url: String

    var namee = "lol"
    var oldurl: String = ""
    var isdownloading = false
    var downloadtype = ""
    lateinit var animm: YoYo.YoYoString

    lateinit var appPurchasesPrefs: AppPurchasesPrefs
    private lateinit var firebaseAnalytics: FirebaseAnalytics

    var nativeAd: NativeAd? = null
    var nativeAdLayout: NativeAdLayout? = null
    var adView: ConstraintLayout? = null
    lateinit var dialog: Dialog


    var currenttime = System.currentTimeMillis()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        Thread.setDefaultUncaughtExceptionHandler(object : Thread.UncaughtExceptionHandler {
            public override fun uncaughtException(paramThread: Thread, paramThrowable: Throwable) {
                System.exit(0)
            }
        })


        var config = PRDownloaderConfig.newBuilder()
            .setReadTimeout(30_000)
            .setConnectTimeout(30_000)
            .build();
        PRDownloader.initialize(getApplicationContext(), config);


        var int = intent

        setContentView(R.layout.drawer_layout_webview)

        try {

            firebaseAnalytics = FirebaseAnalytics.getInstance(this)

            appPurchasesPrefs = AppPurchasesPrefs(this);


            billingHandler =
                BillingProcessor.newBillingProcessor(this, getString(R.string.inapp_purchase), this)
            billingHandler!!.initialize()

            playerr.settings.setJavaScriptEnabled(false);
            playerr.settings.setAppCacheEnabled(true);
            playerr.settings.setBuiltInZoomControls(true);
            playerr.settings.setSaveFormData(true);
            playerr.settings.setPluginState(WebSettings.PluginState.ON);
            /*  playerr.settings.setJavaScriptCanOpenWindowsAutomatically(true);
        playerr.settings.setMediaPlaybackRequiresUserGesture(false);*/
            playerr.setLayerType(View.LAYER_TYPE_HARDWARE, null);

            playerr.settings.setDomStorageEnabled(true);


            nav_view.setNavigationItemSelectedListener(object :
                NavigationView.OnNavigationItemSelectedListener {
                override fun onNavigationItemSelected(@NonNull item: MenuItem): Boolean {
                    val id = item.getItemId()
                    when (id) {
                        R.id.share -> Utils.share(
                            this@VideoUrl,
                            "Best Video Downloader",
                            "https://play.google.com/store/apps/details?id=" + application.packageName
                        )
                        R.id.privacy -> startActivity(
                            Intent(
                                this@VideoUrl,
                                PrivacyPolicy::class.java
                            )
                        )
                        R.id.removeads -> billingHandler!!.purchase(
                            this@VideoUrl,
                            getString(R.string.product_id)
                        )
                        R.id.rateus -> Utils.openapp(this@VideoUrl)
                        else -> return true
                    }
                    return true
                }
            })


//


            playerr.settings.setMediaPlaybackRequiresUserGesture(true);


            /* var anim:YoYo.YoYoString =YoYo.with(Techniques.Shake)
                 .duration(700)
                 .repeat(YoYo.INFINITE)
                 .playOn(findViewById(R.id.download));*/



            if (int.getStringExtra("url").contains("vimeo")) {
                downloadtype = "viemo_downloadbtn"
            } else if (int.getStringExtra("url").contains("facebook")) {
                downloadtype = "facebook_downloadbtn"
            } else if (int.getStringExtra("url").contains("dailymotion")) {
                downloadtype = "dailymotion_downloadbtn"
            } else if (int.getStringExtra("url").contains("instagram")) {
                downloadtype = "instagram_downloadbtn"
            } else if (int.getStringExtra("url").contains("twitter")) {
                downloadtype = "twitter_downloadbtn"
            } else {
                downloadtype = "download_btn"
            }


            if (int.getStringExtra("url").contains("vimeo")) {
                playerr.loadUrl("https://" + int.getStringExtra("url").toString() + "")
            }
            else
            {
                playerr.loadUrl("https://" + int.getStringExtra("url").toString())
            }




            /* }
             else
             {
                 Toast.makeText(this,"The doesnot support youtube video download..",Toast.LENGTH_LONG).show()
             }*/
//{


            playerr.settings.javaScriptEnabled = true

//}


            pullToRefresh.setOnRefreshListener(this);

            pullToRefresh.setOnRefreshListener(
                {
                    playerr.loadUrl("https://www." + int.getStringExtra("url").toString())
                }
            )


            url = playerr.url





            download.setOnClickListener {


                if (!(((pages).toLowerCase().contains("youtube")) || ((websites).toLowerCase().contains(
                        "youtube"
                    )))
                ) {
                    DownloadDialogue()

                } else {
                    DialogueMaps()
                }


//                DownloadFun()


            }

            playerr.webViewClient = object : WebViewClient() {


                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: WebResourceError?
                ) {
                    super.onReceivedError(view, request, error)
                    loading.visibility = View.GONE

//                Toast.makeText(this@VideoUrl,"Error while loading page",Toast.LENGTH_LONG).show()
//                Log.e("lolerror", error.toString())
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)

                    loading.visibility = View.GONE
                    loading.cancelAnimation()


                    pullToRefresh.isRefreshing = false

                }

                override fun doUpdateVisitedHistory(
                    view: WebView?,
                    url: String?,
                    isReload: Boolean
                ) {


                 /*   if(url?.toLowerCase()?.contains("youtube")!!)
                    {

                    }*/

                    super.doUpdateVisitedHistory(view, url, isReload)
                }


                 @SuppressWarnings("deprecation")
                 @Override
                 override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {


                     if ((url).toLowerCase().contains("youtube")) {

                         loading.visibility = View.GONE

                         download.visibility = View.GONE


                         DialogueMaps()

                         return false

                     }

                     return true
                 }


                 @TargetApi(Build.VERSION_CODES.N)
                 override fun shouldOverrideUrlLoading(
                     view: WebView?,
                     request: WebResourceRequest?
                 ): Boolean {


                     if ((request?.url.toString()).toLowerCase().contains("youtube")) {

                         loading.visibility = View.GONE

                         download.visibility = View.GONE


                         DialogueMaps()

                         return true

                     }


                     return false


                 }


                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    super.onPageStarted(view, url, favicon)



                    loading.visibility = View.VISIBLE

                    download.visibility = View.INVISIBLE


                }

                override fun onRenderProcessGone(
                    view: WebView?,
                    detail: RenderProcessGoneDetail?
                ): Boolean {
                    return super.onRenderProcessGone(view, detail)

//                    download.visibility = View.INVISIBLE


                }


                override fun onLoadResource(view: WebView?, url: String?) {

                    super.onLoadResource(view, url)

                    var pagee = view?.url
                    var titlee = view?.title







                    object : VideoContent(this@VideoUrl, url!!, pagee!!, titlee!!) {


                        override fun onVideoFound(
                            size: String?,
                            type: String?,
                            link: String,
                            name: String,
                            page: String,
                            chunked: Boolean,
                            website: String?
                        ) {


//                            Log.e("qualityis", link)


                            if (link!!.contains("mp4") || link.contains("video")) {

                                links = link
                                if ((pagee)!!.contains("twitter")) {
                                    names = "twitter"
                                    namee = name
                                } else {
                                    names = name
                                    namee = name
                                }
                                types = type.toString()
                                sizes = size.toString()
                                pages = page
                                chunkeds = chunked
                                websites = website.toString()


//                                Log.e("loltype",types)


                                if (!(((pagee).toLowerCase().contains("youtube")) || ((pages).toLowerCase().contains(
                                        "youtube"
                                    )))
                                ) {

                                    runOnUiThread {
                                        download.visibility = View.VISIBLE



                                        animm = YoYo.with(Techniques.Shake)
                                            .duration(700)
                                            .repeat(1000)
                                            .playOn(findViewById(R.id.download));


                                    }
                                } else {
                                    runOnUiThread {
                                        download.visibility = View.VISIBLE


                                        if (::animm.isInitialized) {
                                            animm.stop()
                                        }


                                    }
                                }
                                oldurl = links
                            }

                        }


                        override fun onStartInspectingURL() {
                            disableSSLCertificateChecking()
                        }

                        override fun onFinishedInspectingURL(finishedAll: Boolean) {

                            HttpsURLConnection.setDefaultSSLSocketFactory(HttpsURLConnection.getDefaultSSLSocketFactory())
                        }


                    }.start()
                    /*} else {

                        runOnUiThread {
                            download.visibility = View.GONE

                        }
                        Toast.makeText(
                            this@VideoUrl,
                            "App doesnot allow to play or download youtube videos.",
                            Toast.LENGTH_LONG
                        ).show()
                    }*/


                }
            }
        } catch (exc: IllegalStateException) {

        } catch (ex: Exception) {

        }


    }


    fun disableSSLCertificateChecking() {
        val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
            override fun getAcceptedIssuers(): Array<X509Certificate>? {
                return null
            }

            @SuppressLint("TrustAllX509TrustManager")
            @Throws(CertificateException::class)
            override fun checkClientTrusted(arg0: Array<X509Certificate>, arg1: String) {
                // Not implemented
            }

            @SuppressLint("TrustAllX509TrustManager")
            @Throws(CertificateException::class)
            override fun checkServerTrusted(arg0: Array<X509Certificate>, arg1: String) {
                // Not implemented
            }
        })

        try {
            val sc = SSLContext.getInstance("TLS")

            sc.init(null, trustAllCerts, java.security.SecureRandom())

            HttpsURLConnection.setDefaultSSLSocketFactory(sc.socketFactory)

            // Create all-trusting host name verifier
            val allHostsValid = HostnameVerifier { hostname, session -> true }

            // Install the all-trusting host verifier
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid)
        } catch (e: KeyManagementException) {
            e.printStackTrace()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
        }

    }


    fun Home(view: View) {
        finish()
    }

    fun All(view: View) {
        startActivity(Intent(Main_Page@ this, ShowDownloadedVideos::class.java))

        finish()
    }


    fun Drawer(view: View) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    override fun onRefresh() {
        pullToRefresh.isRefreshing = false
    }

    override fun onStop() {
        super.onStop()

        playerr.onPause()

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
        billingHandler!!.purchase(this@VideoUrl, getString(R.string.product_id))
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (!billingHandler!!.handleActivityResult(requestCode, resultCode, data)) {
            super.onActivityResult(requestCode, resultCode, data)
        }

    }

    override fun onResume() {
        super.onResume()

        playerr.onResume()
    }


    fun DialogueMaps() {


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


    fun DownloadDialogue() {


        dialog = Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.setContentView(R.layout.custom_dialogue_download)
        dialog.getWindow()
            ?.setLayout(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
            );
        dialog.getWindow()?.setFormat(PixelFormat.TRANSLUCENT);
        dialog.getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT));
        dialog.show()

        if (names.toLowerCase().contains("vimeo")) {
            dialog.id1.visibility = View.VISIBLE
            dialog.id2.visibility = View.VISIBLE
            dialog.id3.visibility = View.VISIBLE
            dialog.id4.visibility = View.VISIBLE
        } else {

        }

//        AdsClass.loadAdmob(this, "rectangular", dialog.adlayoutdialogue)

        if (dialog.isShowing) {

            if (names.toLowerCase().contains("vimeo")) {

                dialog.donee.visibility = View.GONE
            }


            /* Create an Intent that will start the Menu-Activity. */
            loadNativeAd()

            dialog.b1.setOnClickListener {
                DownloadFun()
            }
            dialog.b2.setOnClickListener {
                DownloadFun()
            }
            dialog.b3.setOnClickListener {
                DownloadFun()
            }
            dialog.b4.setOnClickListener {
                DownloadFun()
            }


            var name = ""

            if (names.contains("Dailymotion") || names.contains(
                    "Vimeo"
                )
            ) {
                name = names + "." + types
            } else {
                name = names + currenttime + "." + types
            }



            if (sizes.equals("null")) {

            } else {
                var size = ((sizes.toLong() / 1024.0) / 1024.0)
                dialog.size.setText(String.format("%.1f", size) + "MB")
            }


            dialog.name.setText(name)


            dialog.donee.setOnClickListener {
                DownloadFun()
                dialog.dismiss()


            }

        }
    }


    fun DownloadFun() {
        if (!(((pages).toLowerCase().contains("youtube")) || ((websites).toLowerCase().contains(
                "youtube"
            )))
        ) {


            val bundle = Bundle()
            bundle.putString(FirebaseAnalytics.Param.ITEM_ID, "5")
            bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, downloadtype)
            bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Name")
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT, bundle)




            Toast.makeText(this, "Download Started...", Toast.LENGTH_LONG).show()

            val downloadService = LMvdApp.getInstance().getDownloadService()

//            val downloadService =  Intent(
//                applicationContext,
//                DownloadManager::class.java
//            )


            downloadService.putExtra("link", links)

            downloadService.putExtra("name", names)

            downloadService.putExtra("type", types)

            downloadService.putExtra("size", sizes)

            downloadService.putExtra("page", pages)

            downloadService.putExtra("chunked", chunkeds)

            downloadService.putExtra("website", websites)

            LMvdApp.getInstance().startService(downloadService)

//            Log.e("motalpc",names+"      download")


//            LMvdApp.getInstance().startService(downloadService)


//            download(url)


//            download(url,names+"."+types)


        } else {

            /*runOnUiThread {
                download.visibility = View.GONE

            }*/


//            DownloadManager.stop;


            DialogueMaps()

            /* Toast.makeText(
                 this@VideoUrl,
                 "App doesnot allow to play or download youtube videos.",
                 Toast.LENGTH_LONG
             ).show()*/
        }
    }


    private fun loadNativeAd() {

        nativeAd = NativeAd(VideoUrl@ this, getString(R.string.official_facebook_native_id))
        nativeAd!!.setAdListener(object : NativeAdListener {
            override fun onMediaDownloaded(ad: Ad) {
                // Native ad finished downloading all assets
//                Log.e(TAG, "Native ad finished downloading all assets.")
            }

            override fun onError(ad: Ad, adError: AdError) {
                // Native ad failed to load
//                Log.e("nativeaderror", "Native ad failed to load: " + adError.getErrorMessage())


                dialog.native_ad_container.visibility = View.GONE

//                admobNativeView.setVisibility(View.VISIBLE)

            }

            override fun onAdLoaded(ad: Ad) {
                // Native ad is loaded and ready to be displayed
//                Log.d(TAG, "Native ad is loaded and ready to be displayed!")


//                Log.e("nativeaderror", "Native ad failed to load: " + "showing")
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
            inflater.inflate(
                R.layout.fb_native_dialogue_layout,
                nativeAdLayout,
                false
            ) as ConstraintLayout
        dialog.native_ad_container.addView(adView)
        // Add the AdOptionsView
        val adChoicesContainer = dialog.ad_choices_container
        val adOptionsView = AdOptionsView(this, nativeAd, nativeAdLayout)
        adOptionsView.setIconColor(Color.parseColor("#016BE7"))
        adChoicesContainer.removeAllViews()
        adChoicesContainer.addView(adOptionsView, 0)
        // Create native UI using the ad metadata.
        val nativeAdIcon = dialog.native_ad_icon
        val nativeAdTitle = dialog.native_ad_title


        val nativeAdBody = dialog.native_ad_body
        val sponsoredLabel = dialog.native_ad_sponsored_label
        val nativeAdCallToAction = dialog.native_ad_call_to_action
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
//        clickableViews.add(nativeAdMedia)
        // Register the Title and CTA button to listen for clicks.
        nativeAd.registerViewForInteraction(
            adView,
            nativeAdIcon,
            clickableViews
        )
    }

    fun download(url: String, name: String) {
        val path =
            Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Video Downloader Videos"

        var downloadId = PRDownloader.download(url, path, name)
            .build()
            .setOnStartOrResumeListener(object : OnStartOrResumeListener {
                override fun onStartOrResume() {
//                    Log.e("progressis ", "Started")
                }


            })
            .setOnPauseListener(object : OnPauseListener {
                override fun onPause() {

                }

            })
            .setOnCancelListener(object : OnCancelListener {
                override fun onCancel() {

                }

            })
            .setOnProgressListener(object : OnProgressListener {

                override fun onProgress(progress: Progress) {

//                    Log.e("progressis ", progress.toString())

                }
            })
            .start(object : OnDownloadListener {
                override fun onDownloadComplete() {

                }


                override fun onError(error: com.downloader.Error?) {

                }


            })


    }


    fun Stop() {

        var downloadService = Intent(
            applicationContext,
            DownloadManager::class.java
        )

        if (check % 2 == 0) {
//            val downloadService = LMvdApp.getInstance().getDownloadService()
//            stopService(downloadService)

//            DownloadManager.contin = false


//            downloadService.putExtra("link", links)
//
//            downloadService.putExtra("name", names)
//
//            downloadService.putExtra("type", types)
//
//            downloadService.putExtra("size", sizes)
//
//            downloadService.putExtra("page", pages)
//
//            downloadService.putExtra("chunked", chunkeds)
//
//            downloadService.putExtra("website", websites)
//
//            LMvdApp.getInstance().stopService(downloadService)

            DownloadManager.stop()

        } else {

//            DownloadManager.contin = true


            downloadService.putExtra("link", links)

            downloadService.putExtra("name", names)

            downloadService.putExtra("type", types)

            downloadService.putExtra("size", sizes)

            downloadService.putExtra("page", pages)

            downloadService.putExtra("chunked", chunkeds)

            downloadService.putExtra("website", websites)

            LMvdApp.getInstance().startService(downloadService)
//
//            LMvdApp.getInstance().downloadService
        }

        check++


//        LMvdApp.getInstance().startService(downloadService)
    }


}