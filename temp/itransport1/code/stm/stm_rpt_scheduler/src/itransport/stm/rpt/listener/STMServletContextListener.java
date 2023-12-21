package itransport.stm.rpt.listener;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.stm.rpt.common.Configurator;
import itransport.stm.rpt.common.dao.hibernate.HibernateUtil;
import itransport.stm.rpt.exceptions.DBException;
import itransport.stm.rpt.scheduler.ReportScheduler;
import itransport.stm.rpt.scheduler.constants.Constants;
import itransport.stm.rpt.scheduler.jdbc.DBCPPoolConnection;
import itransport.stm.rpt.utils.ExceptionUtil;

/**
 * This listener starts a scheduler bounded to the web application: the
 * scheduler is started when the application is started, and the scheduler is
 * stopped when the application is destroyed. The scheduler uses a custom
 * TaskCollector to retrieve, once a minute, its job list. Moreover the
 * scheduler is registered on the application context, in a attribute named
 * according to the value of the {@link Constants#SCHEDULER} constant.
 */
public class STMServletContextListener implements ServletContextListener 
{
	private static Log logger = LogFactory.getLog(STMServletContextListener.class);

	private static String defaultDBMaxActiveConnection = "10";

	public void contextInitialized(ServletContextEvent event) 
	{
		ServletContext context = event.getServletContext();

		String dbUrl = null;
		String dbDriver = null;
		String dbSchema = null;
		String dbUser = null;
		String dbPassword = null;
		Integer dbMaxActiveConn = null;

		Properties storedProcProp = null;
		InitialContext initialCtx = null;
		DBCPPoolConnection dbcpPool = null;
		try 
		{
			initialCtx = new InitialContext();
			//dbUrl = (String)initialCtx.lookup("java:comp/env/db.url");
			//dbDriver = (String)initialCtx.lookup("java:comp/env/db.driver");
			//dbSchema = (String)initialCtx.lookup("java:comp/env/db.schemaowner");
			//dbUser = (String)initialCtx.lookup("java:comp/env/db.user");
			//dbPassword = (String)initialCtx.lookup("java:comp/env/db.password");
			dbMaxActiveConn = (Integer)initialCtx.lookup("java:comp/env/db.maxactiveconnection");

			/*Properties prop = new Properties();
			prop.put("db.url", dbUrl);
			prop.put("db.driver", dbDriver);
			prop.put("db.schemaowner", dbSchema);
			prop.put("db.user", dbUser);
			prop.put("db.password", dbPassword);
			prop.put("db.maxactiveconnection", (dbMaxActiveConn!=null) ? dbMaxActiveConn.toString() : defaultDBMaxActiveConnection);
			
			dbcpPool = new DBCPPoolConnection();
			dbcpPool.initDriver(prop);*/

			//read stmreport properties file
			//InputStream inputStream = context.getResourceAsStream("");
			InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("stmreport.properties");
			storedProcProp = new Properties();
			storedProcProp.load(inputStream);

			//read config.properties file
			//System.out.println("Loading configuration file : " +context.getRealPath("/") + "WEB-INF" + File.separator + "classes" +  File.separator + "config.properties");
			System.setProperty("config.file", context.getRealPath("/") + "WEB-INF" + File.separator + "classes" +  File.separator + "config.properties");
			HibernateUtil.getSessionFactory();

			dbUrl = Configurator.getString("hibernate.connection.url", "");
			dbDriver = Configurator.getString("hibernate.connection.driver_class", "oracle.jdbc.driver.OracleDriver");
			dbSchema = Configurator.getString("hibernate.default_schema", "");
			dbUser = Configurator.getString("hibernate.connection.username", "");
			dbPassword = Configurator.getString("hibernate.connection.password", "");

			logger.info("Initialize DBCPPoolConnection");
			logger.info("=================================");
			logger.info("dbUrl = " + dbUrl);
			logger.info("dbDriver = " + dbDriver);
			logger.info("dbSchema = " + dbSchema);
			logger.info("dbUser = " + dbUser);
			logger.info("dbPassword = " + dbPassword);
			logger.info("dbMaxActiveConn = " + dbMaxActiveConn);
			logger.info("=================================");

			Properties prop = new Properties();
			prop.put("db.url", dbUrl);
			prop.put("db.driver", dbDriver);
			prop.put("db.schemaowner", dbSchema);
			prop.put("db.user", dbUser);
			prop.put("db.password", dbPassword);
			prop.put("db.maxactiveconnection", (dbMaxActiveConn!=null) ? dbMaxActiveConn.toString() : defaultDBMaxActiveConnection);

			dbcpPool = new DBCPPoolConnection();
			dbcpPool.initDriver(prop);
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(ioe));
		}
		catch(NamingException e) 
		{
			e.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(e));
		}
		catch(DBException dbe)
		{
			dbe.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(dbe));
		}
		catch(Exception e)
		{
			e.printStackTrace();
			logger.error(ExceptionUtil.getStackTrace(e));
		}

		// 1. Creates the scheduler.
		ReportScheduler scheduler = new ReportScheduler();
		// 2. Registers a custom task collector.
		//TaskCollector collector = new ReportTaskCollector();
		//scheduler.addTaskCollector(collector);

		// 3. Add properties
		scheduler.addVars(Constants.stmSPProp, storedProcProp);
		scheduler.addVars(Constants.dbcpPool, dbcpPool);

		// 4. Starts the scheduler.
		scheduler.start();

		// 5. Registers the scheduler.
		context.setAttribute(Constants.SCHEDULER, scheduler);
	}

	public void contextDestroyed(ServletContextEvent event) 
	{
		try
		{
			ServletContext context = event.getServletContext();
			// 1. Retrieves the scheduler from the context.
			ReportScheduler scheduler = (ReportScheduler) context.getAttribute(Constants.SCHEDULER);
			
			DBCPPoolConnection dbcpPool = (DBCPPoolConnection) scheduler.getValue("dbcpPool");
			dbcpPool.close();
	
			// 2. Removes the scheduler from the context.
			context.removeAttribute(Constants.SCHEDULER);
			// 3. Stops the scheduler.
			scheduler.stop();

			HibernateUtil.shutdown();
		}
		catch(Exception e)
		{
			
		}
	}

}
