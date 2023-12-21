package itpt.stm.dao;

import itpt.stm.dao.hibernate.HibernateDaoFactory;
import itpt.stm.dao.hibernate.LoginDao;
import itpt.stm.dao.hibernate.ReportSchedulerDao;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminFuncDao;
import itpt.stm.dao.hibernate.StatAdminGroupFuncAssocDao;
import itpt.stm.dao.hibernate.StatErrorLogDao;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.hibernate.StatGroupFuncAssocDao;
import itpt.stm.dao.hibernate.StatGroupUserAssocDao;
import itpt.stm.dao.hibernate.StatOracleUserDao;
import itpt.stm.dao.hibernate.StatReportTypeDao;
import itpt.stm.dao.hibernate.StatUserAddressDao;
import itpt.stm.dao.hibernate.StatUserDao;

public abstract class DaoFactory extends GenericDaoFactory
{
	/*private static String daoFactoryClassName = "umh.dao.hibernate.HibernateDaoFactory";

	public static synchronized DaoFactory getInstance()
	{
		if (instance == null)
		{
	    	try
	    	{
	    		instance = (DaoFactory)Class.forName(daoFactoryClassName).newInstance();
	    	}
	    	catch (Exception e)
	    	{
	    		throw new RuntimeException("Could not instantiate DAO factory class [" +  daoFactoryClassName + "] " + e);
	    	}
		}

		return instance;
	}*/

	public static DaoFactory getInstance()
	{
		return DaoFactorySingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class DaoFactorySingletonHolder 
	{
		private static final HibernateDaoFactory instance = new HibernateDaoFactory();

		static HibernateDaoFactory getInstance() 
		{
			  return DaoFactorySingletonHolder.instance;
		}
	}

	public abstract LoginDao getLoginDao();

	public abstract StatUserDao getStatUserDao();

	public abstract StatUserAddressDao getStatUserAddressDao();

	public abstract StatActionLogDao getStatActionLogDao();

	public abstract StatGroupDao getStatGroupDao();
	
	public abstract StatFuncDao getStatFuncDao();

	public abstract StatAdminFuncDao getStatAdminFuncDao();

	public abstract StatGroupUserAssocDao getStatGroupUserAssocDao();

	public abstract StatReportTypeDao getStatReportTypeDao();
	
	public abstract StatGroupFuncAssocDao getStatGroupFuncAssocDao();

	public abstract StatAdminGroupFuncAssocDao getStatAdminGroupFuncAssocDao();

	public abstract StatACLDao getStatACLDao();
	
	public abstract StatErrorLogDao getStatErrorLogDao();

	public abstract ReportSchedulerDao getReportSchedulerDao();

	public abstract StatOracleUserDao getStatOracleUserDao();

	public abstract void closeSession();
	
	public abstract void flushSession();
	
}
