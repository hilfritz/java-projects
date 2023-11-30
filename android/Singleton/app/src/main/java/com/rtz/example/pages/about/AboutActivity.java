package com.rtz.example.pages.about;

import android.os.Bundle;
import com.rtz.example.R;
import com.rtz.example.pages.archi.MBaseActivity;

public class AboutActivity extends MBaseActivity {

    AboutPresenter aboutPresenter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        aboutPresenter.run();
    }
}