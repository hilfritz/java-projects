package itransport.stm.rpt.scheduler.tasks;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.stm.rpt.scheduler.constants.Constants;

import it.sauronsoftware.cron4j.TaskExecutionContext;

public class DefaultReportTask extends ReportTask 
{
	private static Log logger = LogFactory.getLog(DefaultReportTask.class);

	public String getStoredProcIndex() 
	{
		return Constants.EMAS_REPORT_TYPE + "" + getReportIndex();
	}

	public void execute(TaskExecutionContext executor) throws RuntimeException 
	{
		for (int i = 1; i <= 30; i++) {
			System.out.println("Task says: " + i);
			executor.setStatusMessage("i = " + i);
			executor.setCompleteness(i / 30D);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				;
			}
			executor.pauseIfRequested();
			if (executor.isStopped()) {
				break;
			}
		}

	}

}
