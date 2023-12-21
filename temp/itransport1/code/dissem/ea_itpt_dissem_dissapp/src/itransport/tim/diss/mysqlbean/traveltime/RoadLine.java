// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   RoadLine.java

package itransport.tim.diss.mysqlbean.traveltime;


public class RoadLine
{

    private float mFloatX_[];
    private float mFloatY_[];
    private int mLinkID_;
    private int mStartX_;
    private int mStartY_;
    private int mEndX_;
    private int mEndY_;
    private String mRoadCode_;
    private String mRoadName_;
    private String mRoadCat_;

    public RoadLine(int id, float fx[], float fy[], String rdCode, String rdCat, String rdName)
    {
        mStartX_ = 0x7fffffff;
        mStartY_ = 0x7fffffff;
        mEndX_ = 0x80000000;
        mEndY_ = 0x80000000;
        mLinkID_ = id;
        mFloatX_ = fx;
        mFloatY_ = fy;
        mRoadCode_ = rdCode;
        mRoadCat_ = rdCat;
        mRoadName_ = rdName.intern();
        for(int i = 0; i < mFloatX_.length; i++)
        {
            if((int)mFloatX_[i] < mStartX_)
                mStartX_ = (int)mFloatX_[i];
            if((int)mFloatY_[i] < mStartY_)
                mStartY_ = (int)mFloatY_[i];
            if((int)mFloatX_[i] > mEndX_)
                mEndX_ = (int)mFloatX_[i];
            if((int)mFloatY_[i] > mEndY_)
                mEndY_ = (int)mFloatY_[i];
        }

    }

    public int getLinkID()
    {
        return mLinkID_;
    }

    private double getStartX()
    {
        return (double)mStartX_;
    }

    private double getStartY()
    {
        return (double)mStartY_;
    }

    private double getEndX()
    {
        return (double)mEndX_;
    }

    private double getEndY()
    {
        return (double)mEndY_;
    }

    public String getRoadCat()
    {
        return mRoadCat_;
    }

    public String getRoadCode()
    {
        return mRoadCode_;
    }

    public String getRoadName()
    {
        return mRoadName_;
    }

    public double getLength()
    {
        double dx = getEndX() - getStartX();
        double dy = getEndY() - getStartY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}