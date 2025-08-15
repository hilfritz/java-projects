package com.rtz.dinotes.permission.usecase;

import androidx.fragment.app.Fragment;

import com.permissionx.guolindev.PermissionMediator;
import com.permissionx.guolindev.PermissionX;

import java.util.ArrayList;
import java.util.List;

public class CheckPermissionImpl implements CheckPermissionUsecase{
    Fragment fragment;
    List<String> permlist = new ArrayList<>();
    @Override
    public void run() {

    }

    @Override
    public void init(List<String> permlist, Fragment fragment) {
        this.permlist.clear();
        this.fragment = fragment;
        this.permlist.addAll(permlist);
    }

    @Override
    public boolean isPermissionGranted(String permission) {
        return PermissionX.isGranted(fragment.getContext(),permission);
    }

    @Override
    public boolean isAllGranted() {
        for (String s: this.permlist
             ) {
            if (!isPermissionGranted(s)){
                return false;
            }
        }
        return true;
    }


    @Override
    public ArrayList<String> getPermissionsDenied() {
        ArrayList<String> deniedPermissions = new ArrayList<>();
        permlist.forEach(s -> {
            if (isPermissionGranted(s)==false){
                deniedPermissions.add(s);
            }
        });
        return deniedPermissions;
    }
}
