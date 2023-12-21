package com.app.psone.pages.camera;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.app.psone.util.BitmapUtils;

public class MhCameraImpl implements MhCamera{
    private static final String TAG = MhCameraImpl.class.getName();
    public static final int CAMERA_PERMISSION_REQUEST_CODE = 300;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ComponentActivity context;
    MhCameraCaptureResult callbacks;
    @Override
    public boolean isPermissionGranted() {
        return ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
    }

    @Override
    public void initOnStart(ComponentActivity activity, MhCameraCaptureResult mhCameraCaptureResult) {
        this.context = activity;
        this.callbacks = mhCameraCaptureResult;
        cameraLauncher = context.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == Activity.RESULT_OK) {
                            // Photo was taken successfully
                            if (result==null){
                                callbacks.onError("error capturing image");
                                return;
                            }
                            if (result.getData()==null){
                                callbacks.onError("error capturing image 2");
                                return;
                            }
                            Intent intent = result.getData();
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                Bitmap imageBitmap = (Bitmap) extras.get("data");
                                Log.i(TAG, "initOnStart: imageszie: "+ BitmapUtils.getBitmapSizeInBytes(imageBitmap));
                                callbacks.onCapture(imageBitmap);
                            }else{
                                callbacks.onError("error capturing image 2");
                            }
                        }
                    }
                });
    }


    @Override
    public void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(this.context.getPackageManager()) != null) {
            // Start the camera using the ActivityResultLauncher
            cameraLauncher.launch(takePictureIntent);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Camera permission granted, proceed with launching the camera
                openCamera();
            } else {
                // Camera permission denied, handle accordingly (e.g., show a message)
            }
        }
    }
}
