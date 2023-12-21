package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public class genWebSFiles
{
  private int XML_JSP_NO, Static_File_NO;
  private String[] XMLJSP = null, XMLPattern = null, StaticFile = null;
  private String ImageJSP = null, ImagePattern = null, XMLDir = null, ImageDir = null, StaticDir = null;
  private String PGSJSP = null, PGSPattern = null;
  private BufferedReader br = null;
  private int[] XMLInterval = null;
  private int ImageInterval = 0, StaticInterval = 0, PGSInterval = 0;;
  private  String LogDir = null;
  protected static genLogQueue InfoLog = null;

  //For Traffic Data
  private String[] TrafficDataJSP = null, TrafficDataJSPPattern = null;
  private int TimestampInterval, TrafficDataJSP_NO, TrafficDataSleepTime;
  
 // protected static Logger logger = Logger.getLogger("com.stee.itransport.dissem.genWebSFiles");

  public static void main(String args[])
  {
    try
    {
      /*
      //PropertyConfigurator.configure("E:/Project/cvs_home/projects/tt0103/DissemWebService/classes/log4j.properties");
      logger.debug("ABC");
      logger.info("DEF");
      logger.warn("AAA");
      logger.error("BBBB");
      logger.fatal("CCCC");
      System.exit(1);
      */
      //set Singapore time zone
      SimpleTimeZone stz=new SimpleTimeZone(28800000, "SGT");
      TimeZone.setDefault(stz);

      genWebSFiles gen = new genWebSFiles();
      System.out.println(args[0]);
      gen.init(args[0]);

      //start all the threads
      gen.doIt();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }

  private void init(String str)
  {
    try
    {
      //get properties
      FileInputStream fIPS = new FileInputStream(str);
      Properties mProp_ = new Properties();
      mProp_.load(fIPS);
      fIPS.close();

      XML_JSP_NO = Integer.parseInt(mProp_.getProperty("XML_JSP_NO"));
      XMLJSP = new String[XML_JSP_NO];
      XMLPattern = new String[XML_JSP_NO];
      XMLInterval = new int[XML_JSP_NO];
      for (int i=0; i<XML_JSP_NO; i++)
      {
        XMLJSP[i] = mProp_.getProperty("XML_JSP_"+i);
        XMLPattern[i] = mProp_.getProperty("XML_PATTERN_"+i);
        XMLInterval[i] = Integer.parseInt(mProp_.getProperty("XML_Interval_"+i))*1000;
      }

      PGSJSP = mProp_.getProperty("PGSJSP");
      PGSPattern = mProp_.getProperty("PGSFPattern");
      PGSInterval = Integer.parseInt(mProp_.getProperty("PGSInterval"))*1000;

      ImageJSP = mProp_.getProperty("ImageJSP");
      XMLDir = mProp_.getProperty("XMLDir");
      ImageDir = mProp_.getProperty("ImageDir");
      ImageInterval = Integer.parseInt(mProp_.getProperty("ImageInterval"))*1000;

      StaticDir = mProp_.getProperty("StaticDir");
      Static_File_NO = Integer.parseInt(mProp_.getProperty("Static_File_NO"));
      StaticFile = new String[Static_File_NO];
      for (int i=0; i<Static_File_NO; i++)
      {
        StaticFile[i] = mProp_.getProperty("Static_File_"+i);
      }
      StaticInterval = Integer.parseInt(mProp_.getProperty("StaticInterval"))*1000;

      //For Traffic Data
      TrafficDataSleepTime = Integer.parseInt(mProp_.getProperty("TrafficDataSleepTime"))*1000;
      TrafficDataJSP_NO = Integer.parseInt(mProp_.getProperty("TrafficDataJSP_NO"));
      TimestampInterval = Integer.parseInt(mProp_.getProperty("TimestampInterval"))*1000;
      TrafficDataJSP = new String[TrafficDataJSP_NO];
      TrafficDataJSPPattern = new String[TrafficDataJSP_NO];
      for (int i=0; i<TrafficDataJSP_NO; i++)
      {
        TrafficDataJSP[i] = mProp_.getProperty("TrafficDataJSP_"+i);
        TrafficDataJSPPattern[i] = mProp_.getProperty("TrafficDataJSP_PATTERN_"+i);
      }

      LogDir = mProp_.getProperty("LogDir");

      InfoLog = new genLogQueue();
      new genErrorLogger(LogDir).start();
    }
    catch(Exception e)
    {
      e.printStackTrace();
      System.exit(1);
    }
  }

  public void doIt()
  {

    for (int i=0; i<XML_JSP_NO; i++)
    {
      new genXMLFile(XMLJSP[i], XMLPattern[i], XMLDir, XMLInterval[i]).start();
    }

    new genTrafficData(XMLDir, TimestampInterval, TrafficDataJSP_NO, TrafficDataJSP, TrafficDataJSPPattern, TrafficDataSleepTime).start();
    
    new genPGSFiles(PGSJSP, PGSPattern, XMLDir, PGSInterval).start();

    new genImageFile(ImageJSP,ImageDir,ImageInterval).start();

    new genStaticFile(StaticFile,StaticDir,StaticInterval).start();

  }
}