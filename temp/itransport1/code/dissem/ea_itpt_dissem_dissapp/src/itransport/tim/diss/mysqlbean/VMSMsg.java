// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   VMSMsg.java

package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class VMSMsg
{

    private Timestamp mDate_;
    private String mEquipID_;
    private String mAttribute_;
    private String mMsg_;
    private int linkId;

    public VMSMsg(Timestamp ts, String id, String attr, String msg, int linkId)
    {
        mDate_ = ts;
        mEquipID_ = id;
        mAttribute_ = attr;
        mMsg_ = msg;
        this.linkId = linkId;
    }

    public Timestamp getDate()
    {
        return mDate_;
    }

    public String getEquipID()
    {
        return mEquipID_;
    }

    public String getAttribute()
    {
        return mAttribute_;
    }

    public String getMsg()
    {
        return mMsg_;
    }

	public int getLinkId() {
		return linkId;
	}
}