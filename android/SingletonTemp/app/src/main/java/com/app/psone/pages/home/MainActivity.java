package com.app.psone.pages.home;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;

import com.app.psone.R;
import com.app.psone.archi.MTag;
import com.app.psone.archi.SingletonManager;
import com.app.psone.pages.MhLayoutLoadingView;
import com.app.psone.pages.archi.MBaseActivity;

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


        findViewById(R.id.root).setOnClickListener(v -> {
            ((MhLayoutLoadingView)findViewById(R.id.custom_layoutloading_view)).toggle();
        });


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