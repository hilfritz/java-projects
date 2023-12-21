package itransport.stm.rpt.scheduler.tasks;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.stm.rpt.exceptions.DBException;
import itransport.stm.rpt.scheduler.constants.Constants;
import itransport.stm.rpt.utils.ExceptionUtil;

import it.sauronsoftware.cron4j.TaskExecutionContext;

public class EMASReportTask extends ReportTask 
{
	private static Log logger = LogFactory.getLog(EMASReportTask.class);

	/**
	 * Default constructor
	 */
	public EMASReportTask()
	{
		setConnection(null);
		setReportIndex(0);
		setStoredProcProps(null);
	}

	/**
	 * Constructor with connection and reportIndex
	 */
	public EMASReportTask(Connection connection, int reportIndex, Properties storedProcProps)
	{
		setConnection(connection);
		setReportIndex(reportIndex);
		setStoredProcProps(storedProcProps);
	}

	public String getStoredProcIndex() 
	{
		return Constants.EMAS_REPORT_TYPE + "" + getReportIndex();
	}

	/**
	 * Executing the task
	 */
	public void execute(TaskExecutionContext executor) throws RuntimeException
	{
		logger.info("Executing EMASReportTask for reportIndex = "+ getReportIndex());

		// Get current time 
		long start = System.currentTimeMillis(); 

		CallableStatement cs = null;
		try 
		{
		    String storedProcedureFunc = getStoredProcedureFunc();
		    logger.info("storedProcedureFunc = " + storedProcedureFunc);
		    
		    if (StringUtils.isEmpty(storedProcedureFunc))
		    {
		    	throw new DBException("StoredProcedured is missing, please check again your configuration.");
		    }

		    //Generate Expressway ELS- Other Information data
		    //Summary of EMAS Report Weekly
		    //Expressway Status Change Log
			if (getReportIndex() == 1 ||
				getReportIndex() == 6 ||
				getReportIndex() == 7 ||
				getReportIndex() == 12 ||
				getReportIndex() == 20)
			{
			    Date startDate = (Date) getValue(0);
			    Date endDate = (Date) getValue(1);
	
			    logger.info("startDate = "+ startDate);
			    logger.info("endDate = "+ endDate);
			    if (startDate != null && endDate != null)
			    {
				    // Call a procedure with one IN parameter
				    cs = getConnection().prepareCall(storedProcedureFunc);

				    // Set the value for the IN parameter
				    cs.setDate(1, new java.sql.Date(startDate.getTime()));
				    cs.setDate(2, new java.sql.Date(endDate.getTime()));

				    // Execute the stored procedure
				    boolean result = cs.execute();
			    }
			}
			//Generate EMAS Operations Report data
			//Generate Tunnel Operations Report data
			//Generate Expressway Late Response Cases data
			//Summary of EMAS Report
			else if (getReportIndex() == 2 || 
					 getReportIndex() == 3 ||
					 getReportIndex() == 4 ||
					 getReportIndex() == 5 ||
					 getReportIndex() == 8 ||
					 getReportIndex() == 9 ||
					 getReportIndex() == 10)
			{
				String yyyyMM = (String) getValue(0);

				logger.info("yyyyMM = "+ yyyyMM);
				if (!StringUtils.isEmpty(yyyyMM))
				{
					// Call a procedure with one IN parameter
				    cs = getConnection().prepareCall(storedProcedureFunc);

				    // Set the value for the IN parameter
				    cs.setString(1, yyyyMM);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				}
			}

			//Get elapsed time in milliseconds 
			long elapsedTimeMillis = System.currentTimeMillis()-start; 

			String message = "StoredProcedure "+getStoredProcedureName()+" has been invoked successfully and it took "+(elapsedTimeMillis/1000F) + " seconds.";
	    	System.out.println(message);
		    logger.info(message);

		    executor.setStatusMessage(message);
			executor.setCompleteness(Constants.SUCCESS);
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
			logger.error("EMASReportTask execute() SQLException = " + ExceptionUtil.getStackTrace(e));
			executor.setStatusMessage(ExceptionUtil.getStackTrace(e));
			executor.setCompleteness(Constants.ERROR);
			executor.getTaskExecutor().stop();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			logger.error("EMASReportTask execute() Exception = " + ExceptionUtil.getStackTrace(e));
			executor.setStatusMessage(ExceptionUtil.getStackTrace(e));
			executor.setCompleteness(Constants.ERROR);
			executor.getTaskExecutor().stop();
		}
		finally
		{
			try 
			{
				if (cs != null)
					cs.close();
				
				if (getConnection() != null)
					getConnection().close();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
	}

}
