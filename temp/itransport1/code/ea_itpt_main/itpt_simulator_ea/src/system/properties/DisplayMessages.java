package system.properties;

import org.apache.log4j.Logger;

public class DisplayMessages
{

  /* Initialize log for this package */
  static Logger logger = Logger.getLogger(DisplayMessages.class);
	  
  public synchronized static void showMenuItems()
  {
    String[] menuStrings = { "Traffic Measure", "Past Traffic Measure Set", "Past Traffic Measure Start", "Past Traffic Measure End", 
      "Traffic Alert", "Traffic Alert Pending", "Equipment Status", "Equipment Initial All Status", "Alert Snapshot", 
      "PGS Past Car Park Data Set", "PGS Past Car Park Data Start", "PGS Past Car Park Data End", "PGS Car Park Data Set", 
      "Adjusted Speed Set", "LOS Set", "Remote Control Response", "VMS Message Initial All", "VMS Message Update", 
      "Tech Alarm", "Tech Alarm Pending", "End of Initial Sending", "Ping", "Travel Time Update", "Logout" };
    System.out.println("************************************************************************");
    System.out.println(" You are in Testing Mode, Please select menu below or press 'X' to quit.");
    System.out.println("************************************************************************");
    for (int i = 0; i < menuStrings.length; i++) {
      System.out.println(" Enter " + (i + 1) + ":  Send " + menuStrings[i]);
    }
    System.out.println("************************************************************************");
  }

  /**
   * @title appProperties
   * @desc  Display the application properties
   */
  public synchronized static void appProperties() {
    logger.info("####################################");
    logger.info(" EMAS ARTERIAL ITRANSPORT SIMULATOR ");
    logger.info("       SOFTWARE VERSION 5.0.R       ");
    logger.info("           Arpil 1, 2011            ");
    logger.info("         COPYRIGHT 2010 HLT         ");
    logger.info("####################################");
  }
  
  public synchronized static void startupDisplay()
  {
	  logger.info("...Starting EMAS Arterial Itransport Simulator...");
	  logger.info("Initializing Simulator...");
  }
  
  
}