package com.app.psone.pages;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.Nullable;

import com.app.psone.R;
import com.app.psone.util.MhDisplayUtils;
import com.app.psone.util.MhImageViewUtil;
import com.app.psone.util.MhThreadUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;

import java.io.File;

public class MhDialog {
    public static final String TAG = "MhDialog";
    public static final int FADE = R.style.MhActivityFadeInOut;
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

    public static void showFsDialog(Context context, String url, int animType){

        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow()!=null) {
            Log.d(TAG, "showFsDialog: window ok");
            //dialog.getWindow().getAttributes().windowAnimations = animType;
            dialog.getWindow().setWindowAnimations(R.style.MhDialogFadeAnimation);

        }else{
            Log.d(TAG, "showFsDialog: window null");

        }
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        //dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.RED));
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);



        dialog.setContentView(R.layout.dialog_fullscreen2);


        // Get a reference to the dialog content
        //View dialogContent = dialog.findViewById(R.id.root);
        //RelativeLayout rl = (RelativeLayout)dialog.findViewById(R.id.relative_layout);
        //View inflatedView = inflateView(context, R.layout.item_photo, rl);
        ImageView imageView = (ImageView)dialog.findViewById(R.id.image);

        new MhThreadUtil().executeDelayedTaskThenDestroy(400, () -> imageView.startAnimation(AnimationUtils.loadAnimation(context, R.anim.pulse)));

        //MhImageViewUtil.loadImage(context,url, imageView);
        /*Glide.with(context)
                .load(url)
                .into(imageView);*/
        int smallestWidth = (int) (MhDisplayUtils.getSmallestWidth(context) * 0.98);
        //int screenHeight = MhDisplayUtils.getScreenHeight(context);
        Glide.with(context)
                .load(url)
                .override(smallestWidth, smallestWidth)
                //.fitCenter()

                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //Log.e(TAG, "onLoadFailed: unable to load image error", e);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail "+url);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail ", e);
                        return false; // Allow Glide to continue trying to load the image
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        // Image loaded successfully
                        return false; // Return false to allow Glide to handle the resource ready event
                    }
                })
                .into(imageView);

        dialog.show();
    }


}

