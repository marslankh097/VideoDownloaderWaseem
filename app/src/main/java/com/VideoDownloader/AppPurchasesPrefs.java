package com.VideoDownloader;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;

import com.VideoDownloader.videodownloaderwaseem.R;


public class AppPurchasesPrefs {
    SharedPreferences pref;
    Editor editor;

    private final String productId ="productIdOfpurchesItem";
    private final String TransactionDetails ="TransactionDetailsOfItem";
    private final String privacy ="Privacy";


    public AppPurchasesPrefs(Context context) {
        pref = context.getSharedPreferences(context.getResources().getString(R.string.app_name), 0);
        editor = pref.edit();
    }


    public void setProductId(String id){
        editor.putString(productId , id).commit();
    }

    public String getProductId(){
       return pref.getString(productId,"");
    }

    public void setItemDetails(String details){
        editor.putString(TransactionDetails , details).commit();
    }

    public String getItemDetail(){
       return pref.getString(TransactionDetails,"");
    }


    public Boolean getPrivacy() {
        return pref.getBoolean(privacy,false);
    }

    public void setPrivacy(Boolean priv){
        editor.putBoolean(privacy , priv).commit();
    }
}
