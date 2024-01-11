package com.app.psone.util;

import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

import com.app.psone.R;

public class MhFDialogUtil {

    public static void showCustomDialog(FragmentActivity activity, DialogFragment dialogFragment, String tag) {
        FragmentManager fragmentManager = activity.getSupportFragmentManager();
        dialogFragment.show(fragmentManager, tag);
    }

    public static void showCustomDialogWithAnimation(FragmentActivity activity, DialogFragment dialogFragment, String tag) {
        FragmentManager fragmentManager = activity.getSupportFragmentManager();
        dialogFragment.show(fragmentManager, tag);
        //dialogFragment.getDialog().getWindow().getAttributes().windowAnimations = R.style.MhDialogFadeAnimation;
    }

    public static void showCustomDialogWithAnimationAndArgs(FragmentActivity activity, DialogFragment dialogFragment, String tag, Bundle args) {
        dialogFragment.setArguments(args);
        showCustomDialogWithAnimation(activity, dialogFragment, tag);
    }
}
