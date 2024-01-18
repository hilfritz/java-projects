package com.app.psone.pages;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import com.app.psone.R;
import com.app.psone.util.MhDisplayUtils;
import com.app.psone.util.MhThreadUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MhFDialog extends DialogFragment {
    public static final String TAG = MhFDialog.class.getName();
    private List<Runnable> runnableList = new ArrayList<>();
    Animation inanimation;
    Animation outanimation;

    @Inject MhThreadUtil mhThreadUtil;

    private View view;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setStyle(DialogFragment.STYLE_NO_TITLE, R.style.SlidingDialogAnimationLeftRight);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fullscreen2, container, false);
        //view.setVisibility(View.GONE);

        inanimation = AnimationUtils.loadAnimation(inflater.getContext(), R.anim.fadein);
        outanimation = AnimationUtils.loadAnimation(inflater.getContext(), R.anim.fadeout);
        inanimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                ((ViewGroup)view.getParent()).setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        outanimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                ((ViewGroup)view.getParent()).setVisibility(View.GONE);

            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        //((ViewGroup)view.getParent()).setVisibility(View.GONE);
        return view;
    }




    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);

    }



    @Override
    public void onStart() {
        super.onStart();
        //getDialog().getWindow().setWindowAnimations(R.style.SlidingDialogAnimationLeftRight);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //Animation slideLeftToRight = AnimationUtils.loadAnimation(this, R.anim.slide_left_to_right);

        // Start the animation on the view
        //yourView.startAnimation(slideLeftToRight);
        //((ViewGroup)this.view.getParent()).setVisibility(View.GONE);
        //mhThreadUtil.executeDelayedTask(500, () -> this.view.startAnimation(inanimation));
        //this.view.startAnimation(inanimation);
        executeRunnableQueue();
    }

    @Override
    public void onResume() {
        super.onResume();
        //this.view.startAnimation(inanimation);
    }

    @Override
    public void onDestroyView() {
        //this.view.startAnimation(outanimation);
        super.onDestroyView();
    }

    public Runnable getShowImageRunnable(String url){
        return new Runnable() {
            @Override
            public void run() {
                showImage(url);
            }
        };
    }
    public void showImage(String url){
        ImageView imageView = (ImageView)view.findViewById(R.id.image);

        //new MhThreadUtil().executeDelayedTaskThenDestroy(400, () -> imageView.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.pulse)));

        //MhImageViewUtil.loadImage(context,url, imageView);
        /*Glide.with(context)
                .load(url)
                .into(imageView);*/
        int smallestWidth = (int) (MhDisplayUtils.getSmallestWidth(getActivity()) * 0.98);
        //int screenHeight = MhDisplayUtils.getScreenHeight(context);
        Glide.with(getActivity())
                .load(url)
                .override(smallestWidth, smallestWidth)
                //.fitCenter()

                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        //Log.e(TAG, "onLoadFailed: unable to load image error", e);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail "+url);
                        Log.e(TAG, "onLoadFailed: loadImage: image load fail ", e);
                        return false; // Allow Glide to continue trying to load the image
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        // Image loaded successfully
                        return false; // Return false to allow Glide to handle the resource ready event
                    }
                })
                .into(imageView);
    }

    public void addRunnableToQueue(Runnable runnable) {
        runnableList.add(runnable);
    }
    private void executeRunnableQueue() {
        for (Runnable runnable : runnableList) {
            runnable.run();
        }
        // Clear the list after executing all Runnable objects
        runnableList.clear();
    }


}
