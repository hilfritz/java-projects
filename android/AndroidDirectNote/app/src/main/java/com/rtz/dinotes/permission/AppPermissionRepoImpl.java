package com.rtz.dinotes.permission;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.permission.usecase.CheckPermissionImpl;
import com.rtz.dinotes.permission.usecase.CheckPermissionUsecase;
import com.rtz.dinotes.permission.usecase.RequestPermissionImpl;
import com.rtz.dinotes.permission.usecase.RequestPermissionUsecase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.inject.Inject;


public class AppPermissionRepoImpl implements AppPermissionRepo {
    public static final String TAG = "AppPermissionRepoImpl";
    @Inject
    Toaster toaster;
    Fragment fragment;
    Context context;
    final CheckPermissionUsecase checkPermissionUsecase = new CheckPermissionImpl();
    final RequestPermissionUsecase requestPermissionUsecase = new RequestPermissionImpl();
    List<String> permissionList = new ArrayList<>(Arrays.asList(Manifest.permission.CAMERA,Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.WRITE_EXTERNAL_STORAGE));

    @Inject
    public AppPermissionRepoImpl(){

    }

    @Override
    public void init(Fragment context) {
        this.fragment = context;
        checkPermissionUsecase.init(this.permissionList, this.fragment);
        requestPermissionUsecase.init(this.permissionList, this.fragment);
    }

    @Override
    public void init(Context activity) {
        this.context = activity;
    }

    @Override
    public void run() {
        if (!isAllRequestedApproved()){
            //Request permission not approved
            ArrayList<String> permissionsDenied = checkPermissionUsecase.getPermissionsDenied();
            Log.d(TAG, "run:p permission not granted :"+permissionsDenied.toString());
            requestPermissionUsecase.init(permissionsDenied, this.fragment);
            requestPermissionUsecase.run();
        }else{
            //All permissions granted
            Log.d(TAG, "run: ALL permission granted ");
            //toaster.sToast("all permission granted");
        }
    }

    @Override
    public void requestPermissions(List<String> permissionString) {

        //checkPermissionUsecase.getPermissionsDenied()
    }

    @Override
    public boolean isAllRequestedApproved() {
        for (String permission :
                this.permissionList) {
            if (checkPermissionUsecase.isPermissionGranted(permission)==false){
                return false;
            }
        }
        return true;
    }

    /**
     * init Activity
     * @return
     */
    @Override
    public boolean isCameraPermissionsGranted() {
        return ContextCompat.checkSelfPermission(this.context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(this.context, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
    }
}
