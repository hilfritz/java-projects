package itransport.stm.rpt.scheduler;

import java.util.Hashtable;

import it.sauronsoftware.cron4j.Scheduler;

public class ReportScheduler extends Scheduler 
{
	private final Hashtable vars = new Hashtable();

	public Object getValue(String key) 
	{
		return vars.get(key);
	}

	public void addVars(String key, Object value) 
	{
		vars.put(key, value);
	}
}
