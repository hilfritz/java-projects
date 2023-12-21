package umh.dao.hibernate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.cfg.Configuration;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.HibernateUtil;
import umh.common.util.UMHUtil;
import umh.dao.entity.PDASession;

public class LoginDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(LoginDao.class);

	private static final String YES = "Y";
	private static final String NO = "N";

	public Class getPersistentClass()
	{
		return PDASession.class;
	}

	public PDASession findSessionById(String id, boolean lock) throws HibernateException
	{
		return (PDASession) findById(id, lock);
	}

	public PDASession authenticate(String username, String password, Date loginDateTime) throws HibernateException 
	{
		PDASession pdaSession = null;
		String errorMsg = "";

		try
		{
		    Configuration configuration = HibernateUtil.getHibernateConfiguration();
		    String dbDriverClassName = configuration.getProperty("hibernate.connection.driver_class");
		    String dbURL = configuration.getProperty("hibernate.connection.url");

		    //set to default
		    if (StringUtils.isEmpty(dbDriverClassName))
		    {
		    	dbDriverClassName = "oracle.jdbc.driver.OracleDriver";
		    }
		    logger.info("dbDriverClassName = " +  dbDriverClassName);

		    Class.forName(dbDriverClassName);

		    //trim the username
		    username = username.trim();

			Connection connection = DriverManager.getConnection(dbURL, username, password);
	        connection.close();

	        String sessId = UMHUtil.genUUID();
	        logger.debug("Session Id = " +  sessId);
	        UMHUtil.println(sessId);

	        pdaSession = new PDASession();
	        pdaSession.setSessionId(sessId);
	        pdaSession.setUsername(username);
	        pdaSession.setLoginTime(loginDateTime);
	        pdaSession.setAccessTime(loginDateTime);
	        pdaSession.setIsConnected(YES);

	        makePersistent(pdaSession);
		}
		catch(ClassNotFoundException e)
		{
			errorMsg = "Error upon loading oracle driver.";
			logger.error(errorMsg);
			throw new HibernateException(errorMsg);
		}
		catch(SQLException sqle)
		{
			errorMsg = "Login Failed - Invalid username or password.";
			logger.error(errorMsg);
			throw new HibernateException(errorMsg);
		}

		return pdaSession;
	}
}
