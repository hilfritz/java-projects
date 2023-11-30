package com.rtz.dghilt.pages.home;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.rtz.dghilt.R;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeActivity extends AppCompatActivity {

    @Inject HomePresenter homePresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        homePresenter.run();

        findViewById(R.id.coordinator).setOnClickListener(view -> {
            homePresenter.run();
        });
    }


}