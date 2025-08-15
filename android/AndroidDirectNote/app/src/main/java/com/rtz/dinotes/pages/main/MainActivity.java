package com.rtz.dinotes.pages.main;

import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import androidx.fragment.app.FragmentTransaction;

import android.Manifest;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import com.rtz.dinotes.R;
import com.rtz.dinotes.nav.AppNavigation;
import com.rtz.dinotes.pages.camera.capture.CameraCaptureFragment;
import com.rtz.dinotes.permission.AppPermissionRepo;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends FragmentActivity {

    public static final String TAG = "MainActivity";
    @Inject
    AppNavigation appNavigation;

    @Inject
    AppPermissionRepo appPermissionRepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        setContentView(R.layout.activity_main);


        FragmentManager fragmentManager = getSupportFragmentManager();
        Fragment fragment = MainFragment.newInstance("","");
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment, "tag_main_fragment");
        transaction.commit();


    }


    @Override
    public void onAttachFragment(android.app.Fragment fragment) {
        super.onAttachFragment(fragment);





    }
}