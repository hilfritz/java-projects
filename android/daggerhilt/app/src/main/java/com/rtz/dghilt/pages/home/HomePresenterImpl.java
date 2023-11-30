package com.rtz.dghilt.pages.home;

import android.util.Log;

import com.rtz.dghilt.pages.BasePresenter;

public class HomePresenterImpl implements HomePresenter {
    private static final String TAG = HomePresenterImpl.class.getName();

    @Override
    public void run() {
        Log.d(TAG, "run: HomePresenterImpl start");
    }
}
