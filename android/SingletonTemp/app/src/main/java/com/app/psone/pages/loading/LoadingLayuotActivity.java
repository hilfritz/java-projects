package com.app.psone.pages.loading;

import android.os.Bundle;
import android.util.Log;

import com.app.psone.R;
import com.app.psone.pages.MhActivityAnimation;
import com.app.psone.pages.MhLayoutLoadingView;
import com.app.psone.archi.MBaseActivity;
import com.app.psone.pages.MhOnClickListener;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoadingLayuotActivity extends MBaseActivity {

    private static final String TAG = LoadingLayuotActivity.class.getName();
    //SingletonManager singletonManager = SingletonManager.getInstance();
    //MhActivityAnimation activityAnimation = singletonManager.getSingleton(MhActivityAnimation.class);
    @Inject
    MhActivityAnimation activityAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: start");
        setContentView(R.layout.activity_loading_layout);
        activityAnimation.overrideOnCreate(LoadingLayuotActivity.this);
        findViewById(R.id.root).setOnClickListener(new MhOnClickListener(v -> ((MhLayoutLoadingView)findViewById(R.id.custom_layoutloading_view)).toggle()));


    }
    @Override
    protected void onPause() {
        super.onPause();
        activityAnimation.overrideOnPause(this);
    }
}