package com.app.psone.pages;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;

import com.app.psone.R;

public class MhDialog {
    public static final int FADE = R.style.MhDialogFadeFastAnimation;
    public static final int SLIDE_HORIZONTAL = R.style.SlidingDialogAnimationLeftRight;
    public static final int SLIDE_VERTICAL = R.style.SlidingDialogAnimationVertical;

    public static final void showDialog(Context context, int animType){
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().getAttributes().windowAnimations = animType;
        }
        dialog.setContentView(R.layout.dialog_fullscreen);

        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        dialog.show();
    }

}

