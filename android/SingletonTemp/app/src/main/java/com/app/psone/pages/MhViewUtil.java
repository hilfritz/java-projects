package com.app.psone.pages;

import android.os.Handler;
import android.os.Looper;

public class MhViewUtil {
    private Handler handler;
    public MhViewUtil(){
        handler = new Handler(Looper.getMainLooper());
    }

    public void init() {

    }

    public interface UpdateUi{
        void run();
    }
    public void run(UpdateUi updateUi, long delay){
        if (updateUi!=null)
            handler.postDelayed(updateUi::run,delay);
    }
    public void run(UpdateUi updateUi){
        if (updateUi!=null) {
            handler.post(updateUi::run);
        }
    }
}
