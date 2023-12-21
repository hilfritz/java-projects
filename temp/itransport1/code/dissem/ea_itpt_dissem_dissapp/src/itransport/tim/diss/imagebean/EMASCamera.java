// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   EMASCamera.java

package itransport.tim.diss.imagebean;


public class EMASCamera
{

    private String mLocation_;
    private String mCameraID_;

    public EMASCamera(String loc, String id)
    {
        mLocation_ = loc;
        mCameraID_ = id;
    }

    public String getLocation()
    {
        return mLocation_;
    }

    public String getCameraID()
    {
        return mCameraID_;
    }
}