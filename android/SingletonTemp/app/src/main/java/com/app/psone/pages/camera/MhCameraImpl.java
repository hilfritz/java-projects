package com.app.psone.pages.camera;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import java.util.concurrent.TimeUnit;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.app.psone.R;
import com.app.psone.util.BitmapUtils;
import com.app.psone.util.FileUtil;
import com.app.psone.util.MhFileUpdateChecker;

import java.io.File;

public class MhCameraImpl implements MhCamera{
    private static final String TAG = MhCameraImpl.class.getName();
    public static final int CAMERA_PERMISSION_REQUEST_CODE = 300;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ComponentActivity context;
    MhCameraCaptureResult callbacks;
    File outputImage;

    MhFileUpdateChecker mhFileUpdateChecker;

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
                                Log.e(TAG, "onActivityResult: error capture 1");
                                callbacks.onError("error capturing image");
                                return;
                            }

                            if (outputImage!=null && outputImage.exists()){
                                callbacks.onCapture(outputImage);
                                Log.d(TAG, "onActivityResult: Image captured successfully");
                                return;
                            }else{
                                Log.e(TAG, "onActivityResult: image capture error 1.1, outputImage not exist");
                                return;
                            }


                            //if (result.getData()==null){
                            //    Log.e(TAG, "onActivityResult: error capture 2");
                            //    callbacks.onError("error capturing image 2");
                            //    return;
                            //}
                            /*
                            Intent intent = result.getData();
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                //Bitmap imageBitmap = (Bitmap) extras.get("data");
                                //Log.i(TAG, "initOnStart: imageszie: "+ BitmapUtils.getBitmapSizeInBytes(imageBitmap));
                                //SAVE IMAGE
                                Log.d(TAG, "onActivityResult: extras OK");
                                callbacks.onCapture(outputImage);
                            }else{
                                callbacks.onError("error capturing extra error ");
                            }*/
                        }else{
                            Log.e(TAG, "onActivityResult: error not RESULT_OK");
                        }
                    }
                });
    }


    @Override
    public void openCamera() {
        Log.d(TAG, "openCamera: start");
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(this.context.getPackageManager()) != null) {
            //PREPARE THE OUTPUT IMAGE
            File outDirectory = FileUtil.getExternalPictureFilesDirectory(this.context, this.context.getString(R.string.app_name));
            outputImage = FileUtil.createCapturedImageFile(outDirectory);
            if (outputImage!=null){
                Uri photoUri = FileProvider.getUriForFile(context, MhCamera.FILE_PROVIDER, outputImage);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
                cameraLauncher.launch(takePictureIntent);
            }else{
                Log.e(TAG, "openCamera: resolveActivity: unable to capture, outputImage variable is null");
            }
        }else {
            Log.d(TAG, "openCamera: error 1");
        }
        Log.d(TAG, "openCamera: end");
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

    @Override
    public File getOutputFile() {
        return outputImage;
    }

    public boolean isSafeToOpen(){
        if (outputImage==null)
            return true;
        if (!outputImage.exists())
            return true;
        long DELAY_MS = 1500;
        long lastModified = outputImage.lastModified();
        long currentTime = System.currentTimeMillis();
        long millisAgo = currentTime - DELAY_MS;

        if (lastModified >= millisAgo) {
            // The image file is still being saved
            return false;
        } else {
            return true;
        }
    }

    @Override
    public boolean openCameraSafely() {
        if (isSafeToOpen()) {
            openCamera();
            return true;
        }
        return false;
    }
}
