package itpt.stm.listener;

import java.io.File;
import java.util.ResourceBundle;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.SMconstant;
import itpt.stm.commons.dao.hibernate.HibernateUtil;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.StaticRptConstant;
import itpt.stm.rpt.schedulers.ReportScheduler;
import itpt.stm.utils.ExceptionUtil;

/**
 * This listener starts a scheduler bounded to the web application: the scheduler is started when the application is
 * started, and the scheduler is stopped when the application is destroyed. The scheduler uses a custom TaskCollector to
 * retrieve, once a minute, its job list. Moreover the scheduler is registered on the application context, in a
 * attribute named according to the value of the {@link StaticConstant#SCHEDULER} constant.
 */
public class STMServletContextListener implements ServletContextListener {
	private static Log logger = LogFactory.getLog(STMServletContextListener.class);

	// private static String defaultDBMaxActiveConnection = "10";

	public void contextInitialized(ServletContextEvent event) {
		ServletContext context = event.getServletContext();

		/*
		 * String dbUrl = null; String dbDriver = null; String dbSchema = null; String dbUser = null; String dbPassword
		 * = null; Integer dbMaxActiveConn = null;
		 */

		ResourceBundle resourceBundle = null;
		// Properties storedProcProp = null;
		// InitialContext initialCtx = null;
		// DBCPPoolConnection dbcpPool = null;
		try {
			// initialCtx = new InitialContext();
			// dbMaxActiveConn = (Integer)initialCtx.lookup("java:comp/env/db.maxactiveconnection");

			logger.info("STMServletContextListener = up");
			
			/**
			 * Loading resources.properties file for: 1. Error messages 2. Pre-defined stored procedure
			 */
			// InputStream inputStream =
			// Thread.currentThread().getContextClassLoader().getResourceAsStream("stmreport.properties");
			// storedProcProp = new Properties();
			// storedProcProp.load(inputStream);
			resourceBundle = ResourceBundle.getBundle("resources");

			/**
			 * Loading stm_config.properties file
			 */
			// System.out.println("Loading configuration file : " +context.getRealPath("/") + "WEB-INF" + File.separator
			System.setProperty("config.file", context.getRealPath("/") + "WEB-INF" + File.separator + "classes"
					+ File.separator + "stm_config.properties");
			HibernateUtil.getSessionFactory();

			/**
			 * Loading StatModele.pro which is required by JSP files Existing codes
			 */
			SMconstant.readProperties(context.getRealPath("/") + "WEB-INF" + File.separator);

			/**
			 * Initializing DBCPPoolConnection
			 */
			/*
			 * dbUrl = Configurator.getString("hibernate.connection.url", ""); dbDriver =
			 * Configurator.getString("hibernate.connection.driver_class", "oracle.jdbc.driver.OracleDriver"); dbSchema
			 * = Configurator.getString("hibernate.default_schema", ""); dbUser =
			 * Configurator.getString("hibernate.connection.username", ""); dbPassword =
			 * Configurator.getString("hibernate.connection.password", "");
			 * 
			 * logger.trace("Initialize DBCPPoolConnection"); logger.trace("=================================");
			 * logger.trace("dbUrl = " + dbUrl); logger.trace("dbDriver = " + dbDriver); logger.trace("dbSchema = " +
			 * dbSchema); logger.trace("dbUser = " + dbUser); logger.trace("dbPassword = " + dbPassword);
			 * logger.trace("dbMaxActiveConn = " + dbMaxActiveConn); logger.trace("=================================");
			 * 
			 * Properties prop = new Properties(); prop.put("db.url", dbUrl); prop.put("db.driver", dbDriver);
			 * prop.put("db.schemaowner", dbSchema); prop.put("db.user", dbUser); prop.put("db.password", dbPassword);
			 * prop.put("db.maxactiveconnection", (dbMaxActiveConn!=null) ? dbMaxActiveConn.toString() :
			 * defaultDBMaxActiveConnection);
			 * 
			 * dbcpPool = new DBCPPoolConnection(); dbcpPool.initDriver(prop);
			 */
		}
		/*
		 * catch(IOException ioe) { ioe.printStackTrace(); logger.error(ExceptionUtil.getStackTrace(ioe)); }
		 * catch(NamingException e) { e.printStackTrace(); logger.error(ExceptionUtil.getStackTrace(e)); }
		 * catch(DBException dbe) { dbe.printStackTrace(); logger.error(ExceptionUtil.getStackTrace(dbe)); }
		 */
		catch (Exception e) {
			e.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(e));
		}

		// 1. Creates the scheduler.
		ReportScheduler scheduler = new ReportScheduler();
		// 2. Registers a custom task collector.
		// TaskCollector collector = new ReportTaskCollector();
		// scheduler.addTaskCollector(collector);

		// 3. Add properties
		scheduler.addVars(StaticRptConstant.stmSPProp, resourceBundle);
		// scheduler.addVars(StaticRptConstant.dbcpPool, dbcpPool);

		// 4. Starts the scheduler.
		scheduler.start();

		// 5. Registers the scheduler.
		context.setAttribute(StaticRptConstant.SCHEDULER, scheduler);

		// Others
		context.setAttribute(StaticConstant.GLOBAL_RESOURCES, resourceBundle);
	}

	public void contextDestroyed(ServletContextEvent event) {
		try {
			logger.info("STMServletContextListener = down");
			
			ServletContext context = event.getServletContext();
			// 1. Retrieves the scheduler from the context.
			ReportScheduler scheduler = (ReportScheduler) context.getAttribute(StaticRptConstant.SCHEDULER);

			// DBCPPoolConnection dbcpPool = (DBCPPoolConnection) scheduler.getValue("dbcpPool");
			// dbcpPool.close();

			// 2. Removes the scheduler from the context.
			context.removeAttribute(StaticRptConstant.SCHEDULER);
			// 3. Stops the scheduler.
			scheduler.stop();

			HibernateUtil.shutdown();
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(e));
		}
	}

}
