package com.rtz.dinotes.pages.main;

import android.Manifest;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.rtz.dinotes.R;
import com.rtz.dinotes.nav.AppNavigation;
import com.rtz.dinotes.permission.AppPermissionRepo;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MainFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
@AndroidEntryPoint
public class MainFragment extends Fragment {

    public static final String TAG="MainFragment";
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    View view;

    @Inject
    AppNavigation appNavigation;

    @Inject
    AppPermissionRepo appPermissionRepo;

    public MainFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MainFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static MainFragment newInstance(String param1, String param2) {
        MainFragment fragment = new MainFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_main, container, false);
        appPermissionRepo.init(this);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button requestPermissionButton = (Button)view.findViewById(R.id.request_permission_btn);
        Button openCameraButton = (Button)view.findViewById(R.id.open_camera_btn);

        view.findViewById(R.id.open_camera_btn).setOnClickListener(i->appNavigation.openCameraCaptureView(getActivity()));
        if (appPermissionRepo.isAllRequestedApproved()){
            requestPermissionButton.setText("all permissions granted");
            requestPermissionButton.setOnClickListener(null);
        }else{
            requestPermissionButton.setText("Request permissions");
            requestPermissionButton.setOnClickListener(v -> {
                if (appPermissionRepo.isAllRequestedApproved()){
                    Log.i(TAG, "onAttachFragment: all permission granted");
                }else{
                    //List<String> permlist = new ArrayList<>();
                    //permlist.add(Manifest.permission.CAMERA);
                    //permlist.add(Manifest.permission.READ_EXTERNAL_STORAGE);
                    //permlist.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
                    appPermissionRepo.run();
                }

            });

        }
        view.findViewById(R.id.editor_btn).setOnClickListener(i->appNavigation.openCameraCaptureView(getActivity()));


    }

    public View getFView(){
        return view;
    }
}