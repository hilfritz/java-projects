package com.app.psone.pages;

import android.Manifest;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.app.psone.R;
import com.app.psone.data.database.AppDatabase;
import com.app.psone.data.database.photo.Photo;
import com.app.psone.data.database.photo.PhotoDao;
import com.app.psone.pages.camera.MhCamera;
import com.app.psone.pages.camera.MhCameraImpl;
import com.app.psone.pages.dialogs.DialogsActivity;
import com.app.psone.pages.loading.LoadingLayuotActivity;
import com.app.psone.pages.userlisting.UserListingActivity;
import com.app.psone.util.BitmapUtils;
import com.app.psone.util.DateUtil;
import com.app.psone.util.FileUtil;

import java.io.File;
import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity{
    private static final String TAG = MainActivity.class.getName();

    @Inject
    AppDatabase appDatabase;

    @Inject
    MhCamera mhCamera;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        LinearLayout linearlayout = (LinearLayout)findViewById(R.id.linearlayout);
        linearlayout.getChildAt(0).setOnClickListener(v -> {
           //MhToast.showToast(MainActivity.this, "0");
            Intent intent = new Intent(MainActivity.this, LoadingLayuotActivity.class);
            startActivity(intent);
            //overridePendingTransition(R.anim.fadein, R.anim.fadeout);
        });
        linearlayout.getChildAt(1).setOnClickListener(v -> {
            //MhToast.showToast(MainActivity.this, "1");
            Intent intent = new Intent(MainActivity.this, UserListingActivity.class);
            startActivity(intent);
            //overridePendingTransition(R.anim.fadein, R.anim.fadeout);
        });
        linearlayout.getChildAt(2).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DialogsActivity.class);
            startActivity(intent);
        });
        linearlayout.getChildAt(3).setOnClickListener(v -> {
            if (mhCamera.isPermissionGranted()){
                if (mhCamera.isSafeToOpen())
                    mhCamera.openCamera();
                else
                    Log.w(TAG, "onCreate: camera click. camera still saving, not safe to open");
            }else{
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA},
                        MhCameraImpl.CAMERA_PERMISSION_REQUEST_CODE);
            }

        });



    }

    @Override
    protected void onStart() {
        super.onStart();
        mhCamera.initOnStart(MainActivity.this, new MhCamera.MhCameraCaptureResult() {
            @Override
            public void onCapture(Bitmap bitmap) {
                File out = BitmapUtils.saveBitmapAsJpeg(MainActivity.this, bitmap, DateUtil.dateToFilenameString(new Date())+".jpeg", 100);

                if (out!=null && out.exists()){
                    PhotoDao photoDao = appDatabase.getPhotoDao();
                    photoDao.add(out.getAbsolutePath());
                    List<Photo> allNotes = photoDao.getAll();
                    Log.i(TAG, "onStart: initOnStart: onCapture: all.size:"+allNotes.size());
                    Log.i(TAG, "onStart: initOnStart: onCapture: image saved: "+out.getAbsolutePath());
                    Log.i(TAG, "onStart: initOnStart: onCapture: image size (kb): "+ FileUtil.getFileSizeInKB(out));

                    Log.i(TAG, "onStart: initOnStart: onCapture: all.size:"+allNotes.size());

                }else{
                    Log.e(TAG, "onStart: initOnStart: onCapture: image not saved: "+out.getAbsolutePath());
                }
                MhDialog.showDialog(MainActivity.this, out.getAbsolutePath() , MhDialog.SLIDE_VERTICAL);

            }

            @Override
            public void onCapture(File file) {
                if (file!=null && file.exists()){
                    PhotoDao photoDao = appDatabase.getPhotoDao();
                    photoDao.add(file.getAbsolutePath());
                    List<Photo> allNotes = photoDao.getAll();
                    Log.i(TAG, "onStart: initOnStart: onCapture(File): all.size:"+allNotes.size());
                    Log.i(TAG, "onStart: initOnStart: onCapture: image saved: "+file.getAbsolutePath());
                    Log.i(TAG, "onStart: initOnStart: onCapture: image size (mb): "+ FileUtil.getFileSizeInMB(file));

                    Log.i(TAG, "onStart: initOnStart: onCapture: all.size:"+allNotes.size());

                }else{
                    Log.e(TAG, "onCapture: unable to save file");
                }

            }

            @Override
            public void onError(String str) {

            }
        });

    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        mhCamera.onRequestPermissionsResult(requestCode, permissions, grantResults);

    }




}