package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;
import edu.emory.mathcs.backport.java.util.concurrent.Executors;

public class SingleThreadExecutor implements ThreadAgent 
{
	public Executor create()
	{
		return Executors.newSingleThreadExecutor();
	}
}
