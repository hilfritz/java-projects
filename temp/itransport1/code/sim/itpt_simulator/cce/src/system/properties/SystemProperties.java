/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Properties for the applications
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           9/4/2013        Enhanced structure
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


public final class SystemProperties {

    public static String LOG_PATH;

    public static java.util.Properties SYS_PROPERTIES;

    private static String OBJ_ARGUMENT;
    
    public final static Logger log = Logger.getLogger("SystemApplicationLog");

    /**
     * Initializes the application properties.
     * @param arg
     * @throws java.io.IOException
     */
    public SystemProperties(String[] arg) throws IOException{
        OBJ_ARGUMENT = arg[0].replace("\\", "/");
        loadProperties();
    }

    /**
     * This section will loads the property file 
     * @throws java.io.FileNotFoundException
     */
    public void loadProperties() 
            throws FileNotFoundException, IOException{
        SYS_PROPERTIES = new Properties();
        SYS_PROPERTIES.clear();
        SYS_PROPERTIES.load(new FileInputStream(OBJ_ARGUMENT));
        log.debug("Successfully Loaded Application Properties...");
    }
    
     /**
     * This section will re-load the property file 
     * @throws java.io.FileNotFoundException
     */
    public void reloadProperties() 
                            throws FileNotFoundException, IOException{
        SYS_PROPERTIES = new Properties();
        SYS_PROPERTIES.clear();
        SYS_PROPERTIES.load(new FileInputStream(OBJ_ARGUMENT));
        log.debug("Successfully Loaded Application Properties...");
    }

    /**
     * Get object property 
     * @return Properties
     */
    public java.util.Properties getProperties(){
       return SYS_PROPERTIES;
    }
    
    /**
     * Gets the value from the name of property
     * @param KeyName
     * @return Property File Value
     */
    public String getValue(String KeyName)
    {
      return SYS_PROPERTIES.getProperty(KeyName);
    }
    
    /**
     * Gets the ORB Initial Referencing
     * @param address
     * @param port
     * @return Orb Initial Reference
     * @throws java.lang.Exception
     */
    public String getORBInitRef(String address, String port) throws Exception
    {
      return "NameService=corbaloc:iiop:" + getValue(address) + ":" + 
                                            getValue(port) + "/NameService";
    }

    /**
     * Gets the Agent Locator for the CORBA
     * @return false
     * @throws java.lang.Exception
     */
    public String getAgentEnableLocator() throws Exception
    {
        return "false";
    }

    /**
     * Sets the Log4J SystemProperties File Location
     */
    private void setLog4JProp(){
        LOG_PATH = getValue("LogPath");
    }

    /**
     * Initialize Log Client SystemProperties
     */
    public void initLog(){

        setLog4JProp();

        PropertyConfigurator.configure(LOG_PATH);

        log.debug("Successfully Initialized Log4J...");
    }

    /**
     * Re-initialize log
     */
    public void reInitLog(){
        initLog();
    }
    
    /**
     * Retrieve Image from Byte Array and Write to file
     * @param arg0
     * @param arg1
     * @throws java.io.IOException
     */
    public void getBufferedImage(byte[] arg0, String arg1) 
                                                throws IOException{
        
        final BufferedImage bufferedImage = 
                ImageIO.read(new ByteArrayInputStream(arg0));

        File outputfile = new File(arg1);

        ImageIO.write(bufferedImage, "png", outputfile);
    }

    /**
     * Convert Image File to Byte Array 
     * @param file
     * @return 
     * @throws java.io.IOException 
     */
    @SuppressWarnings("resource")
    public byte[] getBytesFromFile(File file)
      throws IOException{
        byte[] bytes;
        FileInputStream is = new FileInputStream(file);
        long length = file.length();
        bytes = new byte[(int)length];
        int offset = 0;
        int numRead = offset;
        while ((offset < bytes.length) &&
                ((numRead = is.read(bytes, offset, 
                        bytes.length - offset)) >= 0)) {
            offset += numRead;
        }   
        if (offset < bytes.length) {
            throw new IOException("Could not completely read file " 
                                                        + file.getName());
        }
        return bytes;
    }

    /**
     * Convert long format date and time to date and time in string. 
     * @param javaTimeMilliseconds
     * @return 
     */
    public String convertMilliseconds(Long javaTimeMilliseconds){
        SimpleDateFormat javaToRealTimeFormat = 
                new SimpleDateFormat("yyyy/MM/dd HH:mm");
        Date resultdate = new Date(javaTimeMilliseconds);
        return javaToRealTimeFormat.format(resultdate);
    }

    /**
     * Generates session Id for connectivity
     * @return Session ID
     */
    public int createSessionId()
    {
        return (int)(System.currentTimeMillis() % 1000000L);
    }
}
