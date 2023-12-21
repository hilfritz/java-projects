package itransport.erprates;

/**
 *@file name: MYSQLConnect.java
 *@project name: ITMS I Maintance
 * This class gets the connection parameters from a property file, connect to
 * MYSQL database, insert records, disconnect from MYSQL database.
 *@author: Wang Dong Yun
 */

import java.io.*;
import java.sql.*;
import java.util.*;

public class MYSQLConnect
{
  /**
   * constructor -- get connection parameters from a property file
   *@param String file_name the property file name which stores connection parameters
   */
  public MYSQLConnect()
  {
  }

  /** get dissemination database (MySQL) connection */
  public static Connection getOpeConnection()
  {
    Connection conn=null;
    try
    {
      //connect to the MySql database
      //load MYSQL driver
      Class.forName("com.mysql.jdbc.Driver").newInstance();
      //set the login timeout to 2 minutes
      DriverManager.setLoginTimeout(2*60);
//      System.out.println("jdbc:mysql://"+ERPRates._mysql_hostname+
//        ":"+ERPRates._mysql_listenport+"/"+ERPRates._mysql_databasename+"?user="+
//        ERPRates._mysql_username+"&password="+ERPRates._mysql_password);
      conn = DriverManager.getConnection("jdbc:mysql://"+ERPRates._mysql_hostname+
        ":"+ERPRates._mysql_listenport+"/"+ERPRates._mysql_databasename+"?user="+
        ERPRates._mysql_username+"&password="+ERPRates._mysql_password);
//      conn = DriverManager.getConnection("jdbc:mysql://10.66.66.12/DissemDB?user=root&password=01root03");

      ErpRateLog.logString("Connected to the MYSQL server with user "+ERPRates._mysql_username);
      conn.setAutoCommit(false);
    }
    catch(Exception e)
    {
      ErpRateLog.logString(e);
    }
    return conn;
  }

  /** close conneciton */
  public static void close (Connection conn)
  {
    try
    {
      if (conn!=null)
      {
        conn.close();
      }
    }
    catch(SQLException e)
    {
      ErpRateLog.logString(e);
    }
    finally
    {
      conn = null;
    }
  }

  /** close prepared statement */
  public static void close (PreparedStatement ps)
  {
    try
    {
      if (ps!=null)
      {
        ps.close();
      }
    }
    catch(SQLException e)
    {
      ErpRateLog.logString(e);
    }
    finally
    {
      ps = null;
    }
  }

  /** close result set */
  public static void close (ResultSet rs)
  {
    try
    {
      if (rs!=null)
      {
        rs.close();
      }
    }
    catch(SQLException e)
    {
      ErpRateLog.logString(e);
    }
    finally
    {
      rs = null;
    }
  }

}