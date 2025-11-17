package com.VideoDownloader

import android.app.Activity
import android.os.Bundle
import com.VideoDownloader.videodownloaderwaseem.R

import kotlinx.android.synthetic.main.privacy.*

class PrivacyPolicy :Activity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.privacy)


        Webview.loadUrl(("file:///android_asset/"+"privacy_policy.html"))
    }
}