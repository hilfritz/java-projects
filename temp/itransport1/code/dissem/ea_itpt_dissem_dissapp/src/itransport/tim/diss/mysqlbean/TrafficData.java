// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   TrafficData.java

package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class TrafficData
{

    private Timestamp mDate_;
    private int mLinkID_;
    private int mSpd_;
    private int mVol_;
    private int linkType;
    private int band;

    public TrafficData(Timestamp ts, int id, int spd, int vol, int linkType)
    {
        mDate_ = ts;
        mLinkID_ = id;
        mSpd_ = spd;
        mVol_ = vol;
        this.linkType = linkType;
    }

    public Timestamp getDate()
    {
        return mDate_;
    }

    public int getLinkID()
    {
        return mLinkID_;
    }

    public int getSpeed()
    {
        return mSpd_;
    }

    public int getVolume()
    {
        return mVol_;
    }
    
    public int getLinkType()
    {
        return linkType;
    }

	public void setBand(int band) {
		this.band = band;
	}

	public int getBand() {
		return band;
	}
}
