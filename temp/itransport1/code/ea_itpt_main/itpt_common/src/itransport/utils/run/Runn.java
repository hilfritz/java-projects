package itransport.utils.run;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import itransport.utils.run.Sched.SchedJob;

public class Runn {
	private final Logger log = Logger.getLogger(this.getClass());

	private ThreadPoolExecutor threadPool = null;

	private static Runn instance = null;

	private Runn(int threadsCount) {
		this.log.info("Creating ThreadPool - threadsCount: " + threadsCount);
		final ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<Runnable>(100);
		this.threadPool = new ThreadPoolExecutor(0, threadsCount, 10, TimeUnit.SECONDS, queue);
	}

	public static synchronized Runn createInstance(int threadsCount) {
		if (instance == null) {
			instance = new Runn(threadsCount);
		}
		return instance;
	}

	public static synchronized Runn getInstance() {
		if (instance == null) {
			instance = new Runn(5);
		}
		return instance;
	}

	public static void run(Runnable toRun) {
		getInstance().threadPool.execute(toRun);
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			if (instance.log.isInfoEnabled()) {
				instance.log.info("Number of active threads: " + instance.threadPool.getActiveCount()
						+ " - estimated completed tasks: " + instance.threadPool.getCompletedTaskCount());
			}
		}
	}
}
