/******************************************************************************
*          PROGRAM:  EA - ITRANSPORT MAIN APPLICATION STARTUP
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
*    03/01/2011  htorres    Initializing Application Boot Up Point
*
******************************************************************************/

package system.boot;

import system.properties.*;
import system.sequencers.*;

public class ApplicationBoot
{
  /* Starts new session of the method */
  private static ApplicationThreadMethods sysMethod = new ApplicationThreadMethods();

  /**
   * @title   main
   * @desc	  main program
   * @param   args - script for the simulator properties
 * @throws Exception 
   * @history
   * 03/01/2011	HT	Recovered the file
   * 03/03/2011 HT  Removed the instance for the server
   * 				and client initialization as this it
   * 				starts simultaneously with ORB init.
   */
  public synchronized static void main(String[] args)throws Exception{
	
	Configuration.setAllConfigs(args);
	
    DisplayMessages.startupDisplay();

    Configuration.initLog();

    sysMethod.mInitOrb();
	  
  }
  
  
  
}