package com.rtz.dinotes.permission.usecase;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public interface CheckPermissionUsecase {
    void run();
    void init(List<String> permlist,Fragment fragment);
    boolean isPermissionGranted(String permission);
    boolean isAllGranted();
    ArrayList<String> getPermissionsDenied();
}
