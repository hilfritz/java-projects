package com.app.psone.archi;
import com.app.psone.data.database.AppDatabase;
import com.app.psone.data.database.AppDatabaseImpl;
import com.app.psone.pages.MhActivityAnimation;
import com.app.psone.pages.camera.MhCamera;
import com.app.psone.pages.camera.MhCameraImpl;
import com.app.psone.util.MhPreferences;
import com.app.psone.util.MhThreadUtil;
import com.app.psone.util.MhViewUtil;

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
    MhViewUtil providesmhViewUtil(){
        return new MhViewUtil();
    }

    @Provides
    @Singleton
    MhActivityAnimation providesMxAnimation(){
        return new MhActivityAnimation();
    }
    @Provides
    @Singleton
    MhPreferences providesMhPreferences(){
        return new MhPreferences();
    }

    @Provides
    @Singleton
    AppDatabase providesAppDb(){
        return new AppDatabaseImpl();
    }

    @Provides
    @Singleton
    MhCamera provideMhCamera() {
        return new MhCameraImpl();
    }

    @Provides
    @Singleton
    MhThreadUtil providesMhThreadUtil(){
        return new MhThreadUtil();
    }

}

