package com.app.psone.pages.loading;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import com.app.psone.R;
import com.app.psone.archi.MTag;
import com.app.psone.pages.MhLayoutLoadingView;
import com.app.psone.pages.MxActivityAnimation;
import com.app.psone.pages.archi.MBaseActivity;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoadingLayuotActivity extends MBaseActivity {

    private static final String TAG = LoadingLayuotActivity.class.getName();
    //SingletonManager singletonManager = SingletonManager.getInstance();
    //MxActivityAnimation activityAnimation = singletonManager.getSingleton(MxActivityAnimation.class);
    @Inject MxActivityAnimation activityAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: start");
        setContentView(R.layout.activity_loading_layout);
        activityAnimation.overrideOnCreate(LoadingLayuotActivity.this);

        findViewById(R.id.root).setOnClickListener(v -> {
            ((MhLayoutLoadingView)findViewById(R.id.custom_layoutloading_view)).toggle();
        });


    }
    @Override
    protected void onPause() {
        super.onPause();
        activityAnimation.overrideOnPause(this);
    }
}