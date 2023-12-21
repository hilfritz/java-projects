package umh.pda;

import java.io.IOException;
import java.io.PrintStream;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.ExecutorService;

import umh.common.util.UMHUtil;
import umh.logging.LogToPrintStream;
import umh.pda.core.UMHProxyMultiThreadedServer;
import umh.pool.ThreadPoolFactory;

/**
 * UMH PDA Proxy Server
 * 
 * @author suharman.djaja
 * @version 1.0 $Rev: 1 $ $Date: 2011-04-19 10:25:05 +0800$
 * 
 */
public class UMHProxyServer 
{
	private static Log logger = LogFactory.getLog(UMHProxyServer.class);

	private String portArg = null;
	 
	private UMHProxyServer(String[] args) 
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
			UMHUtil.println("UMHProxyServer is unable to start." + e);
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
		}
		finally
		{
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
		UMHUtil.println("Starting UMHProxyServer with port "+ port);

		try
		{
			Executor executor = ThreadPoolFactory.createThreadPool(ThreadPoolFactory.DYNAMIC, 50);
			final ExecutorService executorService = (ExecutorService) executor;
			final UMHProxyMultiThreadedServer umhProxyServer = new UMHProxyMultiThreadedServer(Integer.parseInt(port), executor );
			//final Thread thread = new Thread(umhProxyServer);
			umhProxyServer.setDaemon(false);
			umhProxyServer.startThread();

			UMHUtil.println("UMHProxyServer startup complete");
			
			// add our shutdown hook
            Runtime.getRuntime().addShutdownHook(new Thread("UMHProxyServer shutdown thread") 
            {
                public void run() 
                {
                	UMHUtil.println("\rUMHProxyServer is shutting down..");
                	try
                	{
                		executorService.shutdown();
                		umhProxyServer.stopThread();
                		umhProxyServer.getServerSocket().close();
                	}
                	catch(IOException ie)
                	{
                	}

                	UMHUtil.println("UMHProxyServer shutdown completed.");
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
	    out.println("Syntax: java -jar UMHProxyServer.jar [port]");
	}

	/**
	 * Main
	 */
	public static void main(String[] args) 
	{
		new UMHProxyServer(args);
	}

}
