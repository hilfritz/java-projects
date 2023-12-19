package com.app.psone.pages;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public class MhLinearLayout extends LinearLayout {

    private static final float HALF_ALPHA = 0.5f; // 50% alpha value
    private static final float SCALE_FACTOR = 0.9f;
    private static final long ANIMATION_DURATION = 300;
    private AnimatorSet scaleDownAnimatorSet;
    private AnimatorSet scaleUpAnimatorSet;


    public MhLinearLayout(Context context) {
        super(context);
        init();
    }

    public MhLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setClickable(true);
        setFocusable(true);


        // Initialize the scaling down animation
        ObjectAnimator alphaDown = ObjectAnimator.ofFloat(this, "alpha", HALF_ALPHA);
        ObjectAnimator scaleXDown = ObjectAnimator.ofFloat(this, "scaleX", SCALE_FACTOR);
        ObjectAnimator scaleYDown = ObjectAnimator.ofFloat(this, "scaleY", SCALE_FACTOR);
        scaleDownAnimatorSet = new AnimatorSet();
        scaleDownAnimatorSet.playTogether(alphaDown, scaleXDown, scaleYDown);
        scaleDownAnimatorSet.setDuration(ANIMATION_DURATION);

        // Initialize the scaling up animation
        ObjectAnimator alphaUp = ObjectAnimator.ofFloat(this, "alpha", 1.0f);
        ObjectAnimator scaleXUp = ObjectAnimator.ofFloat(this, "scaleX", 1.0f);
        ObjectAnimator scaleYUp = ObjectAnimator.ofFloat(this, "scaleY", 1.0f);
        scaleUpAnimatorSet = new AnimatorSet();
        scaleUpAnimatorSet.playTogether(alphaUp, scaleXUp, scaleYUp);
        scaleUpAnimatorSet.setDuration(ANIMATION_DURATION);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        // Apply a 50% alpha to the background when touched
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            setAlpha(HALF_ALPHA);
            // Scale down to 90% on touch
            //setScaleX(SCALE_FACTOR);
            //setScaleY(SCALE_FACTOR);
            scaleDownAnimatorSet.start();
        } else if (event.getAction() == MotionEvent.ACTION_UP || event.getAction() == MotionEvent.ACTION_CANCEL) {
            setAlpha(1.0f);
            //MhViewGroupUtil.delayOnUiThread(() -> setAlpha(1.0f), 200);
            // Reset to original size on release or cancel
            //setScaleX(1.0f);
            //setScaleY(1.0f);
            scaleUpAnimatorSet.start();
        }
        return super.onTouchEvent(event);
    }
}
