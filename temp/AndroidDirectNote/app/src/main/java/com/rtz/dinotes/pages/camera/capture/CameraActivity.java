package com.rtz.dinotes.pages.camera.capture;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import com.google.common.util.concurrent.ListenableFuture;
import com.rtz.dinotes.R;
import com.rtz.dinotes.pages.toast.Toaster;
import com.rtz.dinotes.permission.AppPermissionRepo;
import com.rtz.dinotes.util.DisplayUtil;
import com.rtz.dinotes.util.FileUtil;


import java.io.File;
import java.text.SimpleDateFormat;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

import io.reactivex.rxjava3.core.Single;

import io.reactivex.rxjava3.schedulers.Schedulers;

@AndroidEntryPoint
public class CameraActivity extends AppCompatActivity implements CameraPresenter.View, CaptureUseCase.View{


    public static final String TAG = "CameraActivity";
    @Inject
    Toaster toast;

    @Inject
    AppPermissionRepo appPermissionRepo;

    @Inject
    DisplayUtil displayUtil;
    long captureTimestamp = 0;

    @Inject
    FileUtil fileUtil;

    @Inject
    CameraPresenter cameraPresenter;


    //@SuppressLint({"MissingInflatedId", "CheckResult"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);
        cameraPresenter.init(this, null);
        cameraPresenter.run();
        cameraProviderFuture = ProcessCameraProvider.getInstance(this);

        //if (allPermissionsGranted()) {
        if (appPermissionRepo.isCameraPermissionsGranted())   {
            startCamera();
        } else {
            requestPermissions();
        }
        findViewById(R.id.captureButton).setOnClickListener(i->{
            //    captureImage();
            //takePictureWithPreview(imageCapture, executor);
            
            boolean isOk = System.currentTimeMillis()-captureTimestamp > 1000;
            if (isOk==false){
                Log.d(TAG, "onCreate: spam click, wait a while");
                return;
            }
            captureTimestamp=System.currentTimeMillis();
            
            takePictureWithPreview(imageCapture, executor)
                    
                    .subscribe(
                            outputFileResults -> {
                                Log.d(TAG, "onImageSaved: SUCCESSFUL saving image " + outputFileResults.getSavedUri().toString());
                                showImagePreview(outputFileResults.getSavedUri());
                                // Image preview has been shown
                            },
                            throwable -> {
                                throwable.printStackTrace();
                                Log.d(TAG, "onError: error saving image");
                            }
                    );
        });
    }





    private ListenableFuture<ProcessCameraProvider> cameraProviderFuture;
    private Executor executor = Executors.newSingleThreadExecutor();
    private ImageCapture imageCapture;
    //private File outputDirectory;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    startCamera();
                } else {
                    toast.sToast("Camera and storage permissions are required.");
                    finish();
                }
            });

    private boolean allPermissionsGranted() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermissions() {
        requestPermissionLauncher.launch(Manifest.permission.CAMERA);
    }

    private void startCamera() {
        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                CameraSelector cameraSelector = new CameraSelector.Builder()
                        .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                        .build();

                if (cameraProvider.hasCamera(cameraSelector)) {
                    PreviewView previewView = findViewById(R.id.cameraView);
                    Preview preview = new Preview.Builder().build();



                    imageCapture = new ImageCapture.Builder()
                            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                            .build();
                    Camera camera = cameraProvider.bindToLifecycle(this, cameraSelector, preview, imageCapture);
                    preview.setSurfaceProvider(previewView.getSurfaceProvider());
                } else {
                    // Handle the case when the selected camera is not available
                    Log.e("CameraX", "Selected camera not available");
                }

            } catch (Exception e) {
                Log.e("CameraX", "Error starting camera", e);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    private File getOutputDirectory() {
        File mediaDir = new File(
                getExternalMediaDirs()[0],
                getResources().getString(R.string.app_name)
        );
        if (!mediaDir.exists()) {
            if (!mediaDir.mkdirs()) {
                return null;
            }
        }
        return mediaDir;
    }

    //private File getNewFile(){
    //    return new File(outputDirectory, new SimpleDateFormat("yyyyMMddHHmmss").format(System.currentTimeMillis()) + ".jpg");
    //}

    private void captureImage() {

        ImageCapture.OutputFileOptions outputOptions = createOptions();
        imageCapture.takePicture(outputOptions, executor, new ImageCapture.OnImageSavedCallback() {
            @Override
            public void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults) {
                Log.d(TAG, "onImageSaved: SUCCESSFUL saving image "+outputFileResults.getSavedUri().toString());
                showImagePreview(outputFileResults.getSavedUri());

            }

            @Override
            public void onError(@NonNull ImageCaptureException exception) {
                exception.printStackTrace();
                Log.d(TAG, "onError: error saving image");
            }

        });
    }



    public void getTakePicObservable(ImageCapture imageCapture, ImageCapture.OutputFileOptions outputOptions, Executor executor){
        //Observable.fromSingle(takePictureRx(imageCapture, outputOptions, executor))
        //        .
    }
    public Single<ImageCapture.OutputFileResults> takePictureRx(ImageCapture imageCapture, ImageCapture.OutputFileOptions outputOptions, Executor executor) {
        return Single.create(emitter -> {
                    imageCapture.takePicture(
                            outputOptions,
                            executor,
                            new ImageCapture.OnImageSavedCallback() {
                                @Override
                                public void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults) {
                                    emitter.onSuccess(outputFileResults);
                                }

                                @Override
                                public void onError(@NonNull ImageCaptureException exception) {
                                    emitter.onError(exception);
                                }
                            }
                    );
                });
    }


    public Single<ImageCapture.OutputFileResults> takePictureWithPreview(ImageCapture imageCapture, Executor executor) {
        return Single
                .fromCallable(this::createOptions)
                .subscribeOn(Schedulers.io())
                .flatMap(outputOptions -> takePictureRx(imageCapture, outputOptions, executor))
                .observeOn(Schedulers.io()) // Ensure UI operations run on the main thread
                .doOnSuccess(outputFileResults -> showImagePreview(outputFileResults.getSavedUri()))
                .subscribeOn(Schedulers.io());

    }


    public void showImagePreview(Uri uri){
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                new PreviewCapturedImage(displayUtil).showPreview(CameraActivity.this, uri);
            }
        });
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            cameraProviderFuture.get().unbindAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public ImageCapture.OutputFileOptions createOptions(){

        return new ImageCapture.OutputFileOptions.Builder(fileUtil.getNewTempCameraImaeg(fileUtil.getTempCameraCaptureOutputDirectory(CameraPresenter.PHOTO_DIR.DRAFT.name()))).build();
    }
    @Override
    public ImageCapture.OutputFileOptions getCaptureOptions(File photo) {
        return new ImageCapture.OutputFileOptions.Builder(photo).build();
    }

    @Override
    public void back() {
        CameraActivity.this.finish();
    }
}