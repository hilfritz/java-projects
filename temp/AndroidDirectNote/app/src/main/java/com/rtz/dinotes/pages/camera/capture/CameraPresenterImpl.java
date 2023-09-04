package com.rtz.dinotes.pages.camera.capture;

import android.util.Log;

import com.rtz.dinotes.permission.AppPermissionRepo;
import com.rtz.dinotes.util.FileUtil;

import java.io.File;

import javax.inject.Inject;
import javax.inject.Singleton;

//@Singleton
public class CameraPresenterImpl implements CameraPresenter, CaptureUseCase.Presenter{
 public static final String TAG = "CameraPresenterImpl";
    File outputDirectory = null;
    CameraPresenter.View view;
    CameraPresenter.Model model;

    @Inject
    FileUtil fileUtil;

    @Inject
    AppPermissionRepo permissionRepo;
    @Inject
    CameraPresenterImpl(){

    }

    @Override
    public void init(View view, Model model) {
        this.view = view;
        this.model = model;
    }


    @Override
    public void init() {
        this.outputDirectory = null;
    }

    @Override
    public void run() {
        Log.d(TAG, "run: ");
        if (permissionRepo.isCameraPermissionsGranted()==false) {
            Log.e(TAG, "run: permission not granted");
            this.view.back();
            return;
        }
        Log.d(TAG, "run: permissions for camera ok");

    }


}
