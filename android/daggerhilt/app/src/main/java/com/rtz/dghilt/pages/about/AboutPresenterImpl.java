package com.rtz.dghilt.pages.about;

import android.util.Log;

public class AboutPresenterImpl implements AboutPresenter{

    private static final String TAG = AboutPresenterImpl.class.getName();

    @Override
    public void run() {
        Log.d(TAG, "run: AboutPresenterImpl start");
    }
}
