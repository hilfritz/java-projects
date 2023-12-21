package itransport.stm.rpt.scheduler.tasks;

import itransport.stm.rpt.scheduler.constants.Constants;
import it.sauronsoftware.cron4j.TaskExecutionContext;

public class EAReportTask extends ReportTask 
{
	public String getStoredProcIndex() 
	{
		return Constants.EA_REPORT_TYPE + "" + getReportIndex();
	}

	public void execute(TaskExecutionContext executor) throws RuntimeException 
	{

	}

}
