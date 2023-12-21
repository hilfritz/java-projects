package itransport.stm.rpt.scheduler.servlets;

import it.sauronsoftware.cron4j.Task;
import it.sauronsoftware.cron4j.TaskExecutor;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.StringTokenizer;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.stm.rpt.scheduler.ReportScheduler;
import itransport.stm.rpt.scheduler.constants.Constants;
import itransport.stm.rpt.scheduler.jdbc.DBCPPoolConnection;
import itransport.stm.rpt.scheduler.tasks.EMASReportTask;
import itransport.stm.rpt.scheduler.tasks.ReportTask;
import itransport.stm.rpt.utils.ExceptionUtil;

/**
 * This servlet enables the user to view and control any ongoing task execution.
 * The HTML layout is generated calling the /WEB-INF/ongoing.jsp page.
 */
public class ReportExecutionServlet extends HttpServlet 
{
	private static final long serialVersionUID = 1L;

	private static Log logger = LogFactory.getLog(ReportExecutionServlet.class);

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		try
		{
			// Retrieves the servlet context.
			ServletContext context = getServletContext();

			// Retrieves the scheduler.
			ReportScheduler scheduler = (ReportScheduler) context.getAttribute(Constants.SCHEDULER);

			//Retrieve the stored procedure properties
			Properties storedProcProp = (Properties) scheduler.getValue(Constants.stmSPProp);

			//Retrieve the DBCP connection pool object
			DBCPPoolConnection dbcpPool = (DBCPPoolConnection) scheduler.getValue(Constants.dbcpPool);
			Connection conn = dbcpPool.getConnection();

			//TaskCollector collector = new ReportTaskCollector();
			//scheduler.addTaskCollector(collector);
			//scheduler.start();

			String orgReportType = (req.getParameter("reptType") != null) ? (String) req.getParameter("reptType") : "";
			String reportType = "";
			int reportIndex = 0;

			StringTokenizer st = new StringTokenizer(orgReportType, "_");
			reportType = (st.hasMoreTokens()) ? st.nextToken() : "";
			reportIndex = (st.hasMoreTokens()) ? Integer.parseInt(st.nextToken()) : 0;

			logger.info("reportType = "+ reportType);
			logger.info("reportIndex = "+ reportIndex);

			ReportTask task = null;
			if (!StringUtils.isEmpty(reportType))
			{
				if (Constants.EMAS_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					task = new EMASReportTask(conn, reportIndex, storedProcProp);
					//task.setStoredProcName(Constants.EMAS_REPORT_TYPE+""+reportIndex);
					handleEMASProcedure(task, req);
				}
				else if (Constants.EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					//task = new EAReportTask();
				}
				else if (Constants.GLIDE_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.RAWDATA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.TRANSPORT_PLANNING_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.TRAFFIC_MANAGEMENT_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.TRAFFIC_MANAGEMENT_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.ROAD_SAFETY_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}
				else if (Constants.ROAD_SAFETY_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) 
				{
					
				}

				if (task != null)
				{
					System.out.println("Executing "+task.getTaskName()+" task.");
					TaskExecutor returnTask = scheduler.launch(task);

					// Retrieves the executors.
					TaskExecutor[] executors = scheduler.getExecutingTasks();

					// Registers the executors in the request.
					context.setAttribute("executors", executors);

					if (returnTask != null)
					{
						context.setAttribute("statusMessage", returnTask.getStatusMessage());
					}

					// redirect to the current page
					String returnPage = req.getParameter("returnPage");
					String page = Constants.SUCCESS_PAGE;
					resp.sendRedirect(req.getContextPath()+"/sp/"+page+"?type="+orgReportType+"&return="+returnPage);
					//RequestDispatcher dispatcher = req.getRequestDispatcher("/"+page+"?type="+orgReportType+"&return="+returnPage);
					//dispatcher.forward(req, resp);
				}
			}
			else
			{
				//invalid report type, redirect to the error page
				String page = Constants.INVALID_REPORTTYPE_PAGE;
				RequestDispatcher dispatcher = req.getRequestDispatcher(req.getContextPath()+"/sp/"+page);
				dispatcher.forward(req, resp);
			}

			// Retrieves the executors.
			//TaskExecutor[] executors = scheduler.getExecutingTasks();
	
			// Registers the executors in the request.
			/*req.setAttribute("executors", executors);
			// Action requested?
			String action = req.getParameter("action");
			if ("pause".equals(action)) 
			{
				String id = req.getParameter("id");
				TaskExecutor executor = find(executors, id);
				if (executor != null && executor.isAlive() && !executor.isStopped()
						&& executor.canBePaused() && !executor.isPaused()) {
					executor.pause();
				}
			} 
			else if ("resume".equals(action)) 
			{
				String id = req.getParameter("id");
				TaskExecutor executor = find(executors, id);
				if (executor != null && executor.isAlive() && !executor.isStopped()
						&& executor.canBePaused() && executor.isPaused()) {
					executor.resume();
				}
			} 
			else if ("stop".equals(action)) 
			{
				String id = req.getParameter("id");
				TaskExecutor executor = find(executors, id);
				if (executor != null && executor.isAlive()
						&& executor.canBeStopped() && !executor.isStopped()) {
					executor.stop();
				}
			}*/
		}
		catch(SQLException sqle)
		{
			sqle.printStackTrace();
		}
	}

	/**
	 * To handle EMAS report procedure
	 */
	private void handleEMASProcedure(Task task, HttpServletRequest request)
	{
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");

		EMASReportTask emasReportTask = (EMASReportTask)task;

		//Generate Expressway ELS- Other Information data
		//Summary of EMAS Report Weekly
		//Expressway Status Change Log
		if (emasReportTask.getReportIndex() == 1 ||
			emasReportTask.getReportIndex() == 6 ||
			emasReportTask.getReportIndex() == 7 ||
			emasReportTask.getReportIndex() == 12 ||
			emasReportTask.getReportIndex() == 20)
		{
			String startDateStr = request.getParameter("startDate");
			String endDateStr = request.getParameter("endDate");

			Date startDate = null;
			Date endDate = null;
			try
			{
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
		//Generate Expressway Late Response Cases data
		//Generate Tunnel Operations Report data
		//Generate Expressway Late Response Cases data
		//Summary of EMAS Report
		//Overall Performance of Recovery Crew (Open Expressways)
		//Overall Performance of Recovery Crew (CTE Tunnel)
		//No of Breakdown Vehicles
		//Accident along Expressways
		else if (emasReportTask.getReportIndex() == 2 ||
				 emasReportTask.getReportIndex() == 3 ||
				 emasReportTask.getReportIndex() == 4 ||
				 emasReportTask.getReportIndex() == 5 ||
				 emasReportTask.getReportIndex() == 8 ||
				 emasReportTask.getReportIndex() == 9 ||
				 emasReportTask.getReportIndex() == 10 ||
				 emasReportTask.getReportIndex() == 11)
		{
			String selYearStr = request.getParameter("selYear");
			String selMonthStr = request.getParameter("selMonth");

			emasReportTask.addParam(selYearStr + selMonthStr);
		}
	}

	private TaskExecutor find(TaskExecutor[] executors, String id) 
	{
		if (id == null) 
		{
			return null;
		}
		for (int i = 0; i < executors.length; i++) 
		{
			String aux = executors[i].getGuid();
			if (aux.equals(id)) {
				return executors[i];
			}
		}
		return null;
	}

}
