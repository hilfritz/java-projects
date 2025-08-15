package com.rtz.dinotes.permission.usecase;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.ForwardToSettingsCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import com.permissionx.guolindev.request.ForwardScope;
import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.permission.AppPermissionRepo;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

public class RequestPermissionImpl implements RequestPermissionUsecase{
    public  static final String TAG = "RequestPermissionImpl";
    Fragment fragment;
    @Inject
    Toaster toaster;
    @Inject
    AppPermissionRepo appPermissionRepo;
    List<String> permlist = new ArrayList<>();


    @Override
    public void init(List<String> permlist, Fragment fragment) {
        this.fragment = fragment;
        this.permlist.clear();
        this.permlist.addAll(permlist);
    }

    @Override
    public void run() {
        PermissionX.init(this.fragment)
                .permissions(this.permlist)
                .onExplainRequestReason(new ExplainReasonCallback() {
                    @Override
                    public void onExplainReason(@NonNull ExplainScope scope, @NonNull List<String> deniedList) {
                        scope.showRequestReasonDialog(deniedList, "Core fundamental are based on these permissions", "OK", "Cancel");
                    }
                })
                .onForwardToSettings(new ForwardToSettingsCallback() {
                    @Override
                    public void onForwardToSettings(@NonNull ForwardScope scope, @NonNull List<String> deniedList) {
                        scope.showForwardToSettingsDialog(deniedList, "You need to allow necessary permissions in Settings manually", "OK", "Cancel");
                    }
                })
                .request(new RequestCallback() {
                    @Override
                    public void onResult(boolean allGranted, @NonNull List<String> grantedList, @NonNull List<String> deniedList) {
                        if (allGranted) {
                            Log.d(TAG, "onResult: All permissions are granted");
                        } else {
                            Log.d(TAG, "onResult: These permissions are denied: $deniedList");
                        }
                    }
                });
    }
}
