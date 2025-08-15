package com.rtz.dinotes.permission.usecase;

import androidx.fragment.app.Fragment;

import java.util.List;

public interface RequestPermissionUsecase {
    void init(List<String> permlist, Fragment fragment);
    void run();
}
