package com.VideoDownloader.pushnotification.service

import android.util.Log
import com.VideoDownloader.pushnotification.BuildConfig
import com.google.firebase.iid.FirebaseInstanceId

import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService


open class VoiceIds : FirebaseMessagingService() {


    override fun onNewToken(p0: String?) {
        super.onNewToken(p0)
        val refreshedToken = p0
        if (BuildConfig.DEBUG) Log.d("Refreshed token: %s", refreshedToken)
        subscribeToTopic()
    }

    companion object {
        private const val RELEASE_TOPIC = "allvideo"
        private const val DEBUG_TOPIC = "allvideo_test"
        fun subscribeToTopic(): Boolean {
            try {

                if (FirebaseInstanceId.getInstance() != null && FirebaseInstanceId.getInstance().id != null && !FirebaseInstanceId.getInstance().id.isEmpty()) {
                    if (BuildConfig.DEBUG)
                        FirebaseMessaging.getInstance().subscribeToTopic(DEBUG_TOPIC)
                    else {
                        FirebaseMessaging.getInstance().subscribeToTopic(RELEASE_TOPIC)
                        FirebaseMessaging.getInstance().unsubscribeFromTopic(DEBUG_TOPIC)
                    }
                    return true
                }

            } catch (e: Exception) {
//                Log.e("FirebaseMessaging", e.toString())
            }
            return false
        }
    }

}
