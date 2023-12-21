package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;

public class ThreadPoolFactory 
{
	public static final String FIXED = "FIXED";
    public static final String CACHED = "CACHED";
	public static final String DYNAMIC = "DYNAMIC";

	public static Executor createThreadPool(String poolType, int poolSize)
	{
		Executor executor = null;

		if (FIXED.equalsIgnoreCase(poolType))
		{
			executor = new FixedThreadPool().create();
		}
		else if (CACHED.equalsIgnoreCase(poolType))
		{
			executor = new CachedThreadPool().create();
		}
		else if (DYNAMIC.equalsIgnoreCase(poolType))
		{
			executor = new DynamicThreadPool().create(poolSize);
		}

		return executor;
	}
	
	public static Executor createSingleThread()
	{
		Executor executor = new SingleThreadExecutor().create();
		return executor;
	}
}
