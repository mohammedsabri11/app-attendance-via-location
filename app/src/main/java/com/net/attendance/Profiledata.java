package com.net.attendance;

import android.content.Context;

import android.content.SharedPreferences;

public class Profiledata {

    private static Profiledata mInstance;
    private static Context mCtx;

    private static final String SHARED_PREF_NAME = "myprefa";
    private static final String KEY_NAME = "name";
    private static final String KEY_ORG_NAME = "orgname";
    private static final String KEY_USER_ID = "id";
    private static final String KEY_USER_EMAIL = "email";
    private static final String KEY_PHONE_NUM = "phone";


    private static final String KEY_USER_ADDRESS = "address";

    private Profiledata(Context context) {
        mCtx = context;

    }


    public static synchronized Profiledata getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new Profiledata(context);
        }
        return mInstance;
    }

    public boolean userProfile(String orgname,String name,String phone,String email ){

        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_ORG_NAME, orgname);

        editor.putString(KEY_NAME, name);
        editor.putString(KEY_PHONE_NUM, phone);
        editor.putString(KEY_USER_EMAIL, email);

        editor.apply();

        return true;
    }



    public String getKeyName(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_NAME, null);
    }
    public String getKeyOrgName(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_ORG_NAME, null);
    }

    public String getKeyUserEmail(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_USER_EMAIL, null);
    }


    public String getKeyPhoneNum(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_PHONE_NUM, null);
    }


}
