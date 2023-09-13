package com.rtz.dinotes.pages.camera.capture;

import androidx.camera.core.ImageCapture;

import java.io.File;

public interface CaptureUseCase {
    public interface View{
        ImageCapture.OutputFileOptions getCaptureOptions(File tempCapturePhoto);
    }
    public interface Model{

    }

    File generateTempCaptureFile(String fileName);
    File generateTempCaptureDirectory(String directoryName);
    void run();

    void init();
    String generateFileName();

    public interface Presenter{

    }
}
