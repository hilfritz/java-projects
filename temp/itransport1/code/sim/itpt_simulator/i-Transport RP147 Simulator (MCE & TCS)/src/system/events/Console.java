
package system.events;

import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;
import java.text.DateFormat;
import java.util.Date;
import org.apache.log4j.Logger;
import system.properties.Global_Vars;
import system.ui.App_Main_Frame;

/**
 *
 * @author harvy
 */
public class Console {
        
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");
    
    public static void init_console(){
		
       try
        {
          PipedOutputStream pout=new PipedOutputStream(Global_Vars.PIPE_INPUT);
          System.setOut(new PrintStream(pout,true)); 
        } 
        catch (java.io.IOException io)
        {
        	App_Main_Frame.simulatorUI.appendToTextArea("Couldn't redirect STDOUT to this console\n"+io.getMessage(),5);
        }
        catch (SecurityException se)
        {
        	App_Main_Frame.simulatorUI.appendToTextArea("Couldn't redirect STDOUT to this console\n"+se.getMessage(),5);
        } 

        Global_Vars.QUIT = false; // signals the Threads that they should exit

        LogConsole Pipe_Reader = new LogConsole();
        Pipe_Reader.execute();
        
    }
	
    public synchronized static String readLine(PipedInputStream in) throws IOException
    {
        String input="";
        do
        {
          int available=in.available();
          if (available==0) {
                break;
            }
          byte b[]=new byte[available];
          in.read(b);
          input=input+new String(b,0,b.length);														
        }
        while( !input.endsWith("\n") &&  !input.endsWith("\r\n") && !Global_Vars.QUIT);
        return input;
    }
    
    public static void writeLogInfo(String setLogs){
        Date getDate = new Date();
        writeLog.info(setLogs);
        System.out.println(DateFormat.getDateTimeInstance().format(getDate) + " - " + setLogs);
    }

}
