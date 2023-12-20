package com.app.psone.pages.loading;

import android.util.Log;

import com.app.psone.archi.MTag;

public class MainPresenterImpl extends MTag implements MainPresenter {

    public static final String TAG = MainPresenterImpl.class.getName();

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
