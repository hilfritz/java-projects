/**
 * TSServiceProviderSoapBindingImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.itransport.dissem.ws.generated;

import java.io.FileInputStream;
import java.io.File;
import java.util.Properties;
import itransport.tim.diss.mysqlbean.MySqlSvc;
import org.apache.commons.logging.Log;
import org.apache.axis.components.logger.LogFactory;

public class TSServiceProviderSoapBindingImpl implements com.itransport.dissem.ws.generated.TSServiceProvider_PortType {

    private MySqlSvc ms = new MySqlSvc("/usr/local/apache-tomcat-6.0.18/bin/data/websvc.prop", true);
    private final String OKFlag = "1111";
    private final String NotAvailable = "1001";
    private static String XMLFileDir = null;
    private static String ImageFileDir = null;
    private static String StaticFileDir = null;
    private static String ERPFile = null;
    private static String RoadworkFile = null;
    private static String PlannedRoadOpeningFile = null;
    private static String IncidentFile = null;
    private static String TrafficInfoFile = null;
    private static String TravelTimeFile = null;
    private static String AlarmFile = null;
    private static String VMSFile = null;
    private static String PGSFile = null;
    private static String TrafficTimeFile = null;
    private static String TrafficSpeedFile = null;
    private static String TrafficVolumeFile = null;
    private static String EATravelTimeFile = null;
    
    private static Log logger = LogFactory.getLog("WebService");
  
    static
    {
      TSServiceProviderSoapBindingImpl.init();
    }
  
    private static void init()
    {
      try
      {
        FileInputStream fIPS = new FileInputStream("/usr/local/apache-tomcat-6.0.18/bin/data/websvc.prop");
        Properties mProp_ = new Properties();
        mProp_.load(fIPS);
        fIPS.close();

        XMLFileDir = mProp_.getProperty("XMLFileDir");
        ImageFileDir = mProp_.getProperty("ImageFileDir");
        StaticFileDir = mProp_.getProperty("StaticFileDir");
        ERPFile = mProp_.getProperty("ERPFile");
        RoadworkFile = mProp_.getProperty("RoadworkFile");
        PlannedRoadOpeningFile = mProp_.getProperty("PlannedRoadOpeningFile");
        IncidentFile = mProp_.getProperty("IncidentFile");
        TrafficInfoFile = mProp_.getProperty("TrafficInfoFile");
        TravelTimeFile = mProp_.getProperty("TravelTimeFile");
        AlarmFile = mProp_.getProperty("AlarmFile");
        VMSFile = mProp_.getProperty("VMSFile");
       	PGSFile = mProp_.getProperty("PGSFile");
       	TrafficTimeFile = mProp_.getProperty("TrafficTimeFile");
       	TrafficSpeedFile = mProp_.getProperty("TrafficSpeedFile");
       	TrafficVolumeFile = mProp_.getProperty("TrafficVolumeFile");
       	EATravelTimeFile = mProp_.getProperty("EATravelTimeFile");
      }
      catch(Exception e)
      {
        e.printStackTrace();
      }
    }
    
    public java.lang.String getERPFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get ERP:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"ERP");
      if (ret.equals(OKFlag))
      { 
        ret = getLatestFileName(XMLFileDir,ERPFile);
      }
      return ret;
    }

    public java.lang.String getRoadworkFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get Roadwork:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"ROADWORK");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,RoadworkFile);
      }
      return ret;
    }
    
    public java.lang.String getPlannedRoadOpeningFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get PlannedRoadOpening:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"PLANNEDROADOPENING");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,PlannedRoadOpeningFile);
      }
      return ret;
    }

    public java.lang.String getIncidentFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get Incident:"+in0);
      String ret = null;
      //System.out.println("before call getIncidentFileName");
      ret = ms.checkCompanyInfo(in0,"INCIDENT");
      //System.out.println("after call getIncidentFileName");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,IncidentFile);
      }
      return ret;
    }

    public java.lang.String getTrafficInfoFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get TrafficInfo:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"TRAFFICINFO");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,TrafficInfoFile);
      }
      return ret;
    }

    public java.lang.String getTravelTimeFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get TravelTime:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"TRAVELTIME");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,TravelTimeFile);
      }
      return ret;
    }

    public java.lang.String getAlarmFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get Alarm:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"ALARM");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,AlarmFile);
      }
      return ret;
    }

    public java.lang.String getVMSFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get VMS:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"VMS");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(XMLFileDir,VMSFile);
      }
      return ret;
    }

    public java.lang.String getImageFile(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException {
      logger.info("get Image "+in1+":"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"IMAGE_ALL");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(ImageFileDir,in1);
      }
      else
      {
      	ret = ms.checkCompanyInfo(in0,"IMAGE_"+in1);
      	if (ret.equals(OKFlag))
      	{
        	ret = getLatestFileName(ImageFileDir,in1);
      	}
      }
      return ret;
    }

    public java.lang.String getStaticFileName(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException {
      logger.info("get Static File "+in1+":"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"STATIC_FILE");
      if (ret.equals(OKFlag))
      {
        ret = getLatestFileName(StaticFileDir,in1);
      }
      return ret;
    }

    public java.lang.String getPGSFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get PGS:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"PGS");
      if (ret.equals(OKFlag))
      {
      	//logger.info("PGS file pattern:"+PGSFile+"_"+in0);
        ret = getLatestFileName(XMLFileDir,PGSFile+"_"+in0);
      }
      return ret;
    }
    
    public java.lang.String getTrafficTimeFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get TrafficTime:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"TRAFFICTIME");
      if (ret.equals(OKFlag))
      { 
        ret = getLatestFileName(XMLFileDir,TrafficTimeFile);
      }
      return ret;
    }
    
    public java.lang.String getTrafficSpeedFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get TrafficSpeed:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"TRAFFICSPEED");
      if (ret.equals(OKFlag))
      { 
        ret = getLatestFileName(XMLFileDir,TrafficSpeedFile);
      }
      return ret;
    }
    
    public java.lang.String getTrafficVolumeFileName(java.lang.String in0) throws java.rmi.RemoteException {
      logger.info("get TrafficVolume:"+in0);
      String ret = null;
      ret = ms.checkCompanyInfo(in0,"TRAFFICVOLUME");
      if (ret.equals(OKFlag))
      { 
        ret = getLatestFileName(XMLFileDir,TrafficVolumeFile);
      }
      return ret;
    }

    public java.lang.String getEATravelTimeFileName(java.lang.String in0) throws java.rmi.RemoteException {
    	logger.info("get EATravelTime:"+in0);
        String ret = null;
        ret = ms.checkCompanyInfo(in0,"TRAVLETIMEEA");
        if (ret.equals(OKFlag))
        {
          ret = getLatestFileName(XMLFileDir,EATravelTimeFile);
        }
        return ret;
    }
    
    private String getLatestFileName(String dir, String filePre)
    {
      String ret = null, preFileName = null;
      File fileList;
      String[] fileNames;
      long preModified = 0, currModified = 0;
    
      //System.out.println(dir+":"+filePre);
      try
      {
        fileList = new File(dir);
        fileNames = fileList.list();
      	
        for (int i=0;i<fileNames.length;i++)
        {
          if (fileNames[i].startsWith(filePre))
          {
            currModified = new File(dir,fileNames[i]).lastModified();
            if (currModified>preModified)
            {
              preFileName = fileNames[i];
              preModified = currModified;
            }
          }
        }
        ret = preFileName;
      }
      catch(Exception e)
      {
        e.printStackTrace();
        ret = NotAvailable;
      }
      return ret;
  }
}
