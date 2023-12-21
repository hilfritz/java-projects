package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.ArrayBlockingQueue;
import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.Executors;
import edu.emory.mathcs.backport.java.util.concurrent.SynchronousQueue;
import edu.emory.mathcs.backport.java.util.concurrent.ThreadPoolExecutor;
import edu.emory.mathcs.backport.java.util.concurrent.TimeUnit;

public class DynamicThreadPool implements ThreadPoolAgent 
{
	protected int minPoolSize = 1; 
    protected int maxPoolSize = Integer.MAX_VALUE;
    protected long keepAliveTime = 60;

	public Executor create(int poolSize)
	{
		this.maxPoolSize = poolSize;

		//use FIFO mechanism
		ArrayBlockingQueue queue = new ArrayBlockingQueue(this.maxPoolSize);
		
		ThreadRejectionExecutionHandler rejectionExecHandler = new ThreadRejectionExecutionHandler();

		//ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.minPoolSize, this.maxPoolSize, keepAliveTime, TimeUnit.SECONDS, queue, rejectionExecHandler);
		
		//http://stackoverflow.com/questions/1800317/impossible-to-make-a-cached-thread-pool-with-a-size-limit
		//Disadvantages
		//-------------
		//1. CachedThreadPool will add threads on demand as the number of tasks grow, except it will add an unlimited number of threads and not stop at some pre-defined size
		//2. BlockingQueue with predefined maximum size is 3 and adds 1 thread, but doesn't add two more as new tasks arrive while the other tasks have not yet completed hence
		//   the thread is blocked
		ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.minPoolSize, this.maxPoolSize, keepAliveTime, TimeUnit.SECONDS, new SynchronousQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.CallerRunsPolicy());
		threadPoolExecutor.allowCoreThreadTimeOut(true);

		return threadPoolExecutor;
	}
	
	public Executor create()
	{
		return create(this.maxPoolSize);
	}
}
