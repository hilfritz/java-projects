package com.rtz.dinotes.arch.di;

import com.rtz.dinotes.nav.AppNavigation;
import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.permission.AppPermissionRepo;
import com.rtz.dinotes.util.DisplayUtil;
import com.rtz.dinotes.util.FileUtil;

import javax.inject.Singleton;

import dagger.Component;

@Singleton
@Component(modules = {AppModule.class})
public interface AppComponent {
    AppNavigation appNavigation();
    AppPermissionRepo appPermission();
    Toaster appToaster();

    DisplayUtil displayUtil();
    FileUtil fileUtil();

    @Component.Builder
    interface Builder{

        AppComponent build();
    }

}
