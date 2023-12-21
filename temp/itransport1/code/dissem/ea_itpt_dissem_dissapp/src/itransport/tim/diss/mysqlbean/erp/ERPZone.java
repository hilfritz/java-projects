// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   ERPZone.java

package itransport.tim.diss.mysqlbean.erp;


public class ERPZone
{

    private String mZoneID_;
    private float mChargeAmt_;

    public ERPZone(String ID, float amt)
    {
        mZoneID_ = ID;
        mChargeAmt_ = amt;
    }

    public String getZoneID()
    {
        return mZoneID_;
    }

    public float getChargeAmt()
    {
        return mChargeAmt_;
    }
}