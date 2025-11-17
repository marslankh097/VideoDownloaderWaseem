package com.VideoDownloader.WebView

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.VideoDownloader.videodownloaderwaseem.DownloadManager
import com.VideoDownloader.videodownloaderwaseem.DownloadNotifier
import com.VideoDownloader.videodownloaderwaseem.DownloadNotifier.ID
import com.VideoDownloader.videodownloaderwaseem.DownloadNotifier.notificationManager

class CancelBroadcast : BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {

        DownloadNotifier.cancel()
//        DownloadManagercancel

//        DownloadManager.stop()




/*
            var downloadService = Intent(
                p0,
                DownloadManager::class.java
            )

            if (VideoUrl.check % 2 == 0) {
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


                ispaused=true

//                DownloadNotifier.NB.addAction(R.drawable.button_background, "Download", pendingIntent)
//                notificationManager.notify(ID,DownloadNotifier.NB.build())
                DownloadManager.stop()

            } else {

//            DownloadManager.contin = true




                downloadService.putExtra("link", VideoUrl.links)

                downloadService.putExtra("name", VideoUrl.names)

                downloadService.putExtra("type", VideoUrl.types)

                downloadService.putExtra("size", VideoUrl.sizes)

                downloadService.putExtra("page", VideoUrl.pages)

                downloadService.putExtra("chunked", VideoUrl.chunkeds)

                downloadService.putExtra("website", VideoUrl.websites)
//                downloadNotifier.cancel()
                ispaused=false

                LMvdApp.getInstance().startService(downloadService)
//
//            LMvdApp.getInstance().downloadService
            }

            VideoUrl.check++


//        LMvdApp.getInstance().startService(downloadService)*/
        }




}