package com.rtz.dghilt.archi;

import javax.inject.Singleton;

import dagger.Component;

@Singleton
@Component(modules = {AppModule.class})
public interface AppComponent {


    @Component.Builder
    interface Builder{

        AppComponent build();
    }

}
