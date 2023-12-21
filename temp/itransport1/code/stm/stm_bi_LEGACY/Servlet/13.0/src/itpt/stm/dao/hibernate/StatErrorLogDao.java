package itpt.stm.dao.hibernate;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatErrorLog;

public class StatErrorLogDao  extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatErrorLogDao.class);

	protected Class getPersistentClass() 
	{
		return StatErrorLog.class;
	}

}
