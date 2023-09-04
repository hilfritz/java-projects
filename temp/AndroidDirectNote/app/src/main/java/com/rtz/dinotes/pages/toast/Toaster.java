package com.rtz.dinotes.pages.toast;

import android.content.Context;

public interface Toaster {
    public void init(Context context);
    public void sToast(String str);
    public void lToast(String str);
}
