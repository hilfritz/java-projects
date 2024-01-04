package com.app.psone.util;

import android.content.Context;
import android.os.Environment;

import com.app.psone.R;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class FileUtil {
    public static long getFileSizeInBytes(File file) {
        return file.length();
    }

    public static double getFileSizeInKB(File file) {
        return getFileSizeInBytes(file) / 1024.0; // Convert bytes to kilobytes
    }

    public static double getFileSizeInMB(File file) {
        return getFileSizeInKB(file) / 1024.0; // Convert kilobytes to megabytes
    }

    public static void main(String[] args) {
        // Example usage:
        File yourFile = new File("path/to/your/file.txt"); // Replace with your file path
        long fileSizeInBytes = FileUtil.getFileSizeInBytes(yourFile);
        double fileSizeInKB = FileUtil.getFileSizeInKB(yourFile);
        double fileSizeInMB = FileUtil.getFileSizeInMB(yourFile);

        System.out.println("File size in bytes: " + fileSizeInBytes + " bytes");
        System.out.println("File size in kilobytes: " + fileSizeInKB + " KB");
        System.out.println("File size in megabytes: " + fileSizeInMB + " MB");
    }

    public static final File getExternalPictureFilesDirectory(Context context, String appName){
        File directory = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(R.string.app_name));
        if (!directory.exists()) {
            directory.mkdirs();
        }
        return directory;
    }

    public static final File createCapturedImageFile(File destinationDirectory) {
        // Create an image file name

        String timeStamp = DateUtil.dateDefaultLocaleToFilenameString(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";

        try {
            File image = File.createTempFile(
                    imageFileName,  /* prefix */
                    ".jpg",         /* suffix */
                    destinationDirectory      /* directory */
            );
            return image;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
