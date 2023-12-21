package itransport.erprates;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to access the database (opearational).</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.DriverManager;

public class DBAccess
{
  /** constructor -- get connection parameters from a property file */
  public DBAccess()
  {
  }

  /** get i-transport operational database (Oracle) connection */
  public static Connection getOpeConnection()
  {
    Connection conn=null;
    int try_count = 0;
    while (try_count < 3)
    {
      try
      {
        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
        //System.out.println(""+ERPRates._serviceID+" "+ERPRates._userName+" "+ERPRates._passWord);
        conn=DriverManager.getConnection(ERPRates._serviceID,ERPRates._userName,ERPRates._passWord);
        //conn=DriverManager.getConnection("jdbc:oracle:thin:@10.66.66.12:1521:"+ERPRates._serviceID,ERPRates._userName,ERPRates._passWord);
//        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
//        conn=DriverManager.getConnection("jdbc:oracle:thin:@10.66.1.200:1521:tt0103","dbo","dbo12345");

        try_count = 3;
      }
      catch (Exception e)
      {
        try_count++;
        ErpRateLog.logString(e);
        ErpRateLog.logString("get operation DB connection failure, will try 30 seconds later!");
        try
        {
          Thread.sleep(30*1000);		//half a minute
        }
        catch(Exception timeout)
        {
          ErpRateLog.logString(timeout);
        }
      }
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

  /** close statement */
  public static void close(Statement stmt)
  {
    try
    {
      if (stmt!=null)
      {
        stmt.close();
      }
    }
    catch(SQLException e)
    {
      ErpRateLog.logString(e);
    }
    finally
    {
      stmt = null;
    }
  }

  /** close result set */
  public static void close(ResultSet rs)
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

  /** close prepared statement */
  public static void close(PreparedStatement pstmt)
  {
    try
    {
      if (pstmt!=null)
      {
        pstmt.close();
      }
    }
    catch(SQLException e)
    {
      ErpRateLog.logString(e);
    }
    finally
    {
      pstmt = null;
    }
  }
}