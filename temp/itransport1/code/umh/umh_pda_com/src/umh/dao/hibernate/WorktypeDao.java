package umh.dao.hibernate;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.dao.entity.Worktype;

public class WorktypeDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(WorktypeDao.class);
	
	public Class getPersistentClass()
	{
		return Worktype.class;
	}

	public List findAll(Object entity)
	{
		return super.findAll(entity);
	}
	
}
