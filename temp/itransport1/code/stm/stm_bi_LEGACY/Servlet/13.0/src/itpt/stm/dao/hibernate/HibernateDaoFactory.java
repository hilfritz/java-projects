package itpt.stm.dao.hibernate;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import itpt.stm.dao.DaoFactory;


/**
 * To implement legacy Hibernate Session like Hibernate Session for JDK 1.4+
 * 
 * @author suharman.djaja
 *
 */
public class HibernateDaoFactory extends DaoFactory
{
	private static Log logger = LogFactory.getLog(HibernateDaoFactory.class);

	//private static final ThreadLocal tls = new ThreadLocal();

	/*protected synchronized Session getCurrentSession()
    {
		//for JDK 1.4+
		//getCurrentSession is only available within a JTA environment. Use openSession instead.
		return HibernateUtil.getSessionFactory().getCurrentSession();
		
		//for Hibernate 3.x for JDK 1.3.1x
		//return HibernateUtil.getSessionFactory().openSession();
    }*/

	//commented by Suharman 20/09/2011 to use proxy user
	/*protected synchronized Session getCurrentSession() 
	{
		Session s = (Session) tls.get();
	    if (s == null) 
	    {
	         s = HibernateUtil.getSessionFactory().openSession();
	         tls.set(s);
	    }

	    return s;
	}*/

	public synchronized void flushSession() 
	{
		Session s = (Session)tls.get();
	    if (s != null && s.isOpen())
	    {
	    	s.flush();
	    	logger.debug("Session flush!"+s.toString());
	    }
	}

	public synchronized void closeSession() 
	{
		Session s = (Session)tls.get();
	    if (s != null && s.isOpen())
	    {
	    	//s.disconnect();
	    	s.close();
	    	logger.debug("Session closed!"+s.toString());
	    }
	    s = null;
	    tls.set(null);
	}

	public LoginDao getLoginDao()
	{
	    return ((LoginDao)new LoginDao().setSession(getCurrentSession()));
	}

	public StatUserDao getStatUserDao()
	{
	    return ((StatUserDao)new StatUserDao().setSession(getCurrentSession()));
	}

	public StatUserAddressDao getStatUserAddressDao()
	{
	    return ((StatUserAddressDao)new StatUserAddressDao().setSession(getCurrentSession()));
	}

	public StatActionLogDao getStatActionLogDao()
	{
	    return ((StatActionLogDao)new StatActionLogDao().setSession(getCurrentSession()));
	}

	public StatGroupDao getStatGroupDao()
	{
	    return ((StatGroupDao)new StatGroupDao().setSession(getCurrentSession()));
	}

	public ReportSchedulerDao getReportSchedulerDao()
	{
	    return ((ReportSchedulerDao)new ReportSchedulerDao().setSession(getCurrentSession()));
	}

	public StatFuncDao getStatFuncDao()
	{
	    return ((StatFuncDao)new StatFuncDao().setSession(getCurrentSession()));
	}

	public StatAdminFuncDao getStatAdminFuncDao()
	{
	    return ((StatAdminFuncDao)new StatAdminFuncDao().setSession(getCurrentSession()));
	}

	public StatReportTypeDao getStatReportTypeDao()
	{
	    return ((StatReportTypeDao)new StatReportTypeDao().setSession(getCurrentSession()));
	}

	public StatGroupUserAssocDao getStatGroupUserAssocDao()
	{
		 return ((StatGroupUserAssocDao)new StatGroupUserAssocDao().setSession(getCurrentSession()));
	}
	
	public StatGroupFuncAssocDao getStatGroupFuncAssocDao()
	{
		 return ((StatGroupFuncAssocDao)new StatGroupFuncAssocDao().setSession(getCurrentSession()));
	}

	public StatAdminGroupFuncAssocDao getStatAdminGroupFuncAssocDao()
	{
		 return ((StatAdminGroupFuncAssocDao)new StatAdminGroupFuncAssocDao().setSession(getCurrentSession()));
	}

	public StatACLDao getStatACLDao()
	{
		 return ((StatACLDao)new StatACLDao().setSession(getCurrentSession()));
	}

	public StatErrorLogDao getStatErrorLogDao()
	{
		 return ((StatErrorLogDao)new StatErrorLogDao().setSession(getCurrentSession()));
	}
	
	public StatOracleUserDao getStatOracleUserDao()
	{
	    return ((StatOracleUserDao)new StatOracleUserDao().setSession(getCurrentSession()));
	}
}
