package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.RejectedExecutionException;
import edu.emory.mathcs.backport.java.util.concurrent.RejectedExecutionHandler;
import edu.emory.mathcs.backport.java.util.concurrent.ThreadPoolExecutor;

public class ThreadRejectionExecutionHandler implements RejectedExecutionHandler
{
	public void rejectedExecution(Runnable runnable, ThreadPoolExecutor executor)
    {
        System.out.println(runnable.toString() + " : I've been rejected ! ");
        try {
			executor.getQueue().put(runnable);
		} 
        catch (InterruptedException e) 
        {
        	throw new RejectedExecutionException(e);
		}
    }
}
