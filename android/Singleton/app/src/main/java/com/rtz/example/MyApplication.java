package com.rtz.example;

import android.app.Application;

import com.rtz.example.archi.MTag;
import com.rtz.example.archi.SingletonManager;
import com.rtz.example.pages.about.AboutPresenter;
import com.rtz.example.pages.home.MainPresenter;
import com.rtz.example.pages.home.MainPresenterImpl;
import com.rtz.example.pages.about.AboutPresenterImpl;

public class MyApplication extends Application {
    SingletonManager singletonManager = SingletonManager.getInstance();
    @Override
    public void onCreate() {
        super.onCreate();
        //SingletonManager singletonManager = SingletonManager.getInstance();
        // INITIALIZE METHOD 1
        //initializeSingletonMethod1();
        // INITIALIZE METHOD 2
        initializeSingletonMethod2();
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
