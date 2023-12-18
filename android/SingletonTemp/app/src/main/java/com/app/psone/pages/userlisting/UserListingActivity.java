package com.app.psone.pages.userlisting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Toast;

import com.app.psone.R;
import com.app.psone.archi.SingletonManager;
import com.app.psone.pages.MhDialog;
import com.app.psone.pages.MhSnackbar;
import com.app.psone.pages.MhToast;
import com.app.psone.pages.home.MainPresenter;
import com.app.psone.pages.home.MainPresenterImpl;
import com.app.psone.util.MhImageViewUtil;
import com.app.psone.util.MhPreferences;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;

public class UserListingActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private static final String TAG = UserListingActivity.class.getName();
    private MyAdapter adapter;
    private boolean isListView = true;
    private int columnCount = 2; // Initial column count

    List<Person> personList = new ArrayList<>();
    SingletonManager singletonManager = SingletonManager.getInstance();
    MhPreferences mhPreferences = singletonManager.registerSingleton(MhPreferences.class, MhPreferences::new);
    GridLayoutManager gridLayoutManager;

    private static final String KEY_COLUMN_COUNT = "COLUMN_COUNT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_listing);
        mhPreferences.setContext(getApplicationContext());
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
        dialog.setContentView(R.layout.dialog_fullscreen);

        // Get a reference to the dialog content
        View dialogContent = dialog.findViewById(R.id.root);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                dialog.show();
            }
        },150);

    }

}