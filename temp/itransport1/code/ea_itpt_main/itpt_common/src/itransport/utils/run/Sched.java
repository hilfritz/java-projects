package itransport.utils.run;

import java.util.Date;
import java.util.Properties;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

public class Sched {

	public static abstract class SchedJob implements Runnable {

		private final Logger log = Logger.getLogger("sched." + this.getClass().getName());
		private boolean is_running = false;

		public abstract void exec();

		@Override
		public void run() {
			if (this.is_running) {
				log.debug("The job " + this.getClass().getName() + " is still running, skipping !");
			} else {
				log.debug("Job " + this.getClass().getName() + " is starting ...");
				this.is_running = true;
				try {
					this.exec();
				} catch (Exception e) {
					log.error("Error executing job " + this.getClass().getName() + "!", e);
				} finally {
					this.is_running = false;
					log.debug("Job " + this.getClass().getName() + " ended ...");
				}
			}
		}
	}

	private static class SchedTask extends TimerTask {
		private SchedJob job = null;

		protected SchedTask(SchedJob job) {
			this.job = job;
		}

		@Override
		public void run() {
			Runn.run(job);
		}
	}

	private final Logger log = Logger.getLogger(this.getClass());
	private Timer systemTimer = null;
	private Timer applicationTimer = null;

	private static Sched instance = null;

	public static synchronized Sched getInstance() {
		if (instance == null) {
			instance = new Sched();
		}
		return instance;
	}

	private Sched() {
		log.info("Creating new Scheduler");
		systemTimer = new Timer("systemTimer", true);
	}

	public void schedule(SchedJob task, Date date) {
		log.info("Scheduling job " + task.getClass().getName() + " for execution at " + date);
		systemTimer.schedule(new SchedTask(task), date);
	}

	public void schedule(SchedJob task, long delay) {
		log.info("Scheduling job " + task.getClass().getName() + " for execution in " + delay + "ms");
		systemTimer.schedule(new SchedTask(task), delay);
	}

	public void scheduleAtFixedRate(SchedJob task, long delay, long period) {
		log.info("Scheduling job " + task.getClass().getName() + " for periodic execution every " + period + "ms after "
				+ delay + "ms");
		systemTimer.scheduleAtFixedRate(new SchedTask(task), delay, period);
	}

	public void scheduleApplicationJobs(Properties props) {
		log.info("Init shedule for application jobs ....");

		if (applicationTimer != null) {
			applicationTimer.cancel();

		}
		applicationTimer = new Timer("applicationTimer", true);

		for (Object o : props.keySet()) {
			String key = (String) o;
			if (key.startsWith("schedule.")) {
				scheduleApplicationJob(key.substring(key.indexOf(".") + 1), props.getProperty(key));
			}
		}
	}

	private void scheduleApplicationJob(String className, String value) {
		log.info("Scheduling job " + className + " = " + value);

		SchedJob job = null;
		try {
			job = (SchedJob) Class.forName(className).newInstance();
		} catch (Exception e) {
			log.error("Error scheduling job for " + className + ", unable to instanciate the class.", e);
			return;
		}

		long delay = 30000;
		long period = 0;
		try {
			String[] s = value.split("\\|");
			if (s.length == 1) {
				period = Long.parseLong(s[0].replaceAll(" ", ""));
			} else if (s.length == 2) {
				delay = Long.parseLong(s[0].replaceAll(" ", ""));
				period = Long.parseLong(s[1].replaceAll(" ", ""));
			} else {
				throw new Exception("Invalid string value for delay|period.");
			}

		} catch (Exception e) {
			log.error("Error scheduling job for " + className + ", invalid period :" + value + ".", e);
			return;
		}

		log.info("Scheduling job " + job + " = " + delay + "|" + period);
		applicationTimer.scheduleAtFixedRate(new SchedTask(job), delay, period);
	}

}
