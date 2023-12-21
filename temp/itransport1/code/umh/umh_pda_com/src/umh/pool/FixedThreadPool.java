package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.Executors;

/**
 * Creates a thread pool that reuses a fixed number of threads operating off a shared unbounded queue.
 *  
 * @author suharman.djaja
 *
 */
public class FixedThreadPool implements ThreadPoolAgent 
{
	public Executor create(int poolSize)
	{
		return Executors.newFixedThreadPool(poolSize);
	}
	
	//Default to 5
	public Executor create()
	{
		return Executors.newFixedThreadPool(5);
	}
}
