package com.rtz.dinotes.pages.camera.capture;

import androidx.camera.core.ImageCapture;
import androidx.camera.lifecycle.ProcessCameraProvider;

import com.google.common.util.concurrent.ListenableFuture;

import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public interface CameraPresenter {
    public static enum PHOTO_DIR{
        DRAFT("draft"),
        PROD("prod");

        private String name;
        PHOTO_DIR(String draft) {
            this.name = draft;
        }
    }


    void init(View view, Model model);
    void init();
    void run();
    public interface View{
        void back();

    }

    public interface Model{


    }

}
