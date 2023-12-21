package com.app.psone.data;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

public class MhPreferences {
    private static final String TAG = "MhPreferences";
    Context context;

    public MhPreferences() {
        // Default constructor
    }
    public MhPreferences(Context context){
        this.context = context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void save(String key, String value){
        SharedPreferences preferences = context.getSharedPreferences(TAG, MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(key, value);
        editor.apply();
    }
    public String retrieve(String key){
        SharedPreferences preferences = context.getSharedPreferences(TAG, MODE_PRIVATE);
        return preferences.getString(key, "");
    }
    public static boolean isEmpty(String str){
        if (str==null)
            return true;
        if (str.equalsIgnoreCase(""))
            return true;
        return false;
    }
}
