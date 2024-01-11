package com.app.psone.pages;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.app.psone.R;
import com.app.psone.util.MhAnimationUtil;
import com.bumptech.glide.Glide;

public class MhLayoutLoadingView extends RelativeLayout {

    public boolean firstRun = true;
    private ImageView loadingGif;
    private RelativeLayout relativeLayout;

    private TextView loadingText1;
    private TextView loadingText2;

    public MhLayoutLoadingView(Context context) {
        super(context);

        init(context);

    }

    public MhLayoutLoadingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);

    }

    public MhLayoutLoadingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);

    }


    private void showLoading(){
        MhAnimationUtil.fadeInAndScaleUpViewVisible(relativeLayout);


    }
    private void hideLoading(){
        MhAnimationUtil.fadeViewToGone(relativeLayout);

    }

    public void toggle(){
        if (relativeLayout.getVisibility()== View.VISIBLE){
            showDataView();
        }else{
            showLoadingView();
        }
    }
    public void showDataView(){
        hideLoading();
        //updateNonDefaultViewsVisibility((ViewGroup) relativeLayout.getParent(), View.VISIBLE);
        updateNonDefaultViewsVisibilityAnimated((ViewGroup) relativeLayout.getParent(), View.VISIBLE);
    }
    public void showLoadingView(){
        showLoading();
        //updateNonDefaultViewsVisibility((ViewGroup) relativeLayout.getParent(), View.GONE);
        updateNonDefaultViewsVisibilityAnimated((ViewGroup) relativeLayout.getParent(), View.GONE);
    }


    public void toggleShowData(){
        if (relativeLayout.getVisibility()== View.VISIBLE){
            hideLoading();
        }else{
            showLoading();
        }
    }


    private void updateNonDefaultViewsVisibility(ViewGroup viewGroup, int visibility) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View child = viewGroup.getChildAt(i);
            if (child instanceof ViewGroup) {
                updateNonDefaultViewsVisibility((ViewGroup) child, visibility);
            } else {
                if (!isIdDefault(child)){
                    child.setVisibility(visibility);
                }
            }
        }
    }

    private void updateNonDefaultViewsVisibilityAnimated(ViewGroup viewGroup, int visibility) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View child = viewGroup.getChildAt(i);
            if (child instanceof ViewGroup) {
                updateNonDefaultViewsVisibilityAnimated((ViewGroup) child, visibility);
            } else {
                if (!isIdDefault(child)){
                    //child.setVisibility(visibility);
                    if(visibility==View.VISIBLE){
                        MhAnimationUtil.fadeInAndScaleUpViewVisible(child);
                    }else{
                        MhAnimationUtil.fadeViewToGone(child);
                    }
                }
            }
        }
    }

    private boolean isIdDefault(View child){
        return child.getId() == R.id.loading_gif
                || child.getId() == R.id.loading_text_1
                || child.getId() == R.id.loading_text_2
                || child.getId() == R.id.relative_layout
                || child.getId() == R.id.linearl ;
    }


    public void showData(){


    }

    public void hideData(){

    }

    private void init(Context context) {
        inflate(context, R.layout.mh_layoutloading_view, this);
        relativeLayout = findViewById(R.id.relative_layout);
        loadingGif = findViewById(R.id.loading_gif);
        loadingText1 = findViewById(R.id.loading_text_1);
        loadingText2 = findViewById(R.id.loading_text_2);
        //SHOW LOADING
        Glide.with(this)
                .asGif()
                .load(R.drawable.gif_loading)
                .into(loadingGif);

    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        showLoadingView();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                showDataView();
            }
        }, 5000);
/*
        // Iterate through child views
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = getChildAt(i);

            // Do something with each child view
            // For example, if the child is a TextView, you can set its text
            if (child instanceof TextView) {
                ((TextView) child).setText("Child " + (i + 1));
            }
        }*/
    }


    // Add getter and setter methods for the views as needed
}
