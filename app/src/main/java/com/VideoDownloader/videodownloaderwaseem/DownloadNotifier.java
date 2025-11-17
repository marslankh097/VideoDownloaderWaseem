
package com.VideoDownloader.videodownloaderwaseem;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.text.format.Formatter;
import android.util.Log;

import com.VideoDownloader.WebView.CancelBroadcast;
import com.VideoDownloader.WebView.PlayPauseBroadcast;

import java.io.File;
import java.util.Date;


public class DownloadNotifier {
    public static final int ID = (int) ((new Date().getTime() / 1000L) % Integer.MAX_VALUE);
    private Intent downloadServiceIntent;
    public static Handler handler;
    public static NotificationManager notificationManager;
    public static DownloadingRunnable downloadingRunnable;

    public static Notification.Builder NB;

    public static boolean ispaused=false;

//    String sizeString="0";

    private class DownloadingRunnable implements Runnable {
        @Override
        public void run() {

//            final String downloadFolder = DownloadManager.getDownloadFolder();

            String filename = "";


            if (downloadServiceIntent.getStringExtra("name").contains("dailymotion") || downloadServiceIntent.getStringExtra("name").contains("Vimeo")) {
                filename = downloadServiceIntent.getStringExtra("name") + "." +
                        downloadServiceIntent.getStringExtra("type");
            } else {


                filename = downloadServiceIntent.getStringExtra("name") + DownloadManager.currenttime + "." +
                        downloadServiceIntent.getStringExtra("type");
            }


//           sizeString= downloadServiceIntent.getStringExtra("size");



            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NB = new Notification.Builder(LMvdApp.getInstance().getApplicationContext(), "download_01").setSound(null, null)
                        .setStyle(new Notification.BigTextStyle())
                        .setPriority(Notification.PRIORITY_MAX)
                        .setWhen(0);
            } else {
//                NB = new Notification.Builder(LMvdApp.getInstance().getApplicationContext());
                NB = new Notification.Builder(LMvdApp.getInstance().getApplicationContext())
                        .setSound(null)
                        .setPriority(Notification.PRIORITY_MAX)
                        .setWhen(0);
            }

            if(!ispaused) {

                NB.setContentTitle("Downloading " + filename)
                        .setSmallIcon(R.drawable.noti_icon)
                        .setLargeIcon(BitmapFactory.decodeResource(LMvdApp.getInstance()
                                .getApplicationContext().getResources(), R.drawable.noti_icon))
                        .addAction(R.drawable.button_background, "Pause", pendingIntent)
                .addAction(R.drawable.button_background, "Cancel",pendingIntent2);
            }
            else
            {
                NB.setContentTitle("Downloading " + filename)
                        .setSmallIcon(R.drawable.noti_icon)
                        .setLargeIcon(BitmapFactory.decodeResource(LMvdApp.getInstance()
                                .getApplicationContext().getResources(), R.drawable.noti_icon))
                        .addAction(R.drawable.button_background, "Download", pendingIntent)
                        .addAction(R.drawable.button_background, "Cancel",pendingIntent2);
            }



//                    .setOngoing(true)
            ;
            if (downloadServiceIntent.getBooleanExtra("chunked", false)) {

                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Video Downloader Videos", filename);


                String downloaded;
                if (file.exists()) {

                    downloaded = android.text.format.Formatter.formatFileSize(LMvdApp
                            .getInstance().getApplicationContext(), file.length());
                } else {
                    downloaded = "0KB";
                }

//                Log.e("motalpc", filename);

                if(!ispaused) {


                    NB.setProgress(100, 0, true)
                            .setContentText(downloaded);
                    notificationManager.notify(ID, NB.build());
                    handler.postDelayed(this, 1000);

                }
                else
                {
                    NB.setProgress(100, 0, false)
                            .setContentText(downloaded);

                    try {
                        notificationManager.notify(ID, NB.build());
                    }
                    catch ( IllegalArgumentException exc)
                    {

                    }
                    handler.postDelayed(this, 1000);
                }



            } else {


                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Video Downloader Videos", filename);


                Log.e("motalpc", file.getAbsolutePath());
                String sizeString = downloadServiceIntent.getStringExtra("size");

                int progress = (int) Math.ceil(((double) file.length() / (double) Long.parseLong
                        (sizeString)) * 100);
                progress = progress >= 100 ? 100 : progress;

//                Log.e("lolsizeid",progress+"");


                String downloaded = android.text.format.Formatter.formatFileSize(LMvdApp
                        .getInstance().getApplicationContext(), file.length());

                String total = android.text.format.Formatter.formatFileSize(LMvdApp.getInstance()
                        .getApplicationContext(), Long.parseLong
                        (sizeString));

                NB.setProgress(100, progress, false)
                        .setContentText(downloaded + "/" + total + "   " + progress + "%");
                notificationManager.notify(ID, NB.build());
                handler.postDelayed(this, 1000);
            }
        }
    }

    public DownloadNotifier(Intent downloadServiceIntent) {
        this.downloadServiceIntent = downloadServiceIntent;
        notificationManager = (NotificationManager) LMvdApp.getInstance().getApplicationContext().getSystemService
                (Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {


            NotificationChannel ch1 = new NotificationChannel("download_01",
                    "Download Notification", NotificationManager.IMPORTANCE_DEFAULT);
            ch1.setSound(null, null);


            NotificationChannel ch2 = new NotificationChannel("download_02",
                    "Download Notification", NotificationManager.IMPORTANCE_HIGH);
            ch2.setSound(null, null);


            notificationManager.createNotificationChannel(ch1);
            notificationManager.createNotificationChannel(ch2);
        }
        HandlerThread thread = new HandlerThread("downloadNotificationThread");
        thread.start();
        handler = new Handler(thread.getLooper());
    }

    public void notifyDownloading() {
        downloadingRunnable = new DownloadingRunnable();
        downloadingRunnable.run();
    }

    void notifyDownloadFinished() {

        ispaused=false;

        handler.removeCallbacks(downloadingRunnable);
        notificationManager.cancel(ID);

        String filename = downloadServiceIntent.getStringExtra("name") + "." +
                downloadServiceIntent.getStringExtra("type");
        Notification.Builder NB = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NB = new Notification.Builder(LMvdApp.getInstance().getApplicationContext(), "download_02")
                    .setTimeoutAfter(1500)
                    .setContentTitle("Download Finished")
                    .setContentText(filename)
                    .setSmallIcon(R.drawable.noti_icon)
                    .setLargeIcon(BitmapFactory.decodeResource(LMvdApp.getInstance().getApplicationContext().getResources(),
                            R.drawable.noti_icon));
            notificationManager.notify(8888, NB.build());
//            notificationManager.cancel(8888);
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                NB = new Notification.Builder(LMvdApp.getInstance().getApplicationContext())
                        .setTicker("Download Finished")
                        .setPriority(Notification.PRIORITY_HIGH)
                        .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
                        .setSmallIcon(R.drawable.noti_icon)
                        .setLargeIcon(BitmapFactory.decodeResource(LMvdApp.getInstance().getApplicationContext().getResources(),
                                R.drawable.noti_icon));


            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                notificationManager.notify(8888, NB.build());
            }
            notificationManager.cancel(8888);
        }

    }

    public static void cancel() {
        if (downloadingRunnable != null) {
            handler.removeCallbacks(downloadingRunnable);
        }
        notificationManager.cancel(ID);
    }

    public static Intent notificationIntent = new Intent(LMvdApp.getInstance().getApplicationContext(), PlayPauseBroadcast.class);


    public static PendingIntent pendingIntent = PendingIntent.getBroadcast(LMvdApp.getInstance().getApplicationContext(), 0, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);






    public static Intent notificationIntent2 = new Intent(LMvdApp.getInstance().getApplicationContext(), CancelBroadcast.class);


    public static PendingIntent pendingIntent2 = PendingIntent.getBroadcast(LMvdApp.getInstance().getApplicationContext(), 0, notificationIntent2, PendingIntent.FLAG_UPDATE_CURRENT);
}
