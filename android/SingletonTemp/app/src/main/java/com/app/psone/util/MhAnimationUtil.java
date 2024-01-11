package com.app.psone.util;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;

public class MhAnimationUtil {
    private static final float SCALE_FROM = 0.5f;
    private static final float SCALE_TO = 1.0f;
    private static final float ALPHA_FROM = 0.0f;
    private static final float ALPHA_TO = 1.0f;
    private static final long DURATION = 300;
    private static final long DURATION_FAST1 = 200;
    private static final long DURATION_SLOW1 = 500;

    public static void fadeViewToVisible(View view) {
        AlphaAnimation fadeIn = new AlphaAnimation(ALPHA_FROM, ALPHA_TO);
        fadeIn.setDuration(DURATION); // Set your desired duration in milliseconds
        fadeIn.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        view.startAnimation(fadeIn);
    }
    public static void fadeViewToGone(View view) {
        AlphaAnimation fadeIn = new AlphaAnimation(ALPHA_TO, ALPHA_FROM);
        fadeIn.setDuration(DURATION); // Set your desired duration in milliseconds
        fadeIn.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(View.GONE);
                fadeIn.setAnimationListener(null);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        view.startAnimation(fadeIn);
    }

    public static void fadeInAndScaleUpViewVisible(View view) {


        // Fade-in animation
        AlphaAnimation fadeIn = new AlphaAnimation(ALPHA_FROM, ALPHA_TO);
        fadeIn.setDuration(DURATION); // Set your desired duration in milliseconds


        // Scale animation
        ScaleAnimation scaleAnimation = new ScaleAnimation(
                SCALE_FROM, SCALE_TO, // fromXScale, toXScale
                SCALE_FROM, SCALE_TO, // fromYScale, toYScale
                Animation.RELATIVE_TO_SELF, SCALE_FROM, // pivotXType, pivotXValue
                Animation.RELATIVE_TO_SELF, SCALE_FROM); // pivotYType, pivotYValue
        scaleAnimation.setInterpolator(new DecelerateInterpolator());
        scaleAnimation.setDuration(DURATION); // Set your desired duration in milliseconds

        // Animation set to run both animations simultaneously
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(fadeIn);
        animationSet.addAnimation(scaleAnimation);

        animationSet.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // Animation started
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Animation ended, make the view visible
                view.setVisibility(View.VISIBLE);
                fadeIn.setAnimationListener(null);
                scaleAnimation.setAnimationListener(null);
                animationSet.setAnimationListener(null);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // Animation repeated
            }
        });

        // Start the animation
        view.startAnimation(animationSet);
    }
    public static void setTextWithFade(final TextView textView, final CharSequence newText) {
        // Create a fade-out animation for the current text
        AlphaAnimation fadeOutAnimation = new AlphaAnimation(ALPHA_TO, ALPHA_FROM);
        fadeOutAnimation.setDuration(DURATION_SLOW1); // Set your desired duration in milliseconds

        // Set animation listener to change text and start fade-in animation when fade-out completes
        fadeOutAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // Animation started
            }
            @Override
            public void onAnimationEnd(Animation animation) {
                // Animation ended, change text and start fade-in animation
                textView.setText(newText);
                startFadeInAnimation(textView);
                fadeOutAnimation.setAnimationListener(null);
            }
            @Override
            public void onAnimationRepeat(Animation animation) {
                // Animation repeated
            }
        });

        // Start the fade-out animation
        textView.startAnimation(fadeOutAnimation);
    }

    private static void startFadeInAnimation(View textView) {
        // Create a fade-in animation for the new text
        AlphaAnimation fadeInAnimation = new AlphaAnimation(ALPHA_FROM, ALPHA_TO);
        fadeInAnimation.setDuration(DURATION); // Set your desired duration in milliseconds

        // Start the fade-in animation
        textView.startAnimation(fadeInAnimation);
    }

    public static void startFadeInAnimation(View textView, long duration) {
        // Create a fade-in animation for the new text
        AlphaAnimation fadeInAnimation = new AlphaAnimation(ALPHA_FROM, ALPHA_TO);
        fadeInAnimation.setDuration(duration); // Set your desired duration in milliseconds
        fadeInAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                textView.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        // Start the fade-in animation
        textView.startAnimation(fadeInAnimation);
    }

}
