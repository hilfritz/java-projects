package umh.pda.core;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.cfg.Configuration;

import umh.common.dao.hibernate.HibernateUtil;
import umh.parser.WorkflowStatus;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.RejectedExecutionException;

/**
 * Using java.util.concurrent API for the older java version (ie: JDK 1.3)
 * http://backport-jsr166.sourceforge.net/index.php
 *  
 * @version 1.1
 */
public class UMHMultiThreadedServer extends Thread 
/*implements Runnable*/
{
	private static Log logger = LogFactory.getLog(UMHMultiThreadedServer.class);

	private volatile Thread myThread;

	private final static int DEFAULT_SOCKET_TIMEOUT = 1000; 
	private final static int DEFAULT_DELAY_TIMEOUT = 100;
	private final ServerSocket serverSocket;
	private final Executor executor;
	private final String server_delay_timeout;
	private final String server_timeout;
	private final WorkflowStatus workflowStatus;
	//private final Socket socket;
	
    public UMHMultiThreadedServer(int port, Executor executor, final WorkflowStatus workflowStatus) throws IOException
    {
    	//set server socket
    	this.serverSocket = new ServerSocket(port);
    	this.serverSocket.setSoTimeout(60000);

    	Configuration configuration = HibernateUtil.getHibernateConfiguration();
	    server_timeout = configuration.getProperty("server.socket.timeout");
	    server_delay_timeout = configuration.getProperty("server.delay.timeout");

        //set the thread pool executor
        this.executor = executor;
        this.workflowStatus = workflowStatus;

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

	                UMHWorkerThread umhWorkerThread = new UMHWorkerThread(socket, workflowStatus);
	                umhWorkerThread.setDaemon(true);
	                //umhWorkerThread.start();

	                //Monitor the thread
	                //Note: For testing purpose
	                /*Thread monitor = new Thread(new ThreadMonitor((ThreadPoolExecutor)executor));
	                monitor.setDaemon(true);
	                monitor.start();*/
	                
	                try
	                {
	                	//Leave to the executor
	                	executor.execute(umhWorkerThread);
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
			catch(net.sf.json.JSONException jsonExcpt)
			{
				logger.error("Encountered JSONException = "+ jsonExcpt.getMessage());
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
