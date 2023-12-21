package com.app.psone.pages;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.app.psone.R;
import com.app.psone.util.MhImageViewUtil;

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

    public static void showDialog(Context context, Bitmap bitmap, int animType){
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().getAttributes().windowAnimations = animType;
        }
        dialog.setContentView(R.layout.dialog_fullscreen);


        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        RelativeLayout rl = (RelativeLayout)dialog.findViewById(R.id.relative_layout);
        View inflatedView = inflateView(context, R.layout.item_photo, rl);
        ImageView imageView = (ImageView)inflatedView.findViewById(R.id.imageView);
        MhImageViewUtil.loadImage(context,bitmap, imageView);
        rl.addView(inflatedView);
        dialog.show();
    }

    public static void showDialog(Context context, String url, int animType){
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().getAttributes().windowAnimations = animType;
        }
        dialog.setContentView(R.layout.dialog_fullscreen);


        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        RelativeLayout rl = (RelativeLayout)dialog.findViewById(R.id.relative_layout);
        View inflatedView = inflateView(context, R.layout.item_photo, rl);
        ImageView imageView = (ImageView)inflatedView.findViewById(R.id.imageView);
        MhImageViewUtil.loadImage(context,url, imageView);
        rl.addView(inflatedView);
        dialog.show();
    }
    private static View inflateView(Context context, int layoutResId, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        return inflater.inflate(layoutResId, parent, false);
    }


}

