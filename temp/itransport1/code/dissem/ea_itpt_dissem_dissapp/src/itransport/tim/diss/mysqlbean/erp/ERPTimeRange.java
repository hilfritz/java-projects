// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   ERPTimeRange.java

package itransport.tim.diss.mysqlbean.erp;

import java.sql.Timestamp;
import java.util.Vector;

public class ERPTimeRange
{

    private Vector mERPZoneVect_;
    private Timestamp mStartTime_;
    private Timestamp mEndTime_;

    public ERPTimeRange(Timestamp sdate, Timestamp edate, Vector erpzone)
    {
        mStartTime_ = sdate;
        mEndTime_ = edate;
        mERPZoneVect_ = erpzone;
    }

    public Timestamp getStartTime()
    {
        return mStartTime_;
    }

    public Timestamp getEndTime()
    {
        return mEndTime_;
    }

    public Vector getERPZone()
    {
        return mERPZoneVect_;
    }
}