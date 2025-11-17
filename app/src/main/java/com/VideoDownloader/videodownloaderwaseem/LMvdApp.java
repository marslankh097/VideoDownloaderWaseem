

package com.VideoDownloader.videodownloaderwaseem;

import android.app.Application;
import android.content.Context;
import android.content.Intent;

import androidx.multidex.MultiDex;


public class LMvdApp extends Application {
    private static LMvdApp instance;
    private Intent downloadService;
//    private LMvdActivity.OnBackPressedListener onBackPressedListener;


    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);

        MultiDex.install(this);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        downloadService = new Intent(getApplicationContext(), DownloadManager.class);
    }

    public Intent getDownloadService() {

        return downloadService;
    }

    public static LMvdApp getInstance() {
        return instance;
    }

}
