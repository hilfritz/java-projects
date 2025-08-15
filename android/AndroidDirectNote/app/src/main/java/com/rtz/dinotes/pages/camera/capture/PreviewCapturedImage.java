package com.rtz.dinotes.pages.camera.capture;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;

import com.bumptech.glide.Glide;
import com.rtz.dinotes.R;
import com.rtz.dinotes.util.DisplayUtil;
import com.rtz.dinotes.util.ImageLoader;

import javax.inject.Inject;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.SingleObserver;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class PreviewCapturedImage {

    private static final String TAG = "PreviewCapturedImage";
    DisplayUtil displayUtil;

    int width = 0;
    int height = 0;

    public PreviewCapturedImage(DisplayUtil displayUtil){
        this.displayUtil = displayUtil;

    }

    public void showPreview(FragmentActivity activity, Uri imageUri){
        width = (int) (displayUtil.getScreenWidth() * 0.7);
        height = (int) (displayUtil.getScreenHeight() * 0.6);
        Log.d(TAG, "showPreview: width: "+width+" orig:"+displayUtil.getScreenWidth());
        Log.d(TAG, "showPreview: height: "+height+" orig:"+displayUtil.getScreenHeight());
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        LayoutInflater inflater = activity.getLayoutInflater();
        View customView = inflater.inflate(R.layout.dialog_captured_image_preview, null);
        //RelativeLayout rlayout = (RelativeLayout) customView.findViewById(R.id.rLayout);
        //RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(
        //        width, // Specify the desired width
        //        height // Specify the desired height
        //);
        //rlayout.setLayoutParams(layoutParams);
        // Update the width and height programmatically
        //ViewGroup.LayoutParams layoutParams = rlayout.getLayoutParams();
        //layoutParams.width = width;
        //layoutParams.height = height;
        //rlayout.setLayoutParams(layoutParams);

        builder.setView(customView);
        AlertDialog dialog = builder.create();
        //dialog.getWindow().setLayout(width, height);


        ImageView imageView = customView.findViewById(R.id.previewImage);
        Glide.with(activity).load(imageUri).centerCrop().into(imageView);

     /*   ImageLoader.loadImageFromUri(activity, imageUri)
                .subscribeOn(Schedulers.io())
                //.observeOn(AndroidSchedulers.mainThread())
                .observeOn(Schedulers.io())
                .subscribe(new SingleObserver<Bitmap>() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {
                        Log.d(TAG, "onSubscribe: dispose");
                        //suxwd.dispose();
                    }

                    @Override
                    public void onSuccess(@NonNull Bitmap bitmap) {
                        Log.d(TAG, "onSuccess: ");
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                imageView.setImageBitmap(bitmap);
                            }
                        });

                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        Log.d(TAG, "onError: ");
                        e.printStackTrace();
                    }
                });
*/
        TextView retakeBtn = customView.findViewById(R.id.retakeButton);
        TextView confirmButton = customView.findViewById(R.id.confirmButton);
        retakeBtn.setOnClickListener(i ->{
            dialog.dismiss();
        });
        confirmButton.setOnClickListener(i->{
            dialog.dismiss();
        });
        // Show the dialog
        dialog.show();
    }
}
