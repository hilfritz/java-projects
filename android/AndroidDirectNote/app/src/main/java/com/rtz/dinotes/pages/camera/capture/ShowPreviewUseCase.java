package com.rtz.dinotes.pages.camera.capture;

import java.io.File;

public interface ShowPreviewUseCase {
    public interface View{
        void showImage(File file);
        void hideCaptureButton();
    }
    public interface Model{

    }
}
