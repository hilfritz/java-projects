package umh.pda;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.ExecutorService;

import umh.common.util.UMHUtil;
import umh.logging.LogToPrintStream;
import umh.parser.WorkflowStatus;
import umh.parser.WorkflowStatusXMLParser;
import umh.pda.core.UMHMultiThreadedServer;
import umh.pool.ThreadPoolFactory;

/**
 * UMH PDA Backend Server
 * 
 * @author suharman.djaja
 * @version 1.0 $Rev: 1 $ $Date: 2010-10-22 17:46:17 +0800$
 * 
 */
public class UMHServer 
{
	private static Log logger = LogFactory.getLog(UMHServer.class);

	private String portArg = null;
	private WorkflowStatus workflowStatus = null;
	 
	private UMHServer(String[] args) 
	{
		try
		{
			initializeSystem();
	
			if (processArguments(args))
			{
				startServer(portArg);
			}
		}
		catch(Exception e)
		{
			UMHUtil.println("UMHServer is unable to start.");
			System.exit(0);
		}
	}

	private void initializeSystem() throws Exception
	{
		try
		{
			UMHUtil.println("Initializing..");

			//redirect the stdout to the log file instead to the console
			System.setOut(createLoggingProxy(System.out));
	        System.setErr(createLoggingProxy(System.err));

	        //Load Workflow Status XML file
	        String fileSeparator = System.getProperty("file.separator");
			String dir = System.getProperty("user.dir");
			dir = StringUtils.replace(dir, "\\", fileSeparator);

			UMHUtil.println("Loading "+ dir + fileSeparator + "WorkflowStatus.xml" );
		    File file = new File( dir + fileSeparator + "WorkflowStatus.xml" );
		    InputSource src = new InputSource( new FileInputStream( file ) );

			WorkflowStatusXMLParser workflowStatusParser = new WorkflowStatusXMLParser();

			XMLReader rdr = XMLReaderFactory.createXMLReader( "org.apache.crimson.parser.XMLReaderImpl" );
			rdr.setContentHandler( workflowStatusParser );
			rdr.parse( src );

			workflowStatus = workflowStatusParser.getWorkflowStatus();
		}
		catch(FileNotFoundException fe)
		{
			String errorMessage = "File WorkflowStatus.xml coudln't be found.";
			
			UMHUtil.println(errorMessage);
			throw new Exception(errorMessage);
		}
		catch(SAXException se)
		{
			String errorMessage = "Unable to parse :: file workflowStatus.xml maybe corrupted.";

			UMHUtil.println(errorMessage);
			throw new Exception(errorMessage);
		}
		catch(IOException e)
		{
			String errorMessage = "Unable to open the WorkflowStatus.xml file.";

			UMHUtil.println(errorMessage);
			throw new Exception(errorMessage);
		}
	}

	private static PrintStream createLoggingProxy(final PrintStream realPrintStream) 
	{
        return new LogToPrintStream(realPrintStream, logger);
    }

	/**
	 * Parse the arguments and perform the action
	 * 
	 * @param args
	 * @return true if user didn't ask for help, otherwise false
	 */
	private boolean processArguments(String[] args) 
	{
		 boolean help = false;
		 
		 for (int i = 0; args != null && i < args.length; i++) 
		 {
			 if (i < 1 && args[i] != null)
			 {
				 //Check for the server port
				 if (StringUtils.isNumeric(args[i]))
				 {
					 portArg = args[i];
				 }
			 }
		 }

		 if(help) 
		 {
	     	printHelp(System.out);
	     }

	     return !help;
	}

	/**
	 * Start the server with specified port
	 * @param port   - the port
	 */
	private void startServer(String port)
	{
		UMHUtil.println("Starting UMHServer with port "+ port);

		try
		{
			Executor executor = ThreadPoolFactory.createThreadPool(ThreadPoolFactory.DYNAMIC, 50);
			final ExecutorService executorService = (ExecutorService) executor;
			final UMHMultiThreadedServer umhServer = new UMHMultiThreadedServer(Integer.parseInt(port), executor, workflowStatus );
			//final Thread thread = new Thread(umhServer);
			umhServer.setDaemon(false);
			umhServer.startThread();
			
			UMHUtil.println("UMHServer startup complete");
			
			// add our shutdown hook
            Runtime.getRuntime().addShutdownHook(new Thread("UMHServer shutdown thread") 
            {
                public void run() 
                {
                	UMHUtil.println("\rUMHServer is shutting down..");
                	try
                	{
                		executorService.shutdown();
                		umhServer.stopThread();
                		umhServer.getServerSocket().close();
                	}
                	catch(IOException ie)
                	{
                	}

                	UMHUtil.println("UMHServer shutdown completed.");
                }
            });
		}
		catch(Exception e)
		{
			UMHUtil.println("Exception caught upon running the server : "+e.getMessage());
			System.exit(1);
		}
	}

	/**
	 * Prints help 
	 * @param out
	 */
	private void printHelp(PrintStream out) 
	{
		out.println();
	    out.println("Syntax: java -jar UMHSserver.jar [port]");
	}

	/**
	 * Main
	 */
	public static void main(String[] args) 
	{
		new UMHServer(args);
	}

}
