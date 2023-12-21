package itpt.stm.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import itpt.stm.commons.dao.hibernate.HibernateUtil;
import itpt.stm.commons.dao.hibernate.ProxyConnectionProvider;


public abstract class GenericDaoFactory 
{
	private static Log logger = LogFactory.getLog(GenericDaoFactory.class);

	protected static final ThreadLocal tls = new ThreadLocal();

	/**
     * Provides oracle proxy connection to the current session with given username.
     * Hence this username will be always exists when persisting data into database.
     * 
     * @return current session.
     */
    protected synchronized Session getCurrentSession()
    {
    	if ( HibernateUtil.userName != null )
    	{
			logger.debug("Userid = "+ HibernateUtil.userName);
	
			//set the username
			ProxyConnectionProvider.userName = HibernateUtil.userName;
    	}

		//Session s = HibernateUtil.getSessionFactory().getCurrentSession();
		//if (s == null)
		//{
    	//Session s = HibernateUtil.getSessionFactory().openSession();
		//}
		//tls.set(s);
    	
    	Session s = (Session) tls.get();
    	logger.debug("getCurrentSession() = "+s);
	    if (s == null) 
	    {
	         s = HibernateUtil.getSessionFactory().openSession();
	         tls.set(s);
	    }
    	logger.debug("session = "+s);

		return s;
    }
}
