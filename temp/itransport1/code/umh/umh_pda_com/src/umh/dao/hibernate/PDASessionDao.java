package umh.dao.hibernate;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.dao.entity.PDASession;

public class PDASessionDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(PDASessionDao.class);

	public static final String IS_ACTIVE = "Y";

	public Class getPersistentClass()
	{
		return PDASession.class;
	}

	public PDASession findBySessionId(String id, boolean lock) throws HibernateException
	{
		return (PDASession) findById(id, lock);
	}
	
	public void deleteSession(int sessionDuration) throws HibernateException
	{
		logger.debug("Entering deleteSession = "+ sessionDuration);

		//delete all the session that already inactive for [sessionDuration] minutes
		String sql = "DELETE FROM umh.dao.entity.PDASession WHERE accessTime < (sysdate - "+sessionDuration+"/(24*60))";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();
	}
}
