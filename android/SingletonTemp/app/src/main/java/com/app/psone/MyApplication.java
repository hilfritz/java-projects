package com.app.psone;

import android.app.Application;
import android.util.Log;


import com.app.psone.archi.DaggerAppComponent;
import com.app.psone.data.database.AppDatabase;
import com.app.psone.pages.MhActivityAnimation;
import com.app.psone.util.MhPreferences;
import com.app.psone.util.MhViewUtil;
import com.app.psone.util.ProcessMeasurement;

import javax.inject.Inject;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class MyApplication extends Application {
    private static final String TAG = MyApplication.class.getName();
    //SingletonManager singletonManager = SingletonManager.getInstance();

    @Inject MhViewUtil mhViewUtil;
    @Inject
    MhActivityAnimation mhActivityAnimation;
    @Inject MhPreferences mhPreferences;

    @Inject
    AppDatabase appDatabase;

    @Override
    public void onCreate() {
        super.onCreate();
        DaggerAppComponent.builder().build();

        appDatabase.init(MyApplication.this);
        //AppRoomDatabase appRoomDatabase = Room.databaseBuilder(this,AppRoomDatabase.class, "123").build();

        long startTime = System.currentTimeMillis();

        mhPreferences.setContext(getApplicationContext());
        mhActivityAnimation.init(R.anim.fadein_fast, R.anim.fadeout_fast);

        StringBuilder stringBuilder = ProcessMeasurement.processTook(startTime);
        Log.d(TAG, String.format("onCreate: object creations: %s", stringBuilder));

    }


}
