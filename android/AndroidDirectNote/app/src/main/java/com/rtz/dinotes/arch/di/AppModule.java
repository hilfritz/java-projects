package com.rtz.dinotes.arch.di;

import com.rtz.dinotes.nav.AppNavigation;
import com.rtz.dinotes.nav.AppNavigationImpl;
import com.rtz.dinotes.pages.camera.capture.CameraPresenter;
import com.rtz.dinotes.pages.camera.capture.CameraPresenterImpl;
import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.pages.toast.ToasterImpl;
import com.rtz.dinotes.permission.AppPermissionRepo;
import com.rtz.dinotes.permission.AppPermissionRepoImpl;
import com.rtz.dinotes.util.DisplayUtil;
import com.rtz.dinotes.util.FileUtil;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {
    @Provides
    @Singleton
    public AppNavigation provideAppNavigation(){
        return new AppNavigationImpl();
    }

    @Provides
    @Singleton
    public AppPermissionRepo provideAppPermission(){
        return new AppPermissionRepoImpl();
    }

    @Provides
    @Singleton
    public Toaster provideToaster(){
        return new ToasterImpl();
    }

    @Singleton
    @Provides
    public DisplayUtil provideDisplayUtil(){
        return new DisplayUtil();
    }

    @Singleton
    @Provides
    public FileUtil provideFileUtil() { return new FileUtil();}



    //@Singleton
    //@Provides
    //public CameraPresenter provideCameraPresenter() { return new CameraPresenterImpl();}


}
