package com.app.psone.archi;
import com.app.psone.pages.MxActivityAnimation;
import com.app.psone.util.MhPreferences;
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
    MxActivityAnimation providesMxAnimation(){
        return new MxActivityAnimation();
    }
    @Provides
    @Singleton
    MhPreferences providesMhPreferences(){
        return new MhPreferences();
    }
}

