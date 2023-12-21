package itpt.stm.rpt.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.regexp.RE;

import itpt.stm.commons.dao.GenericDao;

import it.sauronsoftware.cron4j.Task;

public abstract class ReportTask extends Task 
{
	private final List params = new ArrayList();
	private int reportIndex;
	private String paramType;
	//private Properties storedProcProps;
	private ResourceBundle resourceBundle;
	private GenericDao genericDao;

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

	public GenericDao getGenericDao() {
		return genericDao;
	}

	public void setGenericDao(GenericDao genericDao) {
		this.genericDao = genericDao;
	}

	protected String getStoredProcedureFunc()
	{
		String result = "";
		RE re = new RE("([^(&)]*)\\[([^&]*[:punct:]*)\\]");
		if (getResourceBundle() != null) 
		{
			boolean matched = re.match(getResourceBundle().getString(getStoredProcIndex()));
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
		if (getResourceBundle() != null) 
		{
			boolean matched = re.match(getResourceBundle().getString(getStoredProcIndex()));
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

	public String getParamType() {
		return paramType;
	}

	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

	public ResourceBundle getResourceBundle() {
		return resourceBundle;
	}

	public void setResourceBundle(ResourceBundle resourceBundle) {
		this.resourceBundle = resourceBundle;
	}

	/*public Properties getStoredProcProps() 
	{
		return storedProcProps;
	}

	public void setStoredProcProps(Properties storedProcProps) 
	{
		this.storedProcProps = storedProcProps;
	}*/
}
