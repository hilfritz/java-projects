package com.app.psone.util;

import java.io.File;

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
}
