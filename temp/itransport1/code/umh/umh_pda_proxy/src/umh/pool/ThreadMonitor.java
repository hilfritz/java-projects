package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.ThreadPoolExecutor;

public class ThreadMonitor implements Runnable
{
	ThreadPoolExecutor executor;

    public ThreadMonitor(ThreadPoolExecutor executor)
    {
        this.executor = executor;
    }

    public void run()
    {
        try
        {
            do
            {
                System.out.println("[monitor] ["+this.executor.getPoolSize()+"/"+this.executor.getCorePoolSize()+"] Active: "+
                    		this.executor.getActiveCount()+", Completed: "+this.executor.getCompletedTaskCount()+", Task: "+this.executor.getTaskCount()+", isShutdown: "+
                    		this.executor.isShutdown()+", isTerminated: "+this.executor.isTerminated());
                Thread.sleep(3000);
            }
            while (true);
        }
        catch (Exception e)
        {
        }
    }
}
