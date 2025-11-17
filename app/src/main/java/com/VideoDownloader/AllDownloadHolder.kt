package com.VideoDownloader


import android.content.DialogInterface
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.media.MediaMetadataRetriever
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.annotation.NonNull
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.VideoDownloader.videodownloaderwaseem.R
import com.bumptech.glide.Glide
import com.facebook.ads.*
import com.google.android.gms.tasks.Tasks.call
import io.reactivex.Observable
import io.reactivex.Observer
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.annotations.Nullable
import io.reactivex.disposables.Disposable
import io.reactivex.observers.DisposableObserver
import io.reactivex.plugins.RxJavaPlugins.onSubscribe
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.downloadall_item.view.*
import kotlinx.android.synthetic.main.fb_native_main_layout.view.*
import java.io.File
import java.lang.Exception


class AllDownloadHolder(view: View) : RecyclerView.ViewHolder(view) {


//    lateinit var links: String
//    lateinit var names: String
//    lateinit var types: String
//    lateinit var sizes: String
//    lateinit var pages: String
//    var chunkeds: Boolean = false
//
//    lateinit var websites: String


    var nativeAd: NativeAd = ShowDownloadedVideos.nativeAd
    var nativeAdLayout: NativeAdLayout? = null
    var adView: LinearLayout? = null

    var vie = view


    fun VideoData(data: AllDownloadedVideosModel,pos:Int) {


        if(pos==0 || pos==6) {
            nativeAd!!.setAdListener(object : NativeAdListener {
                override fun onAdClicked(p0: Ad?) {

                }

                override fun onMediaDownloaded(p0: Ad?) {

                }

                override fun onError(p0: Ad?, p1: AdError?) {
                    vie.ads.visibility = View.GONE
                }

                override fun onAdLoaded(p0: Ad?) {
                    inflateAd(nativeAd)
                    vie.ads.visibility = View.VISIBLE
                }

                override fun onLoggingImpression(p0: Ad?) {

                }


            })

        }




//        vie.player.autoplay = true
//        vie.player.setImageResource("https://www.dailymotion.com/thumbnail/video/" + data.getId())
//        Glide.with(vie.context).load("https://www.dailymotion.com/thumbnail/video/"+data.getId()).into(vie.player);



      /*  val m = MediaMetadataRetriever()
        m.setDataSource(data.thumnail)
        val bMap:Bitmap = m.getFrameAtTime()*/

        /*Observable.fromCallable {
            val m = MediaMetadataRetriever()
            m.setDataSource(data.thumnail)
            val bMap:Bitmap = m.getFrameAtTime()
            .subscribeOn(Schedulers.io())
        }
*/

       /* Observable.fromCallable {

            val bMap:Bitmap = m.getFrameAtTime()


        }
            .subscribe(() {
            //Use result for something
        })*/



        try {

            val m = MediaMetadataRetriever()
            m.setDataSource(data.thumnail)

            var observable: Observable<Bitmap> = Observable.just(m.getFrameAtTime())

            if(observable!=null) {
                val result = observable.subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe({ result ->
                        Glide.with(vie.context).load(result).into(vie.thumnail);
                    }, { error ->
                        //                error.printStackTrace()
                    }, {
                        //completed
                    })
            }

        }
        catch (Exc:NullPointerException)
        {

        }
        catch (Exc:Exception)
        {

        }





       /* Observable.fromCallable({

            val m = MediaMetadataRetriever()
            m.setDataSource(data.thumnail)
            m.getFrameAtTime()
        })
            .subscribeOn(Schedulers.io())

            .observeOn(AndroidSchedulers.mainThread())
            .subscribe({ result->
//                Glide.with(vie.context).load(result).into(vie.thumnail);
            }



            )*/






       /* bMap.subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(object : DisposableObserver<Bitmap?>() {


                override fun onError(@NonNull e: Throwable) { // Handler errors here
                }

                override fun onComplete() { // All your book objects have been fetched. Done!
                }



                override fun onNext(t: Bitmap) {

                }
            })
*/



      /*  val bMap = ThumbnailUtils.createVideoThumbnail(
            data.thumnail,
            MediaStore.Video.Thumbnails.MINI_KIND
        )*/


        vie.name.text = data.name
        vie.date.text = data.date.toString()

        vie.adp.setOnClickListener {

            vie.context.startActivity(
                Intent(
                    vie.context,
                    PlayDownloadedVideos::class.java
                ).putExtra("uri", data.path + File.separator + data.name)
            )
        }



        vie.adp.setOnLongClickListener {

            val builder1: AlertDialog.Builder = AlertDialog.Builder(vie.context)
            builder1.setMessage("Delete the selected video?")
            builder1.setCancelable(true)

            builder1.setPositiveButton(
                "Yes",
                DialogInterface.OnClickListener { dialog, id ->



                    val fdelete = File(data.path+File.separator+data.name)
                    if (fdelete.exists()) {
                        if (fdelete.delete()) {


                            (vie.context as ShowDownloadedVideos).Refresh()


                            Toast.makeText(
                                vie.context,
                                "Video Deleted Successfully",
                                Toast.LENGTH_LONG
                            ).show()
                        } else {
                            Toast.makeText(
                                vie.context,
                                "Error occured try again",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }





                    dialog.cancel()
                })

            builder1.setNegativeButton(
                "No",
                DialogInterface.OnClickListener { dialog, id ->
                    dialog.cancel()
                })

            val alert11: AlertDialog = builder1.create()
            alert11.show()

            true
        }


    }








    private fun inflateAd(nativeAd: NativeAd) {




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
        val nativeAdTitle = vie.native_ad_title
        val nativeAdMedia = vie.native_ad_media

        val nativeAdBody = vie.native_ad_body
        val sponsoredLabel = vie.native_ad_sponsored_label
        val nativeAdCallToAction = vie.native_ad_call_to_action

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