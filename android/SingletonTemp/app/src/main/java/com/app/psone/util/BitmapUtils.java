package com.app.psone.util;


import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;

import com.app.psone.R;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class BitmapUtils {

    public static long getBitmapSizeInBytes(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        return byteArray.length;
    }

    public static double getBitmapSizeInMB(Bitmap bitmap) {
        long sizeInBytes = getBitmapSizeInBytes(bitmap);
        return sizeInBytes / (1024.0 * 1024.0); // Convert bytes to megabytes
    }

    public static void logBitmapSize(Bitmap bitmap) {
        double sizeInMB = getBitmapSizeInMB(bitmap);
        Log.d("BitmapUtils", "Bitmap size: " + sizeInMB + " MB");
    }
    public static String getBitmapSizeLog(Bitmap bitmap) {
        double sizeInMB = getBitmapSizeInMB(bitmap);
        return "Bitmap size: " + sizeInMB + " MB";
    }
    public static String getBitmapByteSizeLog(Bitmap bitmap) {
        double sizeInMB = getBitmapSizeInBytes(bitmap);
        return "Bitmap size: " + sizeInMB + " MB";
    }

    public static File saveBitmapToFile(Context context, Bitmap bitmap, String fileName) {
        // Get the directory for storing images
        File directory = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(R.string.app_name));
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Create a file to save the bitmap
        File file = new File(directory, fileName);

        try {
            // Create a file output stream
            FileOutputStream fos = new FileOutputStream(file);

            // Compress the bitmap to PNG format with 100% quality and write it to the file
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);

            // Close the file output stream
            fos.close();

            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    public static File saveBitmapAsJpeg(Context context, Bitmap bitmap, String fileName, int quality) {
        // Get the directory for storing images
        File directory = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(R.string.app_name));
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Create a file to save the JPEG
        File file = new File(directory, fileName);

        try {
            // Create a file output stream
            FileOutputStream fos = new FileOutputStream(file);

            // Compress the bitmap to JPEG format with the specified quality and write it to the file
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, fos);

            // Close the file output stream
            fos.close();

            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}