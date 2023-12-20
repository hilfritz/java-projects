package com.app.psone;

import android.app.Application;
import android.util.Log;

import com.app.psone.archi.DaggerAppComponent;
import com.app.psone.archi.MTag;
import com.app.psone.pages.MxActivityAnimation;
import com.app.psone.util.MhPreferences;
import com.app.psone.util.MhViewUtil;
import com.app.psone.pages.about.AboutPresenter;
import com.app.psone.pages.loading.MainPresenter;
import com.app.psone.pages.loading.MainPresenterImpl;
import com.app.psone.pages.about.AboutPresenterImpl;
import com.app.psone.util.ProcessMeasurement;

import javax.inject.Inject;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class MyApplication extends Application {
    private static final String TAG = MyApplication.class.getName();
    //SingletonManager singletonManager = SingletonManager.getInstance();

    @Inject MhViewUtil mhViewUtil;
    @Inject MxActivityAnimation mxActivityAnimation;
    @Inject MhPreferences mhPreferences;

    @Override
    public void onCreate() {
        super.onCreate();
        DaggerAppComponent.builder().build();


        //SingletonManager singletonManager = SingletonManager.getInstance();
        // INITIALIZE METHOD 1
        //initializeSingletonMethod1();
        // INITIALIZE METHOD 2
        long startTime = System.currentTimeMillis();

        //MhViewUtil mhViewUtil = singletonManager.registerSingleton(MhViewUtil.class, MhViewUtil::new);
        //mhViewUtil.init();

        //MxActivityAnimation anim = singletonManager.registerSingleton(MxActivityAnimation.class, MxActivityAnimation::new);
        //anim.init(mhViewUtil);
        //anim.init(R.anim.slide_up, R.anim.slide_down);

        mhPreferences.setContext(getApplicationContext());
        mxActivityAnimation.init(R.anim.fadein_fast, R.anim.fadeout_fast);

        StringBuilder stringBuilder = ProcessMeasurement.processTook(startTime);
        Log.d(TAG, String.format("onCreate: object creations: %s", stringBuilder));
        //singletonManager.displayAllInstances();
    }


}
