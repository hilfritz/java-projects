package com.app.psone.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.app.psone.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.signature.ObjectKey;

public class MhImageViewUtil {
    private static final String TAG = MhImageViewUtil.class.getName();

    public static void loadImage(Context context, Bitmap bitmap, ImageView imageView){
        Glide.with(context)
                .load(bitmap)
                .placeholder(R.drawable.gif_loading)
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //Log.e(TAG, "onLoadFailed: unable to load image error", e);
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
    }

    public static void loadImage(Context context, String imageUrl, ImageView imageView){
        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.gif_loading)
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //Log.e(TAG, "onLoadFailed: unable to load image error", e);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail "+imageUrl);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail "+imageUrl, e);
                        return false; // Allow Glide to continue trying to load the image
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        // Image loaded successfully
                        return false; // Return false to allow Glide to handle the resource ready event
                    }
                })
                .into(imageView);
    }

    public static void forceReloadImage(Context context, String imageUrl, ImageView imageView) {
        RequestOptions requestOptions = new RequestOptions()
                .skipMemoryCache(true)
                .signature(new ObjectKey(System.currentTimeMillis()))
                .centerInside()
                .diskCacheStrategy(DiskCacheStrategy.NONE);
        //RequestOptions requestOptions = new RequestOptions().signature(new ObjectKey(System.currentTimeMillis()));

        Glide.with(context)
                .load(imageUrl)
                .apply(requestOptions)
                .dontAnimate()
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //Log.e(TAG, "onLoadFailed: unable to load image error", e);
                        Log.e(TAG, "onLoadFailed: forceReloadImage: image load fail "+imageUrl);
                        Log.e(TAG, "onLoadFailed: forceReloadImage: image load fail "+imageUrl, e);
                        return false; // Allow Glide to continue trying to load the image
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        // Image loaded successfully
                        return false; // Return false to allow Glide to handle the resource ready event
                    }
                })
                .into(imageView);
    }
}
