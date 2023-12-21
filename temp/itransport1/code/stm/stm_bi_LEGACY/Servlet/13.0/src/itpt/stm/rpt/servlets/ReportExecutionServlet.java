package itpt.stm.rpt.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;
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

import it.sauronsoftware.cron4j.Task;
import it.sauronsoftware.cron4j.TaskExecutor;

import itpt.stm.commons.Configurator;
import itpt.stm.constants.StaticRptConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.ReportSchedulerDao;
import itpt.stm.rpt.schedulers.ReportScheduler;
import itpt.stm.rpt.tasks.EAReportTask;
import itpt.stm.rpt.tasks.EMASReportTask;
import itpt.stm.rpt.tasks.GLIDEReportTask;
import itpt.stm.rpt.tasks.ReportTask;
import itpt.stm.utils.ExceptionUtil;

/**
 * This servlet enables the user to view and control any ongoing task execution. The HTML layout is generated calling
 * the /WEB-INF/ongoing.jsp page.
 */
public class ReportExecutionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static Log logger = LogFactory.getLog(ReportExecutionServlet.class);

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		DaoFactory factory = DaoFactory.getInstance();
		try {
			ReportSchedulerDao reportSchedulerDao = factory.getReportSchedulerDao();

			// Retrieves the servlet context.
			ServletContext context = getServletContext();

			// Retrieves the scheduler.
			ReportScheduler scheduler = (ReportScheduler) context.getAttribute(StaticRptConstant.SCHEDULER);

			// Retrieve the stored procedure properties
			ResourceBundle resourceBundle = (ResourceBundle) scheduler.getValue(StaticRptConstant.stmSPProp);
			String subPath = Configurator.getString("jsp.GetPath", "");

			// Retrieve the DBCP connection pool object
			// DBCPPoolConnection dbcpPool = (DBCPPoolConnection) scheduler.getValue(RptConstants.dbcpPool);
			// Connection conn = dbcpPool.getConnection();

			// TaskCollector collector = new ReportTaskCollector();
			// scheduler.addTaskCollector(collector);
			// scheduler.start();

			String orgReportType = (req.getParameter("reptType") != null) ? (String) req.getParameter("reptType") : "";
			String reportType = "";
			int reportIndex = 0;
			String parameterType = "";

			StringTokenizer st = new StringTokenizer(orgReportType, "_");
			reportType = (st.hasMoreTokens()) ? st.nextToken() : "";
			reportIndex = (st.hasMoreTokens()) ? Integer.parseInt(st.nextToken()) : 0;
			parameterType = (st.hasMoreTokens()) ? st.nextToken() : "";

			logger.trace("reportType = " + reportType);
			logger.trace("reportIndex = " + reportIndex);
			logger.trace("parameterType = " + parameterType);

			ReportTask task = null;
			if (!StringUtils.isEmpty(reportType)) {
				if (StaticRptConstant.EMAS_REPORT_TYPE.equalsIgnoreCase(reportType)) {
					task = new EMASReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleEMASProcedure(task, req);
				} else if (StaticRptConstant.EA_REPORT_TYPE.equalsIgnoreCase(reportType)) {
					task = new EAReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleEAProcedure(task, req);
				} else if (StaticRptConstant.GLIDE_REPORT_TYPE.equalsIgnoreCase(reportType)) {
					task = new GLIDEReportTask(reportSchedulerDao, reportIndex, parameterType, resourceBundle);
					handleGLIDEProcedure(task, req);
				} else if (StaticRptConstant.RAWDATA_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				} else if (StaticRptConstant.TRANSPORT_PLANNING_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				} else if (StaticRptConstant.TRAFFIC_MANAGEMENT_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				} else if (StaticRptConstant.TRAFFIC_MANAGEMENT_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				} else if (StaticRptConstant.ROAD_SAFETY_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				} else if (StaticRptConstant.ROAD_SAFETY_EA_REPORT_TYPE.equalsIgnoreCase(reportType)) {

				}

				if (task != null) {
					System.out.println("Executing " + task.getTaskName() + " task.");
					TaskExecutor returnTask = scheduler.launch(task);

					// Retrieves the executors.
					TaskExecutor[] executors = scheduler.getExecutingTasks();

					// Registers the executors in the request.
					context.setAttribute("executors", executors);

					if (returnTask != null) {
						context.setAttribute("statusMessage", returnTask.getStatusMessage());
					}

					// redirect to the current page
					String returnPage = req.getParameter("returnPage");
					String title = req.getParameter("title");
					String page = StaticRptConstant.SUCCESS_PAGE;
					logger.trace("path = " + req.getContextPath() + subPath + "/sp/" + page + "?type=" + orgReportType
							+ "&return=" + returnPage + "&title=" + title);
					resp.sendRedirect(req.getContextPath() + subPath + "/sp/" + page + "?type=" + orgReportType
							+ "&return=" + returnPage + "&title=" + title);
					// RequestDispatcher dispatcher =
					// req.getRequestDispatcher("/"+page+"?type="+orgReportType+"&return="+returnPage);
					// dispatcher.forward(req, resp);
				}
			} else {
				// invalid report type, redirect to the error page
				String page = StaticRptConstant.INVALID_REPORTTYPE_PAGE;
				RequestDispatcher dispatcher = req.getRequestDispatcher(subPath + "/" + page);
				dispatcher.forward(req, resp);
			}

			// Retrieves the executors.
			// TaskExecutor[] executors = scheduler.getExecutingTasks();

			// Registers the executors in the request.
			/*
			 * req.setAttribute("executors", executors); // Action requested? String action =
			 * req.getParameter("action"); if ("pause".equals(action)) { String id = req.getParameter("id");
			 * TaskExecutor executor = find(executors, id); if (executor != null && executor.isAlive() &&
			 * !executor.isStopped() && executor.canBePaused() && !executor.isPaused()) { executor.pause(); } } else if
			 * ("resume".equals(action)) { String id = req.getParameter("id"); TaskExecutor executor = find(executors,
			 * id); if (executor != null && executor.isAlive() && !executor.isStopped() && executor.canBePaused() &&
			 * executor.isPaused()) { executor.resume(); } } else if ("stop".equals(action)) { String id =
			 * req.getParameter("id"); TaskExecutor executor = find(executors, id); if (executor != null &&
			 * executor.isAlive() && executor.canBeStopped() && !executor.isStopped()) { executor.stop(); } }
			 */
		}
		/*
		 * catch(SQLException sqle) { sqle.printStackTrace(); }
		 */
		catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}
	}

	/**
	 * To handle EMAS report procedure
	 */
	private void handleEMASProcedure(Task task, HttpServletRequest request) {
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");

		EMASReportTask emasReportTask = (EMASReportTask) task;

		// we treat period and weekly are the same
		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(emasReportTask.getParamType())
				|| StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(emasReportTask.getParamType())) {
			String startDateStr = request.getParameter("startDate");
			String endDateStr = request.getParameter("endDate");

			Date startDate = null;
			Date endDate = null;
			try {
				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				emasReportTask.addParam(startDate).addParam(endDate);
			} catch (ParseException e) {
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		} else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(emasReportTask.getParamType())) {
			String selYearStr = request.getParameter("selYear");
			String selMonthStr = request.getParameter("selMonth");

			emasReportTask.addParam(selYearStr + selMonthStr);
		} else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(emasReportTask.getParamType())) {

		}
	}

	/**
	 * To handle EA report procedure
	 */
	private void handleEAProcedure(Task task, HttpServletRequest request) {
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");

		EAReportTask eaReportTask = (EAReportTask) task;

		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(eaReportTask.getParamType())
				|| StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(eaReportTask.getParamType())) {
			String startDateStr = request.getParameter("startDate");
			String endDateStr = request.getParameter("endDate");

			Date startDate = null;
			Date endDate = null;
			try {
				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				eaReportTask.addParam(startDate).addParam(endDate);
			} catch (ParseException e) {
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		} else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(eaReportTask.getParamType())) {
			String selYearStr = request.getParameter("selYear");
			String selMonthStr = request.getParameter("selMonth");

			eaReportTask.addParam(selYearStr + selMonthStr);
		} else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(eaReportTask.getParamType())) {

		}
	}

	/**
	 * To handle GLIDE report procedure
	 */
	private void handleGLIDEProcedure(Task task, HttpServletRequest request) {
		SimpleDateFormat format1 = new SimpleDateFormat("dd/MM/yyyy");

		GLIDEReportTask glideReportTask = (GLIDEReportTask) task;

		if (StaticRptConstant.PARAM_PERIOD.equalsIgnoreCase(glideReportTask.getParamType())
				|| StaticRptConstant.PARAM_WEEKLY.equalsIgnoreCase(glideReportTask.getParamType())) {
			String startDateStr = request.getParameter("startDate");
			String endDateStr = request.getParameter("endDate");

			Date startDate = null;
			Date endDate = null;
			try {
				startDate = format1.parse(startDateStr);
				endDate = format1.parse(endDateStr);

				glideReportTask.addParam(startDate).addParam(endDate);
			} catch (ParseException e) {
				e.printStackTrace();
				throw new RuntimeException(ExceptionUtil.getStackTrace(e));
			}
		} else if (StaticRptConstant.PARAM_MONTHLY.equalsIgnoreCase(glideReportTask.getParamType())) {
			String selYearStr = request.getParameter("selYear");
			String selMonthStr = request.getParameter("selMonth");

			glideReportTask.addParam(selYearStr + selMonthStr);
		} else if (StaticRptConstant.PARAM_CUSTOM.equalsIgnoreCase(glideReportTask.getParamType())) {

		}
	}

	private TaskExecutor find(TaskExecutor[] executors, String id) {
		if (id == null) {
			return null;
		}
		for (int i = 0; i < executors.length; i++) {
			String aux = executors[i].getGuid();
			if (aux.equals(id)) {
				return executors[i];
			}
		}
		return null;
	}

}
