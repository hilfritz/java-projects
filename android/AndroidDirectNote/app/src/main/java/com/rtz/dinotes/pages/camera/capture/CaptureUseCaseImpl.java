package com.rtz.dinotes.pages.camera.capture;

import com.rtz.dinotes.util.FileUtil;

import java.io.File;
import java.text.SimpleDateFormat;

import javax.inject.Inject;

public class CaptureUseCaseImpl implements CaptureUseCase{
    @Inject
    FileUtil fileUtil;
    @Override
    public File generateTempCaptureFile(String fileName) {
        return  fileUtil.getNewTempCameraImaeg(generateTempCaptureDirectory(fileName));
    }

    @Override
    public File generateTempCaptureDirectory(String directoryName) {
        return fileUtil.getTempCameraCaptureOutputDirectory(directoryName);
    }

    @Override
    public void run() {
        String fileName = generateFileName();
        File tempDir = generateTempCaptureDirectory(CameraPresenter.PHOTO_DIR.DRAFT.name());
        File capturedFile = generateTempCaptureFile(fileName);
    }

    @Override
    public void init() {
        File tempDir = generateTempCaptureDirectory(CameraPresenter.PHOTO_DIR.DRAFT.name());
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
    }

    @Override
    public String generateFileName() {
        String name = new SimpleDateFormat("yyyyMMddHHmmss").format(System.currentTimeMillis()) + ".jpg";
        return name;
    }
}
