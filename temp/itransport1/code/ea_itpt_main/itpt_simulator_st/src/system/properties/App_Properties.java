/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		APP_CONFIGURATION
 * VERSION:     2.1
 * DESCRIPTION: Simulator Configurations
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/17/2011       Initialization
 * HLT			 8/31/2011		 [Line 100]Added Retrieving Buffered Images
 * HLT			 8/31/2011		 [Line 116]Added Conversion of Image to Byte
 * 								 array
 *
 ***************************************************************************/

package system.properties;


import java.io.*;
import java.util.Properties;
import javax.imageio.ImageIO;
import system.globals.Globals;
import system.events.Sequencer;
import java.awt.image.BufferedImage;
import org.apache.log4j.PropertyConfigurator;


public class App_Properties {

	  /**
	   * Sets the Simulator Properties File Location
	   */
	  public static void setSimProp(String[] arg){
		  Globals.FILE_PROPS = arg[0];
	  }
	  
	  /**
	   * Loads the property file 
	   */
	  public static void loadProperties(){
	     try {
	         Globals.APP_PROPS = new Properties();
	         Globals.APP_PROPS.clear();
	         Globals.APP_PROPS.load(new FileInputStream(Globals.FILE_PROPS));
	     }
	     catch(IOException e)
	     {
	    	 Sequencer.seq_log_failed_result("Error Loading Propety File!");
	     }
	  }
	  
	  /**
	   * Gets the value from the name of property 
	   */
	  public static String getValue(String KeyName)
	  {
	    return Globals.APP_PROPS.getProperty(KeyName);
	  }
	  

	  /**
	   * Gets the ORB Initial Referencing
	   */
	  public static String getORBInitRef()
	  {
	    return "NameService=corbaloc:iiop:" + 
	    	    getValue("NameServerAddress") + ":" + 
	    	    getValue("NameServerPort") + "/NameService";
	  }
	  
	  /**
	   * Gets the Agent Locator for the CORBA
	   */
	  public static String getAgentEnableLocator()
	  {
	    String enable = getValue("AgentEnableLocator");
	    return enable == null ? "false" : enable;
	  }
	  
	  /**
	   * Initialize Log Client Properties
	   */
	  public static void initLog(){
	    PropertyConfigurator.configure(Globals.LOG4J_PROPS);
	  }
		
	  /**
	   * Sets the Log4J Properties File Location
	   */
	  public static void setLog4JProp(){
		  Globals.LOG4J_PROPS = getValue("log4jProp");
	  }
	
	  /**
	   * Retrieve Image from Byte Array and Write to file
	   */
	  public static void retrieveImage(byte[] arg0, String arg1){
		  try {

			  final BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(arg0));
			  
			  File outputfile = new File(arg1);
			  
			  ImageIO.write(bufferedImage, "png", outputfile);
		  
		  } catch (IOException e) {
	            
			  Sequencer.seq_log_failed_result("Failed to retrieve image!");
			  
		  }
	  }
	  
	  /**
	   * Convert Image File to Byte Array 
	   */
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
}
