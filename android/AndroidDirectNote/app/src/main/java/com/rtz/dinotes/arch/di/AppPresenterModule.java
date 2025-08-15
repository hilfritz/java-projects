package com.rtz.dinotes.arch.di;

import com.rtz.dinotes.pages.camera.capture.CameraPresenter;
import com.rtz.dinotes.pages.camera.capture.CameraPresenterImpl;

import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public abstract class AppPresenterModule {
    @Binds
    public abstract CameraPresenter bindInterface(CameraPresenterImpl b);
}
