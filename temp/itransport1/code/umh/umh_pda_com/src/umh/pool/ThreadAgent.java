package umh.pool;

import edu.emory.mathcs.backport.java.util.concurrent.Executor;

public interface ThreadAgent 
{
	public Executor create();
}
