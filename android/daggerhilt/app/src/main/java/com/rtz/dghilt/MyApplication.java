package com.rtz.dghilt;

import android.app.Application;

import androidx.appcompat.app.AppCompatActivity;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        DaggerAppComponent.builder().build();
    }
}
