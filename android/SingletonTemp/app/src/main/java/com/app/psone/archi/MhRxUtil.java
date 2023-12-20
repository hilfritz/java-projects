package com.app.psone.archi;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class MhRxUtil {
    public static final Scheduler ioThread = Schedulers.io();
    public static final Scheduler uiThread = AndroidSchedulers.mainThread();
    public MhRxUtil(){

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

    public static final void dispose(Disposable disposable){
        if (disposable==null)
            return;
        if (!disposable.isDisposed())
            disposable.dispose();
    }

}
