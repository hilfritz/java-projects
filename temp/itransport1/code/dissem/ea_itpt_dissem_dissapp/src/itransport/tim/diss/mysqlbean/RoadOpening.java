// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   RoadOpening.java

package itransport.tim.diss.mysqlbean;

import java.sql.Date;

public class RoadOpening
{

    private String mID_;
    private String mType_;
    private Date mStartDate_;
    private Date mEndDate_;
    private String mSvcDeptName_;
    private String mRoadname_;
    private String mLaneClosure_;
    private String mOther_;
    private String mMsg_;
    private Date mAddedDate_;

    public RoadOpening(String id, String type, Date sdate, Date edate, String svcname, String rd, String lc, 
            String oth, String msg, Date adate)
    {
        mID_ = id;
        mType_ = type;
        mStartDate_ = sdate;
        mEndDate_ = edate;
        mSvcDeptName_ = svcname;
        mRoadname_ = rd;
        mLaneClosure_ = lc;
        mOther_ = oth;
        mMsg_ = msg;
        mAddedDate_ = adate;
    }

    public String getRoadID()
    {
        return mID_;
    }

    public String getType()
    {
        return mType_;
    }

    public String getSvcDeptName()
    {
        return mSvcDeptName_;
    }

    public String getRoadname()
    {
        return mRoadname_;
    }

    public String getLaneClosure()
    {
        return mLaneClosure_;
    }

    public String getOther()
    {
        return mOther_;
    }

    public String getMsg()
    {
        return mMsg_;
    }

    public Date getAddedDate()
    {
        return mAddedDate_;
    }

    public String getStartDate()
    {
        if(mStartDate_ == null || mStartDate_ == new Date(0L))
            return "";
        else
            return mStartDate_.toString();
    }

    public String getEndDate()
    {
        if(mEndDate_ == null || mEndDate_ == new Date(0L))
            return "";
        else
            return mEndDate_.toString();
    }
}