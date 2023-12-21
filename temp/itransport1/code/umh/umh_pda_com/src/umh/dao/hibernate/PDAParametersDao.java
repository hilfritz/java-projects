package umh.dao.hibernate;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.dao.entity.PDAParameters;

public class PDAParametersDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(PDAParametersDao.class);

	public static final String IS_ACTIVE = "Y";
	public static final String SESSION_DURATION_PARAM = "SessionDuration";

	public Class getPersistentClass()
	{
		return PDAParameters.class;
	}

	public PDAParameters findByParamName(String id, boolean lock) throws HibernateException
	{
		return (PDAParameters) findById(id, lock);
	}
}
