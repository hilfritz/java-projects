package com.app.psone.archi;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class MhRx {
    public static final Scheduler ioThread = Schedulers.io();
    public static final Scheduler uiThread = AndroidSchedulers.mainThread();
    public MhRx(){

    }

    public static Observable<String> getDummyIo(String str){
        return Observable.just(str)
                .observeOn(ioThread)
                .subscribeOn(ioThread);
    }
    public static Observable<String> getDummyUi(String str){
        return Observable.just(str)
                .observeOn(uiThread)
                .subscribeOn(uiThread);
    }


}
