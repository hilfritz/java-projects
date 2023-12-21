// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   CleanUp.java

package itransport.tim.diss;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.sysaw.DissemFiles;

import java.io.*;
import java.sql.Timestamp;
import java.util.*;

// Referenced classes of package itransport.tim.diss:
//            DissemGUI

public class CleanUp
    implements Runnable
{

    private int mICHoldingPeriod_;
    private int mICHoldingPeriodRW_;
    private int mICHoldingPeriodHis_;
    private int mTDHoldingPeriod_;
    private int mTAHoldingPeriod_;
    private int mVMHoldingPeriod_;
    private int mPGHoldingPeriod_;
    private MySqlSvc mSqlSvc_;
    private int mSleepTime_;
    private String mErrorLog_;

    public CleanUp()
    {
        mICHoldingPeriod_ = 2;
        mICHoldingPeriodRW_ = 8;
        mICHoldingPeriodHis_ = 168;
        mTDHoldingPeriod_ = 2;
        mTAHoldingPeriod_ = 1;
        mVMHoldingPeriod_ = 24;
        mVMHoldingPeriod_ = 1;
        mSleepTime_ = 1800;
        mErrorLog_ = "Error.log";
        boolean truncF = true;
        System.out.println("*******************************************************");
        System.out.println("* Constructing CleanUp Thread object.....             *");
        System.out.println("*******************************************************");
        if(DissemFiles.getProperties().getProperty("CLEANUP_SLEEPTIME") != null)
            mSleepTime_ = Integer.parseInt(DissemFiles.getProperties().getProperty("CLEANUP_SLEEPTIME"));
        if(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD") != null)
            mICHoldingPeriod_ = Integer.parseInt(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD"));
        if(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD_RW") != null)
            mICHoldingPeriodRW_ = Integer.parseInt(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD_RW"));
        if(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD_HIS") != null)
            mICHoldingPeriodHis_ = Integer.parseInt(DissemFiles.getProperties().getProperty("IC_HOLD_PERIOD_HIS"));
        if(DissemFiles.getProperties().getProperty("TA_HOLD_PERIOD") != null)
            mTAHoldingPeriod_ = Integer.parseInt(DissemFiles.getProperties().getProperty("TA_HOLD_PERIOD"));
        if(DissemFiles.getProperties().getProperty("TD_HOLD_PERIOD") != null)
            mTDHoldingPeriod_ = Integer.parseInt(DissemFiles.getProperties().getProperty("TD_HOLD_PERIOD"));
        if(DissemFiles.getProperties().getProperty("VM_HOLD_PERIOD") != null)
            mVMHoldingPeriod_ = Integer.parseInt(DissemFiles.getProperties().getProperty("VM_HOLD_PERIOD"));
        if(DissemFiles.getProperties().getProperty("PG_HOLD_PERIOD") != null)
            mPGHoldingPeriod_ = Integer.parseInt(DissemFiles.getProperties().getProperty("PG_HOLD_PERIOD"));
        if(DissemFiles.getProperties().getProperty("ERROR_LOG_DIR") != null)
            mErrorLog_ = String.valueOf(String.valueOf(DissemFiles.getProperties().getProperty("ERROR_LOG_DIR"))).concat("/Error.log");
        if(DissemFiles.getProperties().getProperty("ERROR_LOG_DIR") != null)
            mSqlSvc_ = new MySqlSvc(DissemFiles.getProperties().getProperty("ERROR_LOG_DIR"));
        else
            mSqlSvc_ = new MySqlSvc();
        mSqlSvc_.setHostname(DissemFiles.getProperties().getProperty("MYSQL_HOSTNAME"));
        mSqlSvc_.setPort(DissemFiles.getProperties().getProperty("MYSQL_PORT"));
        mSqlSvc_.setDBname(DissemFiles.getProperties().getProperty("MYSQL_DBNAME"));
        mSqlSvc_.setUsername(DissemFiles.getProperties().getProperty("MYSQL_USRENAME"));
        mSqlSvc_.setPassword(DissemFiles.getProperties().getProperty("MYSQL_PASSWORD"));
        if(DissemFiles.getProperties().getProperty("TRUNCATE_TABLE") != null)
            truncF = (new Boolean(DissemFiles.getProperties().getProperty("TRUNCATE_TABLE"))).booleanValue();
        if(truncF)
        {
            if(!mSqlSvc_.connect())
                System.exit(1);
            mSqlSvc_.executeUpdate("TRUNCATE DISPATCH_INCIDENT");
            mSqlSvc_.executeUpdate("TRUNCATE INCIDENT");
            mSqlSvc_.executeUpdate("TRUNCATE TECHNICAL_ALARM");
            mSqlSvc_.disconnect();
        }
        System.out.println("*******************************************************");
        System.out.println("* Constructing CleanUp Thread object completed        *");
        System.out.println("*******************************************************");
    }

    public void run()
    {
        int nDelRecord = 0;
        String dateTime = "";
        System.out.println("****************Cleanup Thread started*****************");
        Calendar currentTime = Calendar.getInstance();
        currentTime.set(13, currentTime.get(13) + mSleepTime_);
        Timestamp tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
        dateTime = tempTimeStamp.toString();
        dateTime = dateTime.substring(0, 19);
        DissemGUI.setNextClearanceDate(dateTime);
        do
            try
            {
                do
                {
                    Thread.sleep(mSleepTime_ * 1000);
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mICHoldingPeriod_);
                    Timestamp delICTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mICHoldingPeriodRW_);
                    Timestamp delICTimeStampRW = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mICHoldingPeriodHis_);
                    Timestamp delICTimeStampHis = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mTAHoldingPeriod_);
                    Timestamp delTATimeStamp = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mTDHoldingPeriod_);
                    Timestamp delTDTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mVMHoldingPeriod_);
                    Timestamp delVMTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    currentTime.set(11, currentTime.get(11) - mPGHoldingPeriod_);
                    Timestamp delPGTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    
                    currentTime = Calendar.getInstance();
                    tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    dateTime = tempTimeStamp.toString();
                    dateTime = dateTime.substring(0, 19);
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("*****Start Mysql DB clean up process. Time:")).append(dateTime).append("********************"))));
                    DissemGUI.setLastClearanceDate(dateTime);
                    mSqlSvc_.connect();
                    System.out.println("Clean up old dispatch Incident");
                    nDelRecord = mSqlSvc_.executeUpdate("DELETE FROM DISPATCH_INCIDENT WHERE VERI_STATE=4");
                    System.out.println("Deleted " + nDelRecord + " over records");
                    System.out.println("Clean up old Incident");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM INCIDENT WHERE ((START_DATE<'")).append(delICTimeStamp).append("'  AND END_DATE IS NULL) OR ").append("(END_DATE IS NOT NULL AND END_DATE<'").append(delICTimeStamp).append("')) AND TYPE<>1"))));
                    System.out.println("Deleted " + nDelRecord + " non-RW records");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM INCIDENT WHERE ((START_DATE<'")).append(delICTimeStampRW).append("'  AND END_DATE IS NULL) OR ").append("(END_DATE IS NOT NULL AND END_DATE<'").append(delICTimeStamp).append("')) AND TYPE=1"))));
                    System.out.println("Deleted " + nDelRecord + " RW records");
                    System.out.println("Clean up old Incident from His table");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf((new StringBuffer("DELETE FROM INCIDENT_HIS WHERE START_DATE<'").append(delICTimeStampHis).append("'"))));
                    System.out.println(String.valueOf((new StringBuffer("DELETE FROM INCIDENT_HIS WHERE START_DATE<'").append(delICTimeStampHis).append("'"))));
                    System.out.println("Deleted " + nDelRecord + " His records");
                    
                    DissemGUI.setNoIncidentDelete((new Integer(nDelRecord)).toString());
                    
                    System.out.println("Clean up old Simulated Incident");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM SIM_INCIDENT WHERE ((START_DATE<'")).append(delICTimeStamp).append("'  AND END_DATE IS NULL) OR ").append("(END_DATE IS NOT NULL AND END_DATE<'").append(delICTimeStamp).append("'))"))));
                    
                    System.out.println("Clean up old GLIDE Alarm");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM TECHNICAL_ALARM WHERE (START_TIME<'")).append(delTATimeStamp).append("'  AND END_TIME IS NULL) OR").append("(END_TIME IS NOT NULL AND END_TIME<'").append(delTATimeStamp).append("')"))));
                    DissemGUI.setNoTechnicalAlarmDelete((new Integer(nDelRecord)).toString());
                    System.out.println("Clean up old Traffic Data");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM TRAFFIC_DATA WHERE DATE_TIME<'")).append(delTDTimeStamp).append("'"))));
                    DissemGUI.setNoTrafficDataDelete((new Integer(nDelRecord)).toString());
                    System.out.println("Clean up old VMS message");
                    nDelRecord = mSqlSvc_.executeUpdate(String.valueOf(String.valueOf((new StringBuffer("DELETE FROM VMS_MSG WHERE DATE_TIME<'")).append(delVMTimeStamp).append("'"))));
                    DissemGUI.setNoVMSMsgDelete((new Integer(nDelRecord)).toString());
                    System.out.println("Clean up old PGS");
                    nDelRecord = mSqlSvc_.executeUpdate("DELETE FROM PGS WHERE LAST_UPDATE<'" + delPGTimeStamp + "'");
                    DissemGUI.setNoPGSDelete((new Integer(nDelRecord)).toString());
                    mSqlSvc_.disconnect();
                    currentTime = Calendar.getInstance();
                    currentTime.set(13, currentTime.get(13) + mSleepTime_);
                    tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    dateTime = tempTimeStamp.toString();
                    dateTime = dateTime.substring(0, 19);
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("*****End Mysql DB clean up process. Process restart in ")).append(dateTime).append("********"))));
                    DissemGUI.setNextClearanceDate(dateTime);
                    delICTimeStamp = delICTimeStampRW = delTATimeStamp = delTDTimeStamp = delVMTimeStamp = tempTimeStamp = null;
                    currentTime = null;
                } while(true);
            }
            catch(InterruptedException e)
            {
                currentTime = Calendar.getInstance();
                Timestamp ts = new Timestamp(currentTime.getTime().getTime());
                System.out.println(String.valueOf(String.valueOf((new StringBuffer("InterruptedException for Cleanup action. Time: ")).append(ts).append(" -"))));
                e.printStackTrace();
                try
                {
                    PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_, true));
                    pw.print(String.valueOf(String.valueOf((new StringBuffer("\nCleanup: InterruptedException for Cleanup action. Time: ")).append(ts).append(" -\n"))));
                    pw.print(e);
                    pw.close();
                }
                catch(FileNotFoundException error)
                {
                    System.out.println("Cleanup: Error log file not found error -");
                    error.printStackTrace();
                }
                catch(IOException error)
                {
                    System.out.println("Cleanup: IOException writing error log -");
                    error.printStackTrace();
                }
                catch(Exception error)
                {
                    System.out.println("Cleanup: Exception writing error log -");
                    error.printStackTrace();
                }
            }
            catch(Exception e)
            {
                currentTime = Calendar.getInstance();
                Timestamp ts = new Timestamp(currentTime.getTime().getTime());
                System.out.println(String.valueOf(String.valueOf((new StringBuffer("Exception for Cleanup action. Time: ")).append(ts).append(" -"))));
                e.printStackTrace();
                try
                {
                    PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_, true));
                    pw.print(String.valueOf(String.valueOf((new StringBuffer("\nCleanup: Exception for Cleanup action. Time: ")).append(ts).append(" -\n"))));
                    pw.print(e);
                    pw.close();
                }
                catch(FileNotFoundException error)
                {
                    System.out.println("Cleanup: Error log file not found error -");
                    error.printStackTrace();
                }
                catch(IOException error)
                {
                    System.out.println("Cleanup: IOException writing error log -");
                    error.printStackTrace();
                }
                catch(Exception error)
                {
                    System.out.println("Cleanup: Exception writing error log -");
                    error.printStackTrace();
                }
            }
        while(true);
    }
}