package umh.dao.hibernate;

import org.hibernate.Session;

import umh.common.dao.hibernate.HibernateUtil;
import umh.dao.DaoFactory;

/**
 * To implement legacy Hibernate Session like Hibernate Session for JDK 1.4+
 * 
 * @author suharman.djaja
 *
 */
public class HibernateDaoFactory extends DaoFactory
{
	private static final ThreadLocal tls = new ThreadLocal();

	/*protected synchronized Session getCurrentSession()
    {
		//for JDK 1.4+
		//getCurrentSession is only available within a JTA environment. Use openSession instead.
		return HibernateUtil.getSessionFactory().getCurrentSession();
		
		//for Hibernate 3.x for JDK 1.3.1x
		//return HibernateUtil.getSessionFactory().openSession();
    }*/

	protected synchronized Session getCurrentSession() 
	{
		Session s = (Session) tls.get();
	    if (s == null) 
	    {
	         s = HibernateUtil.getSessionFactory().openSession();
	         tls.set(s);
	    }
	    
	    return s;
	}

	public synchronized void flushSession() 
	{
		Session s = (Session)tls.get();
	    if (s != null)
	    {
	    	s.flush();
	    }
	}

	public synchronized void closeSession() 
	{
		Session s = (Session)tls.get();
	    if (s != null && s.isOpen())
	    {
	    	s.close();
	    }
	    
	    tls.set(null);
	}

	public LoginDao getLoginDao()
	{
	    return ((LoginDao)new LoginDao().setSession(getCurrentSession()));
	}

	public PDAParametersDao getPDAParametersDao()
	{
		return ((PDAParametersDao)new PDAParametersDao().setSession(getCurrentSession()));
	}

	public PDASessionDao getPDASessionDao()
	{
		return ((PDASessionDao)new PDASessionDao().setSession(getCurrentSession()));
	}

	public PDAWoChangesDao getPDAWoChangesDao()
	{
		return ((PDAWoChangesDao)new PDAWoChangesDao().setSession(getCurrentSession()));
	}

	public WorkorderDao getWorkorderDao()
	{
		return ((WorkorderDao)new WorkorderDao().setSession(getCurrentSession()));
	}

	public WorkorderXSDao getWorkorderXSDao()
	{
		return ((WorkorderXSDao)new WorkorderXSDao().setSession(getCurrentSession()));
	}

	public FailureCodeDao getFailureCodeDao()
	{
		return ((FailureCodeDao)new FailureCodeDao().setSession(getCurrentSession()));
	}
	
	public FailureListDao getFailureListDao()
	{
		return ((FailureListDao)new FailureListDao().setSession(getCurrentSession()));
	}
	
	public EquipmentDao getEquipmentDao()
	{
		return ((EquipmentDao)new EquipmentDao().setSession(getCurrentSession()));
	}

	public WorkPriorityDao getWorkPriorityDao()
	{
		return ((WorkPriorityDao)new WorkPriorityDao().setSession(getCurrentSession()));
	}
	
	public SiteUserDao getSiteUserDao()
	{
		return ((SiteUserDao)new SiteUserDao().setSession(getCurrentSession()));
	}
}
