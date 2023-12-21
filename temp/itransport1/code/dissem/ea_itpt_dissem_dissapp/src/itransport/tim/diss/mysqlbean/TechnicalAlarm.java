// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   TechnicalAlarm.java

package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class TechnicalAlarm
{

    private String mAlarmID_;
    private int mNodeID_;
    private Timestamp mStartDate_;
    private Timestamp mEndDate_;
    private int mType_;
    private String mMsg_;
    private Timestamp mZeroTimeStamp_;
    private double xCoor;
    private double yCoor;
    private String junctionName;

    public TechnicalAlarm(String aID, int nID, Timestamp sdate, Timestamp edate, int type, String msg, double xCoor, double yCoor, String junctionName)
    {
        mAlarmID_ = aID;
        mNodeID_ = nID;
        mStartDate_ = sdate;
        mEndDate_ = edate;
        mType_ = type;
        mMsg_ = msg;
        mZeroTimeStamp_ = new Timestamp(0L);
        this.xCoor = xCoor;
        this.yCoor = yCoor;
        this.junctionName = junctionName;
    }

	public String getAlarmID()
    {
        return mAlarmID_;
    }

    public int getNodeID()
    {
        return mNodeID_;
    }

    public int getType()
    {
        return mType_;
    }

    public String getMsg()
    {
        return mMsg_;
    }

    public String getStartDate()
    {
        if(mStartDate_ == null || mStartDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mStartDate_.toString();
    }

    public String getEndDate()
    {
        if(mEndDate_ == null || mEndDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mEndDate_.toString();
    }
    
    public double getxCoor() {
		return xCoor;
	}

	public double getyCoor() {
		return yCoor;
	}

	public String getJunctionName() {
		return junctionName;
	}

}