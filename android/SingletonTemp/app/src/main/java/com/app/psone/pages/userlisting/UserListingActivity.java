package com.app.psone.pages.userlisting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.SeekBar;

import com.app.psone.R;
import com.app.psone.archi.MhRxUtil;
import com.app.psone.data.database.AppDatabase;
import com.app.psone.data.database.photo.Photo;
import com.app.psone.pages.MhActivityAnimation;
import com.app.psone.util.MhPreferences;

import java.util.ArrayList;
import java.util.List;

import android.app.Dialog;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
@AndroidEntryPoint
public class UserListingActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private static final String TAG = UserListingActivity.class.getName();
    private MyAdapter adapter;
    private boolean isListView = true;
    private int columnCount = 2; // Initial column count

    List<Person> personList = new ArrayList<>();
    //SingletonManager singletonManager ;
    @Inject MhPreferences mhPreferences ;
    @Inject
    MhActivityAnimation activityAnimation ;
    GridLayoutManager gridLayoutManager;

    @Inject
    AppDatabase appDatabase;

    Disposable subscribe;
    private static final String KEY_COLUMN_COUNT = "COLUMN_COUNT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_listing);

        activityAnimation.overrideOnCreate(this);

        List<Photo> allPhotos = appDatabase.getPhotoDao().getAll();
        allPhotos.forEach(photo -> personList.add(new Person(photo.getId()+"", photo.getUrl(), "-")));



        for (int x = 0; x < 1000; x++){
            personList.add(new Person("【"+x+"】", "https://picsum.photos/id/"+x+"/200/200", "《description for "+x+" 》"));
        }

        String columnCountStr = mhPreferences.retrieve(KEY_COLUMN_COUNT);
        if (!columnCountStr.isEmpty()){
            columnCount = Integer.parseInt(columnCountStr);
            Log.d(TAG, "onCreate: columncount: get:"+columnCountStr);
        }else {
            Log.d(TAG, "onCreate: columncount: get: empty "+columnCountStr);
        }

        gridLayoutManager = new GridLayoutManager(this, columnCount);
        recyclerView = findViewById(R.id.recyclerView);
        adapter = new MyAdapter(personList, this, new MyAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, View v) {
                //Toast.makeText(UserListingActivity.this, String.valueOf(position), Toast.LENGTH_SHORT).show();
                //MhToast.showToast(UserListingActivity.this, String.valueOf(position));
                //showFullScreenDialog(v);
                showFullScreendialog2();
                //Snackbar customSnackbar = MhSnackbar.makeCustomSnackbar(rootView, "selected index :"+String.valueOf(position), Snackbar.LENGTH_SHORT);
                //customSnackbar.show();
                //MhImageViewUtil.forceReloadImage(UserListingActivity.this, personList.get(position).getImageUrl(),v.findViewById(R.id.imageView));
            }
        });
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(gridLayoutManager);

        SeekBar slider = findViewById(R.id.slider);
        slider.setMax(10); // Set the maximum value of the slider
        slider.setProgress(columnCount - 1); // Initial progress based on columnCount
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Update column count based on the slider progress
                columnCount = progress + 1;
                mhPreferences.save(KEY_COLUMN_COUNT, String.valueOf(columnCount));
                Log.d(TAG, "onCreate: columncount: save: empty "+columnCount);
                Log.d(TAG, "onCreate: columncount: save: retrieve: "+mhPreferences.retrieve(KEY_COLUMN_COUNT));
                updateRecyclerViewLayout();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });




    }
    private void toggleLayout() {
        isListView = !isListView;
        updateRecyclerViewLayout();
    }

    private void updateRecyclerViewLayout() {
        gridLayoutManager.setSpanCount(columnCount);
    }

    public void showFullScreenDialog(View v){

        // Create a fullscreen dialog
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null)
            dialog.getWindow().getAttributes().windowAnimations = R.style.SlidingDialogAnimationUpDown;

        dialog.setContentView(R.layout.dialog_fullscreen);

        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        dialog.show();
        //mhViewUtil.run(dialog::show, 100);
        //mhViewUtil.run(() -> dialog.show());

/*

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                dialog.show();
            }
        },250);
*/



    }




    public void showFullScreendialog2(){
        subscribe = MhRxUtil.getDummyIo("")
                .flatMap(MhRxUtil::getDummyIo)
                .flatMap(s ->
                        Observable.fromCallable(() ->
                                        prepareDialog(s))
                                .observeOn(MhRxUtil.uiThread)
                                .subscribeOn(MhRxUtil.uiThread)
                )
                .subscribe(
                        dialog -> {
                            Log.i(TAG, "showFullScreendialog2: shown");
                            dialog.show();
                        },
                        // onError
                        throwable -> {
                            Log.e(TAG, "showFullScreendialog2: error", throwable);

                            // Handle errors
                        },
                        // onComplete
                        () -> {
                            Log.i(TAG, "showFullScreendialog2: completed");
                            // Called when the observable is completed
                            subscribe.dispose();
                        }

                );

    }

    public Dialog prepareDialog(String x){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null)
            dialog.getWindow().getAttributes().windowAnimations = R.style.SlidingDialogAnimationUpDown;
        dialog.setContentView(R.layout.dialog_fullscreen);

        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        return dialog;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        MhRxUtil.dispose(subscribe);
    }

    @Override
    protected void onPause() {
        super.onPause();
        activityAnimation.overrideOnPause(this);
    }
}