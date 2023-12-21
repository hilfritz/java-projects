package com.app.psone.util;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
public class MhDisplayUtils {
    public static int getScreenWidth(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        }
        return 0; // Return 0 in case of an error
    }

    public static int getScreenHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        return 0; // Return 0 in case of an error
    }
    public static int getSmallestWidth(Context context){
        int screenWidth = getScreenWidth(context);
        int screenHeight = getScreenHeight(context);
        if (screenWidth < screenHeight){
            return screenWidth;
        }
        if (screenHeight < screenWidth){
            return screenHeight;
        }
        return screenWidth;
    }

}
