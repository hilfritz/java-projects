package itransport.erprates;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to log messages in log file </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */


//import java.io.*;
//import java.util.*;
//import java.text.SimpleDateFormat;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Date;
import java.util.Calendar;
import java.text.SimpleDateFormat;

public class ErpRateLog
{
  private static PrintWriter _logWriter = null;
  private static SimpleDateFormat _logTime = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss");
  private static boolean _changeFileName = false;

  /** default constructor */
  public void ErpRateLog()
  {
  }

  /** main process */
  public static void start()
  {
    init();
    Thread d = new Thread() 
    {
      public void run() 
      {
        while (true) 
        {
          long sleepTime = timeLeftToday();
          try 
          {
            sleep(sleepTime);
          }
          catch (InterruptedException ex) 
          {}
          //tell writer thread that it is time to change file name
          _changeFileName = true;
        }
      }
    };
    d.start();
  }

  /** write the message to a log file */
  public static void logString(Object msg)
  {
    if (_changeFileName)//if file name need change, get it so we can log to a different file every day
    {        
      init();
    }
    if (ERPRates._logFlag)
    {
      if (msg instanceof String) 
      {
        _logWriter.println(_logTime.format(new Date()) + ", " + (String) msg); //write string to log file
        _logWriter.flush();
      }
      else if (msg instanceof Exception) 
      {
        ( (Exception) msg).printStackTrace(_logWriter); //write exception to log file
        _logWriter.flush();
      }
    }
  }

  /** get the log file name and open the file for writing */
  private static void init() 
  {
    if(_logWriter!=null)
    {
      _logWriter.close();
    }
    String fname = getFileName();
    try 
    {
      _logWriter = new PrintWriter(new FileWriter(fname, true));
      _changeFileName = false;
    }
    catch (Exception e) 
    {
      e.printStackTrace();
    }
  }

  //create a file name according to the date
  private static String getFileName() 
  {
    Date d = new Date();
    SimpleDateFormat df = new SimpleDateFormat("yyyy_MM_dd");
    String middle = df.format(d);
    return ERPRates._local_dir+"/ErpRates_"+middle+".log";
  }

  //return the milliseconds left in this day
  private static long timeLeftToday() 
  {
    Calendar cal = Calendar.getInstance();
    int h = cal.get(Calendar.HOUR_OF_DAY);
    int m = cal.get(Calendar.MINUTE);
    int s = cal.get(Calendar.SECOND);
    int ms = cal.get(Calendar.MILLISECOND);
    return (((24 - h) * 60 - m) * 60 - s) * 1000 - ms;
  }
}