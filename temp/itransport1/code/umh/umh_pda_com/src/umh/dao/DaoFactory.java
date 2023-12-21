package umh.dao;

import umh.dao.hibernate.EquipmentDao;
import umh.dao.hibernate.FailureCodeDao;
import umh.dao.hibernate.FailureListDao;
import umh.dao.hibernate.HibernateDaoFactory;
import umh.dao.hibernate.LoginDao;
import umh.dao.hibernate.PDAParametersDao;
import umh.dao.hibernate.PDASessionDao;
import umh.dao.hibernate.PDAWoChangesDao;
import umh.dao.hibernate.SiteUserDao;
import umh.dao.hibernate.WorkPriorityDao;
import umh.dao.hibernate.WorkorderDao;
import umh.dao.hibernate.WorkorderXSDao;

public abstract class DaoFactory 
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
	
	public abstract PDAParametersDao getPDAParametersDao();

	public abstract PDASessionDao getPDASessionDao();
	
	public abstract PDAWoChangesDao getPDAWoChangesDao();

	public abstract WorkorderDao getWorkorderDao();

	public abstract WorkorderXSDao getWorkorderXSDao();

	public abstract FailureCodeDao getFailureCodeDao();
	
	public abstract FailureListDao getFailureListDao();

	public abstract EquipmentDao getEquipmentDao();

	public abstract WorkPriorityDao getWorkPriorityDao();
	
	public abstract SiteUserDao getSiteUserDao();

	public abstract void closeSession();
	
	public abstract void flushSession();
}
