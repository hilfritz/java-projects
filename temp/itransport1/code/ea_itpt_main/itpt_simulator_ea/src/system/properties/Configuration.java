/******************************************************************************
*          PROGRAM:  EA - ITRANSPORT SIMULATOR
*
*    	 DEVELOPER:  Harvy Louise Torres
*
*        COPYRIGHT:  Copyright 2011 Steria Pte Ltd.
*                    ALL RIGHTS RESERVED
*   CLASSIFICATION:  Steria Confidential
*
* FILE DESCRIPTION:  
*
******************************************************************************/
/**  Date        Engineer    Modification Summary
*    ----        --------    --------------------
*    03/01/2011  htorres    Created the Configuration for the Simulator
*
******************************************************************************/

package system.properties;

import java.io.*;
import java.util.Properties;
import system.common.Globals;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Configuration
{
	
/*########################## LOG4J #############################*/
	
	/* Initialize log for this package */
	static Logger logger = Logger.getLogger(Configuration.class);
	
	/**
	 * Initialize Log Client Properties
	 */
	public static void initLog(){
	    PropertyConfigurator.configure(Globals.LOG4J_PROPS);
		logger.info("Log4J Configuration using "+Globals.LOG4J_PROPS);
	}
	
  /**
   * @title   setLog4JProp
   * @desc    Sets the Log4J Properties File Location
   * @history 
   * 03/06/2011 HT	Initialize the Log4J properties.
   */
  private static void setLog4JProp(){
//	  try{
//		  Globals.LOG4J_PROPS = "C:\\log4j_simulator.properties";
//	  }catch(Exception ex){
//		  Date date = new Date();
//		  SimpleDateFormat dateformat = new SimpleDateFormat("yyyy_MM_dd");
//		  Globals.LOG4J_PROPS = getLogFilePath() + dateformat.format(date).toString() +
//			getLogFileExtension();
//	  }
	  Globals.LOG4J_PROPS = getValue("LogConfig");
  }
  
/*########################## SIMULATOR PROPERTIES #############################*/
	
  /**
   * @title   loadProperties
   * @desc    Loads the property file 
   * @history 
   * 03/05/2011 HT	Initialize the Loading of the file
   */
  public static void loadProperties(){
     try {
         Globals.APP_PROPS = new Properties();
         Globals.APP_PROPS.clear();
         Globals.APP_PROPS.load(new FileInputStream(Globals.FILE_PROPS));
     }
     catch(IOException e)
     {
    	 e.printStackTrace();
     }
  }

  /**
   * @title   getValue
   * @desc    Gets the value from the name of property 
   * @return  Returns the value of the name
   * @history 
   * 03/01/2011 HT	Initialize the Name Service properties.
   * 03/05/2011 HT  Exchange the loading of the property file
   * 				to much simpler and faster loading.
   */
  public static String getValue(String KeyName)
  {
    return Globals.APP_PROPS.getProperty(KeyName);
  }
  

  /**
   * @title   getORBInitRef
   * @desc    gets the ORB Initial Referencing
   * @return  Returns the NameService of the ORB
   * @history 
   * 03/01/2011 HT	Initialize the Name Service properties.
   */
  public static String getORBInitRef()
  {
    return "NameService=corbaloc:iiop:" + getValue("NameServerAddress")
    							  + ":" + getValue("NameServerPort") + "/NameService";
  }

  public static boolean isVerbose()
  {
    return Boolean.parseBoolean(Globals.APP_PROPS.getProperty("Verbose", "false"));
  }

  public static String getAgentEnableLocator()
  {
    String enable = getValue("AgentEnableLocator");
    return enable == null ? "false" : enable;
  }

  public static int getMainSleepTime()
  {
    return Integer.parseInt(getValue("MainSleepTime"));
  }
  
  
/*########################## XML #############################*/
  
  /**
   * @title getXmlCommand
   * @return Command Parameters
   */
  public static String getXmlCommand(String strSection){
	  return ("/InterfaceData/"+strSection+"/data/*/text()");
  }
  
  public static String getXmlConfig(String strSection){
	  return ("/InterfaceData/"+strSection+"/text()");
  }
  
  /**
   * @title   setLogSimProp
   * @desc    Sets the Simulator Properties File Location
   * @history 
   * 03/06/2011 HT	Initialize the Simulator properties.
   */
  private static void setSimProp(String[] arg){
	  Globals.FILE_PROPS = arg[0];
	  logger.info("Initializing Simulator Properties Set to "+arg[0]);
  }
  
  /**
   * @title setXmlDir
   * @desc  Sets for the XML Directory
   * @history 
   * 03/08/2011 HT	Initialization
   */
  private static void setXmlDir(){
	  Globals.XML_DIR = getValue("xmlDir").trim();
	  Globals.XML_CONFIG = getValue("xmlConfig").trim();
	  logger.info("Initializing XML Data Files set to "+Globals.XML_DIR);
	  logger.info("Initializing XML Configuration Files set to "+Globals.XML_DIR);
  }


/*########################## CONFIGURATIONS #############################*/
  
  /**
   * @title setAllConfigs
   * @desc  Sets for all of the Configuration needed for startup
   * @param args - This will be the configuration set in the startup script
   * @history 
   * 03/08/2011 HT	Initialization
   */
  public static void setAllConfigs(String[] args){
	  
	/* Initialize the Simulator Properties */
	setSimProp(args);
	
	/* Load Properties */
	loadProperties();

	/* Initialize the Log4J Properties */
	setLog4JProp();
	
	/* Initialize the Logging */  
	initLog();
	
	/* Initialize for the XML Directory */
	setXmlDir();
	
  }
  
}