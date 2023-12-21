/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		APP_CONFIGURATION
 * VERSION:     2.1
 * DESCRIPTION: Properties for the applications
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 *
 ***************************************************************************/

package system.properties;


import java.awt.image.BufferedImage;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import javax.imageio.ImageIO;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import system.database.dbInstance;


public class App_Properties {
	
	  /* Initialize the File Properties for the Simulator */
	  public static String objStrFile = null;
	  
	  /* Initialize the File Properties for the Simulator */
	  public static String objStrLog4J = null;
	  
	  /* Initialize the Properties Variable */
	  public static java.util.Properties objGetProps = null;
		
	  /* Log Constant for System Application */
	  public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");
		
	  /**
	   * Sets the Simulator Properties File Location
	   */
	  public static void loadMainArgument(String[] arg){
		  objStrFile = arg[0].replace("\\", "/");
		  App_Properties.writeLog.info("Successfully Initializing Application Arguments...");
	  }
	  
	  /**
	   * This section will loads the property file 
	   */
	  public static void loadProperties(){
	     try {
	         objGetProps = new Properties();
	         objGetProps.clear();
	         objGetProps.load(new FileInputStream(objStrFile));
	         App_Properties.writeLog.info("Successfully Loaded Application Properties...");
	     }
	     catch(IOException e)
	     {
	    	 e.printStackTrace();
	     }
	  }
	  
	  /**
	   * Gets the value from the name of property 
	   */
	  public static String getPropertyValue(String KeyName)
	  {
	    return objGetProps.getProperty(KeyName);
	  }
          
	  /**
	   * Gets the value from the database
	   */
	  public static String getProjectIndex(String arg0) throws Exception
	  {
            String[] getDBValue = dbInstance.executeOracleQuery("SELECT IDPROJECT FROM PROJECTS WHERE PROJECTNAME='"+arg0+"'", "IDPROJECT");
	    return getDBValue[0];
	  }
          
	  /**
	   * Gets the value from the database
	   */
	  public static String getProjectName(String arg0) throws Exception
	  {
            String[] getDBValue = dbInstance.executeOracleQuery("SELECT PROJECTNAME FROM PROJECTS WHERE IDPROJECT="+arg0, "PROJECTNAME");
	    return getDBValue[0];
	  }
          
	  /**
	   * Gets the value from the database
	   */
	  public static String getDBValue(String KeyName, String indexNum) throws Exception
	  {
            String[] getDBValue = dbInstance.executeOracleQuery("SELECT " + KeyName + " FROM CONFIGURATIONS WHERE IDPROJECT="+indexNum, KeyName);
	    return getDBValue[0];
	  }
	  
	  /**
	   * Gets the ORB Initial Referencing
	   */
	  public static String getORBInitRef(String indexNum) throws Exception
	  {
	    return "NameService=corbaloc:iiop:" + 
	    getDBValue("NameServerAddress", indexNum) + ":" + 
	    getDBValue("NameServerPort", indexNum) + "/NameService";
	  }
	  
	  /**
	   * Gets the Agent Locator for the CORBA
	   */
	  public static String getAgentEnableLocator() throws Exception
	  {
	    //String enable = dbInstance.executeMySQLQuery("SELECT NameServerAddress FROM rp147_simulator.configs where idProject=1;", "NameServerAddress").toString();
	    //return enable == null ? "false" : enable;	
              return "false";
	  }
		
	  /**
	   * Sets the Log4J Properties File Location
	   */
	  public static void setLog4JProp(){
		  objStrLog4J = getPropertyValue("LogPath");
	  }
	  
	  /**
	   * Initialize Log Client Properties
	   */
	  public static void initLog(){
		  
		  try{
		    setLog4JProp();
		    
		    PropertyConfigurator.configure(objStrLog4J);
		    
		    App_Properties.writeLog.info("Successfully Initialized Log4J...");
		    
		  }catch (Exception e){
			  e.printStackTrace();
		  }
	  }

	  
	  //TODO
	  /**
	   * Retrieve Image from Byte Array and Write to file
	   */
	  public static void retrieveImage(byte[] arg0, String arg1){
            try {
	
			  final BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(arg0));
			  
			  File outputfile = new File(arg1);
			  
			  ImageIO.write(bufferedImage, "png", outputfile);
	  
            } catch (IOException e) {

                    //Sequencer.seq_log_failed_result("Failed to retrieve image!");

                    }
            }
	  
	  /**
	   * Convert Image File to Byte Array 
	   */
	  @SuppressWarnings("resource")
        public static byte[] getBytesFromFile(File file)
            throws IOException
        {
          InputStream is = new FileInputStream(file);

          long length = file.length();

          byte[] bytes = new byte[(int)length];

          int offset = 0;

          int numRead = offset;

          while ((offset < bytes.length) && 
            ((numRead = is.read(bytes, offset, bytes.length - offset)) >= 0)) {
            offset += numRead;
          }

          if (offset < bytes.length) {
            throw new IOException("Could not completely read file " + file.getName());
          }

          is.close();
          return bytes;
        }
          
        public static int generateSessionID()
        {
            return (int)(System.currentTimeMillis() % 1000000L);
        }

        public static String convertMilliseconds(Long javaTimeMilliseconds){
            try{
                SimpleDateFormat javaToRealTimeFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm");
                Date resultdate = new Date(javaTimeMilliseconds);
                return javaToRealTimeFormat.format(resultdate);
            }catch(Exception ex){
                throw new UnsupportedOperationException("Not yet implemented");
            }
        }
            
}
