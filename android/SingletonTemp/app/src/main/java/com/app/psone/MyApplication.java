package com.app.psone;

import android.app.Application;
import android.util.Log;

import com.app.psone.archi.MTag;
import com.app.psone.archi.SingletonManager;
import com.app.psone.pages.MhViewUtil;
import com.app.psone.pages.about.AboutPresenter;
import com.app.psone.pages.home.MainPresenter;
import com.app.psone.pages.home.MainPresenterImpl;
import com.app.psone.pages.about.AboutPresenterImpl;
import com.app.psone.util.ProcessMeasurement;

public class MyApplication extends Application {
    private static final String TAG = MyApplication.class.getName();
    SingletonManager singletonManager = SingletonManager.getInstance();
    @Override
    public void onCreate() {
        super.onCreate();
        //SingletonManager singletonManager = SingletonManager.getInstance();
        // INITIALIZE METHOD 1
        //initializeSingletonMethod1();
        // INITIALIZE METHOD 2
        long startTime = System.currentTimeMillis();
        initializeSingletonMethod2();
        MhViewUtil mhViewUtil = singletonManager.registerSingleton(MhViewUtil.class, MhViewUtil::new);
        mhViewUtil.init();
        StringBuilder stringBuilder = ProcessMeasurement.processTook(startTime);
        Log.d(TAG, String.format("onCreate: object creations: %s", stringBuilder));
        singletonManager.displayAllInstances();
    }

    public void initializeSingletonMethod1(){
        singletonManager.registerSingleton(MainPresenter.class, MainPresenterImpl::new);
        singletonManager.registerSingleton(AboutPresenter.class, AboutPresenterImpl::new);
    }
    public void initializeSingletonMethod2(){
        final String TAG = "Application-Class-Created";
        singletonManager.registerSingleton(MainPresenter.class,()->{
            MainPresenter mp = new MainPresenterImpl();
            ((MTag)mp).setTag(TAG);
            return mp;
        });
        singletonManager.registerSingleton(AboutPresenter.class, ()->{
            AboutPresenter ap = new AboutPresenterImpl();
            ((MTag)ap).setTag(TAG);
            return ap;
        });
    }

}
