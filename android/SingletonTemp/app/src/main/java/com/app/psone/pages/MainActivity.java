package com.app.psone.pages;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.app.psone.R;
import com.app.psone.pages.dialogs.DialogsActivity;
import com.app.psone.pages.loading.LoadingLayuotActivity;
import com.app.psone.pages.userlisting.UserListingActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        LinearLayout linearlayout = (LinearLayout)findViewById(R.id.linearlayout);
        linearlayout.getChildAt(0).setOnClickListener(v -> {
           //MhToast.showToast(MainActivity.this, "0");
            Intent intent = new Intent(MainActivity.this, LoadingLayuotActivity.class);
            startActivity(intent);
            //overridePendingTransition(R.anim.fadein, R.anim.fadeout);
        });
        linearlayout.getChildAt(1).setOnClickListener(v -> {
            //MhToast.showToast(MainActivity.this, "1");
            Intent intent = new Intent(MainActivity.this, UserListingActivity.class);
            startActivity(intent);
            //overridePendingTransition(R.anim.fadein, R.anim.fadeout);
        });
        linearlayout.getChildAt(2).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DialogsActivity.class);
            startActivity(intent);
        });
        linearlayout.getChildAt(3).setOnClickListener(v -> {
            MhToast.showToast(MainActivity.this, "3");
        });


    }
}