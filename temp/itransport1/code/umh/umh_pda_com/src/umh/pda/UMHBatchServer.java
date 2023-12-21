package umh.pda;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintStream;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

import umh.common.util.UMHUtil;
import umh.logging.LogToPrintStream;
import umh.parser.WorkflowStatus;
import umh.parser.WorkflowStatusXMLParser;
import umh.pda.core.UMHBatchMultiThreadedServer;

/**
 * UMH Batch Server 
 * To always synchronize with the maximo database every particular interval (1 min)
 *  
 * @author suharman.djaja
 *
 */
public class UMHBatchServer
{
	private static Log logger = LogFactory.getLog(UMHBatchServer.class);

	private String portArg = null;
	private WorkflowStatus workflowStatus = null;

	private UMHBatchServer(String[] args) 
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
			UMHUtil.println("UMHBatchServer is unable to start.");
			System.exit(0);
		}
	}

	private void initializeSystem() throws Exception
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
	
	private static PrintStream createLoggingProxy(final PrintStream realPrintStream) 
	{
        return new LogToPrintStream(realPrintStream, logger);
    }

	/**
	 * Parse the arguments and perform action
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
		UMHUtil.println("Starting UMHBatchServer with port "+ port);

		try
		{
			//Executor executor = ThreadPoolFactory.createThreadPool(ThreadPoolFactory.DYNAMIC, 1);
			//final ExecutorService executorService = (ExecutorService) executor;

			final UMHBatchMultiThreadedServer umhBatchServer = new UMHBatchMultiThreadedServer( null, workflowStatus );

			// add our shutdown hook
            Runtime.getRuntime().addShutdownHook(new Thread("UMHBatchServer shutdown thread") 
            {
                public void run() 
                {
                	UMHUtil.println("\rUMHBatchServer is shutting down..");

                	//executorService.shutdown();

                	UMHUtil.println("UMHBatchServer shutdown completed.");
                }
            });

			UMHUtil.println("UMHBatchServer startup complete");

			umhBatchServer.execute();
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
	    out.println("Syntax: java -jar UMHBatchSserver.jar [port]");
	}

	/**
	 * Main server
	 */
	public static void main(String[] args) 
	{
		new UMHBatchServer(args);
	}
}
