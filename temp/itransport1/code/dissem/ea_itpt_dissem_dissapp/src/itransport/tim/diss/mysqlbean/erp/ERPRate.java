// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   ERPRate.java

package itransport.tim.diss.mysqlbean.erp;

import java.sql.Timestamp;
import java.util.Vector;

public class ERPRate
{

    private String mVccType_;
    private String mDayType_;
    private Vector mERPTimeRangeVect_;
    private Timestamp mEffectiveDate_;

    public ERPRate(String vccType, String dayType, Timestamp effDate, Vector timeRange)
    {
        mVccType_ = vccType;
        mDayType_ = dayType;
        mEffectiveDate_ = effDate;
        mERPTimeRangeVect_ = timeRange;
    }

    public String getVccType()
    {
        return mVccType_;
    }

    public String getDayType()
    {
        return mDayType_;
    }

    public Timestamp getEffectiveDate()
    {
        return mEffectiveDate_;
    }

    public Vector getERPTimeRange()
    {
        return mERPTimeRangeVect_;
    }
}