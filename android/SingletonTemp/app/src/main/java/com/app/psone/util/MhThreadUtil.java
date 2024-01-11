package com.app.psone.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.app.psone.archi.MhRxUtil;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;

public class MhThreadUtil {
    private static final String TAG = MhThreadUtil.class.getName();
    public interface DelayedTaskCallback {
        void onTaskCompleted();
    }
    public interface BackgroundTaskCallback {
        void onBackgroundTaskCompleted();
    }
    private Disposable disposable;
    private Handler handler;

    public MhThreadUtil() {
        handler = new Handler(Looper.getMainLooper());
    }

    public void executeDelayedTask(long delayMillis, DelayedTaskCallback callback) {
        disposable = Observable.timer(delayMillis, TimeUnit.MILLISECONDS)
                .subscribeOn(MhRxUtil.ioThread)
                .observeOn(MhRxUtil.uiThread)
                .subscribe(result -> {
                    //destroy();
                    handler.post(callback::onTaskCompleted);
                });
    }
    public void executeDelayedTaskThenDestroy(long delayMillis, DelayedTaskCallback callback) {
        disposable = Observable.timer(delayMillis, TimeUnit.MILLISECONDS)
                .subscribeOn(MhRxUtil.ioThread)
                .observeOn(MhRxUtil.uiThread)
                .subscribe(result -> {
                    handler.post(() -> {
                        callback.onTaskCompleted();
                        destroy();
                    });
                });
    }

    // Make sure to dispose of the subscription when it's no longer needed
    public void cancelDelayedTask() {
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }

    }
    public void destroy(){
        cancelDelayedTask();
        //handler = null;
    }

    public void executeBackgroundTask(Callable<Boolean> backgroundTask, BackgroundTaskCallback callback) {
        disposable = Observable.fromCallable(backgroundTask)
                .subscribeOn(MhRxUtil.ioThread)
                .observeOn(MhRxUtil.ioThread)
                .subscribe(result -> {
                    if (callback==null){
                        Log.d(TAG, "executeBackgroundTask: ");
                        return;
                    }
                    handler.post(() -> callback.onBackgroundTaskCompleted());
                });
    }
    public void executeBackgroundTaskThenUpdateUi(Callable<Boolean> backgroundTask, BackgroundTaskCallback callback) {
        disposable = Observable.fromCallable(backgroundTask)
                .subscribeOn(MhRxUtil.ioThread)
                .observeOn(MhRxUtil.uiThread)
                .subscribe(result -> {
                    if (callback==null){
                        Log.d(TAG, "executeBackgroundTask: ");
                        return;
                    }
                    handler.post(() -> callback.onBackgroundTaskCompleted());
                });
    }
}
