package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

/**
 * <p>Title: TI-Hub application</p>
 * <p>Description: This class is used to write error log to a log file.</p>
 * <p>Copyright: Copyright (c) 2009</p>
 * <p>Company: STEE-InfoComm Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Date;
import java.text.SimpleDateFormat;

public class genErrorLogger implements Runnable
{
  String _strDate = null;
  String _currDate = null;
  PrintWriter pw = null;
  boolean _changeFileName = false;
  SimpleDateFormat df = null;
  String _logDir = null;

  /** default constructor */
  public genErrorLogger(String logDir)
  {
    _logDir = logDir;
  }

  /** starts this thread */
  public void start()
  {
    Thread d = new Thread(this);
    d.start();
  }

  /** main process of the thread */
  public void run()
  {
    //String str = null;
    Object obj = null;

    df = new SimpleDateFormat("yyyy_MM_dd");
    init();
    Thread d = new Thread()
    {
      public void run()
      {
        while (true)
        {
          try
          {
            //sleep for one hour
            sleep(3600000);
          }
          catch (InterruptedException ex)
          {}
          //tell writer thread that it is time to change file name
          _currDate = df.format(new Date());
          if (!_strDate.equalsIgnoreCase(_currDate))
          {
            _changeFileName = true;
          }
        }
      }
    };
    d.start();
    while(true)
    {
      if (_changeFileName)
      {
        init();
      }
      //str = TiHubApp._errorLog.get();
      //pw.println(new Date().toString() + " " + str);
      obj = genWebSFiles.InfoLog.get();
      if (obj instanceof String)
      {
        pw.println(new Date().toString().substring(11,19) + " " + (String)obj);
      }
      else if (obj instanceof Exception)
      {
        ((Exception)obj).printStackTrace(pw);
      }
      pw.flush();
    }
  }

  /** specify the log file name */
  private void init()
  {
    Date d = new Date();
    _strDate = df.format(d);
    if (pw!=null)
    {
      pw.close();
    }
    try
    {
      pw = new PrintWriter(new FileWriter(_logDir +
              "/genFileName" + _strDate + ".log", true));
      _changeFileName = false;
    }
    catch(Exception e)
    {
      pw.close();
      pw = null;
      e.printStackTrace();
    }
  }
}