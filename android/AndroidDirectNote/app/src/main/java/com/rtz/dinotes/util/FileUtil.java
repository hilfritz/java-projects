package com.rtz.dinotes.util;

import android.content.Context;

import java.io.File;
import java.text.SimpleDateFormat;

import javax.inject.Inject;

public class FileUtil {
    Context context;
    @Inject
    void FileUtil(){

    }

    public void init(Context activity){
        this.context = activity;
    }


    public File getTempCameraCaptureOutputDirectory(String directoryName) {
        File mediaDir = new File(
                context.getExternalMediaDirs()[0],
                directoryName
        );
        if (!mediaDir.exists()) {
            if (!mediaDir.mkdirs()) {
                return null;
            }
        }
        return mediaDir;
    }
    public File getNewTempCameraImaeg(File outputDirectory){
        return new File(outputDirectory, new SimpleDateFormat("yyyyMMddHHmmss").format(System.currentTimeMillis()) + ".jpg");
    }
}
