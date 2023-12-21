package itransport.erprates;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to get the ERP rate from i-transport Operational
 * database and write it into the Dissemination MySQL database. At the same time it
 * will generate a ERP scheme file and send it to the Dissemination server via secure FTP.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang Dongyun
 * @version 1.0
 * <p>version 6.0
 * Add "0" to dissemination DB ERP_RATE table and erp scheme file with missing
 * erp rate time band.</p>
 */

import itransport.erprates.push.TriggerPush;

import java.util.Properties;
import java.util.Calendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.Hashtable;
import java.util.Vector;
import java.text.DecimalFormat;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

/** this class store the ERP rate */
class erpAMT
{
  String start_time;
  String end_time;
  float amt;

  erpAMT(String sTime, String eTime, float amount)
  {
    start_time = sTime;
    end_time = eTime;
    amt = amount;
  }
}

/** this class store the ERP rate related information */
class erpTimeRate
{
  String zone;
  String zone_name;
  Vector zoneTime;
  Vector zoneAMT;

  /** constructor */
  erpTimeRate(String mzone, String mzone_name, Vector mtime, Vector mamt)
  {
    zone = mzone;
    zone_name = mzone_name;
    zoneTime = mtime;
    zoneAMT = mamt;
  }

  /** get ERP rate based on the index */
  float getAMT(int index, String stime, String etime)
  {
    erpAMT erpamt = null;
    float amt = 0.0f;
    Vector vec = (Vector)zoneAMT.elementAt(index);
    for (int i=0;i<vec.size();i++)
    {
      erpamt = (erpAMT)vec.elementAt(i);
      if (stime.compareTo(erpamt.start_time)>=0 && stime.compareTo(erpamt.end_time)<=0 && etime.compareTo(erpamt.start_time)>=0 && etime.compareTo(erpamt.end_time)<=0)
      {
        amt = erpamt.amt;
        break;
      }
    }
    return amt;
  }
}

public class ERPRates
{
  //i-transport oracle database parameters
  protected static String _serviceID = null;
  protected static String _userName = null;
  protected static String _passWord = null;
  //dissemination server Mysql database parameters
  protected static String _mysql_hostname = null;
  protected static String _mysql_listenport = null;
  protected static String _mysql_databasename = null;
  protected static String _mysql_username = null;
  protected static String _mysql_password = null;
  protected static boolean _logFlag = false;
  //local directory of ERP scheme
  protected static String _local_dir;
  //web directory of ERP scheme
  String _web_dir;
  //number of web servers
  int _web_no;
  //web server 1 ftp parameter
  Vector _web_server_name = new Vector();
  Vector _web_user_name = new Vector();
  Vector _web_password = new Vector();
  //added by Wang Dongyun on 29/03/2006 for MJRF 0026
  private String _erp_rate_start_time;
  private String _erp_rate_end_time;
  private Timestamp _TS_erp_rate_start_time;
  private Timestamp _TS_erp_rate_end_time;
  //
//  int _web1_port;
  //web server 2 ftp parameter
//  String _web2_server_name;
//  String _web2_user_name;
//  String _web2_password;
//  int _web2_port;
  //telecom server ftp parameter
//  String _telecom_server_name;
//  String _telecom_user_name;
//  String _telecom_password;
//  int _telecom_port;
  int _ftp_port;
  private boolean _sat_scheme_flag = false;
  private int _run_time = 0;
  private Vector _vecWK = null;
  private Vector _vecWE = null;
  private Timestamp _currEFFDate = null, _oldEFFDate = null;
  final int indxCAR = 0;
  final int indxMOTOR = 1;
  final int indxLGV = 2;
  final int indxHGV = 3;
  final int indxVHGV = 4;
  final int indxTAXI = 5;
//  final String REMOTE_TELECOM_DIR = "export/home/webimages/data";
  final String ERP_SCHEME_FILE_NAME = "erpscheme.txt";

  public static void main(String[] args)
  {
    if (args.length<1)
    {
      System.out.println("Usage error!");
      System.out.println("java itransport.erprates.ERPRates <property-file-name>");
      System.exit(1);
    }
    ERPRates mrates = new ERPRates(args[0]);
    SimpleTimeZone stz=new SimpleTimeZone(28800000, "SGT");
    TimeZone.setDefault(stz);
    ErpRateLog.start();
    ErpRateLog.logString("application started");
    mrates.doit();
  }

  /** constructor, read the property file */
  public ERPRates(String proFile)
  {
    String logStr = null;

    try
    {
      Properties pp = new Properties();
      FileInputStream fis = new FileInputStream(proFile);
      pp.load(fis);
      fis.close();
      //dissemination server MySql db parameters
      logStr = pp.getProperty("log_flag");
      if (logStr.equalsIgnoreCase("Y"))
      {
        _logFlag = true;
      }
      else
      {
        _logFlag = false;
      }
      logStr = pp.getProperty("sat_scheme_flag");
      if (logStr.equalsIgnoreCase("Y"))
      {
        _sat_scheme_flag = true;
      }
      else
      {
        _sat_scheme_flag = false;
      }
      _mysql_hostname = pp.getProperty("mysql_hostname");
      _mysql_listenport = pp.getProperty("mysql_listener_port");
      _mysql_databasename = pp.getProperty("mysql_databasename");
      _mysql_username = pp.getProperty("mysql_username");
      JCU mjcu = new JCU();
      _mysql_password = mjcu.decrypt(pp.getProperty("mysql_password"));
      //System.out.println("MYsql password:"+_mysql_password);
      //i-transport oracle db parameters
      _serviceID = pp.getProperty("service_id");
      _userName = pp.getProperty("user_name");
      _passWord = mjcu.decrypt(pp.getProperty("pass_word"));
      //local directory
      _local_dir = pp.getProperty("local_dir");
      //web directory
      _web_dir = pp.getProperty("web_dir");
      //number of web servers
      _web_no = Integer.parseInt(pp.getProperty("web_no"));
      //web server ftp parameter
      for (int i = 0; i < _web_no; i++)
      {
        _web_server_name.add(pp.getProperty("web"+i+"_server_name"));
        _web_user_name.add(pp.getProperty("web"+i+"_user_name"));
        _web_password.add(mjcu.decrypt(pp.getProperty("web"+i+"_password")));
      }
//      _web1_port = Integer.parseInt(pp.getProperty("web1_port"));
      _ftp_port = Integer.parseInt(pp.getProperty("ftp_port"));
//      _web2_port = Integer.parseInt(pp.getProperty("web2_port"));
      //telecom ftp parameter
//      _telecom_server_name = pp.getProperty("telecom_server_name");
//      _telecom_user_name = pp.getProperty("telecom_user_name");
//      _telecom_password = pp.getProperty("telecom_web1_password");
//      _telecom_port = Integer.parseInt(pp.getProperty("telecom_web1_port"));

      _run_time = Integer.parseInt(pp.getProperty("run_time"));

      //DecimalFormat df = new DecimalFormat("0.00");
      //System.out.println(df.format(5.2));
      //added by Wang Dongyun on 29/03/2006 for MJRF 0026
      _erp_rate_start_time = pp.getProperty("erp_rate_start_time");
      _erp_rate_end_time = pp.getProperty("erp_rate_end_time");
      //
      
      TriggerPush.configure(pp);
    }
    catch(Exception e)
    {
      System.err.println(this);
      System.err.println(e);
      System.exit(1);
    }
  }

  /** main part of the ERP rate application. */
  private void doit()
  {
    long sleep_milli = 0l;
    while (true)
    {
      Calendar cal = Calendar.getInstance();
      long curr_milli = (cal.getTime()).getTime();
      cal.set(Calendar.HOUR_OF_DAY, _run_time / 100);
      cal.set(Calendar.MINUTE, _run_time % 100);
      cal.set(Calendar.SECOND,0);
      long run_milli = cal.getTime().getTime();
      if (curr_milli>run_milli)
      {
        cal.add(Calendar.DATE, 1);
        sleep_milli = (cal.getTime()).getTime() - curr_milli;
      }
      else
      {
        sleep_milli = (cal.getTime()).getTime() - curr_milli;
      }
      if (sleep_milli > 0)//sleep till the run time
      {
        try
        {
          System.out.println("The app sleeping .... at " + Calendar.getInstance().getTime().toString());
          Thread.sleep(sleep_milli);
          System.out.println("The app wake up at " + Calendar.getInstance().getTime().toString());
        }
        catch (Exception ie)
        {
          ie.printStackTrace();
          ErpRateLog.logString("doit() error");
          ErpRateLog.logString(ie);
        }
      }
      //get the current ERP rate effective date from i-transport operational database
      _currEFFDate = getEFFDate();
      System.out.println("effective date in i-transport operational database is "+_currEFFDate.toString());
      ErpRateLog.logString("effective date in i-transport operational database is "+_currEFFDate.toString());
      //get the ERP rate effective date from the Dissemination Server database
      _oldEFFDate = getDBEFFDate();
      if (_oldEFFDate!=null)
      {
        System.out.println("effective date in Dissemination server database is "+_oldEFFDate.toString());
        ErpRateLog.logString("effective date in Dissemination server database is "+_oldEFFDate.toString());
      }
      if (!_currEFFDate.equals(_oldEFFDate))
      {//ERP rate changes
          _oldEFFDate = _currEFFDate;
          getWriteERPRates();
          writeSchemeFile();
          ftpSchemeFile();
          triggerErpPush();
      }
    }
  }

/** get ERP rates from ERP_RATE of i-transport oracle DB and write it to
   *  the text file.
   */
  //modified by Wang Dongyun on 29/03/2006 for MJRF 0026
  //get ERP rates from ERP_RATE of Dissemination Mysql DB and write it to the text file.
  private void writeSchemeFile()
  {
    Connection con = null;
    PreparedStatement ps = null, ps1 = null;
    ResultSet rs = null, rs1 = null;
    //String query1 = "select VCC,CHRG_AMT,START_TIME,END_TIME from dbo.ERP_RATE " +
    String query1 = "select VCC,CHRG_AMT,START_TIME,END_TIME from ERP_RATE " +
        "where DAY_TYPE_ID=? and ZONE=? and VCC in ('102','107','104','151','201','105') "+
        "order by START_TIME";
    //String query = "select distinct(a.ZONE),b.ZONE_NAME from dbo.ERP_RATE a,dbo.ERP_ZONE b " +
    String query = "select distinct(a.ZONE),b.ZONE_NAME from ERP_RATE a,ERP_ZONE b,ERP_OSTN c " +
        "where a.ZONE=b.ZONE and b.ZONE=c.ZONE order by a.ZONE";
    String zone = null, zone_name = null, s_time = null, e_time = null;
    erpTimeRate mrate = null;
    PrintWriter pw = null;
    DecimalFormat df = new DecimalFormat("#0.00");
    try
    {
      _vecWK = new Vector();
      _vecWE = new Vector();
      //con = DBAccess.getOpeConnection();
      con = MYSQLConnect.getOpeConnection();
      ps = con.prepareStatement(query);
      ps1 = con.prepareStatement(query1);
      rs = ps.executeQuery();
      while (rs.next())
      {
        zone = rs.getString(1);
        zone_name = rs.getString(2);
        //get weekday
        ps1.setInt(1,1);
        ps1.setString(2,zone);
        rs1 = ps1.executeQuery();
        processRates(1,zone,zone_name,rs1);
        //DBAccess.close(rs1);
        MYSQLConnect.close(rs1);
        //get weekend
        ps1.setInt(1,2);
        ps1.setString(2,zone);
        rs1 = ps1.executeQuery();
        processRates(2,zone,zone_name,rs1);
        //DBAccess.close(rs1);
        MYSQLConnect.close(rs1);
      }
      //DBAccess.close(rs);
      MYSQLConnect.close(rs);
      //DBAccess.close(ps);
      MYSQLConnect.close(ps);
      //DBAccess.close(con);
      MYSQLConnect.close(con);
      System.out.println("scheme number: "+_vecWK.size());

      pw = new PrintWriter(new FileWriter(_local_dir+"/"+ERP_SCHEME_FILE_NAME));
      for (int i=0;i<_vecWK.size();i++)
      {
        mrate = (erpTimeRate)_vecWK.elementAt(i);
        pw.println("==========================================================");
        pw.println("                  Scheme "+(i+1));
        pw.println("                  ********");
        pw.println("Mon - Fri"+"\t"+"("+mrate.zone_name+")");
        pw.println("---------");
        pw.println("Start\t\tEnd\t\tcar\tm/c\tlgv\thgv\tvhgv\ttaxi");
        for (int j=0;j<mrate.zoneTime.size()-1;j++)
        {
          s_time = (String)mrate.zoneTime.elementAt(j);
          e_time = (String)mrate.zoneTime.elementAt(j+1);
          mrate.getAMT(indxCAR,s_time,e_time);
          pw.println(s_time + "\t\t" +(String)mrate.zoneTime.elementAt(j+1) + "\t\t" +
              df.format(mrate.getAMT(indxCAR,s_time,e_time)) + "\t" + df.format(mrate.getAMT(indxMOTOR,s_time,e_time)) +
              "\t" + df.format(mrate.getAMT(indxLGV,s_time,e_time)) + "\t" + df.format(mrate.getAMT(indxHGV,s_time,e_time)) +
              "\t" + df.format(mrate.getAMT(indxVHGV,s_time,e_time)) + "\t" + df.format(mrate.getAMT(indxTAXI,s_time,e_time)));
        }
        pw.println();
        pw.println("Sat");
        pw.println("---");
        pw.println("Start\t\tEnd\t\tcar\tm/c\tlgv\thgv\tvhgv\ttaxi");
        if (_sat_scheme_flag)
        {
          mrate = (erpTimeRate) _vecWE.elementAt(i);
          for (int j = 0; j < mrate.zoneTime.size() - 1; j++)
          {
            s_time = (String) mrate.zoneTime.elementAt(j);
            e_time = (String) mrate.zoneTime.elementAt(j + 1);
            pw.println(s_time + "\t\t" + (String) mrate.zoneTime.elementAt(j + 1) + "\t\t" +
              mrate.getAMT(indxCAR, s_time, e_time) + "\t" +
              mrate.getAMT(indxMOTOR, s_time, e_time) +
              "\t" + mrate.getAMT(indxLGV, s_time, e_time) + "\t" +
              mrate.getAMT(indxHGV, s_time, e_time) +
              "\t" + mrate.getAMT(indxVHGV, s_time, e_time) + "\t" +
              mrate.getAMT(indxTAXI, s_time, e_time));
          }
        }
        pw.println();
      }
      pw.println("==========================================================");
      pw.close();
      ErpRateLog.logString("after write scheme file");
    }
    catch(SQLException se)
    {
      System.out.println(se.getMessage());
      ErpRateLog.logString("write scheme file error");
      ErpRateLog.logString(se);
    }
    catch(Exception e)
    {
      e.printStackTrace();
      ErpRateLog.logString("write scheme file error");
      ErpRateLog.logString(e);
    }
    finally
    {
      //DBAccess.close(rs);
      MYSQLConnect.close(rs);
      //DBAccess.close(ps);
      MYSQLConnect.close(ps);
      //DBAccess.close(con);
      MYSQLConnect.close(con);
      pw = null;
    }
  }

  /** put the ERP rate into the buffer */
  private void processRates(int dayType, String zone, String zone_name, ResultSet rs)
  {
    String s_time, e_time;
    Vector zone_time = new Vector(), zone_amt = new Vector();
    Vector vecCAR = new Vector(), vecMOTOR = new Vector(), vecLGV = new Vector();
    Vector vecHGV = new Vector(), vecVHGV = new Vector(), vecTAXI = new Vector();
    try
    {
      while (rs.next())
      {
        s_time = rs.getTime(3).toString().substring(0,5);
        e_time = rs.getTime(4).toString().substring(0,5);
        if (!zone_time.contains(s_time))
          zone_time.add(s_time);
        if (!zone_time.contains(e_time))
          zone_time.add(e_time);
        switch(rs.getInt(1))
        {
          case 102: //use vcc 102 to get ERP rates for CAR
            vecCAR.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          case 107: //use vcc107 to get ERP rates for motor
            vecMOTOR.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          case 104: //use vcc 104 to get ERP rates for light goods vehicle
            vecLGV.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          case 151: //use 151 to get ERP rates for heavy goods vehicle
            vecHGV.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          case 201: //use 201 to get ERP rates for very heavy goods vehicle
            vecVHGV.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          case 105: //use 105 to get ERP rates for taxi
            vecTAXI.add(new erpAMT(s_time,e_time,rs.getFloat(2)));
            break;
          default:
            break;
        }
      }
      zone_amt.add(indxCAR,vecCAR);
      zone_amt.add(indxMOTOR,vecMOTOR);
      zone_amt.add(indxLGV,vecLGV);
      zone_amt.add(indxHGV,vecHGV);
      zone_amt.add(indxVHGV,vecVHGV);
      zone_amt.add(indxTAXI,vecTAXI);
      if (dayType==1)
        _vecWK.add(new erpTimeRate(zone,zone_name,zone_time,zone_amt));
      else
        _vecWE.add(new erpTimeRate(zone,zone_name,zone_time,zone_amt));
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }

  /** get ERP rates from ERP_RATE of i-transport oracle DB and write to ERP_RATE of
   *  Dissemination server My SQL DB.
   */
  private void getWriteERPRates()
  {
    String dquery = "truncate table ERP_RATE";
    String dquery1 = "truncate table ERP_DAY_TYPE";
    String dquery2 = "truncate table ERP_ZONE";
    String dquery3 = "truncate table ERP_OSTN";
    //modified by Wang Dongyun on 29/03/2006 for MJRF 0026
    //String query = "select ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE from dbo.ERP_RATE";
    String distQuery = "select distinct ZONE,DAY_TYPE_ID,VCC from dbo.ERP_RATE where zone not like 'TZ%' order by ZONE,DAY_TYPE_ID,VCC";
    //String query = "select ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE from dbo.ERP_RATE where ZONE=? and DAY_TYPE_ID=? and VCC=? order by START_TIME";
    String query = "select ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE from dbo.ERP_RATE where ZONE not like 'TZ%' and ZONE=? and DAY_TYPE_ID=? and VCC=? order by START_TIME";
    //
    String query1 = "select DAY_TYPE_ID,DAY_TYPE_DESC from dbo.ERP_DAY_TYPE";
    String query2 = "select ZONE,ZONE_NAME from dbo.ERP_ZONE";
    String query3 = "select OSTN_ID,OSTN_LOC,ZONE from dbo.ERP_OSTN";
    String iquery = "insert into ERP_RATE (ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE) values (?,?,?,?,?,?,?)";
    String iquery1 = "insert into ERP_DAY_TYPE (DAY_TYPE_ID,DAY_TYPE_DESC) values (?,?)";
    String iquery2 = "insert into ERP_ZONE (ZONE,ZONE_NAME) values (?,?)";
    String iquery3 = "insert into ERP_OSTN (OSTN_ID,OSTN_LOC,ZONE) values (?,?,?)";
    //modified by Wang Dongyun on 29/03/2006 for MJRF 0026
    String mZone;
    int mDayTypeID;
    int mVCC;
    Timestamp mStartTime, mEndTime;
    Timestamp mEffDate;
    PreparedStatement oraclePs1 = null;
    ResultSet rs1 = null;
    //
    Connection oracleCon = null;
    Connection mysqlCon = null;
    PreparedStatement oraclePs = null, mysqlPs = null;
    ResultSet rs = null;
    try
    {
      //get connection
      oracleCon = DBAccess.getOpeConnection();

      mysqlCon = MYSQLConnect.getOpeConnection();
      //truncate ERP_DAY_TYPE from Mysql DB
      mysqlPs = mysqlCon.prepareStatement(dquery1);
      mysqlPs.executeUpdate();
      MYSQLConnect.close(mysqlPs);
      //get contents of ERP_DAY_TYPE from i-transport operational database and write it to Mysql DB
      oraclePs = oracleCon.prepareStatement(query1);
      mysqlPs = mysqlCon.prepareStatement(iquery1);
      rs = oraclePs.executeQuery();
      while (rs.next())
      {
        mysqlPs.setInt(1,rs.getInt(1));
        mysqlPs.setString(2,rs.getString(2));
        mysqlPs.executeUpdate();
      }
      mysqlCon.commit();
      DBAccess.close(rs);
      DBAccess.close(oraclePs);
      MYSQLConnect.close(mysqlPs);
      System.out.println("get contents of ERP_DAY_TYPE from i-transport operational database and write it to Mysql DB");
      //truncate ERP_ZONE from Mysql DB
      mysqlPs = mysqlCon.prepareStatement(dquery2);
      mysqlPs.executeUpdate();
      MYSQLConnect.close(mysqlPs);
      //get contents of ERP_ZONE from oracle DB and write ti to Mysql DB
      oraclePs = oracleCon.prepareStatement(query2);
      mysqlPs = mysqlCon.prepareStatement(iquery2);
      rs = oraclePs.executeQuery();
      while (rs.next())
      {
        mysqlPs.setString(1,rs.getString(1));
        mysqlPs.setString(2,rs.getString(2));
        mysqlPs.executeUpdate();
      }
      mysqlCon.commit();
      DBAccess.close(rs);
      DBAccess.close(oraclePs);
      MYSQLConnect.close(mysqlPs);
      System.out.println("get contents of ERP_ZONE from i-transport operational database and write it to Mysql DB");
      //truncate ERP_OSTN from Mysql DB
      mysqlPs = mysqlCon.prepareStatement(dquery3);
      mysqlPs.executeUpdate();
      MYSQLConnect.close(mysqlPs);
      //get contents of ERP_OSTN from oracle DB and write ti to Mysql DB
      oraclePs = oracleCon.prepareStatement(query3);
      mysqlPs = mysqlCon.prepareStatement(iquery3);
      rs = oraclePs.executeQuery();
      while (rs.next())
      {
        mysqlPs.setInt(1,rs.getInt(1));
        mysqlPs.setString(2,rs.getString(2));
        mysqlPs.setString(3,rs.getString(3));
        mysqlPs.executeUpdate();
      }
      mysqlCon.commit();
      DBAccess.close(rs);
      DBAccess.close(oraclePs);
      MYSQLConnect.close(mysqlPs);
      System.out.println("get contents of ERP_OSTN from oracle DB and write ti to Mysql DB");
      //truncate ERP_RATE from Mysql DB
      mysqlPs = mysqlCon.prepareStatement(dquery);
      mysqlPs.executeUpdate();
      MYSQLConnect.close(mysqlPs);
      //get contents of ERP_RATE from oracle DB and write it to Mysql DB
      //modified by Wang Dongyun on 29/03/2006 for MJRF 0026
//      oraclePs = oracleCon.prepareStatement(query);
//      mysqlPs = mysqlCon.prepareStatement(iquery);
//      rs = oraclePs.executeQuery();
//      while (rs.next())
//      {
//        mysqlPs.setString(1,rs.getString(1));
//        mysqlPs.setInt(2,rs.getInt(2));
//        mysqlPs.setInt(3,rs.getInt(3));
//        mysqlPs.setFloat(4,rs.getFloat(4));
//        mysqlPs.setTimestamp(5,rs.getTimestamp(5));
//        mysqlPs.setTimestamp(6,rs.getTimestamp(6));
//        mysqlPs.setTimestamp(7,rs.getTimestamp(7));
//        mysqlPs.executeUpdate();
//      }
//      mysqlCon.commit();

      oraclePs1 = oracleCon.prepareStatement(distQuery);
      oraclePs = oracleCon.prepareStatement(query);
      mysqlPs = mysqlCon.prepareStatement(iquery);
      rs1 = oraclePs1.executeQuery();
      while (rs1.next())
      {
        mZone = rs1.getString(1);
        mDayTypeID = rs1.getInt(2);
        mVCC = rs1.getInt(3);
        oraclePs.setString(1,mZone);
        oraclePs.setInt(2,mDayTypeID);
        oraclePs.setInt(3,mVCC);
        ErpRateLog.logString(""+mZone+","+mDayTypeID+","+mVCC);
        rs = oraclePs.executeQuery();
        rs.next();
        //process first record
        mStartTime = rs.getTimestamp(5);
        mEndTime = rs.getTimestamp(6);
        mEffDate = rs.getTimestamp(7);
        String mST = mStartTime.toString();
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(mST.substring(0,4)),Integer.parseInt(mST.substring(5,7))-1,
          Integer.parseInt(mST.substring(8,10)),Integer.parseInt(_erp_rate_start_time.substring(0,2)),
          Integer.parseInt(_erp_rate_start_time.substring(2)),0);
        cal.set(Calendar.MILLISECOND,0);
        _TS_erp_rate_start_time = new Timestamp(cal.getTime().getTime());
        if (_TS_erp_rate_start_time.before(mStartTime))
        {//configured start time before acture erp rate start time, fill in with "0"
          mysqlPs.setString(1,mZone);
          mysqlPs.setInt(2,mDayTypeID);
          mysqlPs.setInt(3,mVCC);
          mysqlPs.setFloat(4,0.0f);
          mysqlPs.setTimestamp(5,_TS_erp_rate_start_time);
          mysqlPs.setTimestamp(6,mStartTime);
          mysqlPs.setTimestamp(7,mEffDate);
          mysqlPs.executeUpdate();
          ErpRateLog.logString(""+mZone+" "+mDayTypeID+" "+mVCC+" "+"0.0"+" "+_TS_erp_rate_start_time+" "+mStartTime);
        }
        mysqlPs.setString(1,mZone);
        mysqlPs.setInt(2,mDayTypeID);
        mysqlPs.setInt(3,mVCC);
        mysqlPs.setFloat(4,rs.getFloat(4));
        mysqlPs.setTimestamp(5,mStartTime);
        mysqlPs.setTimestamp(6,mEndTime);
        mysqlPs.setTimestamp(7,mEffDate);
        mysqlPs.executeUpdate();
        ErpRateLog.logString(""+mZone+" "+mDayTypeID+" "+mVCC+" "+rs.getFloat(4)+" "+mStartTime+" "+mEndTime);
        //process the rest record
        while (rs.next())
        {
          mStartTime = rs.getTimestamp(5);
          mEffDate = rs.getTimestamp(7);
          if(!mEndTime.equals(mStartTime)) //missing time band, fill in with "0"
          {
            mysqlPs.setString(1,mZone);
            mysqlPs.setInt(2,mDayTypeID);
            mysqlPs.setInt(3,mVCC);
            mysqlPs.setFloat(4,0.0f);
            mysqlPs.setTimestamp(5,mEndTime);
            mysqlPs.setTimestamp(6,mStartTime);
            mysqlPs.setTimestamp(7,mEffDate);
            mysqlPs.executeUpdate();
            ErpRateLog.logString(""+mZone+" "+mDayTypeID+" "+mVCC+" "+"0.0"+" "+mEndTime+" "+mStartTime);
          }
          mEndTime = rs.getTimestamp(6);
          mysqlPs.setString(1,mZone);
          mysqlPs.setInt(2,mDayTypeID);
          mysqlPs.setInt(3,mVCC);
          mysqlPs.setFloat(4,rs.getFloat(4));
          mysqlPs.setTimestamp(5,mStartTime);
          mysqlPs.setTimestamp(6,mEndTime);
          mysqlPs.setTimestamp(7,mEffDate);
          mysqlPs.executeUpdate();
          ErpRateLog.logString(""+mZone+" "+mDayTypeID+" "+mVCC+" "+rs.getFloat(4)+" "+mStartTime+" "+mEndTime);
        }
        DBAccess.close(rs);
        mysqlCon.commit();
        //process the last record
        mST = mEndTime.toString();
        cal.set(Integer.parseInt(mST.substring(0,4)),Integer.parseInt(mST.substring(5,7))-1,
          Integer.parseInt(mST.substring(8,10)),Integer.parseInt(_erp_rate_end_time.substring(0,2)),
          Integer.parseInt(_erp_rate_end_time.substring(2)),0);
        cal.set(Calendar.MILLISECOND,0);
        _TS_erp_rate_end_time = new Timestamp(cal.getTime().getTime());

        if (_TS_erp_rate_end_time.after(mEndTime))
        {//configured end time after acture erp rate end time, fill in with "0"
          mysqlPs.setString(1,mZone);
          mysqlPs.setInt(2,mDayTypeID);
          mysqlPs.setInt(3,mVCC);
          mysqlPs.setFloat(4,0.0f);
          mysqlPs.setTimestamp(5,mEndTime);
          mysqlPs.setTimestamp(6,_TS_erp_rate_end_time);
          mysqlPs.setTimestamp(7,mEffDate);
          mysqlPs.executeUpdate();
          ErpRateLog.logString(""+mZone+" "+mDayTypeID+" "+mVCC+" "+"0.0"+" "+mEndTime+" "+_TS_erp_rate_end_time);
        }
        mysqlCon.commit();
      }
      //
      System.out.println("get contents of ERP_RATE from oracle DB and write it to Mysql DB");
      ErpRateLog.logString("after write ERP rates information to dissemination server");
    }
    catch(SQLException se)
    {
      System.out.println(se.getMessage());
      ErpRateLog.logString("get ERP rate information error");
      ErpRateLog.logString(se);
    }
    catch(Exception e)
    {
      e.printStackTrace();
      ErpRateLog.logString("get ERP rate information error");
      ErpRateLog.logString(e);
    }
    finally
    {
      DBAccess.close(rs);
      DBAccess.close(rs1);
      DBAccess.close(oraclePs);
      DBAccess.close(oraclePs1);
      DBAccess.close(oracleCon);
      MYSQLConnect.close(mysqlPs);
      MYSQLConnect.close(mysqlCon);
    }
  }

  //get the effective date of the current ERP rates from i-transport operational database
  private Timestamp getEFFDate()
  {
    String query = "select max(EFF_START_DATE) from dbo.ERP_RATE";
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Timestamp ts = null;
    try
    {
      con = DBAccess.getOpeConnection();
      ps = con.prepareStatement(query);
      rs = ps.executeQuery();
      if (rs.next())
      {
        ts = rs.getTimestamp(1);
      }
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
    finally
    {
      DBAccess.close(rs);
      DBAccess.close(ps);
      DBAccess.close(con);
    }
    return ts;
  }

  //get the effective date of ERP rates from the Dissemination server database
  private Timestamp getDBEFFDate()
  {
    String query = "select max(EFF_START_DATE) from ERP_RATE";
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Timestamp ts = null;
    try
    {
      con = MYSQLConnect.getOpeConnection();
      //con = DBAccess.getOpeConnection();
      ps = con.prepareStatement(query);
      rs = ps.executeQuery();
      if (rs.next())
      {
        ts = rs.getTimestamp(1);
      }
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
    finally
    {
      //DBAccess.close(rs);
      MYSQLConnect.close(rs);
      //DBAccess.close(ps);
      MYSQLConnect.close(ps);
      //DBAccess.close(con);
      MYSQLConnect.close(con);
    }
    return ts;
  }


  /** FTP the ERP rates text file to web server, telecom server and
   *  dissemination server.
   */
  private void ftpSchemeFile()
  {
    secureFTP sf = null;
    //ftp to web servers
    for (int i=0;i<_web_no;i++)
    {
      try
      {
        sf = new secureFTP( (String) _web_server_name.elementAt(i), (String) _web_user_name.elementAt(i),
          (String) _web_password.elementAt(i), _ftp_port);
        sf.logIn();
        ErpRateLog.logString("login to dissemination server success");
        sf.doPut(_local_dir, ERP_SCHEME_FILE_NAME, _web_dir, ERP_SCHEME_FILE_NAME, true);
        ErpRateLog.logString("secure FTP success");
        sf.logOut();
        ErpRateLog.logString("logout from dissemination server success");
        System.out.println("FTPed " + ERP_SCHEME_FILE_NAME + " on web server " + i);
      }
      catch(Exception e)
      {
        e.printStackTrace();
        ErpRateLog.logString("secure FTP not success");
        ErpRateLog.logString(e);
      }
    }
    //ftp to telecom server
//    sf = new secureFTP(_telecom_server_name,_telecom_user_name,_telecom_password,990);
//    sf.logIn();
//    sf.doPut(LOCAL_DIR,ERP_SCHEME_FILE_NAME,REMOTE_TELECOM_DIR,ERP_SCHEME_FILE_NAME,true,false);
//    sf.logOut();
    sf = null;
  }
  
  private void triggerErpPush() {
	  new Thread(new TriggerPush()).start();
  }
  
}