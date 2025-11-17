package com.VideoDownloader.DailyMotionVideos.MVPDailyMotionVides

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.RelativeLayout
import android.widget.Toast
import com.daimajia.androidanimations.library.Techniques
import com.daimajia.androidanimations.library.YoYo
import com.downloader.PRDownloader
import com.VideoDownloader.videodownloaderwaseem.DailyMotionVideoPlayer
import com.VideoDownloader.videodownloaderwaseem.R
import com.VideoDownloader.videodownloaderwaseem.LMvdApp
import com.VideoDownloader.videodownloaderwaseem.VideoContent
import kotlinx.android.synthetic.main.custom_dialogue_download.*
import kotlinx.android.synthetic.main.play_video.*
import kotlinx.android.synthetic.main.play_video.download
import kotlinx.android.synthetic.main.play_video.loading
import java.lang.Exception
import java.security.KeyManagementException
import java.security.NoSuchAlgorithmException
import java.security.cert.CertificateException
import java.security.cert.X509Certificate
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

class PlayVideo : Activity() {

    lateinit var links: String
    lateinit var names: String
    lateinit var types: String
    lateinit var sizes: String
    lateinit var pages: String
    var chunkeds: Boolean = false
    lateinit var websites: String
    var check = 0


    lateinit var playvieww: DailyMotionVideoPlayer
    var url = ""

    var prefs: SharedPreferences? = null
    var editor: SharedPreferences.Editor? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var int = intent.extras


        setContentView(R.layout.play_video)


        try {


            prefs = getSharedPreferences("downloader", Context.MODE_PRIVATE)
            editor = prefs!!.edit()


            url = int!!.getString("url", "")



            PRDownloader.initialize(getApplicationContext());


            YoYo.with(Techniques.Shake)
                .duration(700)
                .repeat(1000)

                .playOn(findViewById(R.id.download));


//        val config = PRDownloaderConfig.newBuilder()
//            .setReadTimeout(30000)
//            .setConnectTimeout(30000)
//            .build()



            playvieww = player

            playvieww.fullscreen=false



//        playvieww.loadUrl(url)
            playvieww.autoplay = true
            playvieww.loadUrl("https://www.dailymotion.com/embed/video/" + url)

            playvieww.play()

            download.setOnClickListener {


                DownloadDialogue()

            }


            playvieww.setEventListener(object : DailyMotionVideoPlayer.Listener {
                override fun onEvent(event: String?) {

//                    Log.e("event", event)
                }

            })

            playvieww.webViewClient = object : WebViewClient() {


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

                }


                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    super.onPageStarted(view, url, favicon)
                    loading.visibility = View.VISIBLE

                }


                override fun onLoadResource(view: WebView?, url: String?) {

                    super.onLoadResource(view, url)

                    var pagee = view?.url
                    var titlee = view?.title







                    object : VideoContent(this@PlayVideo, url!!, pagee!!, titlee!!) {


                        override fun onVideoFound(
                            size: String?,
                            type: String?,
                            link: String,
                            name: String,
                            page: String,
                            chunked: Boolean,
                            website: String?
                        ) {


                            if (check == 0) {

                                runOnUiThread {
                                    download.visibility = View.VISIBLE
                                }

                            }

                            check++

                            links = link

                            if (name.length > 150 && name.length>200) {
                                names = name.removeRange(5, 200)+" dailymotion"
                            } else {
                                names = name+" dailymotion"
                            }
                            types = type.toString()
                            sizes = size.toString()
                            pages = page
                            chunkeds = chunked
                            websites = website.toString()
                        }

                        override fun onStartInspectingURL() {
                            disableSSLCertificateChecking()
                        }

                        override fun onFinishedInspectingURL(finishedAll: Boolean) {

                            HttpsURLConnection.setDefaultSSLSocketFactory(HttpsURLConnection.getDefaultSSLSocketFactory())
                        }


                    }.start()


                }
            }
        }
        catch (exc:NegativeArraySizeException)
        {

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


    fun DownloadDialogue() {


        val dialog = Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.setContentView(R.layout.custom_dialogue_download)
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

            var name = ""

                name = names  + "." + types



            dialog.name.setText(name)


            dialog.donee.setOnClickListener {
                DownloadFun()
                dialog.dismiss()


            }

        }
    }


    fun DownloadFun()
    {
        download.visibility = View.GONE


        Toast.makeText(this, "Downloading Started", Toast.LENGTH_LONG).show()

        val downloadService = LMvdApp.getInstance().getDownloadService()

        LMvdApp.getInstance().stopService(downloadService)

        downloadService.putExtra("link", links)
        downloadService.putExtra("name", names)

        downloadService.putExtra("type", types)

        downloadService.putExtra("size", sizes)

        downloadService.putExtra("page", pages)
        downloadService.putExtra("chunked", chunkeds)
        downloadService.putExtra("website", websites)
        LMvdApp.getInstance().startService(downloadService)
    }


}