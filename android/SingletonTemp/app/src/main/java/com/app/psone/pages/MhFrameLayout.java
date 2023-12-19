package com.app.psone.pages;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;


public class MhFrameLayout extends FrameLayout {

    private static final float HALF_ALPHA = 0.5f; // 50% alpha value

    public MhFrameLayout(Context context) {
        super(context);
        init();
    }

    public MhFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setClickable(true);
        setFocusable(true);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        // Apply a 50% alpha to the background when touched
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            setAlpha(HALF_ALPHA);
        } else if (event.getAction() == MotionEvent.ACTION_UP || event.getAction() == MotionEvent.ACTION_CANCEL) {
            // Reset alpha when touch is released or canceled
            setAlpha(1.0f);
        }
        return super.onTouchEvent(event);
    }
}
