package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.Executors;

public class CachedThreadPool implements ThreadPoolAgent 
{
	public Executor create(int poolSize)
	{
		return this.create();
	}
	
	public Executor create()
	{
		return Executors.newCachedThreadPool();
	}
}
