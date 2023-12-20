package com.app.psone.pages.dialogs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import com.app.psone.R;
import com.app.psone.pages.MhDialog;
import com.app.psone.pages.MxActivityAnimation;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class DialogsActivity extends AppCompatActivity {
    @Inject
    MxActivityAnimation activityAnimation ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activityAnimation.overrideOnCreate(DialogsActivity.this);
        setContentView(R.layout.activity_dialogs);
        LinearLayout viewById = (LinearLayout)findViewById(R.id.linearlayout);
        viewById.getChildAt(0).setOnClickListener(v -> {
            MhDialog.showDialog(DialogsActivity.this, MhDialog.SLIDE_HORIZONTAL);
        });
        viewById.getChildAt(1).setOnClickListener(v -> {
            MhDialog.showDialog(DialogsActivity.this, MhDialog.FADE);
        });
        viewById.getChildAt(2).setOnClickListener(v -> {
            MhDialog.showDialog(DialogsActivity.this, MhDialog.SLIDE_VERTICAL);
        });
    }
    @Override
    protected void onPause() {
        super.onPause();
        activityAnimation.overrideOnPause(this);
    }
}