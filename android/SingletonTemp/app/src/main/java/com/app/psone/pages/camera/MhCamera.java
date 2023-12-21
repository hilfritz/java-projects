package com.app.psone.pages.camera;

import android.graphics.Bitmap;

import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;

import java.io.File;


public interface MhCamera {
    public interface MhCameraCaptureResult{
        //public File onCapture();
        public void onCapture(Bitmap bitmap);
        public void onError(String str);
    }
    public boolean isPermissionGranted();
    public void initOnStart(ComponentActivity activity, MhCameraCaptureResult mhCameraCaptureResult);
    public void openCamera();
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                @NonNull int[] grantResults);
}
