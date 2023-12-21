package itpt.stm.rpt.tasks;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.jdbc.Work;

import itpt.stm.commons.dao.GenericDao;
import itpt.stm.constants.StaticRptConstant;
import itpt.stm.dao.hibernate.ReportSchedulerDao;
import itpt.stm.exceptions.DBException;
import itpt.stm.utils.ExceptionUtil;


import it.sauronsoftware.cron4j.TaskExecutionContext;

public class GLIDEReportTask extends ReportTask 
{
	private static Log logger = LogFactory.getLog(GLIDEReportTask.class);

	/**
	 * Default constructor
	 */
	public GLIDEReportTask()
	{
		setReportIndex(0);
		setParamType(null);
		setResourceBundle(null);
	}

	/**
	 * Constructor with connection and reportIndex
	 */
	public GLIDEReportTask(GenericDao genericDao, int reportIndex, String paramType, ResourceBundle resourceBundle)
	{
		setGenericDao(genericDao);
		setReportIndex(reportIndex);
		setParamType(paramType);
		setResourceBundle(resourceBundle);
	}

	public String getStoredProcIndex() 
	{
		return StaticRptConstant.GLIDE_REPORT_TYPE + "" + getReportIndex();
	}

	/**
	 * Executing the task
	 */
	public void execute(TaskExecutionContext executor) throws RuntimeException
	{
		System.out.println("Executing GLIDEReportTask for reportIndex = "+ getReportIndex());
		logger.trace("Executing GLIDEReportTask for reportIndex = "+ getReportIndex());

		// Get current time 
		long start = System.currentTimeMillis(); 

		try 
		{
			ReportSchedulerDao reportSchedulerDao = (ReportSchedulerDao) getGenericDao();
		    final String storedProcedureFunc = getStoredProcedureFunc();
		    System.out.println("storedProcedureFunc = " + storedProcedureFunc);
		    logger.trace("storedProcedureFunc = " + storedProcedureFunc);
		    
		    if (StringUtils.isEmpty(storedProcedureFunc))
		    {
		    	throw new DBException("StoredProcedured is missing, please check again your configuration.");
		    }

		    if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(getParamType()) || 
				StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(getParamType()))
			{
			    final Date startDate = (Date) getValue(0);
			    final Date endDate = (Date) getValue(1);
	
			    logger.trace("startDate = "+ startDate);
			    logger.trace("endDate = "+ endDate);
			    if (startDate != null && endDate != null)
			    {
			    	//invoke anonymous class
			    	reportSchedulerDao.jdbcExecute( new Work() {
			    		public void execute(Connection connection) throws SQLException 
			    		{
			    			// Call a procedure with one IN parameter
			    			CallableStatement cs = connection.prepareCall(storedProcedureFunc);

						    // Set the value for the IN parameter
						    cs.setDate(1, new java.sql.Date(startDate.getTime()));
						    cs.setDate(2, new java.sql.Date(endDate.getTime()));

						    // Execute the stored procedure
						    boolean result = cs.execute();

						    if (cs != null)
						    	cs.close();
			    		}
			    	});
			    }
			}
		    else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(getParamType()))
			{
				final String yyyyMM = (String) getValue(0);

				logger.trace("yyyyMM = "+ yyyyMM);
				if (!StringUtils.isEmpty(yyyyMM))
				{
					//invoke anonymous class
					reportSchedulerDao.jdbcExecute( new Work() {
			    		public void execute(Connection connection) throws SQLException 
			    		{
							// Call a procedure with one IN parameter
			    			CallableStatement cs = connection.prepareCall(storedProcedureFunc);

						    // Set the value for the IN parameter
						    cs.setString(1, yyyyMM);

						    // Execute the stored procedure
						    boolean result = cs.execute();

						    if (cs != null)
						    	cs.close();
			    		}
					});
				}
			}
		    else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(getParamType()))
			{
		    	//SP_GLIDE36
		    	if (getReportIndex() == 1)
		    	{
		    		//invoke anonymous class
					reportSchedulerDao.jdbcExecute( new Work() {
			    		public void execute(Connection connection) throws SQLException 
			    		{
							// Call a procedure with one IN parameter
			    			CallableStatement cs = connection.prepareCall(storedProcedureFunc);

						    // Execute the stored procedure
						    boolean result = cs.execute();

						    if (cs != null)
						    	cs.close();
			    		}
					});
		    	}
			}

			//Get elapsed time in milliseconds 
			long elapsedTimeMillis = System.currentTimeMillis()-start; 

			String message = "StoredProcedure "+getStoredProcedureName()+" has been invoked successfully and it took "+(elapsedTimeMillis/1000F) + " seconds.";
	    	System.out.println(message);
		    logger.trace(message);

		    executor.setStatusMessage(message);
			executor.setCompleteness(StaticRptConstant.SUCCESS);
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
			logger.error("GLIDEReportTask execute() SQLException = " + ExceptionUtil.getStackTrace(e));
			executor.setStatusMessage(ExceptionUtil.getStackTrace(e));
			executor.setCompleteness(StaticRptConstant.ERROR);
			//executor.getTaskExecutor().stop();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			logger.error("GLIDEReportTask execute() Exception = " + ExceptionUtil.getStackTrace(e));
			executor.setStatusMessage(ExceptionUtil.getStackTrace(e));
			executor.setCompleteness(StaticRptConstant.ERROR);
			//executor.getTaskExecutor().stop();
		}
		finally
		{
			logger.trace("Executing GLIDEReportTask for reportIndex is successfully done.");
		}
	}

}
