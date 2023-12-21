package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;

public interface ThreadPoolAgent 
{
	public Executor create(int poolSize);

	public Executor create();
}
