package com.VideoDownloader

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Environment
import com.VideoDownloader.videodownloaderwaseem.R
import android.util.Log
import android.view.MenuItem
import java.io.File


import android.view.View
import androidx.annotation.NonNull
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.anjlab.android.iab.v3.BillingProcessor
import com.anjlab.android.iab.v3.TransactionDetails
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.NativeAd
import com.facebook.ads.NativeAdListener
import com.google.android.material.navigation.NavigationView
import kotlinx.android.synthetic.main.drawer_layout.*
import kotlinx.android.synthetic.main.drawer_layout_download.*
import kotlinx.android.synthetic.main.drawer_layout_download.drawerLayout
import kotlinx.android.synthetic.main.drawer_layout_download.nav_view


import kotlinx.android.synthetic.main.show_all_videos.*
import java.lang.Exception

import java.util.*
import kotlin.collections.ArrayList


class ShowDownloadedVideos : Activity(), BillingProcessor.IBillingHandler {


    lateinit var videosAdapter: DownloadedAdapter

    lateinit var Video: Pair<Context, ArrayList<AllDownloadedVideosModel>>

    lateinit var VideoList: ArrayList<AllDownloadedVideosModel>

    lateinit var appPurchasesPrefs: AppPurchasesPrefs

    companion object {
        lateinit var nativeAd: NativeAd
    }

    var prefs: SharedPreferences? = null
    var editor: SharedPreferences.Editor? = null





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.drawer_layout_download)


        try {

            prefs = getSharedPreferences("downloader", Context.MODE_PRIVATE)
            editor = prefs!!.edit()
            Downloaded.layoutManager = LinearLayoutManager(
                this@ShowDownloadedVideos,
                LinearLayoutManager.VERTICAL,
                false
            )

            appPurchasesPrefs = AppPurchasesPrefs(this);


            if (appPurchasesPrefs.getItemDetail().equals("") && appPurchasesPrefs.getProductId().equals(
                    ""
                )
            ) {

                loadNativeAd()

            }


            billingHandler =
                BillingProcessor.newBillingProcessor(this, getString(R.string.inapp_purchase), this)
            billingHandler!!.initialize()



            VideoUpdate()



            nav_view.setNavigationItemSelectedListener(object :
                NavigationView.OnNavigationItemSelectedListener {
                override fun onNavigationItemSelected(@NonNull item: MenuItem): Boolean {
                    val id = item.getItemId()
                    when (id) {
                        R.id.share -> Utils.share(
                            this@ShowDownloadedVideos,
                            "Best Video Downloader",
                            "https://play.google.com/store/apps/details?id=" + application.packageName
                        )
                        R.id.privacy -> startActivity(
                            Intent(
                                this@ShowDownloadedVideos,
                                PrivacyPolicy::class.java
                            )
                        )
                        R.id.removeads -> billingHandler!!.purchase(
                            this@ShowDownloadedVideos,
                            getString(R.string.product_id)
                        )
                        R.id.rateus -> Utils.openapp(this@ShowDownloadedVideos)
                        else -> return true
                    }
                    return true
                }
            })
        }
        catch (exc:Exception)
        {

        }



    }


    fun Home(view: View) {
        InterstitalAdsBack().adMobShoeClose(this)
    }


    fun Drawer(view: View) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }


    fun Refresh() {


        VideoList.clear()

        val path =
            Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Video Downloader Videos"
        val directory = File(path)
        val files = directory.listFiles()
        for (i in files) {

            VideoList.add(
                AllDownloadedVideosModel(
                    path,
                    i.getAbsolutePath(),
                    i.name,
                    Date(i.lastModified())
                )
            )


        }

        runOnUiThread {
            // UI code goes here
            videosAdapter.notifyDataSetChanged()
        }

    }

    private fun loadNativeAd() {
        nativeAd = NativeAd(this, prefs?.getString("fbnative", getResources().getString(R.string.official_facebook_native_id)))
        // Request an ad
        nativeAd!!.loadAd()
    }


    override fun onDestroy() {
        super.onDestroy()

        nativeAd.destroy()
    }

    override fun onBackPressed() {


        InterstitalAdsBack().adMobShoeClose(this)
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
        billingHandler!!.purchase(this@ShowDownloadedVideos, getString(R.string.product_id))
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (!billingHandler!!.handleActivityResult(requestCode, resultCode, data)) {
            super.onActivityResult(requestCode, resultCode, data)
        }

    }




    fun VideoUpdate()
    {
        VideoList = ArrayList<AllDownloadedVideosModel>()
        Video = Pair(this@ShowDownloadedVideos, VideoList)

        videosAdapter = DownloadedAdapter(Video)


        Downloaded.adapter = videosAdapter


        /* runOnUiThread {
             // UI code goes here
             videosAdapter.notifyDataSetChanged()
         }
*/


        val path =
            Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Video Downloader Videos"
        Log.d("Files", "Path: $path")
        val directory = File(path)
        val files = directory.listFiles()
        Log.d("Files", "Size: " + files.size)
        for (i in files) {
            Log.d("Files", "FileName:" + i.getName())

            VideoList.add(
                AllDownloadedVideosModel(
                    path,
                    i.getAbsolutePath(),
                    i.name,
                    Date(i.lastModified())
                )
            )


            runOnUiThread {
                // UI code goes here
                videosAdapter.notifyDataSetChanged()
            }


        }
    }
}