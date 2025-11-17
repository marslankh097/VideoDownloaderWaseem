package com.VideoDownloader

import android.content.Context.WIFI_SERVICE
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.net.wifi.WifiConfiguration
import android.net.wifi.WifiManager
import android.os.StrictMode
import android.provider.ContactsContract
import android.widget.Toast
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import android.content.*
import androidx.browser.customtabs.CustomTabsClient.getPackageName
import androidx.core.content.ContextCompat.startActivity


object Utils {


    fun share(context: Context, data1: String, data2: String) {


        val sendIntent = Intent()
        sendIntent.action = Intent.ACTION_SEND
        sendIntent.putExtra(
            Intent.EXTRA_TEXT,
            data1 + "\n" + data2
        )
        sendIntent.type = "text/plain"
        context.startActivity(sendIntent)

    }


    fun openUrl(context: Context, Url: String) {
        try {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(Url))
            context.startActivity(browserIntent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "No application can handle this request." + " Please install a webbrowser",
                Toast.LENGTH_LONG
            ).show()
            e.printStackTrace()
        }
    }

    fun openBrowser(context: Context, Url: String) {
        try {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("http://www.google.com/#q=" + Url))
            context.startActivity(browserIntent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "No application can handle this request." + " Please install a webbrowser",
                Toast.LENGTH_LONG
            ).show()
            e.printStackTrace()
        }

    }

    fun LatLngonmap(context: Context, lat: Float, lng: Float) {

        try {
            val strUri = "http://maps.google.com/maps?q=loc:$lat,$lng "
            val intent = Intent(android.content.Intent.ACTION_VIEW, Uri.parse(strUri))

            intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity")

            context.startActivity(intent)

        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "No application can handle this request." + " Please install a webbrowser",
                Toast.LENGTH_LONG
            ).show()
            e.printStackTrace()
        }
    }

    fun LatLngNavigation(context: Context, lat: Float, lng: Float) {
        val navigationIntentUri = Uri.parse("google.navigation:q=" + lat + "," + lng)//creating intent with latlng
        val mapIntent = Intent(Intent.ACTION_VIEW, navigationIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        context.startActivity(mapIntent)
    }

    fun profileImage(b: Bitmap): ByteArray {
        val bos = ByteArrayOutputStream()
        b.compress(Bitmap.CompressFormat.PNG, 0, bos)
        return bos.toByteArray()

    }

    fun creatBitmap(path: String): Bitmap {

        val bmOptions = BitmapFactory.Options()
        var bitmap = BitmapFactory.decodeFile(path, bmOptions)

        return bitmap
//        bitmap = Bitmap.createScaledBitmap(bitmap, parent.getWidth(), parent.getHeight(), true)
    }

    fun SaveImage(filepath: String, filename: String, bitmap: Bitmap): Boolean {

        var success: Boolean = false

        val dir = File(filepath)
        if (!dir.exists())
            dir.mkdirs()


        val file = File(dir, filename)
        val fOut: FileOutputStream
        try {
            fOut = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fOut)
            fOut.flush()
            fOut.close()

            success = true
            return success
        } catch (e: Exception) {
            e.printStackTrace()
        }


        return success
    }

//    fun shareImage(path: String, context: Context) {
//
//
////
////        Log.e("waseempath",path)
////
////
////        val share = Intent(Intent.ACTION_SEND)
////        share.type = "image/*"
////        share.putExtra(Intent.EXTRA_STREAM, Uri.parse(path))
////        context.startActivity(Intent.createChooser(share, "Share Image"))
//    }

    fun dialler(context: Context, number: String) {
        var intent: Intent = Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + number));
        context.startActivity(intent);
    }

    fun creatContact(context: Context, number: String, type: String) {
        var intent: Intent = Intent(ContactsContract.Intents.Insert.ACTION);
        intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);



        if (type.equals("phone")) {
            intent.putExtra(ContactsContract.Intents.Insert.PHONE, number);
        } else {
            intent.putExtra(ContactsContract.Intents.Insert.EMAIL, number);
        }


        context.startActivity(intent);
    }

    fun sendEmail(context: Context, address: String, subject: String, body: String) {
        val emailIntent = Intent(
            Intent.ACTION_SENDTO, Uri.fromParts(
                "mailto", address, null
            )
        )
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
        emailIntent.putExtra(Intent.EXTRA_TEXT, body)
        context.startActivity(Intent.createChooser(emailIntent, "Send email..."))
    }



    fun creatContactContact(
        context: Context,
        name: String,
        email: String,
        phone: String,
        address: String,
        organization: String,
        website: String,
        title: String

    ) {
        var intent = Intent(ContactsContract.Intents.Insert.ACTION);
        intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);


        intent.putExtra(ContactsContract.Intents.Insert.PHONE, phone);
        intent.putExtra(ContactsContract.Intents.Insert.EMAIL, email);
        intent.putExtra(ContactsContract.Intents.Insert.NAME, name);
        intent.putExtra(ContactsContract.Intents.Insert.COMPANY, organization);
        intent.putExtra(ContactsContract.Intents.Insert.POSTAL, address);
        intent.putExtra(ContactsContract.Intents.Insert.POSTAL, title);
        intent.putExtra(ContactsContract.Intents.Insert.NOTES, website);


        context.startActivity(intent);
    }

    fun shareImage(context: Context, uri: Uri, text: String) {

        try {
            val builder = StrictMode.VmPolicy.Builder()
            StrictMode.setVmPolicy(builder.build())

            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_TEXT, text)
            val screenshotUri = uri
            intent.putExtra(Intent.EXTRA_STREAM, screenshotUri)
            intent.type = "image/jpeg"
            context.startActivity(Intent.createChooser(intent, "Share image via..."))
        }
        catch (e:Exception)
        {
            share(context,text,"")
        }
    }




    fun openapp(context: Context) {
        val appPackageName = context.packageName // getPackageName() from Context or Activity object
        try {
            var intent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName"))
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (anfe: android.content.ActivityNotFoundException) {
            context.startActivity(
                Intent(
                    Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                )
            )
        }

    }






    fun copy(context: Context ,text:String)
    {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager?
        val clip = ClipData.newPlainText("Text Copied to Clipboard", text)
        clipboard!!.setPrimaryClip(clip)

        Toast.makeText(context,"Copied to clipboard",Toast.LENGTH_LONG).show()
    }

    fun ImageByPath(path:String) : Bitmap
    {
        lateinit var bitmap:Bitmap
        val imgFile = File(path)
        if (imgFile.exists()) {
            bitmap=  BitmapFactory.decodeFile(imgFile.absolutePath)


        }

        return bitmap
    }


}
