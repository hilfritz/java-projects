package com.app.psone.pages;

import android.view.View;

public class MhOnClickListener implements View.OnClickListener {

    private static final long DEFAULT_DELAY_MILLIS = 500; //
    private long lastClickTime;
    private long delayMillis;
    private View.OnClickListener onClickListener;

    public MhOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        this.delayMillis = DEFAULT_DELAY_MILLIS;
    }

    public MhOnClickListener(View.OnClickListener onClickListener, long delayMillis) {
        this.onClickListener = onClickListener;
        this.delayMillis = delayMillis;
    }

    @Override
    public void onClick(View v) {
        long currentTime = System.currentTimeMillis();
        // Check if the time difference between the current click and the last click is greater than the delay
        if (currentTime - lastClickTime > delayMillis) {
            // If the delay has passed, execute the onClickListener
            if (onClickListener != null) {
                onClickListener.onClick(v);
            }
            lastClickTime = currentTime; // Update the last click time
        }
        // Otherwise, ignore the click (within the specified delay)
    }
}
