package com.VideoDownloader

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.annotation.NonNull
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.VideoDownloader.DailyMotionVideos.DailyMotionVideos
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.DailyMotionAdapterTrending
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.DailyMotionPresenter
import com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides.VideosView
import com.VideoDownloader.DailyMotionVideos.VideoListItems
import com.VideoDownloader.videodownloaderwaseem.R
import com.anjlab.android.iab.v3.BillingProcessor
import com.anjlab.android.iab.v3.TransactionDetails
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.NativeAd
import com.facebook.ads.NativeAdListener
import com.google.android.material.navigation.NavigationView
import kotlinx.android.synthetic.main.drawer_layout.*
import kotlinx.android.synthetic.main.drawer_layout.drawerLayout
import kotlinx.android.synthetic.main.drawer_layout.nav_view
import kotlinx.android.synthetic.main.drawer_layout_alltrending.*
import kotlinx.android.synthetic.main.main_page.*


class ViewAllDailyMotion : Activity(), VideosView , BillingProcessor.IBillingHandler{

    lateinit var videosAdapter: DailyMotionAdapterTrending

    lateinit var Video: Pair<Context, List<VideoListItems>>

    lateinit var VideoList: List<VideoListItems>


    companion object
    {
        lateinit var nativeAd:NativeAd
    }
    lateinit var appPurchasesPrefs: AppPurchasesPrefs

    var prefs: SharedPreferences? = null
    var editor: SharedPreferences.Editor? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.drawer_layout_alltrending)


        prefs = getSharedPreferences("downloader", Context.MODE_PRIVATE)
        editor = prefs!!.edit()

        appPurchasesPrefs = AppPurchasesPrefs(this);

        billingHandler = BillingProcessor.newBillingProcessor(this, getString(R.string.inapp_purchase), this)
        billingHandler!!.initialize()



        nav_view.setNavigationItemSelectedListener(object: NavigationView.OnNavigationItemSelectedListener {
            override fun onNavigationItemSelected(@NonNull item: MenuItem):Boolean {
                val id = item.getItemId()
                when (id) {
                    R.id.share -> Utils.share(this@ViewAllDailyMotion,"Best Video Downloader","https://play.google.com/store/apps/details?id="+application.packageName)
                    R.id.privacy -> startActivity(Intent(this@ViewAllDailyMotion,PrivacyPolicy::class.java))
                    R.id.removeads ->  billingHandler!!.purchase(this@ViewAllDailyMotion, getString(R.string.product_id))
                    R.id.rateus -> Utils.openapp(this@ViewAllDailyMotion)
                    else -> return true
                }
                return true
            }
        })


if(appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals("")) {

    loadNativeAd()
}


        var imp = DaggerComponentDailyMotion.builder().build()

        imp.inject(this)



        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("trending", "100", this as VideosView)


        Video = Pair(this, VideoList)

    }


    override fun VideoData(data: DailyMotionVideos) {


        VideoList = data.VideoListItems!!

        Video = Pair(this, VideoList)

        videosAdapter = DailyMotionAdapterTrending(Video)



        videosRec.layoutManager = GridLayoutManager(this, 2)





            (videosRec.layoutManager as GridLayoutManager).spanSizeLookup =
                object : GridLayoutManager.SpanSizeLookup() {
                    override fun getSpanSize(position: Int): Int {
                        when (position) {
                            2 -> return 2
                            3 -> return 1
                            7 -> return 2


                            else -> return 1
                        }
                    }
                }


        videosRec.adapter = videosAdapter



        videosAdapter.notifyDataSetChanged()
    }

    override fun Error() {


    }

    fun All(view: View) {
        startActivity(Intent(Main_Page@ this, ViewAllDailyMotion::class.java))
    }

    fun Action(view: View) {
        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("action", "100", this as VideosView)


//        Video=Pair(this,VideoList)
    }

    fun Music(view: View) {
        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("music", "100", this as VideosView)


//        Video = Pair(this, VideoList)
    }

    fun Sport(view: View) {
        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("sport", "100", this as VideosView)


//        Video=Pair(this,VideoList)
    }

    fun Drama(view: View) {
        VideoList = ArrayList<VideoListItems>()


        DailyMotionPresenter().CallModel("drama", "100", this as VideosView)


//        Video=Pair(this,VideoList)
    }

    fun Home(view: View) {
        finish()
    }

    fun Download(view: View) {
        finish()

        startActivity(Intent(this, ShowDownloadedVideos::class.java))
    }


    fun Drawer(view: View)
    {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }




      private fun loadNativeAd() {
      nativeAd = NativeAd(this,  prefs?.getString("fbnative", getResources().getString(R.string.official_facebook_native_id)))
      nativeAd!!.setAdListener(object : NativeAdListener {
          override fun onMediaDownloaded(ad: Ad) {
              // Native ad finished downloading all assets
//                Log.e(TAG, "Native ad finished downloading all assets.")
          }

          override fun onError(ad: Ad, adError: AdError) {
              // Native ad failed to load
//                Log.e(TAG, "Native ad failed to load: " + adError.getErrorMessage())




          }

          override fun onAdLoaded(ad: Ad) {
              // Native ad is loaded and ready to be displayed
//                Log.d(TAG, "Native ad is loaded and ready to be displayed!")
              if (nativeAd == null || nativeAd !== ad) {
                  return
              }
              // Inflate Native Ad into Container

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

    override fun onDestroy() {
        super.onDestroy()

        nativeAd.destroy()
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

    fun Purchase(view: View)
    {
        billingHandler!!.purchase(this@ViewAllDailyMotion, getString(R.string.product_id))
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (!billingHandler!!.handleActivityResult(requestCode, resultCode, data)) {
            super.onActivityResult(requestCode, resultCode, data)
        }

    }
}