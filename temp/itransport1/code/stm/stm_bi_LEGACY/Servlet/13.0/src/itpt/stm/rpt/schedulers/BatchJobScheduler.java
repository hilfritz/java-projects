package itpt.stm.rpt.schedulers;

import it.sauronsoftware.cron4j.Scheduler;
import it.sauronsoftware.cron4j.SchedulingPattern;
import it.sauronsoftware.cron4j.Task;
import it.sauronsoftware.cron4j.TaskExecutor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.cfg.Configuration;

import itpt.stm.commons.dao.hibernate.HibernateUtil;
import itpt.stm.constants.StaticRptConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.ReportSchedulerDao;
import itpt.stm.rpt.tasks.EAReportTask;
import itpt.stm.rpt.tasks.EMASReportTask;
import itpt.stm.rpt.tasks.GLIDEReportTask;
import itpt.stm.rpt.tasks.ReportTask;
import itpt.stm.utils.ExceptionUtil;

public class BatchJobScheduler 
{
	private static Log logger = LogFactory.getLog(BatchJobScheduler.class);

	private String currentPath = "";
	private String filename = "";
	private ResourceBundle resourceBundle = null;

	public static void main(String[] args)
	{
		new BatchJobScheduler(args);
	}

	public BatchJobScheduler(String[] args)
	{
		try
		{
			initializeSystem(args);
	
			startBatchJob();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("BatchJobScheduler is unable to start.");
			System.exit(0);
		}
	}

	private void initializeSystem(String[] args) throws Exception
	{
		System.out.println("Initializing..");
		
		//Loading a cronjob.txt file
        String fileSeparator = System.getProperty("file.separator");
		String dir = System.getProperty("user.dir");
		dir = StringUtils.replace(dir, "\\", fileSeparator);

		currentPath = dir + fileSeparator;
	    filename = currentPath + "cron4jtab.txt";

		System.out.println("Loading cron setting from "+ filename );
	    File file = new File( filename );
	    if (!file.exists())
	    {
	    	System.out.println("File " + filename + " does not exists.");
	    	throw new Exception("File "+ filename + " does not exists");
	    }

	    File resourcePropFile = null;
	    if (args != null && args.length > 0)
	    {
	    	System.out.println("Loading resources setting from "+ args[0] + "resources.properties" );
	    	resourcePropFile = new File( args[0] + "resources.properties" );
	    }
	    else
	    {
	    	System.out.println("Loading resources setting from "+ currentPath + "resources.properties" );
	    	resourcePropFile = new File( currentPath + "resources.properties" );
	    }
	    
	    InputStream src = new FileInputStream( resourcePropFile );
	    resourceBundle = new PropertyResourceBundle( src );

	    Configuration configuration = HibernateUtil.getHibernateConfiguration();
	    if (configuration != null)
	    {
	    	
	    }
	}

	private void startBatchJob()
	{
		FileReader fileReader = null;
		BufferedReader bufferedReader = null;

		try
		{
			System.out.println("Starting BatchJobScheduler..");

			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate = simpledateformat.format(now);

			//ProcessTask task = new ProcessTask("notepad.exe");
			//task.setStdoutFile(new File(currentPath + "out"+dailylogDate+".txt"));
			//task.setStderrFile(new File(currentPath + "err"+dailylogDate+".txt"));

			// Creates the scheduler.
			final Scheduler scheduler = new Scheduler();

			// Schedules the file.
			//scheduler.scheduleFile(new File(filename));

			//set the shutdown hook
			Runtime.getRuntime().addShutdownHook(new Thread("BatchJobScheduler stopped.") 
	        {
	            public void run() 
	            {
	            	System.out.println("BatchJobScheduler stopped.");
	        		// Stops the scheduler.
	            	if (scheduler.isStarted())
	            		scheduler.stop();
	            }
	        });

			// Reading the file.
			fileReader = new FileReader(filename);
			bufferedReader = new BufferedReader(fileReader);

			int lineNo = 0;
			String line = "";
			ArrayList splitted = new ArrayList();
			StringBuffer current = null;
			while ((line = bufferedReader.readLine()) != null) 
			{
				lineNo++;
				line = line.trim();
				if (line.length() == 0 || line.charAt(0) == '#') 
				{
					continue;
				}

				System.out.println("#"+lineNo+" = " + line);

				// Detecting the pattern.
				int size = line.length();
				String pattern = null;
				for (int i = size; i >= 0; i--) 
				{
					String aux = line.substring(0, i);
					if (SchedulingPattern.validate(aux)) 
					{
						pattern = aux;
						break;
					}
				}
				if (pattern == null) 
				{
					throw new Exception("Invalid cron line: " + line);
				}

				System.out.println("Pattern = " + pattern);

				line = line.substring(pattern.length());
				size = line.length();
				System.out.println("Command = "+ line);

				splitted.clear();
				boolean bracket = false;
				for (int i = 0; i < size; i++) 
				{
					char c = line.charAt(i);
					if (current == null) 
					{
						if (c == '[') 
						{
							current = new StringBuffer();
							bracket = true;
						}
					} 
					else 
					{
						boolean closeCurrent = false;
						if (bracket) 
						{
							closeCurrent = (c == ']');
						} 

						if (closeCurrent) 
						{
							if (current != null && current.length() > 0) 
							{
								String str = current.toString().trim();
								StringTokenizer st = new StringTokenizer(str, "|");
								while(st.hasMoreTokens())
								{
									splitted.add(st.nextToken().trim());
								}
							}
							current = null;
						}
						else 
						{
							current.append(c);
						}
					}
				}

				size = splitted.size();
				for (int i = 0; i < size; i++) 
				{
					String tk = (String) splitted.get(i);
					System.out.println("task = "+ tk);
				}

				if (size > 0)
				{
					ReportTask task = processTasks((String) splitted.get(0));
					scheduler.schedule(pattern, task);
				}
			}
			
			// Starts the scheduler.
			scheduler.start();

			while(true)
			{
				TaskExecutor[] executors = scheduler.getExecutingTasks();
				for (int i = 0; i < executors.length; i++) 
				{ 
					String taskName = executors[i].getTask().toString();

					String status = getStatus(executors, i);
					//System.out.println(new Date() + " ID["+taskName+"] process status is "+ status);

					//System.out.println("TaskId = "+ executors[i].getTask().toString());

					String message = executors[i].getStatusMessage();
					if (!StringUtils.isEmpty(message)) 
					{
						System.out.println(new Date() + " ID["+taskName+"] message = " + message);

						//if there is an error then stop the process
						if (executors[i].getCompleteness()<=0) 
						{
							executors[i].stop();

							logger.error(new Date() + " ID["+taskName+"] message = " + message);
							status = getStatus(executors, i);
							System.out.println(new Date() + " ID["+taskName+"] process status is "+ status);
							logger.error(new Date() + " ID["+taskName+"] process status is "+ status);
						}
						else
						{
							logger.trace(new Date() + " ID["+taskName+"] message = " + message);
							status = getStatus(executors, i);
							System.out.println(new Date() + " ID["+taskName+"] process status is "+ status);
							logger.trace(new Date() + " ID["+taskName+"] process status is "+ status);
						}
					}

					if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.EMASReportTask) 
					{
						EMASReportTask task = (EMASReportTask) executors[i].getTask();
						String type = task.getParamType();

						/*if ("STOPPED".equals(status))
						{
							executors[i].stop();
							continue;
						}*/
						if ("ERROR".equals(status))
						{
							//executors[i].stop();
						}

						//out.println(task.getStoredProcIndex());
						if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
						{
							continue;
						}
					}
					else if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.EAReportTask) 
					{
						EAReportTask task = (EAReportTask) executors[i].getTask();
						String type = task.getParamType();

				        /*if ("STOPPED".equals(status))
						{
							executors[i].stop();
							continue;
						}*/
						if ("ERROR".equals(status))
						{
							//executors[i].stop();
						}

						//out.println(task.getStoredProcIndex());
						if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
						{
							continue;
						}
					}
					else if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.GLIDEReportTask) 
					{
						GLIDEReportTask task = (GLIDEReportTask) executors[i].getTask();
						String type = task.getParamType();

				        /*if ("STOPPED".equals(status))
						{
							executors[i].stop();
							continue;
						}*/
						if ("ERROR".equals(status))
						{
							//executors[i].stop();
						}

						//out.println(task.getStoredProcIndex());
						if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
						{
							continue;
						}
					}
				}//end for

			}//end while
		}
		catch(Exception e)
		{
			System.out.println("Encountered exception = "+ getStackTrace(e));
			logger.error("Encountered exception = "+ getStackTrace(e));
		}
		finally 
		{
			try 
			{
				if (bufferedReader != null)
					bufferedReader.close();

				if (fileReader != null)
					fileReader.close();
			} 
			catch (IOException ie) 
			{
				System.out.println("Encountered exception upon closing the reader = "+ getStackTrace(ie));
				logger.error("Encountered exception upon closing the reader = "+ getStackTrace(ie));
			}
		}
	}

	/**
	 * Get status on particular index
	 * @param executors
	 * @param index
	 * @return status
	 */
	private String getStatus(TaskExecutor[] executors, int index)
	{
		boolean canBePaused = executors[index].canBePaused();
		boolean canBeStopped = executors[index].canBeStopped();
		boolean isPaused = canBePaused && executors[index].isPaused();
		boolean isStopped = canBeStopped && executors[index].isStopped();
		boolean isAlive = executors[index].isAlive();
		String status;
		
		if (isPaused) 
		{
			status = "PAUSED";
		} 
		else if (isStopped) 
		{
			status = "STOPPED";
		} 
		else if (isAlive && executors[index].getCompleteness()<=0) 
		{
			status = "RUNNING";
		} 
		else if (executors[index].getStartTime() < 0) 
		{
			status = "STARTING";
		} 
		else if (executors[index].getCompleteness()<=0) 
		{
			status = "ERROR";
		} 
		else 
		{
			status = "COMPLETED";
		}
		
		return status;
	}

	/**
	 * Process the report task based on report type
	 * @param reptType - the report type
	 * @return ReportTask object
	 */
	private ReportTask processTasks(String reptType)
	{
		DaoFactory factory = DaoFactory.getInstance();
		ReportTask task = null;

		try
		{
			ReportSchedulerDao reportSchedulerDao = factory.getReportSchedulerDao();

			String orgReportType = reptType;
			String reportType = "";
			int reportIndex = 0;
			String parameterType = "";

			StringTokenizer st = new StringTokenizer(orgReportType, "_");
			reportType = (st.hasMoreTokens()) ? st.nextToken() : "";
			reportIndex = (st.hasMoreTokens()) ? Integer.parseInt(st.nextToken()) : 0;
			parameterType = (st.hasMoreTokens()) ? st.nextToken() : "";

			System.out.println("reportType = "+ reportType);
			System.out.println("reportIndex = "+ reportIndex);
			System.out.println("parameterType = "+ parameterType);
			logger.trace("reportType = "+ reportType);
			logger.trace("reportIndex = "+ reportIndex);
			logger.trace("parameterType = "+ parameterType);

			if (!StringUtils.isEmpty(reportType))
			{
				if (StaticRptConstant.EMAS_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					task = new EMASReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleEMASProcedure(task);
				}
				else if (StaticRptConstant.EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					task = new EAReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleEAProcedure(task);
				}
				else if (StaticRptConstant.GLIDE_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					task = new GLIDEReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleGLIDEProcedure(task);
				}
				else if (StaticRptConstant.RAWDATA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (StaticRptConstant.TRANSPORT_PLANNING_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (StaticRptConstant.TRAFFIC_MANAGEMENT_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (StaticRptConstant.TRAFFIC_MANAGEMENT_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (StaticRptConstant.ROAD_SAFETY_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (StaticRptConstant.ROAD_SAFETY_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
			}
		}
		catch(Exception e)
		{
			System.out.println("Encountered exception = "+ getStackTrace(e));
			logger.error("Encountered exception = "+ getStackTrace(e));
		}
		
		return task;
	}

	/**
	 * To handle EMAS report procedure
	 */
	private void handleEMASProcedure(Task task)
	{
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat format2 = new SimpleDateFormat("yyyyMM");

		EMASReportTask emasReportTask = (EMASReportTask)task;

		/* Scheduled at 1st day of next month
		 * ie: 01 January 2012 
		 *     startDate = 01/12/2011
		 *     endDate = 31/12/2011 
		 */
		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(emasReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
			
			Calendar firstDayOfTheMonth = Calendar.getInstance();
			firstDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), 1);

			Calendar lastDayOfTheMonth = Calendar.getInstance();
			lastDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), oneDayBefore.getActualMaximum(Calendar.DAY_OF_MONTH));

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(firstDayOfTheMonth.getTime());
				endDateStr = format1.format(lastDayOfTheMonth.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				emasReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 08 January 2012 
		 *     startDate = 01/01/2012
		 *     endDate = 07/01/2012 
		 */
		else if (StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(emasReportTask.getParamType()))
		{
			Calendar sevenDaysBefore = Calendar.getInstance();
			sevenDaysBefore.add(Calendar.DAY_OF_MONTH, -7);

			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(sevenDaysBefore.getTime());
				endDateStr = format1.format(oneDayBefore.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				emasReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 01 January 2012 
		 *     startDate = 12/2012
		 */
		else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(emasReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);

			String dateStr = "";

			dateStr = format2.format(oneDayBefore.getTime());

			emasReportTask.addParam(dateStr);
		}
		else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(emasReportTask.getParamType()))
		{
			//SP_EMAS_ACC_BKDW_MONTHLY
	    	//SP_EMAS_LTM_RESP	
			if (emasReportTask.getReportIndex() == 11 ||
				emasReportTask.getReportIndex() == 12)
		    {
				Calendar oneDayBefore = Calendar.getInstance();
				oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
	
				String dateStr = "";

				dateStr = format2.format(oneDayBefore.getTime());

				//we need to set purposely
				emasReportTask.setParamType(StaticRptConstant.PARAM_PERIOD);
				emasReportTask.addParam(dateStr)
				               .addParam(dateStr);
		    }
		}
	}

	/**
	 * To handle EA report procedure
	 */
	private void handleEAProcedure(Task task)
	{
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat format2 = new SimpleDateFormat("yyyyMM");

		EAReportTask eaReportTask = (EAReportTask)task;

		/* Scheduled at 1st day of next month
		 * ie: 01 January 2012 
		 *     startDate = 01/12/2011
		 *     endDate = 31/12/2011 
		 */
		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(eaReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
			
			Calendar firstDayOfTheMonth = Calendar.getInstance();
			firstDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), 1);

			Calendar lastDayOfTheMonth = Calendar.getInstance();
			lastDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), oneDayBefore.getActualMaximum(Calendar.DAY_OF_MONTH));

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(firstDayOfTheMonth.getTime());
				endDateStr = format1.format(lastDayOfTheMonth.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				eaReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 08 January 2012 
		 *     startDate = 01/01/2012
		 *     endDate = 07/01/2012 
		 */
		else if (StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(eaReportTask.getParamType()))
		{
			Calendar sevenDaysBefore = Calendar.getInstance();
			sevenDaysBefore.add(Calendar.DAY_OF_MONTH, -7);

			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(sevenDaysBefore.getTime());
				endDateStr = format1.format(oneDayBefore.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				eaReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 01 January 2012 
		 *     startDate = 12/2012
		 */
		else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(eaReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
			
			String dateStr = "";

			dateStr = format2.format(oneDayBefore.getTime());

			eaReportTask.addParam(dateStr);
		}
		else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(eaReportTask.getParamType()))
		{
			//SP_EA_ACC_BKDW_MONTHLY
			if (eaReportTask.getReportIndex() == 6)
			{
				Calendar oneDayBefore = Calendar.getInstance();
				oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
	
				String dateStr = "";

				dateStr = format2.format(oneDayBefore.getTime());

				//we need to set purposely
				eaReportTask.setParamType(StaticRptConstant.PARAM_PERIOD);
				eaReportTask.addParam(dateStr)
				               .addParam(dateStr);
			}
		}
	}

	/**
	 * To handle GLIDE report procedure
	 */
	private void handleGLIDEProcedure(Task task)
	{
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat format2 = new SimpleDateFormat("yyyyMM");

		GLIDEReportTask glideReportTask = (GLIDEReportTask)task;

		/* Scheduled at 1st day of next month
		 * ie: 01 January 2012 
		 *     startDate = 01/12/2011
		 *     endDate = 31/12/2011 
		 */
		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(glideReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);
			
			Calendar firstDayOfTheMonth = Calendar.getInstance();
			firstDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), 1);

			Calendar lastDayOfTheMonth = Calendar.getInstance();
			lastDayOfTheMonth.set(oneDayBefore.get(Calendar.YEAR), oneDayBefore.get(Calendar.MONTH), oneDayBefore.getActualMaximum(Calendar.DAY_OF_MONTH));

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(firstDayOfTheMonth.getTime());
				endDateStr = format1.format(lastDayOfTheMonth.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				glideReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 08 January 2012 
		 *     startDate = 01/01/2012
		 *     endDate = 07/01/2012 
		 */
		else if (StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(glideReportTask.getParamType()))
		{
			Calendar sevenDaysBefore = Calendar.getInstance();
			sevenDaysBefore.add(Calendar.DAY_OF_MONTH, -7);

			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);

			String startDateStr = "";
			String endDateStr = "";

			Date startDate = null;
			Date endDate = null;
			try
			{
				startDateStr = format1.format(sevenDaysBefore.getTime());
				endDateStr = format1.format(oneDayBefore.getTime());

				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				glideReportTask.addParam(startDate)
				              .addParam(endDate);
			}
			catch(ParseException e)
			{
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		}
		/* Scheduled at 8th, 15th, 22th day of the month
		 * ie: 01 January 2012 
		 *     startDate = 12/2012
		 */
		else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(glideReportTask.getParamType()))
		{
			Calendar oneDayBefore = Calendar.getInstance();
			oneDayBefore.add(Calendar.DAY_OF_MONTH, -1);

			String dateStr = "";

			dateStr = format2.format(oneDayBefore.getTime());

			glideReportTask.addParam(dateStr);
		}
		else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(glideReportTask.getParamType()))
		{
		}
	}

	/**
	 * Gets stacktrace
	 * @param ex - exception
	 * @return the full stacktrace
	 */
	private String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}

	private void printHelp(PrintStream out) 
	{
		out.println();
	    out.println("Syntax: java -jar BatchJobScheduler.jar");
	}
}
