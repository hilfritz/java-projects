// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   UserData.java

package itransport.tim.diss.loginbean;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.mysqlbean.PasswordProcess;
import java.io.*;
import java.sql.Timestamp;
import java.util.*;

public class UserData
{
    private int mSessionPeriod_;
    private MySqlSvc mSqlSvc_;
    private String mUserID_;
    private String mPassword_;
    private boolean mERPRateF_;
    private boolean mImageF_;
    private boolean mIncidentF_;
    private boolean mRoadOpeningF_;
    private boolean mTrafficDataF_;
    private boolean mTechnicalAlarmF_;
    private boolean mVMSF_;
    private boolean mPRoadOpeningF_;
    private Timestamp mLastAccessed_;
    Properties mWebSvcProp_;

    public UserData(String id, String pass, String erp, String img, String inc, String ro, String pr, 
            String ta, String td, String vms, Timestamp tStamp)
    {
        mSessionPeriod_ = 15;
        mWebSvcProp_ = null;
        try
        {
            System.out.println("UserData: Loading properties file <./data/websvc.prop>");
            FileInputStream fIPS = new FileInputStream("./data/websvc.prop");
            mWebSvcProp_ = new Properties();
            mWebSvcProp_.load(fIPS);
            fIPS.close();
            mSqlSvc_ = new MySqlSvc();
            mSqlSvc_.setHostname(mWebSvcProp_.getProperty("MYSQL_HOSTNAME"));
            mSqlSvc_.setPort(mWebSvcProp_.getProperty("MYSQL_PORT"));
            mSqlSvc_.setDBname(mWebSvcProp_.getProperty("MYSQL_DBNAME"));
            mSqlSvc_.setUsername(mWebSvcProp_.getProperty("LOGIN_USRENAME"));
            mSqlSvc_.setPassword(mWebSvcProp_.getProperty("LOGIN_PASSWORD"));
            mUserID_ = id;
            mPassword_ = getDecryptPassword(pass);
            mERPRateF_ = erp.toUpperCase().compareTo("Y") == 0;
            mImageF_ = img.toUpperCase().compareTo("Y") == 0;
            mIncidentF_ = inc.toUpperCase().compareTo("Y") == 0;
            mRoadOpeningF_ = ro.toUpperCase().compareTo("Y") == 0;
            mPRoadOpeningF_ = pr.toUpperCase().compareTo("Y") == 0;
            mTechnicalAlarmF_ = ta.toUpperCase().compareTo("Y") == 0;
            mTrafficDataF_ = td.toUpperCase().compareTo("Y") == 0;
            mVMSF_ = vms.toUpperCase().compareTo("Y") == 0;
            mLastAccessed_ = tStamp;
        }
        catch(FileNotFoundException e)
        {
            System.out.println("UserData: Properties file <./data/websvc.prop> not found");
        }
        catch(IOException e)
        {
            System.out.println("UserData: IO exception when reading properties file not found");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public String getUserID()
    {
        return mUserID_;
    }

    public String getPassword()
    {
        return mPassword_;
    }

    public boolean getERPRateF()
    {
        return mERPRateF_;
    }

    public boolean getImageF()
    {
        return mImageF_;
    }

    public boolean getIncidentF()
    {
        return mIncidentF_;
    }

    public boolean getRoadOpeningF()
    {
        return mRoadOpeningF_;
    }

    public boolean getPRoadOpeningF()
    {
        return mPRoadOpeningF_;
    }

    public boolean getTechnicalAlarmF()
    {
        return mTechnicalAlarmF_;
    }

    public boolean getTrafficDataF()
    {
        return mTrafficDataF_;
    }

    public boolean getVMSF()
    {
        return mVMSF_;
    }

    public Timestamp getLastAccessed()
    {
        return mLastAccessed_;
    }

    private String getDecryptPassword(String pwd)
    {
        return PasswordProcess.decrypt(pwd);
    }

    public void setSessionTimeout(int minute)
    {
        mSessionPeriod_ = minute;
    }

    public boolean changePassword(String pass)
    {
        String encryptPass = "";
        String comment = "";
        try
        {
            encryptPass = PasswordProcess.encrypt(pass);
            mSqlSvc_.connect();
            int result = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("UPDATE USER SET PASSWORD='")).append(encryptPass).append("' WHERE USERNAME='").append(mUserID_).append("'"))));
            mSqlSvc_.disconnect();
            mPassword_ = pass;
            System.out.println("userData: Change password success by ".concat(String.valueOf(String.valueOf(mUserID_))));
        }
        catch(Exception e)
        {
            System.out.println("userData: Change password failed by ".concat(String.valueOf(String.valueOf(mUserID_))));
            e.printStackTrace();
            boolean flag = false;
            return flag;
        }
        return true;
    }

    public boolean UpdateLastAccessedTime(Timestamp tStamp)
    {
        try
        {
            mSqlSvc_.connect();
            mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("UPDATE USER SET LAST_ACCESSED='")).append(tStamp).append("' WHERE USERNAME='").append(mUserID_).append("'"))));
            mSqlSvc_.disconnect();
            mLastAccessed_ = tStamp;
            System.out.println("userData: Update last accessed time success by ".concat(String.valueOf(String.valueOf(mUserID_))));
        }
        catch(Exception e)
        {
            System.out.println("userData: Update last accessed time failed by ".concat(String.valueOf(String.valueOf(mUserID_))));
            e.printStackTrace();
            boolean flag = false;
            return flag;
        }
        return true;
    }

    public boolean checkAccess()
    {
        Calendar currentTime = Calendar.getInstance();
        currentTime.set(12, currentTime.get(12) - mSessionPeriod_);
        Timestamp accessedTimeStamp = new Timestamp(currentTime.getTime().getTime());
        return !mLastAccessed_.after(accessedTimeStamp);
    }
}