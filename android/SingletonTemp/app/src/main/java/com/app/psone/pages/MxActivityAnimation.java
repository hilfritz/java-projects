package com.app.psone.pages;

import android.app.Activity;
import android.util.Log;

import com.app.psone.R;
import com.app.psone.util.MhViewUtil;

public class MxActivityAnimation {
    private static final String TAG = "MxActivityAnimation";
    //final int startAnim = R.anim.fadein_fast;
    //final int endAnim = R.anim.fadeout_fast;
    int startAnim ;
    int endAnim ;

    public MxActivityAnimation(){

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
