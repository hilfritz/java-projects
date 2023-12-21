// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   LinkTTData.java

package itransport.tim.diss.mysqlbean.traveltime;


public class LinkTTData
{

    private int mID_;
    private double mTT_;
    private double mLength_;

    LinkTTData(int id, double length)
    {
        mID_ = id;
        mLength_ = length;
    }

    public void setTT(double tt)
    {
        mTT_ = tt;
    }

    public double getTT()
    {
        return mTT_;
    }

    public int getID()
    {
        return mID_;
    }

    public double getLength()
    {
        return mLength_;
    }
}