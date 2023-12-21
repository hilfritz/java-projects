package itpt.stm.rpt.tasks;

import itpt.stm.constants.StaticRptConstant;

import it.sauronsoftware.cron4j.SchedulingPattern;
import it.sauronsoftware.cron4j.Task;
import it.sauronsoftware.cron4j.TaskCollector;
import it.sauronsoftware.cron4j.TaskTable;

/**
 * The custom TaskCollector used to retrieve the task list. This sample
 * implementation returns always the same task that the scheduler executes once
 * a minute.
 */
public class ReportTaskCollector implements TaskCollector 
{
	private String type;

	public ReportTaskCollector()
	{
		this("");
	}

	public ReportTaskCollector(String type)
	{
		this.type = type;
	}

	public TaskTable getTasks() 
	{
		SchedulingPattern pattern = new SchedulingPattern("* * * * *");
		Task task = null;
		
		if (StaticRptConstant.EMAS_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			task = new EMASReportTask();
		}
		else if (StaticRptConstant.EA_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			task = new EAReportTask();
		}
		else if (StaticRptConstant.GLIDE_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.RAWDATA_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.TRANSPORT_PLANNING_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.TRAFFIC_MANAGEMENT_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.TRAFFIC_MANAGEMENT_EA_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.ROAD_SAFETY_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else if (StaticRptConstant.ROAD_SAFETY_EA_REPORT_TYPE.equalsIgnoreCase(type)) 
		{
			
		}
		else
		{
			task = new DefaultReportTask();
		}

		TaskTable ret = new TaskTable();
		ret.add(pattern, task);

		return ret;
	}

}
