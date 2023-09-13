package com.rtz.dinotes.permission;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.Fragment;

import java.util.List;

public interface AppPermissionRepo {
    void init(Fragment context);
    void init(Context activity);
    void run();
    void requestPermissions(List<String> permissionString);
    boolean isAllRequestedApproved();
    boolean isCameraPermissionsGranted();
}
