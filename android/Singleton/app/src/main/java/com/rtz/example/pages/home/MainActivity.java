package com.rtz.example.pages.home;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import com.rtz.example.R;
import com.rtz.example.archi.MTag;
import com.rtz.example.archi.SingletonManager;
import com.rtz.example.pages.archi.MBaseActivity;

import java.util.TimerTask;

public class MainActivity extends MBaseActivity {

    private static final String TAG = MainActivity.class.getName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: start");
        setContentView(R.layout.activity_main);
        MainPresenter mainPresenter = SingletonManager.getInstance().getSingleton(MainPresenter.class);
        Log.d(TAG, "onCreate: checking mainpresenter tag: "+((MTag)mainPresenter).getTag());
        mainPresenter.run();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                SingletonManager.getInstance().displayAllInstances(TAG);
            }
        }, 10000);
        Log.d(TAG, "onCreate: end");
    }
}