/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROPERTIES
 * CLASS:		LOG_INSTANCE
 * VERSION:     0.1
 * DESCRIPTION: Logger Instance
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		24 August 2012

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 *
 ***************************************************************************/
package system.properties;


public class App_Log {

	  /**
	   * System and Log4J write messages
	   */
	  public static void writeLogs(String messages){
		  System.out.println(messages);
		  App_Properties.writeLog.info(messages);
	  }
}
