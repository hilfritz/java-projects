package com.rtz.dinotes;

import android.app.Application;

import com.rtz.dinotes.arch.di.AppComponent;
import com.rtz.dinotes.arch.di.DaggerAppComponent;
import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.permission.AppPermissionRepo;
import com.rtz.dinotes.util.DisplayUtil;
import com.rtz.dinotes.util.FileUtil;

import javax.inject.Inject;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class MyApplication extends Application {
    @Inject
    Toaster toaster;
    @Inject
    DisplayUtil displayUtil;
    @Inject
    FileUtil fileUtil;

    @Inject
    AppPermissionRepo appPermissionRepo;

    @Override
    public void onCreate() {
        super.onCreate();
        //INIT COMPONENTS AND APP MODULE
        DaggerAppComponent.builder().build();
        toaster.init(MyApplication.this);
        displayUtil.init(MyApplication.this);
        fileUtil.init(MyApplication.this);
        appPermissionRepo.init(MyApplication.this);


    }
}
