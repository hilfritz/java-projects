package com.app.psone.pages.home;

import android.util.Log;

import com.app.psone.archi.MTag;
import com.app.psone.pages.about.AboutPresenterImpl;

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
