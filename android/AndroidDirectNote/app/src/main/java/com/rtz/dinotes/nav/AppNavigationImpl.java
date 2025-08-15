package com.rtz.dinotes.nav;


import android.content.Context;
import android.content.Intent;

import com.rtz.dinotes.pages.camera.capture.CameraActivity;
import com.rtz.dinotes.pages.textedit.TextEditActivity;

import javax.inject.Inject;

public class AppNavigationImpl implements AppNavigation{
    @Inject
    public AppNavigationImpl(){

    }
    @Override
    public void openCameraCaptureView(Context context) {
        // Create an Intent to open the target activity
        Intent intent = new Intent(context, CameraActivity.class);
        intent.putExtra("key", "value");
        // Start the target activity
        context.startActivity(intent);
    }

    @Override
    public void openTextEditor(Context context) {
        Intent intent = new Intent(context, TextEditActivity.class);
        intent.putExtra("key", "value");
        // Start the target activity
        context.startActivity(intent);
    }
}
