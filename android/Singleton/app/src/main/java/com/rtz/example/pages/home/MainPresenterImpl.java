package com.rtz.example.pages.home;

import android.util.Log;

import com.rtz.example.archi.MTag;
import com.rtz.example.pages.about.AboutPresenterImpl;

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
