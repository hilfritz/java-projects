package umh.pda.core;

import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.cfg.Configuration;

import umh.common.dao.hibernate.HibernateUtil;
import umh.parser.WorkflowStatus;
import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.RejectedExecutionException;

public class UMHBatchMultiThreadedServer //extends Thread 
{
	private static Log logger = LogFactory.getLog(UMHBatchMultiThreadedServer.class);

	private final int DEFAULT_DELAY_TIMEOUT = 60000; // 1 minute

	//private volatile Thread myThread;
	//private final Executor executor;
	private final String server_delay_timeout;
	private final WorkflowStatus workflowStatus;

	public UMHBatchMultiThreadedServer(Executor executor, final WorkflowStatus workflowStatus) throws IOException
    {
    	Configuration configuration = HibernateUtil.getHibernateConfiguration();
	    server_delay_timeout = configuration.getProperty("batchserver.delay.timeout");

	    //set the thread pool executor
        //this.executor = executor;
        this.workflowStatus = workflowStatus;
    }

	/**
     * Start the Thread
     */
	/*public void startThread()
    {
    	myThread = new Thread(this);
        myThread.start();
    }*/

    /**
     * Stop the thread
     */
	/*public void stopThread() 
    {
    	Thread tmpThread = myThread;
        myThread = null;

        if (tmpThread != null) 
        {
            tmpThread.interrupt();
        }
    }*/

    /**
     * Note: it's not a thread method
     */
    public void execute()
	{
    	UMHBatchWorkerThread umhBatchWorkerThread = new UMHBatchWorkerThread(this.workflowStatus);

    	//loop forever
		while(true)
		{
            try
            {
            	//UMHBatchWorkerThread umhBatchWorkerThread = new UMHBatchWorkerThread(this.workflowStatus);
    			//umhBatchWorkerThread.setDaemon(true);

            	//Leave to the executor
                //executor.execute(umhBatchWorkerThread);
            	umhBatchWorkerThread.syncWorkorder();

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
				
				System.gc();
            }
            catch(RejectedExecutionException re)
            {
            	//full then reject the task
            	//interrupt();
            }
		}
	}

    /*public synchronized void run()
	{
    	//loop while the server is not interrupted
		while(!interrupted())
		{
            try
            {
            	UMHBatchWorkerThread umhBatchWorkerThread = new UMHBatchWorkerThread(this.workflowStatus);
    			umhBatchWorkerThread.setDaemon(true);

            	//Leave to the executor
                executor.execute(umhBatchWorkerThread);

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
				
				System.gc();
            }
            catch(RejectedExecutionException re)
            {
            	//full then reject the task
            	interrupt();
            }
		}
	}*/
}
