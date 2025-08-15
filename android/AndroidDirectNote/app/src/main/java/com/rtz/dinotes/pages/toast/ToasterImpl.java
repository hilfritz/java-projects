package com.rtz.dinotes.pages.toast;

import android.content.Context;
import android.widget.Toast;

import javax.inject.Inject;

public class ToasterImpl implements Toaster {

     Context context;

     @Inject
     public ToasterImpl(){

     }

     @Override
     public void init(Context context) {
          this.context = context;
     }

     @Override
     public void lToast(String str) {
          Toast.makeText(context, str, Toast.LENGTH_LONG).show();
     }

     @Override
     public void sToast(String str) {
          Toast.makeText(context, str, Toast.LENGTH_SHORT).show();
     }
}
