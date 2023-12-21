package com.app.psone.pages;

import android.app.Activity;
import android.util.Log;

public class MhActivityAnimation {
    private static final String TAG = "MhActivityAnimation";
    //final int startAnim = R.anim.fadein_fast;
    //final int endAnim = R.anim.fadeout_fast;
    int startAnim ;
    int endAnim ;

    public MhActivityAnimation(){

    }
    public void init(int startAnim, int endAnim){
        Log.d(TAG, "init: threadId: ");
        this.startAnim = startAnim;
        this.endAnim = endAnim;
    }
    public void overrideOnCreate(Activity activity){
        Log.d(TAG, "overrideOnCreate: threadId: ");
        activity.overridePendingTransition(startAnim, endAnim);
    }
    public void overrideOnPause(Activity activity){
        Log.d(TAG, "overrideOnPause: threadId: ");
        if (activity.isFinishing()) {
            activity.overridePendingTransition(startAnim, endAnim);
        }
    }


    public void overrideOnCreate(Activity activity, int startAnim, int endAnim){
        Log.d(TAG, "overrideOnCreate: threadId: ");
        activity.overridePendingTransition(startAnim, endAnim);
    }
    public void overrideOnPause(Activity activity, int startAnim, int endAnim){
        Log.d(TAG, "overrideOnPause: threadId: ");
        if (activity.isFinishing()) {
            activity.overridePendingTransition(startAnim, endAnim);
        }
    }

}
