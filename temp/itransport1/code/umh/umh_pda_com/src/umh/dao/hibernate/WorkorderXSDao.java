package umh.dao.hibernate;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.dao.entity.WorkorderXS;

public class WorkorderXSDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(WorkorderXSDao.class);

	public Class getPersistentClass()
	{
		return WorkorderXS.class;
	}
}
