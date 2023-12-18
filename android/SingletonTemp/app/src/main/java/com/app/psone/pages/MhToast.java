package com.app.psone.pages;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.app.psone.R;

public class MhToast {
    private static Toast currentToast;

    private MhToast() {
        // Private constructor to prevent instantiation
    }

    public static void showToast(Context context, String message) {
        if (currentToast != null) {
            // Cancel the current Toast to replace it with a new message
            currentToast.cancel();
        }

        // Create a new Toast
        Toast toast = new Toast(context);
        View layout = LayoutInflater.from(context).inflate(R.layout.mh_toast, null);
        TextView text = layout.findViewById(R.id.toastText);
        text.setText(message);

        toast.setView(layout);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL, 0, 100);
        toast.show();

        // Set the currentToast to the new Toast
        currentToast = toast;
    }
}
