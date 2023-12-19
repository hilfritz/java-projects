package com.app.psone.pages;

import android.os.Handler;

public class MhViewGroupUtil {
    public interface UpdateUi{
        void run();
    }
    public static void delayOnUiThread(UpdateUi updateUi, long delay){
        new Handler().postDelayed(updateUi::run,delay);
    }
}
