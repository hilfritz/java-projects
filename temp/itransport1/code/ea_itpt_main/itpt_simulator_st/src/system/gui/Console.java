/**
 * 
 */
package system.gui;

import java.io.PrintStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import system.globals.Globals;
import system.processes.Reader_Pipe;
import system.processes.Reader_Sub_Pipe;

/**
 * @author anx1818
 *
 */
public class Console {

	public static void init_console(){
		
       try
        {
          PipedOutputStream pout=new PipedOutputStream(Globals.PIPE_INPUT);
          System.setOut(new PrintStream(pout,true)); 
        } 
        catch (java.io.IOException io)
        {
        	Globals.LOGS_TEXT_FIELD.append("Couldn't redirect STDOUT to this console\n"+io.getMessage());
        }
        catch (SecurityException se)
        {
        	Globals.LOGS_TEXT_FIELD.append("Couldn't redirect STDOUT to this console\n"+se.getMessage());
        } 

        try 
        {
          PipedOutputStream pout2=new PipedOutputStream(Globals.PIPE_SUB_INPUT);
          System.setErr(new PrintStream(pout2,true));
        } 
        catch (java.io.IOException io)
        {
        	Globals.LOGS_TEXT_FIELD.append("Couldn't redirect STDERR to this console\n"+io.getMessage());
        }
        catch (SecurityException se)
        {
        	Globals.LOGS_TEXT_FIELD.append("Couldn't redirect STDERR to this console\n"+se.getMessage());
        } 	 		

        Globals.QUIT = false; // signals the Threads that they should exit

        Reader_Pipe Pipe_Reader = new Reader_Pipe();
        Reader_Sub_Pipe Pipe_Sub_Reader = new Reader_Sub_Pipe();
        
        Pipe_Reader.execute();
        Pipe_Sub_Reader.execute();
        
	}
	
	public synchronized static String readLine(PipedInputStream in) throws IOException
	{
	    String input="";
	    do
	    {
	      int available=in.available();
	      if (available==0) break;
	      byte b[]=new byte[available];
	      in.read(b);
	      input=input+new String(b,0,b.length);														
	    }
	    while( !input.endsWith("\n") &&  !input.endsWith("\r\n") && !Globals.QUIT);
	    return input;
	}	
	  
}
