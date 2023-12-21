/********************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * PACKAGE:    	SYSTEM.PROCESSES
 * CLASS:		APP_PIPE_SUB_READER
 * VERSION:     1.0
 * DESCRIPTION: Performs the display of the strings in background
 * DEVELOPER:   Harvy Louise Torres
 * CREATED:		17 August 2011

 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/23/2011       Initialization
 *
 ********************************************************************************/
package system.processes;

import javax.swing.SwingWorker;
import system.gui.Console;
import system.globals.Globals;

public class Reader_Sub_Pipe extends SwingWorker<Void,Void>{
	
	protected Void doInBackground() throws Exception {
	    try
	    {			
	      while (true)
	      {
	        if (Globals.PIPE_SUB_INPUT.available()!=0)
	        {
	          String input = Console.readLine(Globals.PIPE_SUB_INPUT);
	          Globals.LOGS_TEXT_FIELD.append(input);
	          Globals.LOGS_TEXT_FIELD.setCaretPosition(Globals.LOGS_TEXT_FIELD.getDocument().getLength());

	        }
	        if (Globals.QUIT) return null;
	      }			
	    } 
	    catch (Exception e)
	    {
	      Globals.LOGS_TEXT_FIELD.append("\nConsole reports an Internal error.");
	      Globals.LOGS_TEXT_FIELD.append("The error is: "+e);			
	    }
		return null;
	}

}
