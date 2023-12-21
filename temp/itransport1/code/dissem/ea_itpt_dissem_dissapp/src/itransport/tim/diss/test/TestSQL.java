// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   TestSQL.java

package itransport.tim.diss.test;

import itransport.tim.diss.loginbean.LoginSvc;
import itransport.tim.diss.loginbean.UserData;
import itransport.tim.diss.mysqlbean.MySqlSvc;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;

public class TestSQL
{

    public TestSQL()
    {
    }

    public static void main(String args[])
    {
        MySqlSvc test = new MySqlSvc();
        LoginSvc test1 = new LoginSvc();
        if(args[0].compareTo("INT") == 0)
        {
            test.setHostname("localhost");
            test.setPort("3306");
            test.setDBname("DissemDB");
            test.setUsername("DissemUser");
            test.setPassword("R6jAKSXxvsFIoA8YaXWIAw==");
        }
        test.connect();
        try
        {
            Calendar currentTime = Calendar.getInstance();
            Timestamp tStamp = new Timestamp(currentTime.getTime().getTime());
            UserData userInfo = test1.getUserInfo("kwoh");
            userInfo.changePassword("kwoh$1");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        test.disconnect();
    }
}