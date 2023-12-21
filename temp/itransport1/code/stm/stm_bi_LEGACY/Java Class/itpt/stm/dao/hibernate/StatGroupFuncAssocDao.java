package itpt.stm.dao.hibernate;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatGroupFuncAssoc;

public class StatGroupFuncAssocDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatGroupFuncAssocDao.class);

	public Class getPersistentClass()
	{
		return StatGroupFuncAssoc.class;
	}

	public StatGroupFuncAssoc findByPK(Long id, boolean lock) throws HibernateException
	{
		return (StatGroupFuncAssoc) findById(id, lock);
	}

}
