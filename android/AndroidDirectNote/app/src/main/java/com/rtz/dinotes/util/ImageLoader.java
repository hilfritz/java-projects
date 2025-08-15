package com.rtz.dinotes.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;

import java.io.InputStream;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ImageLoader {
    public static Single<Bitmap> loadImageFromUri(Context context, Uri imageUri) {
        return Single.create(emitter -> {
            try {
                // Open an InputStream from the image URI
                InputStream inputStream = context.getContentResolver().openInputStream(imageUri);

                // Decode the InputStream into a Bitmap
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

                // Close the InputStream
                if (inputStream != null) {
                    inputStream.close();
                }

                // Emit the loaded Bitmap
                emitter.onSuccess(bitmap);
            } catch (Exception e) {
                Log.e("ImageLoader", "Error loading image from URI: " + e.getMessage());
                emitter.onError(e);
            }
        });
    }
}
