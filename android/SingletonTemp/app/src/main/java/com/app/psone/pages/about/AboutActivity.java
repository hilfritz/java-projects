package com.app.psone.pages.about;

import android.os.Bundle;
import com.app.psone.R;
import com.app.psone.pages.archi.MBaseActivity;

public class AboutActivity extends MBaseActivity {

    AboutPresenter aboutPresenter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        aboutPresenter.run();
    }
}