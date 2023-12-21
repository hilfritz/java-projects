package com.app.psone.pages;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.LinearLayout;

import com.app.psone.R;
import com.app.psone.data.database.AppDatabase;
import com.app.psone.data.database.note.Note;
import com.app.psone.data.database.note.NoteDao;
import com.app.psone.data.database.photo.Photo;
import com.app.psone.data.database.photo.PhotoDao;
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
public class MainActivity extends AppCompatActivity {
    private static final String TAG = MainActivity.class.getName();
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 300;
    @Inject
    AppDatabase appDatabase;

    private ActivityResultLauncher<Intent> cameraLauncher;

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
            //MhToast.showToast(MainActivity.this, "3");
            //NoteDao noteDao = appDatabase.getNoteDao();
            //List<Note> allNotes = noteDao.getAllNotes();
            //Log.i(TAG, "onCreate: allnotes.size: "+allNotes.size());
            //noteDao.addNote(new Note("mtitle", DateUtil.dateToString(new Date())));
            // Initialize the ActivityResultLauncher


            // Open the camera when a button or another trigger is clicked
            // Check if the camera permission is granted
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                // Camera permission is already granted, proceed with launching the camera
                openCamera();
            } else {
                // Camera permission is not granted, request it
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA},
                        CAMERA_PERMISSION_REQUEST_CODE);
            }


        });



    }

    @Override
    protected void onStart() {
        super.onStart();
        cameraLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK) {
                            // Photo was taken successfully
                            if (result==null){
                                MhToast.showToast(MainActivity.this, "error capturing image");
                                return;
                            }
                            if (result.getData()==null){
                                MhToast.showToast(MainActivity.this, "error capturing image 2");
                                return;
                            }
                            handleImageCapture(result.getData());
                        }
                    }
                });
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Start the camera using the ActivityResultLauncher
            cameraLauncher.launch(takePictureIntent);
        }
    }

    private void handleImageCapture(Intent data) {
        Bundle extras = data.getExtras();
        if (extras != null) {
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            Log.i(TAG, "handleImageCapture: imageszie: "+BitmapUtils.getBitmapSizeInBytes(imageBitmap));
            File out = BitmapUtils.saveBitmapToFile(MainActivity.this, imageBitmap, DateUtil.dateToFilenameString(new Date())+".png");
            if (out!=null && out.exists()){
                Log.i(TAG, "handleImageCapture: image saved: "+out.getAbsolutePath());
                Log.i(TAG, "handleImageCapture: image size (kb): "+FileUtil.getFileSizeInKB(out));
                savePhoto(out);
            }else{
                Log.e(TAG, "handleImageCapture: image not saved: "+out.getAbsolutePath());
            }
            //MhDialog.showDialog(MainActivity.this, imageBitmap, MhDialog.SLIDE_VERTICAL);
            MhDialog.showDialog(MainActivity.this, out.getAbsolutePath() , MhDialog.SLIDE_VERTICAL);
            //imageView.setImageBitmap(imageBitmap);
        }
    }


    public void savePhoto(File file){
        //NoteDao noteDao = appDatabase.getNoteDao();
        //List<Note> allNotes = noteDao.getAllNotes();
        //Log.i(TAG, "onCreate: allnotes.size: "+allNotes.size());
        //noteDao.addNote(new Note("mtitle", DateUtil.dateToString(new Date())));
        // Initialize the ActivityResultLauncher
        PhotoDao photoDao = appDatabase.getPhotoDao();
        photoDao.add(file.getAbsolutePath());
        List<Photo> allNotes = photoDao.getAll();
        Log.i(TAG, "savePhoto: all.size:"+allNotes.size());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Camera permission granted, proceed with launching the camera
                openCamera();
            } else {
                // Camera permission denied, handle accordingly (e.g., show a message)
            }
        }
    }




}