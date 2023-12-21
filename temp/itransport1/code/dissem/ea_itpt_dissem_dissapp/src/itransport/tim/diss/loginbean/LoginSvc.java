// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   LoginSvc.java

package itransport.tim.diss.loginbean;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import java.io.*;
import java.util.Properties;
import java.util.Vector;

// Referenced classes of package itransport.tim.diss.loginbean:
//            UserData

public class LoginSvc
{

    private Vector mUserVect_;
    private MySqlSvc mSqlSvc_;
    Properties mWebSvcProp_;

    public LoginSvc()
    {
        mWebSvcProp_ = null;
        try
        {
            System.out.println("Login: Loading properties file <./data/websvc.prop>");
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
            mSqlSvc_.connect();
            mUserVect_ = mSqlSvc_.retrieveUserData();
            System.out.print("Login: Loading user account data......");
            System.out.print(String.valueOf(String.valueOf(mUserVect_.size())).concat("\n"));
            System.out.println("Login: Loading user account data completed");
            mSqlSvc_.disconnect();
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Login: Properties file <./data/websvc.prop> not found");
        }
        catch(IOException e)
        {
            System.out.println("Login: IO exception when reading properties file not found");
        }
        catch(Exception e)
        {
            System.out.println("Login: error in loading user account data");
            return;
        }
    }

    public UserData getUserInfo(String id)
    {
        for(int i = 0; i < mUserVect_.size(); i++)
        {
            UserData temp = (UserData)mUserVect_.elementAt(i);
            if(temp.getUserID().compareTo(id) == 0)
                return temp;
        }

        return null;
    }
}