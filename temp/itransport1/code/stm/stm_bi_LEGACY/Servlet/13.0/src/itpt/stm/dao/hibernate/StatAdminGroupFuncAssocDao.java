package itpt.stm.dao.hibernate;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;

public class StatAdminGroupFuncAssocDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatAdminGroupFuncAssocDao.class);

	public Class getPersistentClass()
	{
		return StatAdminGroupFuncAssoc.class;
	}

	public StatAdminGroupFuncAssoc findByPK(Long id, boolean lock) throws HibernateException
	{
		return (StatAdminGroupFuncAssoc) findById(id, lock);
	}


}
