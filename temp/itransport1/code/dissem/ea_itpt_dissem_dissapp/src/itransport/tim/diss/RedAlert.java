// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   RedAlert.java

package itransport.tim.diss;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.sysaw.DissemFiles;

import java.io.*;
import java.sql.Timestamp;
import java.util.*;

// Referenced classes of package itransport.tim.diss:
//            DissemGUI

public class RedAlert
    implements Runnable
{

    private MySqlSvc mSqlSvc_;
    private Calendar mLastCheckedTime;
    private int mSleepTime_;
    private int mLimit_;
    private String mErrorLog_;

    public RedAlert()
    {
        mSleepTime_ = 300;
        mLimit_ = 45;
        mErrorLog_ = "Error.log";
        System.out.println("*******************************************************");
        System.out.println("* Constructing RedAlert Thread object.....            *");
        System.out.println("*******************************************************");
        if(DissemFiles.getProperties().getProperty("REDALERT_SLEEPTIME") != null)
            mSleepTime_ = Integer.parseInt(DissemFiles.getProperties().getProperty("REDALERT_SLEEPTIME"));
        if(DissemFiles.getProperties().getProperty("REDALERT_LIMIT") != null)
            mLimit_ = Integer.parseInt(DissemFiles.getProperties().getProperty("REDALERT_LIMIT"));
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
        updateLastCheckTime();
        System.out.println("*******************************************************");
        System.out.println("* Constructing RedAlert Thread object completed       *");
        System.out.println("*******************************************************");
    }

    public void updateLastCheckTime()
    {
        mLastCheckedTime = Calendar.getInstance();
        Calendar checkTime = Calendar.getInstance();
        checkTime.setTime(mLastCheckedTime.getTime());
        checkTime.set(12, checkTime.get(12) + mLimit_);
        String checkDateTime = (new Timestamp(checkTime.getTime().getTime())).toString();
        checkDateTime = checkDateTime.substring(0, 19);
        DissemGUI.setRedAlertExpiredTime(checkDateTime, false);
    }

    public void run()
    {
        String currentDateTime = "";
        String checkDateTime = "";
        String dateTime = "";
        System.out.println("**********RedAlert Monitoring Thread started***********");
        Calendar currentTime = Calendar.getInstance();
        currentTime.set(13, currentTime.get(13) + mSleepTime_);
        Timestamp tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
        dateTime = tempTimeStamp.toString();
        dateTime = dateTime.substring(0, 19);
        DissemGUI.setRedAlertNextActiveTime(dateTime);
        Calendar checkTime = Calendar.getInstance();
        checkTime.setTime(mLastCheckedTime.getTime());
        checkTime.set(12, checkTime.get(12) + mLimit_);
        tempTimeStamp = new Timestamp(checkTime.getTime().getTime());
        dateTime = tempTimeStamp.toString();
        dateTime = dateTime.substring(0, 19);
        DissemGUI.setRedAlertExpiredTime(dateTime, false);
        do
            try
            {
                do
                {
                    Thread.sleep(mSleepTime_ * 1000);
                    currentTime = Calendar.getInstance();
                    tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    dateTime = tempTimeStamp.toString();
                    dateTime = dateTime.substring(0, 19);
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("*****Start of RedAlert checking process. Time: ")).append(dateTime).append("****************"))));
                    checkTime = Calendar.getInstance();
                    checkTime.setTime(mLastCheckedTime.getTime());
                    checkTime.set(12, checkTime.get(12) + mLimit_);
                    Timestamp checkTimeStamp = new Timestamp(checkTime.getTime().getTime());
                    currentTime = Calendar.getInstance();
                    Timestamp currentTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    if(currentTimeStamp.after(checkTimeStamp))
                    {
                        currentDateTime = currentTimeStamp.toString().substring(0, 19);
                        checkDateTime = (new Timestamp(mLastCheckedTime.getTime().getTime())).toString().substring(0, 19);
                        System.out.println("*******************************************************");
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("* RedAlert: Current Time ")).append(currentDateTime).append("          *"))));
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer("* RedAlert: Last Time    ")).append(checkDateTime).append("          *"))));
                        System.out.println("* RedAlert: Time exceeded. Proceed to TRUNCATE Tables *");
                        System.out.println("*******************************************************");
                        checkTime = Calendar.getInstance();
                        checkTime.setTime(mLastCheckedTime.getTime());
                        checkTime.set(12, checkTime.get(12) + mLimit_);
                        checkDateTime = (new Timestamp(checkTime.getTime().getTime())).toString();
                        DissemGUI.setRedAlertExpiredTime(checkDateTime.substring(0, 19), true);
                        if(!mSqlSvc_.connect())
                            System.exit(1);
                        mSqlSvc_.executeUpdate("TRUNCATE DISPATCH_INCIDENT");
                        mSqlSvc_.executeUpdate("TRUNCATE INCIDENT");
                        mSqlSvc_.executeUpdate("TRUNCATE TECHNICAL_ALARM");
                        mSqlSvc_.disconnect();
                    }
                    currentTime = Calendar.getInstance();
                    currentTime.set(13, currentTime.get(13) + mSleepTime_);
                    tempTimeStamp = new Timestamp(currentTime.getTime().getTime());
                    dateTime = tempTimeStamp.toString();
                    dateTime = dateTime.substring(0, 19);
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("*****End of RedAlert checking process. Process restart in ")).append(dateTime).append("*****"))));
                    DissemGUI.setRedAlertNextActiveTime(dateTime.substring(0, 19));
                    currentTime = null;
                    checkTime = null;
                    checkTimeStamp = null;
                    currentTimeStamp = null;
                    tempTimeStamp = null;
                } while(true);
            }
            catch(InterruptedException e)
            {
                currentTime = Calendar.getInstance();
                Timestamp ts = new Timestamp(currentTime.getTime().getTime());
                System.out.println(String.valueOf(String.valueOf((new StringBuffer("InterruptedException for RedAlert action. Time: ")).append(ts).append(" -"))));
                e.printStackTrace();
                try
                {
                    PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_, true));
                    pw.print(String.valueOf(String.valueOf((new StringBuffer("\nRedAlert: InterruptedException for RedAlert action. Time: ")).append(ts).append(" -\n"))));
                    pw.print(e);
                    pw.close();
                }
                catch(FileNotFoundException error)
                {
                    System.out.println("RedAlert: Error log file not found error -");
                    error.printStackTrace();
                }
                catch(IOException error)
                {
                    System.out.println("RedAlert: IOException writing error log -");
                    error.printStackTrace();
                }
                catch(Exception error)
                {
                    System.out.println("RedAlert: Exception writing error log -");
                    error.printStackTrace();
                }
            }
            catch(Exception e)
            {
                currentTime = Calendar.getInstance();
                Timestamp ts = new Timestamp(currentTime.getTime().getTime());
                System.out.println(String.valueOf(String.valueOf((new StringBuffer("Exception for RedAlert action. Time: ")).append(ts).append(" -"))));
                e.printStackTrace();
                try
                {
                    PrintWriter pw = new PrintWriter(new FileOutputStream(mErrorLog_, true));
                    pw.print(String.valueOf(String.valueOf((new StringBuffer("\nRedAlert: Exception for RedAlert action. Time: ")).append(ts).append(" -\n"))));
                    pw.print(e);
                    pw.close();
                }
                catch(FileNotFoundException error)
                {
                    System.out.println("RedAlert: Error log file not found error -");
                    error.printStackTrace();
                }
                catch(IOException error)
                {
                    System.out.println("RedAlert: IOException writing error log -");
                    error.printStackTrace();
                }
                catch(Exception error)
                {
                    System.out.println("RedAlert: Exception writing error log -");
                    error.printStackTrace();
                }
            }
        while(true);
    }
}