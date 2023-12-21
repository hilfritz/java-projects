package itransport.stm.rpt.scheduler.tasks;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.regexp.RE;

import it.sauronsoftware.cron4j.Task;

public abstract class ReportTask extends Task 
{
	private final List params = new ArrayList();
	private Connection conn;
	private int reportIndex;
	private Properties storedProcProps;

	public Object getValue(int index) 
	{
		return params.get(index);
	}

	/**
	 * Added a parameter
	 */
	public ReportTask addParam(Object value) 
	{
		params.add(value);
		return this;
	}

	/**
	 * Clear the parameters
	 */
	public void clearParams()
	{
		params.clear();
	}

	public boolean canBePaused() 
	{
		return true;
	}

	public boolean canBeStopped() 
	{
		return true;
	}

	public boolean supportsCompletenessTracking() 
	{
		return true;
	}

	public boolean supportsStatusTracking() 
	{
		return true;
	}

	public String getTaskName()
	{
		return this.getClass().getName();
	}

	public Connection getConnection() 
	{
		return conn;
	}

	public void setConnection(Connection conn) 
	{
		this.conn = conn;
	}

	protected String getStoredProcedureFunc()
	{
		String result = "";
		RE re = new RE("([^(&)]*)\\[([^&]*[:punct:]*)\\]");
		if (storedProcProps != null) 
		{
			boolean matched = re.match(storedProcProps.getProperty(getStoredProcIndex()));
			if (matched)
			{
				result = re.getParen(2);
			}
		}

		return result;
	}

	protected String getStoredProcedureName()
	{
		String result = "";
		RE re = new RE("([^(&)]*)\\[([^&]*[:punct:]*)\\]");
		if (storedProcProps != null) 
		{
			boolean matched = re.match(storedProcProps.getProperty(getStoredProcIndex()));
			if (matched)
			{
				result = re.getParen(1);
			}
		}

		return result;
	}

	protected abstract String getStoredProcIndex(); 

	public int getReportIndex() 
	{
		return reportIndex;
	}

	public void setReportIndex(int reportIndex) 
	{
		this.reportIndex = reportIndex;
	}

	public Properties getStoredProcProps() 
	{
		return storedProcProps;
	}

	public void setStoredProcProps(Properties storedProcProps) 
	{
		this.storedProcProps = storedProcProps;
	}
}
