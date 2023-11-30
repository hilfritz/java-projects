package com.rtz.dghilt.archi;

import com.rtz.dghilt.pages.about.AboutPresenter;
import com.rtz.dghilt.pages.about.AboutPresenterImpl;
import com.rtz.dghilt.pages.home.HomePresenter;
import com.rtz.dghilt.pages.home.HomePresenterImpl;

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
    AboutPresenter provideAppPresenter(){
        return new AboutPresenterImpl();
    }

    @Provides
    @Singleton
    HomePresenter provideHomePresenter(){
        return new HomePresenterImpl();
    }
}
