package itpt.stm.dao.hibernate;


import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.Restrictions;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatUserAddress;

public class StatUserAddressDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatUserAddressDao.class);

	public Class getPersistentClass()
	{
		return StatUserAddress.class;
	}

	public StatUserAddress findByUserId(String id, boolean lock) throws HibernateException
	{
		return (StatUserAddress) findById(id, lock);
	}
	
	public StatUserAddress findByIpAddress(String ipAddress) throws HibernateException
	{
		Criteria criteria =  getSession().createCriteria(StatUserAddress.class);
		
		if (!StringUtils.isEmpty(ipAddress))
		{
			criteria.add( Restrictions.eq("this.ipAddr", ipAddress) );
		}

		return (StatUserAddress) criteria.uniqueResult();
	}
}
