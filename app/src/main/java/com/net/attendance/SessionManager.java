package com.net.attendance;

import android.content.Context;
import android.content.SharedPreferences;


public class SessionManager {

    private static SessionManager mInstance;
    private static Context mCtx;

    private static final String SHARED_PREF_NAME = "loginPref";


    private static final String KEY_USER_ID = "id";
    private static final String KEY_ORG_ID = "orgid";
    private static final String IS_LOGIN = "getUserIntent";
    private static final String KEY_ACCOUNT_TYPE = "type";



    private SessionManager(Context context) {
        mCtx = context;

    }


    public static synchronized SessionManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SessionManager(context);
        }
        return mInstance;
    }


    public boolean login(String id,String orgid,String acctype){

        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString(KEY_USER_ID, id);
        editor.putString(KEY_ORG_ID, orgid);


        editor.putBoolean(IS_LOGIN,true);
        editor.putString(KEY_ACCOUNT_TYPE,acctype);


        editor.apply();

        return true;
    }


    public boolean isLoggedIn(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);

        return sharedPreferences.getBoolean(IS_LOGIN, false);


    }

    public boolean logout(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        return true;
    }



    public String getKeyAccountType(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_ACCOUNT_TYPE, null);
    }

    public String getKeyUserId(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_USER_ID, null);
    }
    public String getKeyOrgId(){
        SharedPreferences sharedPreferences = mCtx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_ORG_ID, null);
    }


}


