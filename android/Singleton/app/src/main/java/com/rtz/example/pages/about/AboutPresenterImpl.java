package com.rtz.example.pages.about;

import android.util.Log;

import com.rtz.example.archi.MTag;

public class AboutPresenterImpl extends MTag implements AboutPresenter{
    String tag = null;
    public static final String TAG = AboutPresenterImpl.class.getName();

    @Override
    public void run() {
        Log.d(TAG, "run: running done yeye");
    }

    @Override
    public void initViews() {

    }

    @Override
    public void destroy() {

    }
}
