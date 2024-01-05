package com.app.psone.pages.camera;

import android.graphics.Bitmap;

import androidx.activity.ComponentActivity;
import androidx.annotation.NonNull;

import java.io.File;


public interface MhCamera {
    public static final String FILE_PROVIDER = "com.app.psone.myfileprovider";
    public interface MhCameraCaptureResult{
        //public File onCapture();
        public void onCapture(Bitmap bitmap);
        public void onCapture(File file);
        public void onError(String str);
    }
    public boolean isPermissionGranted();
    public void initOnStart(ComponentActivity activity, MhCameraCaptureResult mhCameraCaptureResult);
    void openCamera();
    public boolean openCameraSafely();
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                @NonNull int[] grantResults);

    public File getOutputFile();
    public boolean isSafeToOpen();

}
