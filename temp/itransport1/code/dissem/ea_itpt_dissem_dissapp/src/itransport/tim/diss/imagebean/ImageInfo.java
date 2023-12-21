// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   ImageInfo.java

package itransport.tim.diss.imagebean;


public class ImageInfo
{

    private String mCameraID_;
    private String mLocation_;
    private String mTimeStamp_;
    private String mFilename_;

    public ImageInfo(String id, String loc, String time, String name)
    {
        mCameraID_ = id;
        mLocation_ = loc;
        mTimeStamp_ = time;
        mFilename_ = name;
    }

    public String getCameraID()
    {
        return mCameraID_;
    }

    public String getLocation()
    {
        return mLocation_;
    }

    public void setTimeStamp(String time)
    {
        mTimeStamp_ = time;
    }

    public void setFilename(String name)
    {
        mFilename_ = name;
    }

    public String getTimeStamp()
    {
        return mTimeStamp_;
    }

    public String getFilename()
    {
        return mFilename_;
    }
}