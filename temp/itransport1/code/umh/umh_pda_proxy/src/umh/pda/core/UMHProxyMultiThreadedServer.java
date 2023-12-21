package umh.pda.core;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.common.util.UMHUtil;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.RejectedExecutionException;

/**
 * Using java.util.concurrent API for the older java version (ie: JDK 1.3)
 * http://backport-jsr166.sourceforge.net/index.php
 *  
 * @version 1.1
 */
public class UMHProxyMultiThreadedServer extends Thread 
/*implements Runnable*/
{
	private static Log logger = LogFactory.getLog(UMHProxyMultiThreadedServer.class);

	private volatile Thread myThread;

	private final static int DEFAULT_SOCKET_TIMEOUT = 1000; 
	private final static int DEFAULT_DELAY_TIMEOUT = 100;
	private final ServerSocket serverSocket;
	private final Executor executor;
	private final String server_delay_timeout;
	private final String server_timeout;
	//private final Socket socket;

    public UMHProxyMultiThreadedServer(int port, Executor executor) throws IOException
    {
    	//set server socket
    	this.serverSocket = new ServerSocket(port);
    	this.serverSocket.setSoTimeout(60000);

    	Properties configuration = UMHUtil.getPropertyConfiguration();
	    server_timeout = configuration.getProperty("server.socket.timeout");
	    server_delay_timeout = configuration.getProperty("server.delay.timeout");

        //set the thread pool executor
        this.executor = executor;

        //listening to the socket
        //socket = this.serverSocket.accept();
    } 

    /**
     * Start the Thread
     */
    public void startThread()
    {
    	myThread = new Thread(this);
        myThread.start();
    }

    /**
     * Stop the thread
     */
    public void stopThread() 
    {
    	Thread tmpThread = myThread;
        myThread = null;

        if (tmpThread != null) 
        {
            tmpThread.interrupt();
        }
    }

    public synchronized void run()
	{
    	//loop while the server is not interrupted
		while(!interrupted() && myThread == Thread.currentThread())
		{
			Socket socket = null;

			try
			{
				//establish the socket connection
				try
				{
					socket = this.serverSocket.accept();
				}
				catch (IOException ioe) 
				{
					//force the socket to be null
					socket = null;
				}

				if (socket == null)
				{
					//delay the time out
					try
					{
						int timeout = (server_delay_timeout != null) ? Integer.parseInt(server_delay_timeout) : DEFAULT_DELAY_TIMEOUT;
						Thread.sleep(timeout);
					}
					catch (InterruptedException ioe) 
					{
						continue;
					}
				}
				else
				{
					int timeout = (server_timeout != null) ? Integer.parseInt(server_timeout) : DEFAULT_SOCKET_TIMEOUT;
					if (socket != null)
					{
						if (timeout > 0)
						{
							socket.setSoTimeout(timeout);
						}
						socket.setKeepAlive(true);
			            socket.setTcpNoDelay(true);
					}

		            //delay the time out
					try
					{
						int delay_timeout = (server_delay_timeout != null) ? Integer.parseInt(server_delay_timeout) : DEFAULT_DELAY_TIMEOUT;
						if (delay_timeout > 0)
						{
							Thread.sleep(delay_timeout);
						}
					}
					catch (InterruptedException ioe) 
					{
						continue;
					}

	                //UMHUtil.println("Retrieved incoming connection from " + socket.getInetAddress());

	                UMHProxyWorkerThread umhProxyWorkerThread = new UMHProxyWorkerThread(socket);
	                umhProxyWorkerThread.setDaemon(true);
	                //umhWorkerThread.start();

	                //Monitor the thread
	                //Note: For testing purpose
	                /*Thread monitor = new Thread(new ThreadMonitor((ThreadPoolExecutor)executor));
	                monitor.setDaemon(true);
	                monitor.start();*/
	                
	                try
	                {
	                	//Leave to the executor
	                	executor.execute(umhProxyWorkerThread);
	                }
	                catch(RejectedExecutionException re)
	                {
	                	//full then reject the task
	                	interrupt();
	                }
				}
			}
			catch(IOException ioException)
			{
				logger.error("Encountered IOException = "+ ioException.getMessage());
			}
			finally
			{
				/*try
				{
					if (socket != null)
					{
						socket.close();
					}
				}
				catch(IOException ie)
				{
				}*/
			}
		}
	}

	public ServerSocket getServerSocket() 
	{
		return serverSocket;
	}
}
