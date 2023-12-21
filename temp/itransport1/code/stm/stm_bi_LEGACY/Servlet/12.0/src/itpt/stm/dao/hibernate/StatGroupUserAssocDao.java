package itpt.stm.dao.hibernate;

import java.util.List;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.criterion.Restrictions;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.dao.entity.StatGroupUserAssoc;
import itpt.stm.dao.entity.StatGroupUserAssocPK;

public class StatGroupUserAssocDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatGroupUserAssocDao.class);

	public Class getPersistentClass()
	{
		return StatGroupUserAssoc.class;
	}

	public StatGroupUserAssoc findByPK(StatGroupUserAssocPK pk, boolean lock) throws HibernateException
	{
		return (StatGroupUserAssoc) findBySerializeId(pk, lock);
	}

	public ResultList findByUserId(Long userId) throws HibernateException
	{
		ResultList result = new ResultList();

		Criteria criteria =  getSession().createCriteria(getPersistentClass());

		if (userId != null)
		{
			criteria.add( Restrictions.eq("this.statGroupUserAssocPK.userId", userId) );

			List list = criteria.list();
			result.setResults(list);
			result.setTotal((list != null) ? list.size() : 0);
		}

		return result;
	}
	
	public ResultList findByGroupId(Long groupId) throws HibernateException
	{
		ResultList result = new ResultList();

		Criteria criteria =  getSession().createCriteria(getPersistentClass());

		if (groupId != null)
		{
			criteria.add( Restrictions.eq("this.statGroupUserAssocPK.groupId", groupId) );

			List list = criteria.list();
			result.setResults(list);
			result.setTotal((list != null) ? list.size() : 0);
		}

		return result;
	}
}
